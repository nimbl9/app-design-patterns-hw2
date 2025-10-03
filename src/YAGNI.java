class User {
    public String Name;
    public String Email;
    public String Address;

    @Override
    public String toString() {
        return "пользователь: " + Name + ", почта: " + Email + ", адрес: " + Address;
    }
}

class FileReader {
    public String ReadFile(String filePath) {
        System.out.println("читаю файл: " + filePath);
        System.out.println("========================");
        return "содержимое файла";
    }
}

class ReportGenerator {
    public void GeneratePdfReport() {
        System.out.println("создаю pdf отчет...");
        System.out.println("========================");
    }
}