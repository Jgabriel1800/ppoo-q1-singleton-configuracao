public class Main {
    public static void main(String[] args) {
        ConfiguracaoJogo config = ConfiguracaoJogo.getInstance();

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
