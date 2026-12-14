import java.util.concurrent.*;

class SumTask extends RecursiveTask<Integer> {

    int start, end;

    SumTask(int start, int end) {
        this.start = start;
        this.end = end;
    }

    protected Integer compute() {

        if (end - start <= 2) {

            int sum = 0;

            for (int i = start; i <= end; i++) {
                sum += i;
            }

            return sum;
        }

        int mid = (start + end) / 2;

        SumTask left = new SumTask(start, mid);
        SumTask right = new SumTask(mid + 1, end);

        left.fork();

        int rightResult = right.compute();

        int leftResult = left.join();

        return leftResult + rightResult;
    }
}

class Main {
    public static void main(String[] args) {

        ForkJoinPool pool = new ForkJoinPool();

        SumTask task = new SumTask(1, 10);

        int result = pool.invoke(task);

        System.out.println("Sum: " + result);

        pool.shutdown();
    }
}
