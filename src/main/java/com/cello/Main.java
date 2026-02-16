package com.cello;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome!");

        MessageQueue taskQueue = new MessageQueue().setCapacity(10);
        Scanner scanner = new Scanner(System.in);

            ObjectMapper objectMapper = new ObjectMapper();
            File jsonFile = new File("samples/sample-notifications.json");
            try {
                Map<String, Object> jsonMap = objectMapper.readValue(jsonFile, Map.class);
                List<Map<String, Object>> notificationsList = (List<Map<String, Object>>) jsonMap.get("notifications");

                for (Map<String, Object> notif : notificationsList) {
                    try {
                        Notification notification = new Notification(
                            notif.get("id").toString(),
                            notif.get("service").toString(),
                            notif.get("provider").toString(),
                            notif.get("type").toString(),
                            notif.get("timestamp").toString(),
                            notif.get("priority").toString(),
                            notif.get("title").toString(),
                            notif.get("body").toString(),
                            (boolean) notif.get("actionable")
                        );
                        taskQueue.append(notification);
                    } catch (IllegalStateException e) {
                        System.out.println(e.getMessage());
                        break;
                    }
                }

                System.out.println("You have " + (taskQueue.length() >= 10 ? "10+" : taskQueue.length()) + " unread notifications.\n");
                while (taskQueue.length() > 0) {
                    Notification MessageQueue = taskQueue.pop().getData();
                    System.out.print(MessageQueue.asText(false));;
                }

            } catch (Exception e){
                if(e instanceof IOException){
                    System.out.println("Failed to read the JSON file. Please check the file path and try again.");
                } else {
                    System.out.println("An unexpected error occurred: " + e.getMessage());
                    e.printStackTrace();
                }
            }
    }
}
