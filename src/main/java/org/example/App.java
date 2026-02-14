package org.example;


import java.io.*;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;

public class App {
    public static void main(String[] args) {

        System.out.println("СЕРИАЛИЗАЦИЯ");
        serializeGameProgress();

        System.out.println("АРХИВИРОВАНИЕ");
        zipFiles();

        System.out.println("УДАЛЕНИЕ ФАЙЛОВ");
        deleteSavedFiles();

        System.out.println("ДЕСЕРИАЛИЗАЦИЯ");
        openZip();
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

    public static void zipFiles() {

        String zipPath = "/Users/alice/Documents/Java/Games/savegames/zip_savegames.zip";
        String[] files = {
                "/Users/alice/Documents/Java/Games/savegames/save.dat",
                "/Users/alice/Documents/Java/Games/savegames/save2.dat",
                "/Users/alice/Documents/Java/Games/savegames/save3.dat"
        };
        try (FileOutputStream zout = new FileOutputStream(zipPath);
             ZipOutputStream zos = new ZipOutputStream(zout)) {
            byte[] buffer = new byte[1024];
            for (String filePath : files) {
                File file = new File(filePath);

                if (!file.exists()) {
                    System.out.println("Файл не найден" + filePath);
                    continue;
                }
                ZipEntry entry = new ZipEntry(file.getName());
                zos.putNextEntry(entry);

                try (FileInputStream fis = new FileInputStream(file)) {
                    int lenght;
                    while ((lenght = fis.read(buffer)) > 0) {
                        zos.write(buffer, 0, lenght);
                    }
                }

                zos.closeEntry();
                System.out.println("Добавлен в архив " + file.getName());
            }
            System.out.println("Архивация прошла успешно!");
        } catch (Exception ex) {
            System.out.println("Ошибка при архивации " + ex.getMessage());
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

    // Распаковка архива
    public static void openZip() {

        // Путь для распаковки
        String extractPath = "/Users/alice/Documents/Java/Games/savegames/";

        try (ZipInputStream zin = new ZipInputStream(new FileInputStream(extractPath + "zip_savegames.zip"))) {
            ZipEntry entry;
            while ((entry = zin.getNextEntry()) != null) {
                String fileName = entry.getName(); // Получаем имя файла из архива

                // Формируем ПОЛНЫЙ путь для распаковки: папка + имя файла
                String fullPath = extractPath + fileName;

                System.out.println("Распаковываем: " + fileName + " → " + fullPath);

                // Создаём поток для записи в нужную папку
                FileOutputStream fout = new FileOutputStream(fullPath);

                // Буфер для быстрого чтения/записи (1024 байта)
                byte[] buffer = new byte[1024];
                int length;
                while ((length = zin.read(buffer)) > 0) {
                    fout.write(buffer, 0, length);
                }

                fout.close();
                zin.closeEntry();

                System.out.println("Файл распакован: " + fileName);
            }
            System.out.println("Все файлы успешно распакованы в папку: " + extractPath);

        } catch (Exception ex) {
            System.out.println("Ошибка при распаковке: " + ex.getMessage());
            ex.printStackTrace();
        }

        GameProgress gameProgress = null;
        // откроем входной поток для чтения файла
        try (FileInputStream fis = new FileInputStream("/Users/alice/Documents/Java/Games/savegames/save3.dat");
             ObjectInputStream ois = new ObjectInputStream(fis)) {
            // десериализуем объект и скастим его в класс
            gameProgress = (GameProgress) ois.readObject();
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }
        System.out.println(gameProgress);
    }
}