public class DistanceConverter {

    // Kilometres to metres
    int convert(int kilometres) {
        return kilometres * 1000;
    }

    // Kilometres and metres to total metres
    int convert(int kilometres, int metres) {
        return kilometres * 1000 + metres;
    }

    // Miles to metres
    double convert(double miles) {
        return miles * 1609.344;
    }
}