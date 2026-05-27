import java.util.ArrayList;

public class Directory {

    private String name;
    private Directory parent;

    private ArrayList<FileItem> files;
    private ArrayList<Directory> subDirectories;

    public Directory(String name, Directory parent) {
        this.name = name;
        this.parent = parent;

        files = new ArrayList<>();
        subDirectories = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public Directory getParent() {
        return parent;
    }

    public void addFile(FileItem file) {
        files.add(file);
    }

    public void addSubDirectory(Directory dir) {
        subDirectories.add(dir);
    }

    public ArrayList<FileItem> getFiles() {
        return files;
    }

    public ArrayList<Directory> getSubDirectories() {
        return subDirectories;
    }

    // Recursive size calculation
    public int getSize() {

        int total = 0;

        // Add sizes of files
        for (FileItem file : files) {
            total += file.getSize();
        }

        // Add sizes of subdirectories recursively
        for (Directory dir : subDirectories) {
            total += dir.getSize();
        }

        return total;
    }

    // Find subdirectory by name
    public Directory findSubDirectory(String name) {

        for (Directory dir : subDirectories) {
            if (dir.getName().equals(name)) {
                return dir;
            }
        }

        return null;
    }
}