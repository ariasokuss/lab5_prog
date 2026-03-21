package io;

import domain.Album;
import domain.Coordinates;
import domain.MusicBand;
import domain.MusicGenre;
import support.IdProvider;

import java.io.BufferedWriter;
import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/**
 * Работа с файлом.
 */
public class StorageService {
    private final String fileName;
    private final ConsoleOutput output;

    /**
     * Конструктор сервиса файла.
     */
    public StorageService(ConsoleOutput output) {
        this.output = output;
        String env = System.getenv("MUSIC_BAND_FILE");
        if (env == null || env.isBlank()) {
            throw new IllegalStateException("Не задана переменная окружения MUSIC_BAND_FILE");
        }
        this.fileName = env;
    }

    /**
     * Имя файла.
     */
    public String getFileName() {
        return fileName;
    }

    /**
     * Загрузка из файла.
     */
    public LinkedHashSet<MusicBand> load() throws Exception {
        LinkedHashSet<MusicBand> result = new LinkedHashSet<>();
        Set<Integer> usedIds = new HashSet<>();
        int maxId = 0;

        String content;
        try (BufferedInputStream bis = new BufferedInputStream(new FileInputStream(fileName))) {
            content = new String(bis.readAllBytes(), StandardCharsets.UTF_8);
        }

        if (content.isBlank()) {
            IdProvider.init(0);
            return result;
        }

        String[] lines = content.split("\\R");
        for (String line : lines) {
            line = line.trim();
            if (line.isEmpty()) {
                continue;
            }

            MusicBand band = parseLine(line);
            if (band != null) {
                if (usedIds.contains(band.getId())) {
                    output.println("Строка пропущена: id уже существует: " + band.getId());
                    continue;
                }
                usedIds.add(band.getId());
                result.add(band);
                if (band.getId() > maxId) {
                    maxId = band.getId();
                }
            }
        }

        IdProvider.init(maxId);
        return result;
    }

    /**
     * Сохранение в файл.
     */
    public void save(LinkedHashSet<MusicBand> collection) throws Exception {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName, StandardCharsets.UTF_8))) {
            for (MusicBand band : collection) {
                writer.write(toCsvLine(band));
                writer.newLine();
            }
        }
    }

    private MusicBand parseLine(String line) {
        try {
            String[] parts = parseCsvLine(line);
            if (parts.length != 11) {
                output.println("Пропущена строка: " + line);
                return null;
            }

            Integer id = Integer.parseInt(parts[0]);
            String name = parts[1];
            Integer x = Integer.parseInt(parts[2]);
            long y = Long.parseLong(parts[3]);
            Date creationDate = new Date(Long.parseLong(parts[4]));
            Integer participants = Integer.parseInt(parts[5]);
            String description = parts[6].isEmpty() ? null : parts[6];
            MusicGenre genre = parts[7].isEmpty() ? null : MusicGenre.valueOf(parts[7]);

            Album album = null;
            if (!parts[8].isEmpty()) {
                album = new Album(
                        parts[8],
                        Long.parseLong(parts[9]),
                        Float.parseFloat(parts[10])
                );
            }

            return new MusicBand(
                    id,
                    name,
                    new Coordinates(x, y),
                    creationDate,
                    participants,
                    description,
                    genre,
                    album
            );
        } catch (Exception e) {
            output.println("Некорректная строка пропущена: " + line);
            return null;
        }
    }

    private String toCsvLine(MusicBand band) {
        StringBuilder sb = new StringBuilder();

        sb.append(toCsvValue(String.valueOf(band.getId()))).append(",");
        sb.append(toCsvValue(band.getName())).append(",");
        sb.append(toCsvValue(String.valueOf(band.getCoordinates().getX()))).append(",");
        sb.append(toCsvValue(String.valueOf(band.getCoordinates().getY()))).append(",");
        sb.append(toCsvValue(String.valueOf(band.getCreationDate().getTime()))).append(",");
        sb.append(toCsvValue(String.valueOf(band.getNumberOfParticipants()))).append(",");
        sb.append(toCsvValue(band.getDescription())).append(",");
        sb.append(toCsvValue(band.getGenre() == null ? "" : band.getGenre().name())).append(",");

        if (band.getBestAlbum() == null) {
            sb.append(toCsvValue("")).append(",");
            sb.append(toCsvValue("")).append(",");
            sb.append(toCsvValue(""));
        } else {
            sb.append(toCsvValue(band.getBestAlbum().getName())).append(",");
            sb.append(toCsvValue(String.valueOf(band.getBestAlbum().getLength()))).append(",");
            sb.append(toCsvValue(String.valueOf(band.getBestAlbum().getSales())));
        }

        return sb.toString();
    }

    private String toCsvValue(String value) {
        if (value == null) {
            return "";
        }

        String escaped = value.replace("\"", "\"\"");
        if (escaped.contains(",") || escaped.contains("\"") || escaped.contains("\n") || escaped.contains("\r")) {
            return "\"" + escaped + "\"";
        }
        return escaped;
    }

    private String[] parseCsvLine(String line) {
        List<String> parts = new ArrayList<>();
        StringBuilder current = new StringBuilder();
        boolean inQuotes = false;

        for (int i = 0; i < line.length(); i++) {
            char ch = line.charAt(i);

            if (ch == '"') {
                if (inQuotes && i + 1 < line.length() && line.charAt(i + 1) == '"') {
                    current.append('"');
                    i++;
                } else {
                    inQuotes = !inQuotes;
                }
            } else if (ch == ',' && !inQuotes) {
                parts.add(current.toString());
                current.setLength(0);
            } else if (ch == ';' && !inQuotes && line.indexOf(',') == -1) {
                parts.add(current.toString());
                current.setLength(0);
            } else {
                current.append(ch);
            }
        }

        parts.add(current.toString());
        return parts.toArray(new String[0]);
    }
}
