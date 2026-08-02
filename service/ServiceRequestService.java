package service;

import java.util.ArrayList;
import java.util.List;

import model.ServiceRequest;

public class ServiceRequestService {

    private List<ServiceRequest> requests = new ArrayList<>();

    public void addRequest(ServiceRequest request) {

        requests.add(request);

    }

    public void viewRequests() {

        if (requests.isEmpty()) {
            System.out.println("No Service Requests Found.");
            return;
        }

        for (ServiceRequest request : requests) {
            request.displayDetails();
            System.out.println("-------------------------");
        }

    }

    public void completeRequest(int requestId) {

        for (ServiceRequest request : requests) {

            if (request.getRequestId() == requestId) {

                request.setStatus("Completed");
                System.out.println("Service Completed.");
                return;

            }

        }

        System.out.println("Request Not Found.");

    }

    public List<ServiceRequest> getAllRequests() {
        return requests;
    }

}