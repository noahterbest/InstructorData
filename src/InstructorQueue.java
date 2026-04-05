public class InstructorQueue {

    private Instructor[] queue;
    private int size;

    public InstructorQueue(int Capacity) {
        queue = new Instructor[Capacity];
        size = 0;
    }

    public void enqueue(Instructor instructor) {
        queue[size++] = instructor;
    }

    public void display() {
        for (int i = 0; i < size; i++) {
            System.out.println(queue[i]);
        }
    }

    private int partitionByCourses(int low, int high) {
        int pivot = queue[high].numCourses;
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (queue[j].numCourses > pivot) {
                i++;
                Instructor temp = queue[i];
                queue[i] = queue[j];
                queue[j] = temp;
            }
        }
        Instructor temp = queue[i + 1];
        queue[i + 1] = queue[high];
        queue[high] = temp;
        return i + 1;
    }

    private int partitionByLastName(int low, int high) {
        String pivot = queue[high].lastName;
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (queue[j].lastName.compareTo(pivot) > 0) {
                i++;
                Instructor temp = queue[i];
                queue[i] = queue[j];
                queue[j] = temp;
            }
        }
        Instructor temp = queue[i + 1];
        queue[i + 1] = queue[high];
        queue[high] = temp;
        return i + 1;
    }

    public void sortByCourses(int low, int high) {
        if (low < high) {
            int pi = partitionByCourses(low, high);
            sortByCourses(low, pi - 1);
            sortByCourses(pi + 1, high);
        }
    }

    public void sortByLastName(int low, int high) {
        if (low < high) {
            int pi = partitionByLastName(low, high);
            sortByLastName(low, pi - 1);
            sortByLastName(pi + 1, high);
        }
    }

}
