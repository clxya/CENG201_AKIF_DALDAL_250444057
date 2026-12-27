===============[TASK 1]===============

BIG O COMPLEXİTY

AddOrder() : O(1) when inserting at the head  or tail memory allocation is 0(1) per new node.

RemoveOrder() : O(n) in the average scenario because locating the target order by ID requires scanning until he wanted node is found, unlinking the node is o(1).

findOrder() : O(n) in the worst and average cases (and O(1) if the matching ID is at the head), as sequential pointer traversal is required to match the order identifier.

Why a Linked List Fits Frequently Changing Active Orders

A Linked List is very useful for active orders in a restaurant because these orders change all the time. New orders arrive, customers change their meals, and some orders get cancelled while others are waiting.

With an array, removing or inserting an order in the middle often means moving other items around. A Linked List does not need that because you only change the links between nodes. It can also grow or shrink easily without needing a fixed size before the system starts.

In this project, using a singly linked list works well together with the queue and the undo stack. It keeps adding and removing active orders flexible, even though finding or deleting a specific order by ID still takes linear time.


===============[TASK 2]===============

Queue is a good choice for restaurent order requests because it follows the FIFO rule (first in last out) rule. When a customers place orders the kitchen should prepare them in order they arrived. New orders join at the back (enqueue) and the cook takes the oldest waiting order from the front (dequeue). In this project, KitchenQueue keeps this flow fair and predictable, and it also supports adding an order back to the front (prepend) when an undo happens.


Why We mustn't Use Stacks (LIFO)

Unfair service and long waits: The newest order would be cooked first, so earlier customers could wait for a very long time.

Starvation during busy hours: ıf new orders keep coming in old orders at the bottom of stack might not get processed.

Bad customer experience: People who ordered first would see later tables get their food before them, which causes complaints and cancellations.

Overall, Queue work so much better than stack for the kitchen work.


===============[TASK 3 ]===============

A Stack is a great fit for completed drop/undo records because stacks follow the lifo rule (last in first out) . In a busy restaurant when a waiter wants to undo a mistake they almost always want to revert the most recent action first. pushing each snapshot (ActionSnapshot) onto ActionStack keeps the latest change on top so pop() and undoLastAction() can restore it.

If a Queue (fifo - first in last out) were used instead several problems would happen:

Wrong undo order: The system would undo the oldest completed or cancelled order first, not the action that just happened.

Confusing state recovery: Reverting an old order can break newer kitchen flow or re-add tickets that staff already moved past.

Harder audit and review: Recent records would sit at the back instead of being immediately visible for quick checks.

Extra workarounds: To fix the order, you would have to scan or copy the queue, which loses the simplicity of direct LIFO handling.

Overall, a Stack matches undo and recent history behavior naturally, while KitchenQueue handles normal arrival order.


===============[TASK  4]===============


We chose Merge Sort (OrderSorter) because it is fast, reliable, and keeps equal items in the same order. In a restaurant, two orders can have the same waiting time, table number, or total price. Since Merge Sort is stable, those orders stay in their original order instead of switching places. Also, unlike Quick Sort, it never drops to O(n^2) on difficult or almost-sorted lists, so it always works well during busy hours.

For time complexity, Merge Sort splits the list in half again and again (log n steps) and then puts the halves back together in order (O(n) work at each step):

Best case: O(n log n)

Average case: O(n log n)

Worst case: O(n log n)

The only downside is memory. It needs O(n) extra space for temporary arrays while merging. For a restaurant order list, this is completely fine and works well with our own manual code.