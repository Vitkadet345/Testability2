public class Main {
    public static void main(String[] args) {
        BmiService service = new BmiService();

        int bmi = service.calculate(98, 1.87);
        System.out.println("Индекс массы тела: " + bmi);

        System.out.println();
        System.out.println("Индекс массы тела 1: " + service.calculate(74, 1.8));


    }
}