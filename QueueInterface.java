package Interfaces;
public interface QueueInterface<t> 
{
    /**
     * Adding a new entry to the back of the queue. 
     * @param newEntry A new Entry adding to the queue.
     */
    public void enqueue(t newEntry);

    /**
     * Removing the entry from the front. 
     * @return the entry that is dequeued.
     */
    public t dequeue();

    /**
     * Getting the data from the front of the queue.
     * @return data t from the front of the queue. 
     */
    public t getFront();

    /**
     * Determine whether or not the queue is empty.
     * @return True if the queue is empty, false if not. 
     */
    public boolean isEmpty();

    /**
     * clearing the queue. 
     */
    public void clear();

}
