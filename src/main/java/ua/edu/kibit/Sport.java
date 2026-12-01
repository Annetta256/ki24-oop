package ua.edu.kibit;

public enum Sport {
    RUNNING("біг"),
    CYCLIGN("велоспорт"),
    SWIMMING("плавання");

    public String title;

    Sport (String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }
}
