package day18;
class mythread extends Thread{
    int a; 
    int b;
    int[]arr = new int[5];  // it will run in online complier


    mythread(int[] arr,int a, int b) {
    this.arr=arr;
    this.a =a;
        this.b =b;
    }
    @Override
    public void run(){
        for (int i =a; i<b;i++){
            if(i%2==0){
                System.out.println(i);
            }
        }

        for (int j=0; j<arr.length;j++){
            System.out.println(j);
        }
    }
    
}

public class threadinclass {
    public static void main(String[] args) {
        int arr[]= {1,2,3,4,5};
        mythread m = new mythread(arr,10,50);
        m.start();
        
    }
}
