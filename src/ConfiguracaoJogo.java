/**
 * Modela o arquivo de configuração do jogo (config.ini).
 * Padrão Singleton: existe uma única instância em toda a aplicação.
 */
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ConfiguracaoJogo {

    private static final String ARQUIVO = "config.ini";

    private long appId;
    private String userName;
    private String language;
    private boolean offline;
    private boolean autoDLC;
    private long buildId;
    private String dlcName;
    private boolean updateDB;
    private String signature;
    private String windowInfo;
    private String lvWindowInfo;
    private String applicationPath;
    private String workingDirectory;
    private boolean waitForExit;
    private boolean noOperation;

    // Construtor privado: ninguém de fora consegue dar "new ConfiguracaoJogo()"
    private ConfiguracaoJogo() {
        System.out.println(">> Lendo o arquivo " + ARQUIVO + " (só deve acontecer uma vez)");
        carregar(ARQUIVO);
    }

    // Lê o arquivo linha a linha e preenche os atributos
    private void carregar(String caminho) {
        try (BufferedReader leitor = new BufferedReader(new FileReader(caminho))) {
            String linha;
            while ((linha = leitor.readLine()) != null) {
                // AJUSTE: split("=") quebrava em dois casos do arquivo:
                //  - "WorkingDirectory=" (valor vazio) -> split devolve 1 só
                //    elemento e partes[1] lança ArrayIndexOutOfBoundsException;
                //  - "WindowInfo=...AAA=" (Base64 termina com '=') -> o '='
                //    final era descartado e o valor ficava corrompido.
                // Solução: separar apenas no PRIMEIRO '='.
                if (linha.isBlank()) continue;
                int pos = linha.indexOf('=');
                if (pos < 0) continue; // linha sem chave=valor é ignorada
                String chave = linha.substring(0, pos).trim();
                String valor = linha.substring(pos + 1).trim();
                atribuir(chave, valor);
            }
        } catch (IOException e) {
            throw new RuntimeException("Erro ao ler " + caminho, e);
        }
    }

    private void atribuir(String chave, String valor) {
        switch (chave) {
            case "AppId":            appId = Long.parseLong(valor); break;
            case "UserName":         userName = valor; break;
            case "Language":         language = valor; break;
            case "Offline":          offline = valor.equals("1"); break;
            case "AutoDLC":          autoDLC = valor.equals("1"); break;
            case "BuildId":          buildId = Long.parseLong(valor); break;
            case "DLCName":          dlcName = valor; break;
            case "UpdateDB":         updateDB = valor.equals("1"); break;
            case "Signature":        signature = valor; break;
            case "WindowInfo":       windowInfo = valor; break;
            case "LVWindowInfo":     lvWindowInfo = valor; break;
            case "ApplicationPath":  applicationPath = valor; break;
            case "WorkingDirectory": workingDirectory = valor; break;
            case "WaitForExit":      waitForExit = valor.equals("1"); break;
            case "NoOperation":      noOperation = valor.equals("1"); break;
        }
    }

    // AJUSTE: a versão "if (instancia == null) instancia = new ..." não é
    // segura com chamadas simultâneas: duas threads podem passar pelo if ao
    // mesmo tempo e o arquivo seria lido duas vezes (duas instâncias!).
    // Usamos o idioma "Initialization-on-demand holder": a JVM só carrega a
    // classe Holder na primeira chamada de getInstance() e garante que a
    // inicialização de uma classe acontece uma única vez, sem precisar de
    // synchronized em toda chamada (continua lazy e rápido).
    private static class Holder {
        private static final ConfiguracaoJogo INSTANCIA = new ConfiguracaoJogo();
    }

    // Ponto global de acesso
    public static ConfiguracaoJogo getInstance() {
        return Holder.INSTANCIA;
    }

    public long getAppId() { return appId; }
    public String getUserName() { return userName; }
    public String getLanguage() { return language; }
    public boolean isOffline() { return offline; }
    public boolean isAutoDLC() { return autoDLC; }
    public long getBuildId() { return buildId; }
    public String getDlcName() { return dlcName; }
    public boolean isUpdateDB() { return updateDB; }
    public String getSignature() { return signature; }
    public String getWindowInfo() { return windowInfo; }
    public String getLvWindowInfo() { return lvWindowInfo; }
    public String getApplicationPath() { return applicationPath; }
    public String getWorkingDirectory() { return workingDirectory; }
    public boolean isWaitForExit() { return waitForExit; }
    public boolean isNoOperation() { return noOperation; }
}
