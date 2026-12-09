package org.example;


public class DeliveryService extends Thread {

    private GrupPackages grupPackages;

    public DeliveryService(GrupPackages grupPackages) {
        this.grupPackages = grupPackages;
    }

    @Override
    public void run() {
        System.out.println("[Delivering for <" + grupPackages.getTargetLocationOfGrup() + "> and date <" + grupPackages.getTargetTimeOfGrup() + " in <" + grupPackages.getTargetDistanceOfGrup() + "> seconds]");

        try {
            Thread.sleep((long) (grupPackages.getTargetDistanceOfGrup() * 1000));
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
