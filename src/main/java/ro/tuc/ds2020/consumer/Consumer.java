package ro.tuc.ds2020.consumer;

import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;
import com.rabbitmq.client.DeliverCallback;
import org.json.JSONException;
import org.json.JSONObject;
import ro.tuc.ds2020.dtos.ActivityDTO;
import ro.tuc.ds2020.services.ActivityService;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.UUID;
import java.util.concurrent.TimeoutException;

public class Consumer {
    private final static String QUEUE_NAME = "hello";


    ActivityService activityService;

    public Consumer()
    {
        try {
            this.run();
        } catch (IOException e) {
            e.printStackTrace();
        } catch (TimeoutException e) {
            e.printStackTrace();
        }
    }

    public void run() throws IOException, TimeoutException {

        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost("localhost");
        Connection connection = factory.newConnection();
        Channel channel = connection.createChannel();

        channel.queueDeclare(QUEUE_NAME,false,false,false,null);
        System.out.println(" [*] Waiting for messages. To exit press CTRL+C");


        while(true){
            DeliverCallback deliverCallback = (consumerTag, delivery) -> {
                String message = new String(delivery.getBody(), "UTF-8");
                JSONObject testV= null;
                ActivityDTO activityDTO =  new ActivityDTO();
                try {
                    testV = new JSONObject(message);
                    activityDTO.setId(UUID.fromString(testV.getString("userId")));
                    activityDTO.setActivity(testV.getString("activity"));
                    activityDTO.setStartDate(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(testV.getString("startTime")));
                    activityDTO.setEndDate(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(testV.getString("endTime")));
                    System.out.println(activityDTO.getId().toString());
                    activityService.insert(activityDTO);
                } catch (JSONException | ParseException e) {
                    e.printStackTrace();
                }
                System.out.println(" [x] Received '" + testV + "'");
            };
            channel.basicConsume(QUEUE_NAME, true, deliverCallback, consumerTag -> { });
        }
        



    }


}
