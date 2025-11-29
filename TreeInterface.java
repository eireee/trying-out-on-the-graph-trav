package Interfaces;
public interface TreeInterface<t>
{
    /**
     * getting the data of the root
     * @return entry t the root dara. 
     */
    public t getRootData();

    /**
     * getting the maximum height of the tree.
     * @return integer of the height of the tree. 
     */
    public int getHeight();

    /**
     * Getting the number of nodes in the tree. 
     * @return integer of the number of 
     */
    public int getNumberOfNodes();

    /**
     * Checking whether the tree is empty.
     * @return True if the tree is empty, else false. 
     */
    public boolean isEmpty();

    /**
     * clearing all entry from tree.
     */
    public void clear();
}
