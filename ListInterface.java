package Interfaces;
public interface ListInterface<t>
{
    /**
     * adding a new entry to the last position.
     * @param newEntry is added into the list.
     */
    public void add(t newEntry);

    /**
     * Adding a new entry within the given position of the list.
     * @param position the position in the list.
     * @param newEntry is added to the list within the position.
     */
    public void add(int position, t newEntry);

    /**
     * removing within the position of the list.
     * @param poisition of where we want to remove. 
     * @return the item that is remvoved, t. 
     */
    public t remove(int poisition);

    /**
     * Replace the entry from the position with newEntry
     * @param position the location of the list.
     * @param newEntry the entry that will be replaced by
     * @return the item that was replaced will be returned. 
     */
    public t replace(int position, t newEntry);

    /**
     * Getting the entry based on the position.
     * @param position the position of the list. (The location)
     * @return the entry from the position. 
     */
    public t getEntry(int position);

    /**
     * Seeing whether or not the list contains an item. 
     * @param entry given to find.
     * @return boolean whether the list contains the entry. 
     */
    public boolean contains(t Entry);

    /**
     * Counting how many items are in the list.
     * @return The number of entries in the list.
     */
    public int getLength();

    /**
     * Check the list whether or not the list is empty.
     * @return True if the bag is empty, or false if not. 
     */
    public boolean isEmpty();

    /**
     * Clearing the lists. 
     */
    public void clear();

    /**
     * Retrieves all the entries in the lists.
     * @return a newly allocated array of all the entries. 
     */
    public t[] toArray();
}
