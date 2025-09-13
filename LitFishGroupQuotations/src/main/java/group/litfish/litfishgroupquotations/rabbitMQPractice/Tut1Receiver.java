package group.litfish.litfishgroupquotations.rabbitMQPractice;

import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.annotation.RabbitHandler;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;


@RabbitListener(queues = "hello")
public class Tut1Receiver {

    @RabbitHandler
    public void receiver(String in){
        System.out.println("接收了" + in);
    }
}
