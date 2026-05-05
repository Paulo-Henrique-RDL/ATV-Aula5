public class DatabaseAccessThread extends Thread {

    private final String query;

    public DatabaseAccessThread(String name, String query) {
        super(name);
        this.query = query;
    }

    @Override
    public void run() {
        DatabaseConnectionManager manager = DatabaseConnectionManager.getInstance();

        System.out.println("[" + getName() + "] Obteve instância: " + manager.hashCode());

        manager.connect(getName());

        try {
            manager.executeQuery(getName(), query);
            Thread.sleep((long) (Math.random() * 1000) + 200);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("[" + getName() + "] Thread interrompida.");
        } finally {
            manager.disconnect(getName());
        }
    }
}
