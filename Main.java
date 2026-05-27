import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        // Create root directory
        Directory root = new Directory("root", null);

        //  subdirectories
        Directory documents = new Directory("documents", root);
        Directory photos = new Directory("photos", root);

        //  subdirectories to root
        root.addSubDirectory(documents);
        root.addSubDirectory(photos);

        //  files to root
        root.addFile(new FileItem("notes.txt", 120));

        //  files to documents
        documents.addFile(new FileItem("resume.pdf", 300));
        documents.addFile(new FileItem("essay.docx", 500));

        // Create nested folder
        Directory school = new Directory("school", documents);

        documents.addSubDirectory(school);

        school.addFile(new FileItem("project.zip", 1000));

        //  files to photos
        photos.addFile(new FileItem("vacation.jpg", 2000));
        photos.addFile(new FileItem("family.png", 1500));

        // Create filesystem
        FileSystem fs = new FileSystem(root);

        Scanner scanner = new Scanner(System.in);

        System.out.println("Simple File System");
        System.out.println("Commands: ls, cd <folder>, cd .., size, pwd, exit");

        while (true) {

            System.out.print("\n> ");

            String input = scanner.nextLine();

            if (input.equals("ls")) {

                fs.ls();

            } else if (input.startsWith("cd ")) {

                String folder = input.substring(3);

                fs.cd(folder);

            } else if (input.equals("size")) {

                fs.size();

            } else if (input.equals("pwd")) {

                fs.pwd();

            } else if (input.equals("exit")) {

                System.out.println("Goodbye.");
                break;

            } else {

                System.out.println("Invalid command.");
            }
        }

        scanner.close();
    }
}