package sample.my_project_uvt.Database;

public class MySQLSettings {
    public MySQLSettings(String host, String port, String user, String password, String database, String prefix) {
        this.host = host;
        this.port = port;
        this.user = user;
        this.password = password;
        this.database = database;
        this.prefix = prefix;
    }

    public String getHost() {
        return host;
    }

    public String getPort() {
        return port;
    }

    public String getUser() {
        return user;
    }

    public String getPassword() {
        return password;
    }

    public String getDatabase() {
        return database;
    }

    public String getPrefix() {
        return prefix;
    }

    private String host, port, user, password, database, prefix;

}

