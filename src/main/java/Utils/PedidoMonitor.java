package Utils;

import com.restaurante.eloskar_lib.util.PoolConexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;

public class PedidoMonitor implements Runnable {

    @Override
    public void run() {
        while (!Thread.currentThread().isInterrupted()) {
            try (Connection con = PoolConexion.getConnection();
                 PreparedStatement ps = con.prepareStatement(
                         "SELECT MAX(fecha) AS ult " +
                                 "FROM pedidos " +
                                 "WHERE fecha >= DATEADD(MINUTE, -10, GETDATE())"
                 );
                 ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    Timestamp ult = rs.getTimestamp("ult");
                    PedidoAlertState.updateIfNew(ult);
                }

                Thread.sleep(5_000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } catch (Exception e) {
                System.out.println("[HILO] Error monitor pedidos: " + e.getMessage());
                try { Thread.sleep(20_000); } catch (InterruptedException ex) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }
}
