package com.example.notification_service.model;

import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Document("OutboxModel")
public class OutboxModel {
    public String Id;
    public String EventName;
    public String Eventdate;
    public String State;
    public String EventData;
}
