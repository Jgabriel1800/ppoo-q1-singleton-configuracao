public class Main {
    public static void main(String[] args) throws InterruptedException {
        // Simula vários componentes pedindo a configuração AO MESMO TEMPO
        Thread[] componentes = new Thread[5];
        for (int i = 0; i < componentes.length; i++) {
            final int id = i;
            componentes[i] = new Thread(() -> {
                ConfiguracaoJogo c = ConfiguracaoJogo.getInstance();
                System.out.println("Componente " + id + " usando idioma: "
                        + c.getLanguage() + " (instância " + System.identityHashCode(c) + ")");
            });
            componentes[i].start();
        }
        for (Thread t : componentes) t.join();

        ConfiguracaoJogo config = ConfiguracaoJogo.getInstance();
        System.out.println("Mesma instância? " + (config == ConfiguracaoJogo.getInstance()));
        System.out.println();

        System.out.println("===== Configuração do jogo =====");
        System.out.println("AppId            = " + config.getAppId());
        System.out.println("UserName         = " + config.getUserName());
        System.out.println("Language         = " + config.getLanguage());
        System.out.println("Offline          = " + config.isOffline());
        System.out.println("AutoDLC          = " + config.isAutoDLC());
        System.out.println("BuildId          = " + config.getBuildId());
        System.out.println("DLCName          = " + config.getDlcName());
        System.out.println("UpdateDB         = " + config.isUpdateDB());
        System.out.println("Signature        = " + config.getSignature());
        System.out.println("WindowInfo       = " + config.getWindowInfo());
        System.out.println("LVWindowInfo     = " + config.getLvWindowInfo());
        System.out.println("ApplicationPath  = " + config.getApplicationPath());
        System.out.println("WorkingDirectory = " + config.getWorkingDirectory());
        System.out.println("WaitForExit      = " + config.isWaitForExit());
        System.out.println("NoOperation      = " + config.isNoOperation());
    }
}
