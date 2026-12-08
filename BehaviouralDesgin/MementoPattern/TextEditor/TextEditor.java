//this is our originator

public class TextEditor{

    private String content ="";
    public void write(String text){
        content +=text;
    }
    public String getContent(){
        return content;
    }
}