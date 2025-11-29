import Interfaces.ListInterface;

public class LinkedList<t> implements ListInterface<t>
{
    private Node firstNode;
    private int numberOfEntries;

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

    private Node getNodeAt(int position)
    {
        Node targetNode;
        targetNode = firstNode;
        if ((position >= 1) && (position <= numberOfEntries))
        {
            for (int i = 1; i < position; i++)
            {
                targetNode = targetNode.getNextNode();
            }
        }
        else 
        {
            throw new IllegalStateException("This position is out of bounds from lists");
        }
            return targetNode;
    }

    public void add(t newEntry)
    {
        Node newNode = new Node(newEntry);
        if(isEmpty())
        {
            firstNode = newNode;
        }
        else 
        {
            Node lastNode = getNodeAt(numberOfEntries);
            lastNode.setNextNode(newNode);
            lastNode = newNode;
        }
        numberOfEntries++;
        
    }

    public void add(int position, t newEntry)
    {
        Node newNode = new Node(newEntry);
        if ((position >= 1) && (position <= numberOfEntries + 1))
        {
            if (position == 1)
            {
                newNode.setNextNode(firstNode);
                firstNode = newNode;
            }
            else
            {
                Node nodeBefore = getNodeAt(position - 1);
                Node nodeAfter = nodeBefore.getNextNode();
                newNode.setNextNode(nodeAfter);
                nodeBefore.setNextNode(newNode);
            }
            numberOfEntries++;
        }
        else 
        {
            throw new IllegalStateException("This is out of bounds from the list.");
        }
    }

    public t remove(int position)
    {
        t result = null;
        if ((position >= 1) && position <= numberOfEntries)
        {
            if (position == 1)
            {
                result = firstNode.getData();
                firstNode = firstNode.getNextNode();
            }
            else
            {
                Node nodeBefore = getNodeAt(position - 1);
                Node nodeRemove = nodeBefore.getNextNode();
                result = nodeRemove.getData();
                Node nodeAfter = nodeRemove.getNextNode();
                nodeBefore.setNextNode(nodeAfter);
            }
            numberOfEntries--;
        }
        else
        {
            throw new IllegalStateException("The position is out of bounds.");

        }
        return result;
    }

    public t replace(int position, t newEntry)
    {
        t result = null;
        if((position >= 1) && (position <= numberOfEntries))
        {
            if (position == 1)
            {
                result = firstNode.getData();
                firstNode.setData(newEntry);
            }
            else
            {
                Node targetNode = getNodeAt(position);
                targetNode.setData(newEntry);
            }
        }
        else 
        {
            throw new IllegalStateException("The position is out of bounds to switch");
        }
        return result;
    }

    public t getEntry(int position)
    {
        t result;
        Node targetNode = getNodeAt(position);
        result = targetNode.getData();
        return result;
    }

    public boolean contains(t entry)
    {
        boolean result = false;
        Node currentNode = firstNode;
        while (!result && currentNode != null)
        {
            if (currentNode.getData().equals(entry))
            {
                result = true;
            }
            else
            {
                currentNode = currentNode.getNextNode();
            }
        }
        return result;
    }

    public int getLength()
    {
        return numberOfEntries;
    }

    public boolean isEmpty()
    {
        return firstNode == null;
    }

    public void clear()
    {
        firstNode = null;
    }

    public t[] toArray()
    {
        Node currentNode = firstNode;
        @SuppressWarnings("unchecked")
        t[] tempArray = (t[]) new Object[numberOfEntries + 1];
        t[] array = tempArray;
        for(int i = 1; i < numberOfEntries; i++)
        {
            array[i] = currentNode.getData();
            currentNode.getNextNode();
        }
        return array;
    }

}
