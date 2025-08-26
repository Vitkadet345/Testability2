public class BmiService {

    public int calculate(double wt, double ht) {

        double bmi = wt / (ht * ht);

        return (int) bmi;
    }
}
