package group.litfish.litfishgroupquotations.entity;

public class GenericClassReferences {
    public static void main(String[] args) {
        Class intClass = int.class;
        intClass = double.class;

        Class<Integer> genericIntClass = int.class;

    }
}
