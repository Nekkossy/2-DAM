package codewars;

public class SpeedLimit {

    public static int speedLimit(final int speed, final int[] signals) {
        int totalMulta = 0;

        for (int i = 0; i < signals.length; i++) {
            int excesoVelocidad = speed - signals[i];
            int multa = 0;

            if (excesoVelocidad>=10 && excesoVelocidad <=19){
                multa = 100;
            } else if (excesoVelocidad>=20 && excesoVelocidad<=29) {
                multa = 250;
            } else if (excesoVelocidad>=30) {
                multa = 500;
            }

            totalMulta = totalMulta + multa;
        }
        return totalMulta;
    }
}