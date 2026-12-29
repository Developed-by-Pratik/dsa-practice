package Leetcode.arrays;

public class FirstBadVersion {
    private final VersionControl versionControl;

    public FirstBadVersion(int firstBadVersion) {
        versionControl = new VersionControl(firstBadVersion);
    }

    // Finds the first bad version in the sorted range [1, n].
    public int firstBadVersion(int n) {
        int left = 1;
        int right = n;
        int firstBadIndex = n;

        while (left <= right) {
            int middle = left + (right - left) / 2;

            if (versionControl.isBadVersion(middle)) {
                firstBadIndex = middle;
                right = middle - 1;
            } else {
                left = middle + 1;
            }
        }

        return firstBadIndex;
    }

    public static void main(String[] args) {
        FirstBadVersion solution = new FirstBadVersion(4);

        System.out.println("First bad version: "
                + solution.firstBadVersion(5));
    }

    static class VersionControl {
        private final int firstBadVersion;

        public VersionControl() {
            this(1);
        }

        public VersionControl(int firstBadVersion) {
            this.firstBadVersion = firstBadVersion;
        }

        // Versions before this position are valid; this position and later are bad.
        public boolean isBadVersion(int version) {
            return version >= firstBadVersion;
        }
    }
}
