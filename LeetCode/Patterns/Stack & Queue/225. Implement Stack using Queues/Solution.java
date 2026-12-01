class MyStack {
    Queue<Integer> que=new ArrayDeque<>();

    public MyStack() {

        
    }
    
    public void push(int x) {
        que.offer(x);
        int s=que.size();
        for(int i=0;i<s-1;i++){
            que.offer(que.poll());

        }

        
    }
    
    public int pop() {
        return que.poll();
        
    }
    
    public int top() {
        return que.peek();
        
    }
    
    public boolean empty() {
        return que.isEmpty();
        
    }
}

