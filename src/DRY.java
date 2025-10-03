class Logger {
    private void log(String level, String message) {
        System.out.println(level + " >> " + message);
        System.out.println("========================");
    }

    public void LogError(String message) {
        log("ошибка", message);
    }

    public void LogWarning(String message) {
        log("предупреждение", message);
    }

    public void LogInfo(String message) {
        log("инфо", message);
    }
}

class Config {
    static final String CONNECTION_STRING = "server=local;db=testdb;user=guest;password=1234;";
}

class DatabaseService {
    public void Connect() {
        String connectionString = Config.CONNECTION_STRING;
        System.out.println("пытаюсь подключиться к базе: " + connectionString);
        System.out.println("========================");
    }
}

class LoggingService {
    public void Log(String message) {
        String connectionString = Config.CONNECTION_STRING;
        System.out.println("лог сохранён в базу (" + connectionString + "): " + message);
        System.out.println("========================");
    }
}