package de.navinside.restController.deserializer;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.deser.std.StdDeserializer;
import com.fasterxml.jackson.databind.node.ObjectNode;
import de.navinside.model.*;
import de.navinside.restController.pojo.JobWrapper;
import de.navinside.restController.pojo.TaskNodeCrossRef;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class JobWrapperDeserializer extends StdDeserializer<JobWrapper> {

    // This deserializer is not 100% final... some Checks are at some places and not at others (not sure if needed or not)
    public JobWrapperDeserializer() {
        super(JobWrapper.class);
    }

    @Override
    public JobWrapper deserialize(JsonParser jp, DeserializationContext context) throws IOException {
        // Init Stuff
        ObjectMapper objectMapper = (ObjectMapper) jp.getCodec();
        JsonNode rootNode = jp.readValueAsTree();
        JobWrapper jobWrapper = new JobWrapper();


        // Location Stuff
        JsonNode locationNode = rootNode.get("location");
        Location location = objectMapper.treeToValue(locationNode, Location.class);
        jobWrapper.setLocation(location);

        // Task Stuff
        JsonNode taskNode = rootNode.get("task");
        ObjectNode objectTaskNode = (ObjectNode) taskNode;
        //if (! (objectTaskNode.get("locationId").asLong()==(location.getId()))) throw new IllegalArgumentException("Non Matching Ids");
        objectTaskNode.remove("locationId");

        long startNodeId = 0;
        boolean change = false;
        if (objectTaskNode.get("firstNodeId")!=null) {
            change = true;
             startNodeId = objectTaskNode.get("firstNodeId").asLong();
        }

        objectTaskNode.remove("firstNodeId");
        Task task = objectMapper.treeToValue(taskNode, Task.class);
        task.setLocation(location);
        jobWrapper.setTask(task);

        // Job Stuff
        JsonNode jobNode = rootNode.get("job");
        ObjectNode objectJobNode = (ObjectNode) jobNode;
        //if (! (objectJobNode.get("taskId").asLong()==(task.getId()))) throw new IllegalArgumentException("Non Matching Ids");
        objectJobNode.remove("taskId");
        Job job = objectMapper.treeToValue(jobNode, Job.class);
        job.setTask(task);
        jobWrapper.setJob(job);


        // Nodes Stuff: The Nodes are all from the same job so also from the same Location, so it's just added
        Map<Long, Node> idToNode = new HashMap<>();
        JsonNode nodesJson = rootNode.get("nodes");
        if (nodesJson != null && nodesJson.isArray()) {
            for (JsonNode nodeJson : nodesJson) {
                if (nodeJson.isObject()) {
                    ObjectNode objectNodeJson = (ObjectNode) nodeJson;
                    //if (! (objectNodeJson.get("locationId").asLong()==(location.getId()))) throw new IllegalArgumentException("Non Matching Ids");
                    objectNodeJson.remove("locationId");
                    Node node = objectMapper.treeToValue(nodeJson, Node.class);
                    node.setLocation(location);

                    idToNode.put(node.getId(), node);
                }
            }
        }
        jobWrapper.setNodes(new ArrayList<>(idToNode.values()));

        if (change) {
            task.getNodes().add(idToNode.get(startNodeId));
            // Set Task startNode
            task.setStart(idToNode.get(startNodeId));
        }


        // JobLogs Stuff: Here we use the idToNode Map from before to set the corresponding MaintenanceObjects to the jobLogs
        List<JobLog> jobLogs = new ArrayList<>();
        JsonNode jobLogsNode = rootNode.get("jobLogs");
        if (jobLogsNode != null && jobLogsNode.isArray()) {
            for (JsonNode jobLogNode : jobLogsNode) {
                ObjectNode objectJobLogNode = (ObjectNode) jobLogNode;

                JobLog jobLog = objectMapper.treeToValue(jobLogNode, JobLog.class);
                jobLog.setMaintenanceObject(idToNode.get(objectJobLogNode.get("maintenanceObjectId").asLong()));

                jobLog.setJob(job);
                jobLogs.add(jobLog);
            }
        }
        jobWrapper.setJobLogs(jobLogs);

        // Edges Stuff: Using the idToNode Map again here
        List<Edge> edges = new ArrayList<>();
        JsonNode edgesNode = rootNode.get("edges");
        if (edgesNode != null && edgesNode.isArray()) {
            for (JsonNode edgeNode : edgesNode) {
                ObjectNode objectEdgeNode = (ObjectNode) edgeNode;
                Edge edge = objectMapper.treeToValue(edgeNode, Edge.class);
                edge.setTask(task);
                edge.setStart(idToNode.get(objectEdgeNode.get("fromNodeId").asLong()));
                edge.setEnd(idToNode.get(objectEdgeNode.get("toNodeId").asLong()));

                edges.add(edge);
            }
        }
        jobWrapper.setEdges(edges);

        // TaskNodeCrossRefs Stuff: This is just a simple conversion as it's a POJO that is used in the RestController itself
        List<TaskNodeCrossRef> taskNodeCrossRefs = new ArrayList<>();
        JsonNode refsNode = rootNode.get("taskNodeCrossRefs");
        if (refsNode != null && refsNode.isArray()) {
            for (JsonNode refNode : refsNode) {
                taskNodeCrossRefs.add(objectMapper.treeToValue(refNode, TaskNodeCrossRef.class));

            }
        }
        jobWrapper.setTaskNodeCrossRefs(taskNodeCrossRefs);


        return jobWrapper;
    }
}
