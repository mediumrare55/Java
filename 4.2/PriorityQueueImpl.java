import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PriorityQueueImpl implements PriorityQueue<Integer> {
    private static final int MAX_OPS = 100_000;

    private final List<int[]> items = new ArrayList<>();
    private final int[] posByOp = new int[MAX_OPS + 1];
    private int opCount = 0;
    private long lastOp = 0;

    public PriorityQueueImpl() {
        Arrays.fill(posByOp, -1);
    }

    @Override
    public void enqueue(Integer value) {
        opCount++;
        items.add(new int[]{value, opCount});
        posByOp[opCount] = items.size() - 1;
        siftUp(items.size() - 1);
    }

    @Override
    public Integer dequeueMax() {
        if (items.isEmpty()) {
            return null;
        }
        int[] root = items.get(0);
        lastOp = root[1];
        posByOp[root[1]] = -1;
        int[] tail = items.remove(items.size() - 1);
        if (!items.isEmpty()) {
            items.set(0, tail);
            posByOp[tail[1]] = 0;
            siftDown(0);
        }
        return root[0];
    }

    @Override
    public void increment(long operation, Integer addition) {
        int pos = posByOp[(int) operation];
        if (pos == -1) {
            return;
        }
        items.get(pos)[0] += addition;
        if (addition >= 0) {
            siftUp(pos);
        } else {
            siftDown(pos);
        }
    }

    public long getLastOperation() {
        return lastOp;
    }

    private void siftUp(int i) {
        while (i > 0) {
            int par = (i - 1) / 2;
            if (items.get(par)[0] >= items.get(i)[0]) {
                break;
            }
            swapItems(i, par);
            i = par;
        }
    }

    private void siftDown(int i) {
        int n = items.size();
        while (true) {
            int l = 2 * i + 1;
            int r = 2 * i + 2;
            int best = i;
            if (l < n && items.get(l)[0] > items.get(best)[0]) {
                best = l;
            }
            if (r < n && items.get(r)[0] > items.get(best)[0]) {
                best = r;
            }
            if (best == i) {
                break;
            }
            swapItems(i, best);
            i = best;
        }
    }

    private void swapItems(int i, int j) {
        int[] a = items.get(i);
        int[] b = items.get(j);
        items.set(i, b);
        items.set(j, a);
        posByOp[b[1]] = i;
        posByOp[a[1]] = j;
    }
}
