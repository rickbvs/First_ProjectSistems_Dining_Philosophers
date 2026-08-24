package ucsal;

import java.util.concurrent.ThreadLocalRandom;


class Philosopher extends Thread {
    private final int id;
    private final Fork leftFork;
    private final Fork rightFork;
    private int mealsEaten = 0;
    private long lastMealTime = 0;

    public Philosopher(int id, Fork leftFork, Fork rightFork) {
        this.id = id;
        this.leftFork = leftFork;
        this.rightFork = rightFork;
        this.setName("Filósofo-" + id);
    }

    private void think() throws InterruptedException {
        System.out.println("Filósofo " + id + " está pensando 🧠");
        Thread.sleep(ThreadLocalRandom.current().nextInt(1000, 3000));
    }

    private void eat() throws InterruptedException {
        long startTime = System.currentTimeMillis();
        System.out.println("Filósofo " + id + " está tentando pegar os garfos.");

        // Estratégia para evitar deadlock: ordem baseada no ID do garfo
        Fork firstFork = leftFork.getId() < rightFork.getId() ? leftFork : rightFork;
        Fork secondFork = leftFork.getId() < rightFork.getId() ? rightFork : leftFork;

        try {
            // Pega o primeiro garfo (sempre o de menor ID)
            firstFork.acquire();
            long firstForkTime = System.currentTimeMillis();
            System.out.println("Filósofo " + id + " pegou o garfo " + firstFork.getId() +
                    " [+" + (firstForkTime - startTime) + "ms]");

            // Pega o segundo garfo
            secondFork.acquire();
            long secondForkTime = System.currentTimeMillis();
            System.out.println("Filósofo " + id + " pegou o garfo " + secondFork.getId() +
                    " [+" + (secondForkTime - firstForkTime) + "ms]");

            // Calcula intervalo desde a última refeição
            long timeSinceLastMeal = lastMealTime == 0 ? 0 : (secondForkTime - lastMealTime);
            String intervalInfo = lastMealTime == 0 ? "" : " [intervalo: " + timeSinceLastMeal + "ms]";

            // Agora pode comer!
            mealsEaten++;
            System.out.println("Filósofo " + id + " está comendo 🍽️ (refeição #" + mealsEaten + ")" + intervalInfo);
            Thread.sleep(1000);

            lastMealTime = System.currentTimeMillis();

        } finally {
            // Libera os garfos na ordem reversa
            secondFork.release();
            firstFork.release();
            long endTime = System.currentTimeMillis();
            System.out.println("Filósofo " + id + " terminou de comer e voltou a pensar 🧠 [duração total: " +
                    (endTime - startTime) + "ms]");
        }
    }

    @Override
    public void run() {
        try {
            while (!Thread.currentThread().isInterrupted()) {
                think();
                eat();
            }
        } catch (InterruptedException e) {
            System.out.println("Filósofo " + id + " foi interrompido.");
            Thread.currentThread().interrupt();
        }
    }

    public int getMealsEaten() {
        return mealsEaten;
    }

    public int getPhilosopherId() {
        return id;
    }
}
