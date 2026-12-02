// class Solution{
//     public int[] nextGreaterElement(int[] nums1, int[] nums2) {
//         Deque<Integer> stack=new ArrayDeque<>();
//         HashMap<Integer,Integer> map=new HashMap<>();
//         for(int i=0;i<nums2.length;i++){
//             while(!stack.isEmpty() && nums2[i]>nums2[stack.peek()]){ 
//                 int value=nums2[stack.pop()];
//                 map.put(value,nums2[i]);
//             }
//             stack.push(i);
//         }
//             while(!stack.isEmpty()){
//                 map.put(nums2[stack.pop()],-1);
//             }
        
//             int[] ans=new int[nums1.length];
//             for(int i=0;i<nums1.length;i++){
//                 ans[i]=map.get(nums1[i]);
//             }
        
//         return ans;

//     }
// }


class Solution{
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int n=nums2.length;
        Deque<Integer> st=new ArrayDeque<>();
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=n-1;i>=0;i--){
            while(!st.isEmpty() && st.peek()<=nums2[i]){
                st.pop();
            }
            if(st.isEmpty()){
                map.put(nums2[i],-1);
            }else{
                map.put(nums2[i],st.peek());
            }
        
        st.push(nums2[i]);
        }
        int[] ans=new int[nums1.length];
        for(int i=0;i<nums1.length;i++){
            ans[i]=map.get(nums1[i]);
        }
        return ans;

    }
}
