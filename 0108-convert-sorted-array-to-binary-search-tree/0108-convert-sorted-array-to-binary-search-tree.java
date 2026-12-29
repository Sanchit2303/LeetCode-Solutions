class Solution {
    public TreeNode sortedArrayToBST(int[] nums) {
        return BuildBST(nums, 0, nums.length-1);
    }

    public TreeNode BuildBST(int arr[], int si, int ei) {
        if(si > ei) {
            return null;
        }

        int mid = si + (ei-si)/2;

        TreeNode root = new TreeNode(arr[mid]);

        root.left = BuildBST(arr, si, mid-1);
        root.right = BuildBST(arr, mid+1, ei);

        return root;
    }
}