import java.util.Scanner;

public class Insert_value_in_nth_position {

    public static ListNode insert(ListNode head, int pos, int val){

        if(pos<1){
            return head;
        }

        if(pos==1){
            ListNode newNode = new ListNode(val);
            newNode.next = head;
            return newNode;
        }

        ListNode curr = head;
        int count = 1;

        while(curr!=null && count<pos-1){
            curr=curr.next;
            count++;
        }

        if(curr==null){
            System.out.println("Invalid position");
            return head;
        }
        ListNode newNode = new ListNode(val);
        newNode.next=curr.next;
        curr.next = newNode;
        return head;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ListNode head = LinkedListUtils.createList();

        System.out.println("Enter the position of the new node to be inserted: ");
        int pos = sc.nextInt();

        System.out.println("Enter the value to be inserted: ");
        int val = sc.nextInt();

        head = insert(head,pos,val);
        LinkedListUtils.display(head);
        }
    }
