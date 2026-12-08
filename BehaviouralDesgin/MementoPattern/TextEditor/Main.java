public class Main{
    public static void main(String[] args){
        TextEditor editor = new TextEditor();
        EditorHistory history = new EditorHistory(editor);
         //for the intial state 
         history.saveState();

         //first write 
         editor.write("Hello1");
         System.out.println(editor.getContent());


         //save before second modification
         history.saveState();
         //second write 
         editor.write("Preetesh2");
         System.out.println(editor.getContent());

         //save before third modifcatoin
         history.saveState();

         //third write 
         editor.write("HIII!");
         System.out.println(editor.getContent());

         //undo 
          System.out.println("\nUndo:");
        history.undo();
        System.out.println(editor.getContent());
 // UNDO
        System.out.println("\nUndo:");
        history.undo();
        System.out.println(editor.getContent());
        // REDO
        System.out.println("\nRedo:");
        history.redo();
        System.out.println(editor.getContent());
   // REDO
        System.out.println("\nRedo:");
        history.redo();
        System.out.println(editor.getContent());
    }
}