package NotepadGUIProject;

import java.io.*;

public class FileHandler {

    public String readFile(File file) throws IOException {
        String content = "";
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                content += line + "\n";
            }
        }
        return content;
    }

    public void saveFile (File file, String content) throws IOException{
        try(BufferedWriter bw = new BufferedWriter(new FileWriter(file))){
            bw.write(content);
        }
    }
}
