public class LinearSearch {
    public static  void  main(String[] args)
    {
        int[] arr={10,30,20,50};
        int taget=30;
        boolean found = false;
        
        for(int value:arr)
        {
            if(value==taget)
            {
                found=true;
                break;
            }
        }
        System.out.println(found?"found":"notfound");
    }
}
