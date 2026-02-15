import java.io.File;
import java.nio.file.FileSystems;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) {
        ArgErrorHandling(args);

        Path path = FileSystems.getDefault().getPath(args[0]);
        FileManager fm =new FileManager(path);
        fm.fileCreator(path.toFile());
        
    }

    public static void ArgErrorHandling(String[] args){
        if(args.length !=1 || !(new File(args[0]).isDirectory())){
            System.err.println("Error: provide the path of directory");
            System.exit(1);
        }
    }
    
}