package org.example;


import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

public class App {
    public static void main(String[] args) {

        System.out.println("СЕРИАЛИЗАЦИЯ");
        serializeGameProgress();

        System.out.println("АРХИВИРОВАНИЕ");
        zipFiles();

        System.out.println("УДАЛЕНИЕ ФАЙЛОВ");
        deleteSavedFiles();
    }

    public static void serializeGameProgress() {
        GameProgress gameProgress = new GameProgress(94, 10, 2, 254.32);
        System.out.println("Создан объект; " + gameProgress);

        try (FileOutputStream fos = new FileOutputStream("/Users/alice/Documents/Java/Games/savegames/save.dat");
             ObjectOutputStream oos = new ObjectOutputStream(fos)) {
            oos.writeObject(gameProgress);
            System.out.println("Объект успешно сохранен в файл 'save.dat'");
        } catch (Exception ex) {
            System.out.println("Ошибка при сохранении: " + ex.getMessage());
        }

        GameProgress gameProgress2 = new GameProgress(67, 3, 5, 284.2);
        System.out.println("Создан объект; " + gameProgress2);

        try (FileOutputStream fos = new FileOutputStream("/Users/alice/Documents/Java/Games/savegames/save2.dat");
             ObjectOutputStream oos = new ObjectOutputStream(fos)) {
            oos.writeObject(gameProgress2);
            System.out.println("Объект успешно сохранен в файл 'save2.dat'");
        } catch (Exception ex) {
            System.out.println("Ошибка при сохранении: " + ex.getMessage());
        }

        GameProgress gameProgress3 = new GameProgress(15, 11, 9, 305.16);
        System.out.println("Создан объект; " + gameProgress3);

        try (FileOutputStream fos = new FileOutputStream("/Users/alice/Documents/Java/Games/savegames/save3.dat");
             ObjectOutputStream oos = new ObjectOutputStream(fos)) {
            oos.writeObject(gameProgress3);
            System.out.println("Объект успешно сохранен в файл 'save3.dat'");
        } catch (Exception ex) {
            System.out.println("Ошибка при сохранении: " + ex.getMessage());
        }
    }

    private static void zipFiles() {

        try (ZipOutputStream zout = new ZipOutputStream(new FileOutputStream("/Users/alice/Documents/Java/Games/savegames/zip_savegames.zip"));
             FileInputStream fis = new FileInputStream("/Users/alice/Documents/Java/Games/savegames/save.dat")) {
            ZipEntry entry = new ZipEntry("save.dat");
            ZipEntry entry2 = new ZipEntry("save2.dat");
            ZipEntry entry3 = new ZipEntry("save3.dat");
            zout.putNextEntry(entry);
            zout.putNextEntry(entry2);
            zout.putNextEntry(entry3);
            // считываем содержимое файла в массив byte
            byte[] buffer = new byte[fis.available()];
            fis.read(buffer);
            // добавляем содержимое к архиву
            zout.write(buffer);
            // закрываем текущую запись для новой записи
            zout.closeEntry();

            System.out.println("Архив создан успешно!");
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }
    }

    // Удаление файлов сохранений, не лежащие в архиве
    public static void deleteSavedFiles() {

        String[] filesToDelete = {
                "/Users/alice/Documents/Java/Games/savegames/save.dat",
                "/Users/alice/Documents/Java/Games/savegames/save2.dat",
                "/Users/alice/Documents/Java/Games/savegames/save3.dat"
        };

        for (String filePath : filesToDelete) {
            File file = new File(filePath);

            // Проверяем, существует ли файл
            if (file.exists()) {
                // Удаляем файл
                if (file.delete()) {
                    System.out.println("Файл удалён: " + file.getName());
                } else {
                    System.out.println("Не удалось удалить файл: " + file.getName());
                }
            } else {
                System.out.println("Файл уже удалён или не существует: " + file.getName());
            }
        }
    }
}