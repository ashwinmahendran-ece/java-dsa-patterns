import java.util.*;

public class Intersection_of_two_nodes {

    public static ListNode intersection(ListNode head1, ListNode head2) {

        ListNode a = head1;
        ListNode b = head2;

        while (a != b) {
            if (a != null) {
                a = a.next;
            } else {
                a = head2;
            }

            if (b != null) {
                b = b.next;
            } else {
                b = head1;
            }
        }
        return a;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the values of the LL-1:");
        ListNode head1 = LinkedListUtils.createList();

        System.out.println("Enter the values of the LL-2:");
        ListNode head2 = LinkedListUtils.createList();

        System.out.println("Enter intersection position in LL1:");
        int position = sc.nextInt();

        ListNode temp = head1;

        for (int i = 1; i < position && temp != null; i++) {
            temp = temp.next;
        }

        if (position > 0 && temp != null && head2 != null) {

            ListNode tail = head2;

            while (tail.next != null) {
                tail = tail.next;
            }

            tail.next = temp;
        }

        ListNode result = intersection(head1, head2);

        if (result != null) {
            System.out.println("Intersection node: " + result.val);
        } else {
            System.out.println("No intersection");
        }
    }
}