import Interfaces.QueueInterface;
public class LinkedQueue<t> implements QueueInterface<t>
{
    private Node firstNode;
    private Node lastNode; 

    private class Node
    {
        private t data;
        private Node next;

        public Node(t data)
        {
            this.data = data;
            this.next = null;
        }

        public Node(t dataPart, Node nextNode)
        {
            data = dataPart;
            next = nextNode;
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
            return next;
        }

        public void setNextNode(Node nextNode)
        {
            next = nextNode;
        }
    }

    public LinkedQueue()
    {
        firstNode = null; 
        lastNode = null;
    }

    public void enqueue(t newEntry)
    {
        Node newNode = new Node(newEntry, null);
        if(isEmpty())
        {
            firstNode = newNode;
        }
        else
        {
            lastNode.setNextNode(newNode);
        }
    }

    public t dequeue()
    {
        t result = null; 
        if(!isEmpty())
        {
            result = firstNode.getData();
            firstNode = firstNode.getNextNode();
        }
        else 
        {
            throw new IllegalStateException ("This queue is empty..");
        }
        return result;
    }

    public t getFront()
    {
        t result = null;
        if (!isEmpty())
        {
            result = firstNode.getData();
        }
        else 
        {
            throw new IllegalStateException("This queue is empty.");
        }
        return result;
    }

    public boolean isEmpty()
    {
        return firstNode == null;
    }

    public void clear()
    {
        firstNode = null; 
        lastNode = null;
    }

}
