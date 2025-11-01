import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

public class MyTreeNodeTest {

    public MyTreeNodeTest() {
    }
    @Test
    void testAddChild() {
        MyTreeNode <Integer> tree = new MyTreeNode<Integer>(3);
        tree.addChild(7);
        tree.addChild(5);
        assertEquals(tree.getChildren().size(),2);

    }

    @Test
    public void testGetChildren() {


    }

    @Test
    void testGetItem() {



    }

    @Test
    public <T> void testGetParent() {
        assertEquals(1,1);
      
      
      
        

    }
}
