public class DatabaseConnectionManager {

    private static volatile DatabaseConnectionManager instance;
    private final String connectionUrl;
    private int activeConnections;

    private DatabaseConnectionManager() {
        this.connectionUrl = "jdbc:mysql://localhost:3306/mydb";
        this.activeConnections = 0;
        System.out.println("[DatabaseConnectionManager] Instância criada. URL: " + connectionUrl);
    }

    public static DatabaseConnectionManager getInstance() {
        if (instance == null) {
            synchronized (DatabaseConnectionManager.class) {
                if (instance == null) {
                    instance = new DatabaseConnectionManager();
                }
            }
        }
        return instance;
    }

    public synchronized void connect(String threadName) {
        activeConnections++;
        System.out.println("[" + threadName + "] Conectado ao banco de dados. " +
                "Conexões ativas: " + activeConnections);
    }

    public synchronized void disconnect(String threadName) {
        activeConnections--;
        System.out.println("[" + threadName + "] Desconectado do banco de dados. " +
                "Conexões ativas: " + activeConnections);
    }

    public synchronized void executeQuery(String threadName, String query) {
        System.out.println("[" + threadName + "] Executando query: \"" + query + "\"");
    }

    public String getConnectionUrl() {
        return connectionUrl;
    }
}
