public class Binaryoperation {

    public static void main(String[] args) {

        int arr[] = {0, 0, 1, 0, 1, 1, 0};

        for (int i = 0; i < arr.length; i++) {

            if ((arr[i] & 1) == 1)
                System.out.println(arr[i] + " -> 1 hai");
            else
                System.out.println(arr[i] + " -> 0 hai");
        }
    }
}
