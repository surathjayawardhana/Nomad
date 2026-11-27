public class TemperatureConverter {
    void printTitle(){
        System.out.println( "=== Temperature Converter ===");
    }
    int printCelsius(int celsius){
        return celsius;
    }
    double getFreezingPoint(){
        return 32.0;
    }
    double toFahrenheit(int celsius){
        double f = (celsius * (9.0/5))+32;
        return f;
    }

    public static void main(String[] args) {
        TemperatureConverter tc = new TemperatureConverter();
        tc.printTitle();
        System.out.println(tc.printCelsius(30));
        System.out.println(tc.getFreezingPoint());
        System.out.println(tc.toFahrenheit(30));
    }
}

