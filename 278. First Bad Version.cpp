// The API isBadVersion is defined for you.
// bool isBadVersion(int version);

int firstBadVersion(int n) {
    if(isBadVersion(1)) return 1;
    if(isBadVersion(n) && !isBadVersion(n-1)) return n;
    int left = 1, right = n;
    int ans = -1;
    while(left < right){
        int mid = left + (right - left)/2;

        if(!isBadVersion(mid)){
            left = mid + 1;
        }
        else{
            right = mid;
        }
        ans = mid;
    }
    return left;
}