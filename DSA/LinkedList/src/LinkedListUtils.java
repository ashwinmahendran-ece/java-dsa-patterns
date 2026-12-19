import java.util.Scanner;

public class LinkedListUtils {

    static Scanner sc = new Scanner(System.in);
    public static ListNode createList() {

        System.out.println("Enter number of nodes:");
        int n = sc.nextInt();
        ListNode head = null;
        ListNode tail = null;
        System.out.println("Enter elements:");

        for (int i = 0; i < n; i++) {
            int value = sc.nextInt();
            ListNode newNode = new ListNode(value);
            if (head == null) {
                head = newNode;
                tail = newNode;
            } else {
                tail.next = newNode;
                tail = newNode;
            }
        }

        return head;
    }

    public static void display(ListNode head) {
        ListNode temp = head;

        while (temp != null) {
            System.out.print(temp.val + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }
}