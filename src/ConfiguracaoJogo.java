/**
 * Modela o arquivo de configuração do jogo (config.ini).
 * Cada linha "Chave=Valor" do arquivo vira um atributo tipado,
 * para que outros componentes acessem os campos individualmente.
 */
public class ConfiguracaoJogo {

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

    // Getters: acesso individual aos campos (pedido no enunciado)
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
