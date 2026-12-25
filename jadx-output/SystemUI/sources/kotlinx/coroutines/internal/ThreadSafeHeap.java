package kotlinx.coroutines.internal;

import java.util.Arrays;
import kotlin.jvm.functions.Function1;
import kotlinx.atomicfu.AtomicFU;
import kotlinx.atomicfu.AtomicInt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class ThreadSafeHeap {
    private final AtomicInt _size = AtomicFU.atomic(0);
    private ThreadSafeHeapNode[] a;

    private final void setSize(int i) {
        this._size.setValue(i);
    }

    public final void addImpl(ThreadSafeHeapNode threadSafeHeapNode) {
        threadSafeHeapNode.setHeap(this);
        ThreadSafeHeapNode[] threadSafeHeapNodeArr = this.a;
        if (threadSafeHeapNodeArr == null) {
            threadSafeHeapNodeArr = new ThreadSafeHeapNode[4];
            this.a = threadSafeHeapNodeArr;
        } else if (getSize() >= threadSafeHeapNodeArr.length) {
            threadSafeHeapNodeArr = (ThreadSafeHeapNode[]) Arrays.copyOf(threadSafeHeapNodeArr, getSize() * 2);
            this.a = threadSafeHeapNodeArr;
        }
        int size = getSize();
        setSize(size + 1);
        threadSafeHeapNodeArr[size] = threadSafeHeapNode;
        threadSafeHeapNode.setIndex(size);
        siftUpFrom(size);
    }

    public final void addLast(ThreadSafeHeapNode threadSafeHeapNode) {
        synchronized (this) {
            addImpl(threadSafeHeapNode);
        }
    }

    public final boolean addLastIf(ThreadSafeHeapNode threadSafeHeapNode, Function1 function1) {
        boolean z;
        synchronized (this) {
            if (((Boolean) function1.invoke(firstImpl())).booleanValue()) {
                addImpl(threadSafeHeapNode);
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }

    public final ThreadSafeHeapNode find(Function1 function1) {
        ThreadSafeHeapNode threadSafeHeapNode;
        synchronized (this) {
            try {
                int size = getSize();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        break;
                    }
                    ThreadSafeHeapNode[] threadSafeHeapNodeArr = this.a;
                    threadSafeHeapNode = threadSafeHeapNodeArr != null ? threadSafeHeapNodeArr[i] : null;
                    threadSafeHeapNode.getClass();
                    if (((Boolean) function1.invoke(threadSafeHeapNode)).booleanValue()) {
                        break;
                    }
                    i++;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return threadSafeHeapNode;
    }

    public final ThreadSafeHeapNode firstImpl() {
        ThreadSafeHeapNode[] threadSafeHeapNodeArr = this.a;
        if (threadSafeHeapNodeArr != null) {
            return threadSafeHeapNodeArr[0];
        }
        return null;
    }

    public final int getSize() {
        return this._size.getValue();
    }

    public final ThreadSafeHeapNode peek() {
        ThreadSafeHeapNode threadSafeHeapNodeFirstImpl;
        synchronized (this) {
            threadSafeHeapNodeFirstImpl = firstImpl();
        }
        return threadSafeHeapNodeFirstImpl;
    }

    public final boolean remove(ThreadSafeHeapNode threadSafeHeapNode) {
        boolean z;
        synchronized (this) {
            if (threadSafeHeapNode.getHeap() == null) {
                z = false;
            } else {
                removeAtImpl(threadSafeHeapNode.getIndex());
                z = true;
            }
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlinx.coroutines.internal.ThreadSafeHeapNode removeAtImpl(int r8) {
        /*
            r7 = this;
            kotlinx.coroutines.internal.ThreadSafeHeapNode[] r0 = r7.a
            r0.getClass()
            int r1 = r7.getSize()
            r2 = -1
            int r1 = r1 + r2
            r7.setSize(r1)
            int r1 = r7.getSize()
            if (r8 >= r1) goto L7e
            int r1 = r7.getSize()
            r7.swap(r8, r1)
            int r1 = r8 + (-1)
            int r1 = r1 / 2
            if (r8 <= 0) goto L3a
            r3 = r0[r8]
            r3.getClass()
            java.lang.Comparable r3 = (java.lang.Comparable) r3
            r4 = r0[r1]
            r4.getClass()
            int r3 = r3.compareTo(r4)
            if (r3 >= 0) goto L3a
            r7.swap(r8, r1)
            r7.siftUpFrom(r1)
            goto L7e
        L3a:
            int r1 = r8 * 2
            int r3 = r1 + 1
            int r4 = r7.getSize()
            if (r3 < r4) goto L45
            goto L7e
        L45:
            kotlinx.coroutines.internal.ThreadSafeHeapNode[] r4 = r7.a
            r4.getClass()
            int r1 = r1 + 2
            int r5 = r7.getSize()
            if (r1 >= r5) goto L65
            r5 = r4[r1]
            r5.getClass()
            java.lang.Comparable r5 = (java.lang.Comparable) r5
            r6 = r4[r3]
            r6.getClass()
            int r5 = r5.compareTo(r6)
            if (r5 >= 0) goto L65
            goto L66
        L65:
            r1 = r3
        L66:
            r3 = r4[r8]
            r3.getClass()
            java.lang.Comparable r3 = (java.lang.Comparable) r3
            r4 = r4[r1]
            r4.getClass()
            int r3 = r3.compareTo(r4)
            if (r3 > 0) goto L79
            goto L7e
        L79:
            r7.swap(r8, r1)
            r8 = r1
            goto L3a
        L7e:
            int r8 = r7.getSize()
            r8 = r0[r8]
            r8.getClass()
            r1 = 0
            r8.setHeap(r1)
            r8.setIndex(r2)
            int r7 = r7.getSize()
            r0[r7] = r1
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.internal.ThreadSafeHeap.removeAtImpl(int):kotlinx.coroutines.internal.ThreadSafeHeapNode");
    }

    public final ThreadSafeHeapNode removeFirstIf(Function1 function1) {
        synchronized (this) {
            ThreadSafeHeapNode threadSafeHeapNodeFirstImpl = firstImpl();
            if (threadSafeHeapNodeFirstImpl == null) {
                return null;
            }
            return ((Boolean) function1.invoke(threadSafeHeapNodeFirstImpl)).booleanValue() ? removeAtImpl(0) : null;
        }
    }

    public final ThreadSafeHeapNode removeFirstOrNull() {
        ThreadSafeHeapNode threadSafeHeapNodeRemoveAtImpl;
        synchronized (this) {
            threadSafeHeapNodeRemoveAtImpl = getSize() > 0 ? removeAtImpl(0) : null;
        }
        return threadSafeHeapNodeRemoveAtImpl;
    }

    public final void siftUpFrom(int i) {
        while (i > 0) {
            ThreadSafeHeapNode[] threadSafeHeapNodeArr = this.a;
            threadSafeHeapNodeArr.getClass();
            int i2 = (i - 1) / 2;
            ThreadSafeHeapNode threadSafeHeapNode = threadSafeHeapNodeArr[i2];
            threadSafeHeapNode.getClass();
            ThreadSafeHeapNode threadSafeHeapNode2 = threadSafeHeapNodeArr[i];
            threadSafeHeapNode2.getClass();
            if (((Comparable) threadSafeHeapNode).compareTo(threadSafeHeapNode2) <= 0) {
                return;
            }
            swap(i, i2);
            i = i2;
        }
    }

    public final void swap(int i, int i2) {
        ThreadSafeHeapNode[] threadSafeHeapNodeArr = this.a;
        threadSafeHeapNodeArr.getClass();
        ThreadSafeHeapNode threadSafeHeapNode = threadSafeHeapNodeArr[i2];
        threadSafeHeapNode.getClass();
        ThreadSafeHeapNode threadSafeHeapNode2 = threadSafeHeapNodeArr[i];
        threadSafeHeapNode2.getClass();
        threadSafeHeapNodeArr[i] = threadSafeHeapNode;
        threadSafeHeapNodeArr[i2] = threadSafeHeapNode2;
        threadSafeHeapNode.setIndex(i);
        threadSafeHeapNode2.setIndex(i2);
    }
}
