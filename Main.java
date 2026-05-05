public class Main {

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Simulação de Acesso Concorrente ao Banco de Dados ===\n");

        DatabaseAccessThread[] threads = {
            new DatabaseAccessThread("Thread-1", "SELECT * FROM usuarios"),
            new DatabaseAccessThread("Thread-2", "INSERT INTO pedidos VALUES (101, 'Produto A')"),
            new DatabaseAccessThread("Thread-3", "UPDATE produtos SET estoque = 50 WHERE id = 3"),
            new DatabaseAccessThread("Thread-4", "DELETE FROM logs WHERE data < '2024-01-01'"),
            new DatabaseAccessThread("Thread-5", "SELECT COUNT(*) FROM clientes"),
            new DatabaseAccessThread("Thread-6", "SELECT * FROM relatorios WHERE mes = 'Marco'"),
            new DatabaseAccessThread("Thread-7", "INSERT INTO auditoria VALUES (NOW(), 'login', 'user42')")
        };

        for (DatabaseAccessThread thread : threads) {
            thread.start();
        }

        for (DatabaseAccessThread thread : threads) {
            thread.join();
        }

        System.out.println("\n=== Todas as threads finalizaram ===");
        System.out.println("Instância do gerenciador: " +
                DatabaseConnectionManager.getInstance().hashCode());
        System.out.println("URL de conexão: " +
                DatabaseConnectionManager.getInstance().getConnectionUrl());
    }
}
