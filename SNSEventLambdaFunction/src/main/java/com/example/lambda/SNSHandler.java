package com.example.lambda;

import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.RequestHandler;
import com.amazonaws.services.lambda.runtime.events.SNSEvent;

public class SNSHandler implements RequestHandler<SNSEvent, String> {

    @Override
    public String handleRequest(SNSEvent event, Context context) {
        System.out.println("=== SNS Event Received ===");
        event.getRecords().forEach(record -> {
            System.out.println("SNS Message: " + record.getSNS().getMessage());
            System.out.println("Topic ARN: " + record.getSNS().getTopicArn());
        });
        System.out.println("==========================");
        return "Processed SNS event successfully!";
    }
}