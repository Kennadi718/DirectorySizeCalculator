public class FileSystem {

    private Directory root;
    private Directory currentDirectory;

    public FileSystem(Directory root) {
        this.root = root;
        this.currentDirectory = root;
    }

    // List contents
    public void ls() {

        System.out.println("Directories:");

        for (Directory dir : currentDirectory.getSubDirectories()) {
            System.out.println("[DIR] " + dir.getName());
        }

        System.out.println("\nFiles:");

        for (FileItem file : currentDirectory.getFiles()) {
            System.out.println(file.getName() + " (" + file.getSize() + " KB)");
        }
    }

    // Change directory
    public void cd(String name) {

        if (name.equals("..")) {

            if (currentDirectory.getParent() != null) {
                currentDirectory = currentDirectory.getParent();
            }

            return;
        }

        Directory next = currentDirectory.findSubDirectory(name);

        if (next != null) {
            currentDirectory = next;
        } else {
            System.out.println("Directory not found.");
        }
    }

    //  total size
    public void size() {

        int total = currentDirectory.getSize();

        System.out.println("Total Size: " + total + " KB");
    }

    //  current path
    public void pwd() {
        System.out.println("Current Directory: " + currentDirectory.getName());
    }
}

