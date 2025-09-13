package group.litfish.litfishgroupquotations.entity;

import java.util.List;
import java.util.Random;
import java.util.function.Supplier;

public abstract class Creator implements Supplier<ChatMessage> {
    private Random rand = new Random(47);
    public abstract List<Class<? extends ChatMessage>> types();

    @Override
    public ChatMessage get() {
        int n = rand.nextInt(types().size());
        return null;
    }
}
