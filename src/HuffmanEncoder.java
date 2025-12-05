/**
 * Класс для кодирования файлов методом Хаффмана
 * @author Дмитрий Малышев
 * @since 2025
 */

import java.io.*;
import java.util.*;

public class HuffmanEncoder {

    // ========== Методы для текстовых файлов ==========

    private static Map<Character, Integer> buildCharFrequencyTable(String text) {
        Map<Character, Integer> freq = new HashMap<>();
        for (char c : text.toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }
        return freq;
    }

    private static HuffmanNode buildCharHuffmanTree(Map<Character, Integer> freq) {
        PriorityQueue<HuffmanNode> pq = new PriorityQueue<>();

        for (Map.Entry<Character, Integer> entry : freq.entrySet()) {
            pq.offer(new HuffmanNode(entry.getKey(), entry.getValue()));
        }

        if (pq.size() == 1) {
            HuffmanNode single = pq.poll();
            return new HuffmanNode(single.frequency, single, null);
        }

        while (pq.size() > 1) {
            HuffmanNode left = pq.poll();
            HuffmanNode right = pq.poll();
            HuffmanNode parent = new HuffmanNode(left.frequency + right.frequency, left, right);
            pq.offer(parent);
        }

        return pq.poll();
    }

    private static void generateCharCodes(HuffmanNode node, String code, Map<Character, String> codes) {
        if (node == null) return;

        if (node.isLeaf()) {
            codes.put(node.character, code.isEmpty() ? "0" : code);
            return;
        }
        generateCharCodes(node.left, code + "0", codes);
        generateCharCodes(node.right, code + "1", codes);
    }

    public static String encodeText(String text) {
        if (text.isEmpty()) return "";

        Map<Character, Integer> freq = buildCharFrequencyTable(text);
        HuffmanNode root = buildCharHuffmanTree(freq);
        Map<Character, String> codes = new HashMap<>();
        generateCharCodes(root, "", codes);

        StringBuilder encoded = new StringBuilder();
        for (char c : text.toCharArray()) {
            encoded.append(codes.get(c));
        }

        return encoded.toString();
    }

    // ========== Методы для бинарных файлов ==========

    static class ByteNode implements Comparable<ByteNode> {
        Byte value;
        int frequency;
        ByteNode left, right;

        ByteNode(Byte value, int frequency) {
            this.value = value;
            this.frequency = frequency;
        }

        ByteNode(int frequency, ByteNode left, ByteNode right) {
            this.frequency = frequency;
            this.left = left;
            this.right = right;
        }

        boolean isLeaf() {
            return left == null && right == null;
        }

        @Override
        public int compareTo(ByteNode other) {
            return this.frequency - other.frequency;
        }
    }

    private static Map<Byte, Integer> buildByteFrequencyTable(byte[] data) {
        Map<Byte, Integer> freq = new HashMap<>();
        for (byte b : data) {
            freq.put(b, freq.getOrDefault(b, 0) + 1);
        }
        return freq;
    }

    private static ByteNode buildByteHuffmanTree(Map<Byte, Integer> freq) {
        PriorityQueue<ByteNode> pq = new PriorityQueue<>();

        for (Map.Entry<Byte, Integer> entry : freq.entrySet()) {
            pq.offer(new ByteNode(entry.getKey(), entry.getValue()));
        }

        if (pq.size() == 1) {
            ByteNode single = pq.poll();
            return new ByteNode(single.frequency, single, null);
        }

        while (pq.size() > 1) {
            ByteNode left = pq.poll();
            ByteNode right = pq.poll();
            ByteNode parent = new ByteNode(left.frequency + right.frequency, left, right);
            pq.offer(parent);
        }

        return pq.poll();
    }

    private static void generateByteCodes(ByteNode node, String code, Map<Byte, String> codes) {
        if (node == null) return;

        if (node.isLeaf()) {
            codes.put(node.value, code.isEmpty() ? "0" : code);
            return;
        }
        generateByteCodes(node.left, code + "0", codes);
        generateByteCodes(node.right, code + "1", codes);
    }

    public static String encodeBytes(byte[] data) {
        if (data.length == 0) return "";

        Map<Byte, Integer> freq = buildByteFrequencyTable(data);
        ByteNode root = buildByteHuffmanTree(freq);
        Map<Byte, String> codes = new HashMap<>();
        generateByteCodes(root, "", codes);

        StringBuilder encoded = new StringBuilder();
        for (byte b : data) {
            encoded.append(codes.get(b));
        }

        return encoded.toString();
    }

    // ========== Основные методы ==========

    public static void saveEncodedFile(String inputFile, String outputFile) throws IOException {
        // Определяем тип файла по расширению
        boolean isTextFile = inputFile.toLowerCase().endsWith(".txt");

        try (DataOutputStream out = new DataOutputStream(new FileOutputStream(outputFile))) {
            if (isTextFile) {
                // Текстовый файл
                String content = readTextFile(inputFile);
                String encoded = encodeText(content);

                // Записываем тип: 0 = текст
                out.writeByte(0);

                // Записываем длину исходного текста
                out.writeInt(content.length());

                // Записываем частотную таблицу символов
                Map<Character, Integer> freq = buildCharFrequencyTable(content);
                out.writeInt(freq.size());
                for (Map.Entry<Character, Integer> entry : freq.entrySet()) {
                    out.writeChar(entry.getKey());
                    out.writeInt(entry.getValue());
                }

                // Записываем закодированные данные
                writeEncodedBits(out, encoded);

            } else {
                // Бинарный файл
                byte[] data = readBinaryFile(inputFile);
                String encoded = encodeBytes(data);

                // Записываем тип: 1 = бинарный
                out.writeByte(1);

                // Записываем длину исходных данных
                out.writeInt(data.length);

                // Записываем частотную таблицу байтов
                Map<Byte, Integer> freq = buildByteFrequencyTable(data);
                out.writeInt(freq.size());
                for (Map.Entry<Byte, Integer> entry : freq.entrySet()) {
                    out.writeByte(entry.getKey());
                    out.writeInt(entry.getValue());
                }

                // Записываем закодированные данные
                writeEncodedBits(out, encoded);
            }
        }
    }

    private static void writeEncodedBits(DataOutputStream out, String encodedBits) throws IOException {
        StringBuilder bits = new StringBuilder(encodedBits);

        // Добавляем бит-признак конца данных
        int padding = 8 - (bits.length() % 8);
        if (padding == 8) padding = 0;

        // Записываем количество дополняющих битов
        out.writeByte(padding);

        // Дополняем нулями
        for (int i = 0; i < padding; i++) {
            bits.append('0');
        }

        // Записываем биты как байты
        for (int i = 0; i < bits.length(); i += 8) {
            String byteStr = bits.substring(i, i + 8);
            int byteValue = Integer.parseInt(byteStr, 2);
            out.writeByte(byteValue);
        }
    }

    private static String readTextFile(String filename) throws IOException {
        StringBuilder content = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line);
            }
        }
        return content.toString();
    }

    private static byte[] readBinaryFile(String filename) throws IOException {
        try (FileInputStream fis = new FileInputStream(filename);
             ByteArrayOutputStream bos = new ByteArrayOutputStream()) {

            byte[] buffer = new byte[1024];
            int bytesRead;
            while ((bytesRead = fis.read(buffer)) != -1) {
                bos.write(buffer, 0, bytesRead);
            }
            return bos.toByteArray();
        }
    }
}