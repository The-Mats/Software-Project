package de.navinside.restController.deserializer;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;
import de.navinside.model.Edge;
import de.navinside.model.JobLog;
import de.navinside.model.Node;
import de.navinside.restController.pojo.JobWrapper;
import de.navinside.restController.pojo.TaskNodeCrossRef;

import java.io.IOException;
import java.util.List;

public class JobWrapperSerializer extends JsonSerializer<JobWrapper> {

    @Override
    public void serialize(JobWrapper jobWrapper, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {

        System.out.println("TeeeeeeTaaaa");

        jsonGenerator.writeStartObject();
        // Serialize the 'job' field
        jsonGenerator.writeObjectField("job", jobWrapper.getJob());

        // Serialize the 'task' field
        jsonGenerator.writeObjectField("task", jobWrapper.getTask());

        // Serialize the 'location' field
        jsonGenerator.writeObjectField("location", jobWrapper.getLocation());

        // Serialize the 'nodes' field
        jsonGenerator.writeArrayFieldStart("nodes");
        for (Node node : jobWrapper.getNodes()) {
            jsonGenerator.writeObject(node);
        }
        jsonGenerator.writeEndArray();

        // Serialize the 'jobLogs' field
        jsonGenerator.writeArrayFieldStart("jobLogs");
        for (JobLog jobLog : jobWrapper.getJobLogs()) {
            jsonGenerator.writeObject(jobLog);
        }
        jsonGenerator.writeEndArray();

        // Serialize the 'edges' field
        jsonGenerator.writeArrayFieldStart("edges");
        for (Edge edge : jobWrapper.getEdges()) {
            jsonGenerator.writeObject(edge);
        }
        jsonGenerator.writeEndArray();

        // Serialize the 'taskNodeCrossRefs' field
        jsonGenerator.writeArrayFieldStart("taskNodeCrossRefs");
        for (TaskNodeCrossRef taskNodeCrossRef : jobWrapper.getTaskNodeCrossRefs()) {
            jsonGenerator.writeObject(taskNodeCrossRef);
        }
        jsonGenerator.writeEndArray();

        jsonGenerator.writeEndObject();
    }




}
