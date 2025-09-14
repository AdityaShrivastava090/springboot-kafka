package com.example.kafka.config;

import org.apache.kafka.clients.admin.AdminClient;
import org.apache.kafka.clients.admin.AdminClientConfig;
import org.apache.kafka.clients.admin.NewPartitions;
import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.Properties;

@Service
public class KafkaTopicManager {
    @Value("${spring.kafka.bootstrap-servers}")
    private String bootstrapServers;


    /**
     * increase partitions in an existing topic in kafka
     */

//    @PostConstruct
    public void increasePartitions() throws Exception {

        Properties props = new Properties();
        props.put(AdminClientConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrapServers);

        try (AdminClient adminClient = AdminClient.create(props)) {
            //increase orders topic to 4 partitions

            adminClient.createPartitions(Collections.singletonMap(
                    "orders", NewPartitions.increaseTo(4)
            )).all().get();

            // Increase payments topic to 3 partitions
            adminClient.createPartitions(Collections.singletonMap(
                    "payments", NewPartitions.increaseTo(3)
            )).all().get();
            System.out.println("✅ Partitions updated successfully");
        }
    }
}
