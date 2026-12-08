import java.util.Stack;
public class EditorHistory{
    private Stack<TextEditor.Memento>undoStack= new Stack<>();
    private Stack<TextEditor.Memento>redoStack= new Stack<>();
    private TextEditor editor;
    public  EditorHistory(TextEditor editor){
        this.editor=editor;
    }
    //save current state before modifying okkk
    public void saveState(){
        undoStack.push(editor.save());
        //new modification means old redo history is invalid
        redoStack.clear();
    }
    public void undo(){
        if(undoStack.isEmpty()){
            System.out.println("Nothing to undo!");
            return ;
        }
        //hve to save the current state for redo
        redoStack.push(editor.save());

        //get the previous state
        TextEditor.Memento previousState = undoStack.pop();


        //restore it
        editor.restore(previousState);
    }
    public void redo(){
        if(redoStack.isEmpty()){
            System.out.println("Nothing is redo!");
            return ;
        }
        //save current state for undo 
        undoStack.push(editor.save());
        //get next state 
        TextEditor.Memento nextState = redoStack.pop();

        //ihve to restore it 
        editor.restore(nextState);
    }
}