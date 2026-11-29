public class Customer {
    private final String name;
    private final String numberPhone;

    public Customer(String name, String numberPhone) {
        if (numberPhone == null
                || numberPhone.length() < 5
                || numberPhone.length() > 20
                || !numberPhone.matches("[0-9 +()\\-]+")) {
            throw new IllegalArgumentException("Некорректный номер телефона");
        }

        this.name = name;
        this.numberPhone = numberPhone;
    }

    public String getName() {
        return name;
    }

    public String getNumberPhone() {
        return numberPhone;
    }
}
