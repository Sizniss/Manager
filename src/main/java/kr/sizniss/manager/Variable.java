package kr.sizniss.manager;

import static kr.sizniss.manager.Manager.config;

public class Variable {

    private String serverTitle;
    private String serverMotd;


    public Variable() {

        serverTitle = config.getServerTitle();
        serverMotd = config.getServerMotd();

    }


    public String getServerTitle() {
        return serverTitle;
    }
    public void setServerTitle(String serverTitle) {
        this.serverTitle = serverTitle;
    }

    public String getServerMotd() {
        return serverMotd;
    }
    public void setServerMotd(String serverMotd) {
        this.serverMotd = serverMotd;
    }

}
