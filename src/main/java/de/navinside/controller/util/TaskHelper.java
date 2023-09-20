package de.navinside.controller.util;

import de.navinside.model.Node;
import de.navinside.repository.NodeRepository;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import java.util.Optional;

@Service
public class TaskHelper {

    @Autowired
    NodeRepository nodeRepository;

    public List<Node> getMaintenanceObjectsFromRequest(HttpServletRequest request) throws NumberFormatException, NullPointerException {
        // Get all Parameternames, loop through them and identify the objects
        Enumeration<String> parameterNames = request.getParameterNames();
        List<Node> maintenanceObjects = new ArrayList<>();
        while (parameterNames.hasMoreElements()) {
            while (parameterNames.hasMoreElements()) {
                String parameterName = parameterNames.nextElement();
                if (!parameterName.startsWith("object")) {
                    continue;
                }

                // try to get the node from the repository
                long id = Long.parseLong(request.getParameter(parameterName));
                Optional<Node> optionalNode = nodeRepository.findById(id);

                // If Object wasn't found throw Exception
                if (optionalNode.isEmpty()) throw new NullPointerException("Ein Wartungsobjekt wurde nicht in der Datenbank gefunden.");

                maintenanceObjects.add(optionalNode.get());
            }
        }
        return maintenanceObjects;

    }

}
