import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class CourseSchedule {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> next = new ArrayList<>(numCourses);
        int[] indegree = new int[numCourses];
        for (int i = 0; i < numCourses; i++) {
            next.add(new ArrayList<>());
        }
        for (int[] pair : prerequisites) {
            int course = pair[0];
            int prerequisite = pair[1];
            next.get(prerequisite).add(course);
            indegree[course]++;
        }

        Queue<Integer> available = new ArrayDeque<>();
        for (int course = 0; course < numCourses; course++) {
            if (indegree[course] == 0) {
                available.add(course);
            }
        }

        int finished = 0;
        while (!available.isEmpty()) {
            int course = available.remove();
            finished++;
            for (int dependent : next.get(course)) {
                if (--indegree[dependent] == 0) {
                    available.add(dependent);
                }
            }
        }
        return finished == numCourses;
    }
}
