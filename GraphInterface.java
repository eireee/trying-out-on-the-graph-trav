package Interfaces;
public interface GraphInterface<t>
{
    /**
     * Adding edges from one point to another.
     * @param point1 the starting point.
     * @param point2 the target point. 
     * @return True if the edge is added, or false if not
     */
    public boolean addEdge(t point1, t point2);

    /**
     * adding an additional vertext to the graph. 
     * @param vertex an entry into the graph. 
     * @return if the vertex is added, false if not. 
     */
    public boolean addVertex(t vertex);

    /**
     * See if the two points have an edge within the graph. 
     * @param begin The start point.
     * @param end The end point. 
     * @return True if the two points have an edge, else false. 
     */
    public boolean hasEdge(t begin, t end);

    /**
     * Returns the number of edges in the graph.
     * @return an integer counting number of edges, 
     */
    public int getNumberOfEdges();

    /**
     * returns the number of vertices in the graph. 
     * @return an integer counting the number of vertices in the graph.
     */
    public int getNumberOfVerticies();

    /**
     * Getting the number of neighbors connected in the vertex. 
     * @param vertex the target vertex. 
     * @return Lists of vetices that are neighborhood of the vertex. 
     */
    public ListInterface<t> getNeighbors(t vertex);

    /**
     * Check to see whether or not the graph is empty. 
     * @return True if empty else, false. 
     */
    public boolean isEmpty();
    
    /**
     * clearing the graph. 
     */
    public void clear();

    /**
     * Performs Breadth first traversal of the graph. 
     * @return A queue of labels of the verticies in the traversal,
     * with the label of the origin vertex at the queue's front. 
     */
    public QueueInterface<t> getBreadthFirstTraversal(t firstEntry);

    /**
     * Performs Depth First traversal of the graph.
     * @return A queue of labels of the vertices in the traversal,
     * with the label of the origin vertex at the queue's front. 
     */
    public QueueInterface<t> getDepthFirstTraversal();
}
