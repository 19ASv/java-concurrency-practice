package immutability;

import java.util.Objects;

final class Address {
    private final String region;
    private final int id;

    public Address(String region, int id) {
        this.region = Objects.requireNonNull(region, "Region must not be null");
        this.id = id;
    }

    public String getRegion() {
        return region;
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return "Address{region='" + region + "', id=" + id + '}';
    }
}

public final class ImmutableStudent {
    private final String name;
    private final int age;
    private final Address address;

    public ImmutableStudent(String name, int age, Address address) {
        this.name = Objects.requireNonNull(name, "Name must not be null");
        this.age = age;
        this.address = Objects.requireNonNull(address, "Address must not be null");
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public Address getAddress() {
        return address;
    }

    @Override
    public String toString() {
        return "ImmutableStudent{name='" + name + "', age=" + age + ", address=" + address + '}';
    }

    public static void main(String[] args) {
        Address address = new Address("Bukhara", 4885896);
        ImmutableStudent student = new ImmutableStudent("Olim", 25, address);
        System.out.println(student);
    }
}
