import Interfaces.GraphInterface;
import Interfaces.ListInterface;
import Interfaces.QueueInterface;

public class LinkedGraph<t> implements GraphInterface<t>
{
    private Vertex firstVertex;
    private ListInterface<t> vertexList; 
    private int numberOfVerticies;

    private class Vertex
    {
        private t data;
        private Vertex next; 
        private ListInterface<t> neighbors;

        public Vertex(t data)
        {
            this.data = data;
            this.next = null;
        }
        
        public Vertex(t data, Vertex next)
        {
            this.data = data;
            this.next = next;
        }

        public t getData()
        {
            return data;
        }

        public void setData(t newData)
        {
            data = newData;
        }

        public Vertex getNextVertex()
        {
            return next;
        }

        public void setNextVertex(Vertex nextNode)
        {
            next = nextNode;
        }

        public ListInterface<t> getEdges()
        {
            return neighbors;
        }
    }

    public LinkedGraph()
    {
        firstVertex = null;
        numberOfVerticies = 0;
        vertexList = null;
    }

    public boolean addVertex(t newEntry)
    {
        boolean result = false;
        if(getVertex(newEntry) == null)
        {
            Vertex newVertex = new Vertex(newEntry);
            newVertex.setNextVertex(firstVertex);
            firstVertex = newVertex;
            result = true;
            numberOfVerticies++;
        }
        return result;
    }

    private Vertex getVertex(t targetEntry)
    {
        Vertex currentVertex = firstVertex;
        boolean found = false;
        while((currentVertex != null) && !found)
        {
            if (currentVertex.getData().equals(targetEntry))
            {
                found = true;
            }
            currentVertex = currentVertex.getNextVertex();
        }
        return currentVertex;
    }

    private boolean hasVertex(t targetEntry)
    {
        boolean result = false;
        Vertex currentVertex = firstVertex;
        while((currentVertex != null) && !result)
        {
            if(currentVertex.getData().equals(targetEntry))
            {
                result = true;
            }
            else
            {
                currentVertex = currentVertex.getNextVertex();
            }
        }
        return result;
    }

    public boolean addEdge(t begin, t end)
    {
        boolean result = false; 
        if ((hasVertex(begin)) && hasVertex(end))
        {
            Vertex targetVertex = getVertex(begin);
            ListInterface<t> edges = targetVertex.getEdges();
            edges.add(end);

        }
        return result;
    }

    public boolean hasEdge(t begin, t end)
    {
        boolean result = false;
        if((hasVertex(begin)) && hasVertex(end))
        {
            Vertex targetVertex = getVertex(begin);
            ListInterface<t> edges = targetVertex.getEdges();
            if (edges.contains(end))
            {
                result = true;
            }
        }
        return result;
    }

    public int getNumberOfVerticies()
    {
        return numberOfVerticies;
    }

    public int getNumberOfEdges()
    {
        int numEdges = 0;
        Vertex currentVertex = firstVertex;
        while (currentVertex != null)
        {
            ListInterface<t> edges = currentVertex.getEdges();
            numEdges = numEdges + edges.getLength();
        }
        return numEdges;
    }

    public ListInterface<t> getNeighbors(t entry)
    {
        ListInterface<t> neighbors = null;
        if (hasVertex(entry))
        {
            neighbors = getVertex(entry).getEdges();
        }
        else
        {
            throw new IllegalStateException("There does not exist a vertex.");
        }
        return neighbors;
    }

    public boolean isEmpty()
    {
        return firstVertex == null;
    }
    
    public void clear()
    {
        firstVertex = null;
    }

    public QueueInterface<t> getBreadthFirstTraversal(t firstEntry)
    {
        QueueInterface<t> result = null; 
        QueueInterface<t> VertexQueue = null;
        VertexQueue.enqueue(firstEntry);
        if(hasVertex(firstEntry))
        {
            Vertex targetVertex = getVertex(firstEntry);
        }
        else
        {
            throw new IllegalStateException("There exist no vertex in this graph");
        }
        while(!VertexQueue.isEmpty())
        {

        }
        return result;
    }

    public QueueInterface<t> getDepthFirstTraversal()
    {

    }

}
