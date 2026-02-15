import java.io.File;
import java.io.FileFilter;
import java.io.PrintWriter;
import java.nio.file.Path;
import java.util.Arrays;

public class FileManager {

    public Path main;

    public  FileManager(Path main){
        this.main=main;
    }

    public static String fileNameToHtml(File f){
        String tmp=f.getName();
        return tmp.replace(tmp.substring(tmp.lastIndexOf(".")), ".html");
    }

    public void fileCreator(File fpath){
        File f = fpath;
        System.out.println("In directory: "+f.getAbsolutePath());

        FileFilter filterImages = new FileFilter() {
            public boolean accept(File f){
                return (f.getName().endsWith(".png") || f.getName().endsWith(".jpeg")
                || f.getName().endsWith(".jpg")) && f.isFile();
            }
        };

        File[] ImageFiles = f.listFiles(filterImages);

        FileFilter filterDirectory = new FileFilter() {
            public boolean accept(File f){
                return f.isDirectory();
            }
        };

        File[] DirectoryFiles = f.listFiles(filterDirectory);

        Arrays.sort(ImageFiles);
        Arrays.sort(DirectoryFiles);

        FileManager fm=new FileManager(main);

        for (File DirectoryFile : DirectoryFiles) {
            fm.fileCreator(DirectoryFile);
        }

        try{
            
            PrintWriter writer;
            String s;

            for (int i = 0; i < ImageFiles.length; i++) {
                
                File now=ImageFiles[i];
                if (i==0) {
                    String before=fileNameToHtml(now);

                    String after=fileNameToHtml(ImageFiles[i+1]);
                    s=HtmlMaker.createImageHtml(main.toFile(), before, now, after);
                }
                else if (i==ImageFiles.length-1) {
                    String before=fileNameToHtml(ImageFiles[i-1]);

                    String after=fileNameToHtml(now);
                    s=HtmlMaker.createImageHtml(main.toFile(), before, now, after);
                }
                else{
                    String before=fileNameToHtml(ImageFiles[i-1]);

                    String after=fileNameToHtml(ImageFiles[i+1]);
                    s=HtmlMaker.createImageHtml(main.toFile(), before, now, after);
                }
                
                String nowString=fileNameToHtml(now);
                //System.out.println("Creating file:"+now.getParent()+"/"+nowString);
                writer=new PrintWriter(new File(now.getParent()+"/"+nowString));
                writer.print(s);
                writer.close();

            }

            writer=new PrintWriter(new File(f.getAbsolutePath()+"/index.html"));
            //System.out.println("Creating index file:"+f.getAbsolutePath()+"/index.html");
            writer.print(HtmlMaker.createIndexHtml(main.toFile(),f,DirectoryFiles, ImageFiles));
            writer.close();

        } catch (Exception e) {
            e.getStackTrace();
        }
        
    }

}