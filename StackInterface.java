package Interfaces;
public interface StackInterface<t>
{
    /**
     * Pushing the new entry onto stack. 
     * @param newEntry t new entry that is pushed onto the stack. 
     */
    public void push(t newEntry);

    /**
     * removing the top of the stack from entry 
     * @return the entry t that was popped from the stack.
     */
    public t pop();

    /**
     * getting the data from the top of the stack.
     * @return entry data that was peeked from the stack.
     */
    public t peek();

    /**
     * proving if the stack is empty.
     * @return true if empty, false if not. 
     */
    public boolean isEmpty();

    /**
     * clearing the data from stack.
     */
    public void clear();
}
