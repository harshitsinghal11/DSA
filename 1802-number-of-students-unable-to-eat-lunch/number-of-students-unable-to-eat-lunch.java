class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        int n = students.length;
        int student_0 = 0;
        
        for (int stu : students) {
            if (stu == 0) student_0++;
        }
        int student_1 = n - student_0;

        for (int sandwich : sandwiches) {
            if (sandwich == 0) {
                if (student_0 == 0) {
                    return student_1;
                }
                student_0--;
            } else {
                if (student_1 == 0) {
                    return student_0;
                }
                student_1--;
            }
        }
        return 0;
    }
}
