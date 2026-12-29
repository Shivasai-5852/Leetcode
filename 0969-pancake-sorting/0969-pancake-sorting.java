class Solution {
    public List<Integer> pancakeSort(int[] arr) {
        List<Integer> res = new ArrayList<>();
        int n = arr.length;
        for(int size = n; size > 1; size--)
        {
            int maxIndex = 0;
            for(int i = 1; i < size; i++)
            {
                if(arr[i] > arr[maxIndex])
                {
                    maxIndex = i;
                }
            }
            if(maxIndex == size - 1)
            {
                continue;
            }
            if(maxIndex != 0)
            {
                flip(arr, maxIndex);
                res.add(maxIndex + 1);
            }
            flip(arr, size -1);
            res.add(size);
        }
        return res;
    }
    private void flip(int[] arr, int k)
    {
        int left = 0;
        int right = k;
        while(left < right){
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
    }
}