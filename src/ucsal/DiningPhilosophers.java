package ucsal;

public class DiningPhilosophers {
    private static final int NUM_PHILOSOPHERS = 5;
    private static final int SIMULATION_TIME_SECONDS = 5;

    public static void main(String[] args) {
        // Criar os garfos
        Fork[] forks = new Fork[NUM_PHILOSOPHERS];
        for (int i = 0; i < NUM_PHILOSOPHERS; i++) {
            forks[i] = new Fork(i);
        }

        // Criar os filósofos
        Philosopher[] philosophers = new Philosopher[NUM_PHILOSOPHERS];
        for (int i = 0; i < NUM_PHILOSOPHERS; i++) {
            philosophers[i] = new Philosopher(i, forks[i], forks[(i + 1) % NUM_PHILOSOPHERS]);
        }

        System.out.println("🍽️ Iniciando simulação do Problema dos Filósofos Jantando...");
        System.out.println("⏱️  A simulação vai rodar por " + SIMULATION_TIME_SECONDS + " segundos.\n");

        // Iniciar todos os filósofos
        for (Philosopher philosopher : philosophers) {
            philosopher.start();
        }

        // Deixar rodar por X segundos e então parar
        try {
            Thread.sleep(SIMULATION_TIME_SECONDS * 1000);
            System.out.println("\n⏰ Finalizando simulação após " + SIMULATION_TIME_SECONDS + " segundos...");

            // Interromper todos os filósofos
            for (Philosopher philosopher : philosophers) {
                philosopher.interrupt();
            }

            // Aguardar todos terminarem
            for (Philosopher philosopher : philosophers) {
                philosopher.join(2000); // Espera até 2 segundos por thread
            }

            // Mostrar estatísticas
            System.out.println("\n📊 Estatísticas finais:");
            int totalMeals = 0;
            for (Philosopher philosopher : philosophers) {
                int meals = philosopher.getMealsEaten();
                totalMeals += meals;
                System.out.println("Filósofo " + philosopher.getPhilosopherId() + ": " + meals + " refeições");
            }
            System.out.println("Total: " + totalMeals + " refeições em " + SIMULATION_TIME_SECONDS + " segundos");

        } catch (InterruptedException e) {
            System.out.println("Simulação interrompida.");
        }

        System.out.println("✅ Simulação finalizada!");
    }
}
