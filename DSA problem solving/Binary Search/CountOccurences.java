class CountOccurrences {
    public static int countOccurrences(int[] arr, int target) {
         int low = 0;
         int high =  arr.length - 1;

         int first = -1;
         int second = -1;

         while(low<=high){

            int mid = low + (high - low)/2;
           

            if(arr[mid] == target){
                first = mid;
                high = mid - 1;
            }
            else if (target > arr[mid]){
                low = mid + 1;

            }

            else{
                high =  mid - 1;
            }

            }
            

            low = 0;
            high = arr.length - 1;


            while(low<=high){

            int mid = low + (high - low)/2;
            

            if(arr[mid] == target){
                second = mid;
                low = mid + 1;
            }
            else if (target > arr[mid]){
                low = mid + 1;

            }

            else{
                high =  mid - 1;
            }

            }
           int occurences = 0;
           
           occurences = second - first + 1;

           if(first == -1 && second == -1)
           return 0;
           else
           return occurences;



            
        
         }

         public static void main(String[] args) {

          int res = countOccurrences(new int[]{3,5,6}, 1);
          System.out.println(res);
            
         }
        
    }