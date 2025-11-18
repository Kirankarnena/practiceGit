

package stacks_infix_sums;

import java.util.Stack;

public class min_stack {
    Stack<Integer> st = new Stack<>();
    Stack<Integer> min= new Stack<>();
     void push(int val){
        if(st.size()==0){
            st.push(val);
            min.push(val);

        }else{
            if(val>min.peek()){
                st.push(val);
            }
            else{
                st.push(val);
                min.push(val);
            }
        }
    }

    void pop(){
        if(st.peek()==min.peek() ){
            st.pop();
            min.pop();
        }else{
            st.pop();
        }
    } 
    int minvalue(){
        return min.peek();
    }
    public static void main(String[] args) {
        min_stack obj= new min_stack();
        obj.push(6);
        obj.push(8);
        obj.push(2);
        obj.push(1);
        System.out.println(obj.minvalue());
        obj.pop();
        System.out.println(obj.minvalue());


    }
}
