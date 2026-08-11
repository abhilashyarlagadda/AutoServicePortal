package service;

import java.util.HashMap;
import java.util.Map;

import model.ServiceRequest;

public class ServiceRequestService {

    private Map<Integer, ServiceRequest> requests = new HashMap<>();

    public void addRequest(ServiceRequest request) {

        requests.put(request.getRequestId(), request);

    }

    public void viewRequests() {

        if (requests.isEmpty()) {
            System.out.println("No Service Requests Found.");
            return;
        }

        for (ServiceRequest request : requests.values()) {
            request.displayDetails();
            System.out.println("-------------------------");
        }

    }

    public void completeRequest(int requestId) {

        ServiceRequest request = requests.get(requestId);

        if (request != null) {

            request.setStatus("Completed");
            System.out.println("Service Completed.");
            return;

        }

        System.out.println("Request Not Found.");

    }

    public Map<Integer, ServiceRequest> getAllRequests() {
        return requests;
    }
}