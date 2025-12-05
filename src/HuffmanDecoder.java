/**
 * Класс для декодирования файлов методом Хаффмана
 * @author Дмитрий Малышев
 * @since 2025
 */

import java.io.*;
import java.util.*;

public class HuffmanDecoder {

    // ========== Методы для текстовых файлов ==========

    private static Map<Character, Integer> loadCharFrequencyTable(DataInputStream in) throws IOException {
        int size = in.readInt();
        Map<Character, Integer> freq = new HashMap<>();
        for (int i = 0; i < size; i++) {
            char character = in.readChar();
            int frequency = in.readInt();
            freq.put(character, frequency);
        }
        return freq;
    }

    private static HuffmanNode rebuildCharHuffmanTree(Map<Character, Integer> freq) {
        if (freq.isEmpty()) {
            return null;
        }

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

    private static String decodeText(String encodedBits, HuffmanNode root, int originalLength) {
        if (root == null || encodedBits.isEmpty()) {
            return "";
        }

        StringBuilder decoded = new StringBuilder();

        // Особый случай: если дерево имеет только левую ветвь (один символ)
        if (root.right == null && root.left != null && root.left.isLeaf()) {
            char singleChar = root.left.character;
            for (int i = 0; i < originalLength; i++) {
                decoded.append(singleChar);
            }
            return decoded.toString();
        }

        HuffmanNode current = root;

        for (int i = 0; i < encodedBits.length() && decoded.length() < originalLength; i++) {
            char bit = encodedBits.charAt(i);
            current = (bit == '0') ? current.left : current.right;

            if (current == null) {
                break;
            }

            if (current.isLeaf()) {
                decoded.append(current.character);
                current = root;
            }
        }

        return decoded.toString();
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

    private static Map<Byte, Integer> loadByteFrequencyTable(DataInputStream in) throws IOException {
        int size = in.readInt();
        Map<Byte, Integer> freq = new HashMap<>();
        for (int i = 0; i < size; i++) {
            byte value = in.readByte();
            int frequency = in.readInt();
            freq.put(value, frequency);
        }
        return freq;
    }

    private static ByteNode rebuildByteHuffmanTree(Map<Byte, Integer> freq) {
        if (freq.isEmpty()) {
            return null;
        }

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

    private static byte[] decodeBytes(String encodedBits, ByteNode root, int originalLength) {
        if (root == null || encodedBits.isEmpty()) {
            return new byte[0];
        }

        ByteArrayOutputStream decoded = new ByteArrayOutputStream();

        // Особый случай: если дерево имеет только левую ветвь (один байт)
        if (root.right == null && root.left != null && root.left.isLeaf()) {
            byte singleByte = root.left.value;
            for (int i = 0; i < originalLength; i++) {
                decoded.write(singleByte);
            }
            return decoded.toByteArray();
        }

        ByteNode current = root;

        for (int i = 0; i < encodedBits.length() && decoded.size() < originalLength; i++) {
            char bit = encodedBits.charAt(i);
            current = (bit == '0') ? current.left : current.right;

            if (current == null) {
                break;
            }

            if (current.isLeaf()) {
                decoded.write(current.value);
                current = root;
            }
        }

        return decoded.toByteArray();
    }

    // ========== Основные методы ==========

    private static String readEncodedBits(DataInputStream in) throws IOException {
        // Читаем количество дополняющих битов
        int padding = in.readByte() & 0xFF;

        // Читаем закодированные данные
        StringBuilder encodedBits = new StringBuilder();
        try {
            while (true) {
                byte b = in.readByte();
                String bits = String.format("%8s", Integer.toBinaryString(b & 0xFF)).replace(' ', '0');
                encodedBits.append(bits);
            }
        } catch (EOFException e) {
            // Конец файла
        }

        // Убираем дополняющие биты
        String bits = encodedBits.toString();
        if (padding > 0) {
            bits = bits.substring(0, bits.length() - padding);
        }

        return bits;
    }

    public static void decodeFile(String inputFile, String outputFile) throws IOException {
        try (DataInputStream in = new DataInputStream(new FileInputStream(inputFile))) {
            // Читаем тип файла: 0 = текст, 1 = бинарный
            int fileType = in.readByte() & 0xFF;

            // Читаем длину исходных данных
            int originalLength = in.readInt();

            if (fileType == 0) {
                // Текстовый файл
                Map<Character, Integer> freq = loadCharFrequencyTable(in);
                HuffmanNode root = rebuildCharHuffmanTree(freq);
                String encodedBits = readEncodedBits(in);
                String decoded = decodeText(encodedBits, root, originalLength);

                try (PrintWriter writer = new PrintWriter(outputFile)) {
                    writer.print(decoded);
                }

            } else if (fileType == 1) {
                // Бинарный файл
                Map<Byte, Integer> freq = loadByteFrequencyTable(in);
                ByteNode root = rebuildByteHuffmanTree(freq);
                String encodedBits = readEncodedBits(in);
                byte[] decoded = decodeBytes(encodedBits, root, originalLength);

                try (FileOutputStream fos = new FileOutputStream(outputFile)) {
                    fos.write(decoded);
                }

            } else {
                throw new IOException("Неизвестный тип файла: " + fileType);
            }
        }
    }
}