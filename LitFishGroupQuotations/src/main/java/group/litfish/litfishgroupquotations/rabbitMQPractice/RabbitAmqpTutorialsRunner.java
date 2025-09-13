package group.litfish.litfishgroupquotations.rabbitMQPractice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.ConfigurableApplicationContext;

public class RabbitAmqpTutorialsRunner implements CommandLineRunner {

    @Value("{tutorial.client.duration:0}")
    private int duration;


    private ConfigurableApplicationContext ctx;

    @Override
    public void run(String... args) throws Exception {
        System.out.println("准备运行" + duration + "ms");
        Thread.sleep(duration);
        ctx.close();
    }
}
