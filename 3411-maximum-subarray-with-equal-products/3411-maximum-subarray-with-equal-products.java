class Solution {
    public int maxLength(int[] nums) {
        int ans = 0;
        int n = nums.length;
        for(int i = 0; i < n; i++)
        {
            int p = 1;
            int l = 1;
            int g = 0;
            for(int j = i; j < n; j++)
            {
                p *= nums[j];
                g = gcd(g, nums[j]);
                l = lcm(l, nums[j]);
                if(p == g * l)
                {
                    ans = Math.max(ans, j - i + 1);
                }
            }
        }
        return ans;
    }

    private int gcd(int a, int b)
    {
        while(b != 0)
        {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    private int lcm(int a, int b)
    {
        if(a == 0 || b == 0)    return 0;
        return Math.abs(a / gcd(a, b) * b);
    }
}