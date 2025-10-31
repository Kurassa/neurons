import java.util.ArrayList;
import java.util.List;

/**
 * @author: Kelvin Urassa 
 * @param: 
 */
public class MyTreeNode<T> {
    private T item;
    private MyTreeNode<T> parent;
    private List<MyTreeNode<T>> children;

/**
 * first constructor for the non-root nodes
 *  
 * 
 */
    private MyTreeNode(T item,MyTreeNode< T >parent){
        this.parent = parent;
        this.item = item;
        this.children = new ArrayList<MyTreeNode<T>>();

    }
    public MyTreeNode( T item){
        this(item,null);
    }

    public T getItem(){
        return this.item;
    }

    public MyTreeNode<T> getParent(){
        return this.parent;
    }

    public List<MyTreeNode<T>> getChildren(){
      List<MyTreeNode<T>> childrenCopy = new ArrayList<MyTreeNode<T>>(this.children);
      return childrenCopy;
    }
   
    @SuppressWarnings("rawtypes")
    public MyTreeNode addChild(T item){
        MyTreeNode<T> newTreeNode = new MyTreeNode<T>(item,this);
        this.children.add(newTreeNode );
        return newTreeNode;
    }
}
