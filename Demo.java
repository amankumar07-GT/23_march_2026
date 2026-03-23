public class Demo {
    
    public static void main(String[] args) {
        int arr[]={  -9,10,70,80,50,40};
        int min=arr[0];
          int max=arr[0];
        for (int i=1;i>arr.length;i++)
        {
            if(arr[i]<min)
            {
                min=arr[i];

            }
            

        }
        System.out.println("Min Element is: "+min);


    }
}

