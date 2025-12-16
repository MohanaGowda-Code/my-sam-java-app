
package com.example.lambda;

import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.RequestHandler;
import com.amazonaws.services.lambda.runtime.events.S3Event;
import com.amazonaws.services.lambda.runtime.events.models.s3.S3EventNotification.S3EventNotificationRecord;


public class S3ProcessorHandler  implements RequestHandler<S3Event, String>  {

    @Override
    public String handleRequest(S3Event event, Context context) {
        for (S3EventNotificationRecord record : event.getRecords()) {
            System.out.println("Received S3 event:");
            System.out.println("Bucket: " + record.getS3().getBucket().getName());
            System.out.println("Object Key: " + record.getS3().getObject().getKey());
        }
        return "Processed S3 event successfully!";
    }

    }
