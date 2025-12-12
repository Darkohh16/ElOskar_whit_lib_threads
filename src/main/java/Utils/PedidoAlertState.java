package Utils;

import java.sql.Timestamp;

public class PedidoAlertState {
    private static volatile Timestamp lastSeen = new Timestamp(0);
    private static volatile String token = "0"; //cambia cuando hay nuevo pedido

    public static String token() {
        return token;
    }

    public static void updateIfNew(Timestamp newest) {
        if (newest != null && newest.after(lastSeen)) {
            lastSeen = newest;
            token = String.valueOf(newest.getTime()); //token nuevo
        }
    }
}
