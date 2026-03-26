public class binary search {
public static void main(String[] args){
    int a[]={10,20,30,40,50,60};
    int t = 30;
    int i=0;
    int j=a.length-1;
    while(i<=j) {
int mid=i+(j-i)/2;
if(a(mid)==t){
    System.out.println(mid);
}
else if(mid<t){
    i=mid+1;command:workbench.action.debug.configure?%5B%7B%22addNew%22%3Atrue%7D%5D
}
else{
    j=mid-1;
}
    }

}    
}
