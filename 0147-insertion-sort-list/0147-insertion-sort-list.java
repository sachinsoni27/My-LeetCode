
import java.util.ArrayList;

class Solution {

    public ListNode insertionSortList(ListNode head) {

        ArrayList<Integer> arr = new ArrayList<>();

        ListNode temp = head;

        while (temp != null) {
            arr.add(temp.val);
            temp = temp.next;
        }

        for (int i = 0; i < arr.size() - 1; i++) {

            for (int j = i + 1; j > 0; j--) {

                if (arr.get(j) < arr.get(j - 1)) {

                    int temp1 = arr.get(j);

                    arr.set(j, arr.get(j - 1));

                    arr.set(j - 1, temp1);

                } else {
                    break;
                }
            }
        }

        temp = head;

        for (int i = 0; i < arr.size(); i++) {

            temp.val = arr.get(i);

            temp = temp.next;
        }

        return head;
    }
}
