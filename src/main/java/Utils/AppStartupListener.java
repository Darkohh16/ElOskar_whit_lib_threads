package Utils;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

@WebListener
public class AppStartupListener implements ServletContextListener {

    private Thread monitorThread;

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        monitorThread = new Thread(new PedidoMonitor(), "monitor-pedidos");
        monitorThread.setDaemon(true);
        monitorThread.start();
        System.out.println("[HILO] Monitor de pedidos iniciado: " + monitorThread.getName());
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        if (monitorThread != null) monitorThread.interrupt();
    }
}
