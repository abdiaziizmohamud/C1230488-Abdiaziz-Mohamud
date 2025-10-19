


    import java.util.Arrays;
import java.util.EmptyStackException;

    public class ASSIGMEN {

        public static class SmartStack<E> {

            private static final int INITIAL_CAPACITY = 3;
            private int count;
            private E[] items;

            public SmartStack() {
                this(INITIAL_CAPACITY);
            }

            @SuppressWarnings("unchecked")
            public SmartStack(int startSize) {
                count = 0;
                items = (E[]) new Object[startSize];
            }

            public int getCount() {
                return count;
            }

            public void add(E value) {
                if (getCount() == items.length) {
                    expandStack();
                }
                items[count] = value;
                count++;
            }

            public E remove() {
                if (isEmpty()) {
                    throw new EmptyStackException();
                }
                E removedItem = items[--count];
                items[count] = null;
                return removedItem;
            }

            public E topItem() {
                if (isEmpty()) {
                    throw new EmptyStackException();
                }
                return items[count - 1];
            }

            public boolean isEmpty() {
                return count == 0;
            }

            private void expandStack() {
                items = Arrays.copyOf(items, items.length * 2);
            }

            public void showAll() {
                if (isEmpty()) {
                    throw new EmptyStackException();
                }
                System.out.println("Contents of the stack:");
                for (int i = 0; i < count; i++) {
                    System.out.print(items[i] + " ");
                }
                System.out.println();
            }
        }

        public static void main(String[] args) {
            SmartStack<Integer> stack = new SmartStack<>();

            stack.add(10);
            stack.add(20);
            stack.add(30);

            stack.showAll();

            System.out.println("Top item: " + stack.topItem());
            System.out.println("Removed: " + stack.remove());
            stack.showAll();
        }
    }




