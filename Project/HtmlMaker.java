
import java.io.File;

public class HtmlMaker {
    private HtmlMaker(){

    }

    public static int depth(File main,File now){
        int i=0;
        File n=now.isFile()? now.getParentFile(): now;

        while(!n.equals(main)){
            n=n.getParentFile();
            i++;
        }
        return i;
    }

    public static String createImageHtml(File main,String before, File now, String after){

        int num = depth(main, now);

        String s="""
                <!DOCTYPE html>
                <html>
                <head>
                <title>Page Title</title>
                </head>
                <h1> <a href="%s">Start Page</a> </h1>
                <hr width="100%%" size="2" color="black">
                <h2><b>Directories:</b></h2>
                <p><u><a href="index.html">^^</a></u></p>
                <p>
                <u><a href="%s"><<</a></u>
                <b>%s</b> 
                <u><a href="%s">>></a></u>
                </p> <br>
                <a href="%s"><img src="%s" height="500px" width="500px"></a>
                </body>
                </html>
                """.formatted("../".repeat(num)+"index.html",before,now.getName(),after,after,now.getName());
                  
            return s;
            
    }
    
    public static String createIndexHtml(File main,File now,File[] directorys, File[] images){
        String img="";
        String dir="";

        int num=depth(main, now);

        if(images.length>0){
            img+="<h3><b>Imagies:</b></h3>\n<ul>\n";

            for (File f : images) {
                img+="<li><u><a href="+FileManager.fileNameToHtml(f)+">"+f.getName()+"</a></u></li>\n";
            }

            img+="<ul>\n";
        }

        if (!main.getAbsolutePath().equals(now.getAbsolutePath())) {
            dir+="<li><u><a href=\"../index.html\"><<</a></u></li>";
        }

        if(directorys.length>0){
            for (File f : directorys) {
                String name =f.getName();
                dir+="<li><u><a href=%s>%s</a></u></li>".formatted("./"+f.getName()+"/index.html",name);
            }
        }

        String s="""
                <!DOCTYPE html>
                <html>
                <head>
                <title>Page Title</title>
                </head>
                <h1> <a href="%s">Start Page</a> </h1>
                <hr width="100%%" size="2" color="black">
                <h2><b>Directories:</b></h2>
                <ul>
                %s
                </ul>
                <hr width="100%%" size="2" color="black"> 
                %s</body>
                </html>
                """.formatted("../".repeat(num)+"index.html",dir,img);
        return s; 
    }

}
