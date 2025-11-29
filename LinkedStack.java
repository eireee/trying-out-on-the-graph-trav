import Interfaces.StackInterface;

public class LinkedStack<t> implements StackInterface<t>
{
    Node topNode;

    private class Node
    {
        private t data;
        private Node nextNode;

        public Node(t data)
        {
            this.data = data;
            this.nextNode = null; 
        }

        public t getData()
        {
            return data;
        }

        public void setData(t newData)
        {
            data = newData;
        }

        public Node getNextNode()
        {
            return nextNode;
        }

        public void setNextNode(Node nextNode)
        {
            this.nextNode = nextNode;
        }

    }

    public void push(t newEntry)
    {
        Node newNode = new Node(newEntry);
        newNode.setNextNode(topNode);
        topNode = newNode;
    }

    public t pop()
    {
        t result = topNode.getData();
        Node nextNode = topNode.getNextNode();
        topNode = nextNode;
        return result;
    }

    public t peek()
    {
        return topNode.getData();
    }

    public boolean isEmpty()
    {
        return topNode == null;
    }

    public void clear()
    {
        topNode = null;
    }

}
