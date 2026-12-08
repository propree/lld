//this is our originator

public class TextEditor{

    private String content ="";
    public void write(String text){
        content +=text;
    }
    public String getContent(){
        return content;
    }
    //saving the current state
    public Memento save(){
return new Memento(content);//when we save we create a new Memento object containing content
    }
    //restoring the previous state
    public void restore(Memento memento){
        content=memento.getContent();
    }

    //memento class
    public static class Memento{
        private final String content;
        private Memento(String content){
            this.content=content;
        }
        private String getContent(){
            return content;
        }
    }
}