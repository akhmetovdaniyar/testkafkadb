package ru.adstest.testkafkadb;

import lombok.Data;

@Data
public class MessageDto {
    private String msg_id;
    private String inn;
    private String full_name;
}
