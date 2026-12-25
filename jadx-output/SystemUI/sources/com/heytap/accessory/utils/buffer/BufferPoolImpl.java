package com.heytap.accessory.utils.buffer;

import android.util.Log;
import android.util.SparseArray;
import com.oplus.ocs.icdf.utils.a$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;
import java.util.LinkedList;
import java.util.TreeMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class BufferPoolImpl {
    public static final TreeMap b = new TreeMap();
    public static final SparseArray c = new SparseArray();
    public static final Object d = new Object();
    public static int e;
    public static int f;
    public static int g;
    public static int h;
    public static int i;
    public static boolean j;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Chunk {
        public static int f;
        public int a;
        public LinkedList b;
        public int c;
        public int d;
        public int e;

        public static void onObtained(Chunk chunk) {
            synchronized (chunk) {
                chunk.c++;
            }
            f++;
        }

        public final float h() {
            float f2;
            synchronized (BufferPoolImpl.d) {
                f2 = (this.c / f) * BufferPoolImpl.e;
            }
            return f2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008e A[Catch: all -> 0x0028, TryCatch #0 {all -> 0x0028, blocks: (B:4:0x0005, B:6:0x0009, B:52:0x00cc, B:15:0x0042, B:22:0x0051, B:28:0x0068, B:40:0x009b, B:43:0x00a0, B:31:0x0077, B:25:0x0061, B:32:0x007c, B:35:0x008e, B:45:0x00a9, B:47:0x00b6, B:48:0x00ba, B:50:0x00c3, B:11:0x002f, B:14:0x003e), top: B:56:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00cb A[PHI: r2
  0x00cb: PHI (r2v3 com.heytap.accessory.utils.buffer.Buffer) = (r2v2 com.heytap.accessory.utils.buffer.Buffer), (r2v4 com.heytap.accessory.utils.buffer.Buffer) binds: [B:16:0x0046, B:44:0x00a7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a7 A[ADDED_TO_REGION, EDGE_INSN: B:60:0x00a7->B:44:0x00a7 BREAK  A[LOOP:0: B:18:0x004a->B:43:0x00a0], REMOVE, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.heytap.accessory.utils.buffer.Buffer a(int r7, boolean r8) {
        /*
            java.lang.String r0 = "Buffer '"
            java.lang.Object r1 = com.heytap.accessory.utils.buffer.BufferPoolImpl.d
            monitor-enter(r1)
            int r2 = com.heytap.accessory.utils.buffer.BufferPoolImpl.f     // Catch: java.lang.Throwable -> L28
            if (r7 <= r2) goto L2b
            java.lang.String r8 = "BufferPoolImpl"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L28
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L28
            r2.append(r7)     // Catch: java.lang.Throwable -> L28
            java.lang.String r0 = "' is not matching with the pool sizes! creating new..."
            r2.append(r0)     // Catch: java.lang.Throwable -> L28
            java.lang.String r0 = r2.toString()     // Catch: java.lang.Throwable -> L28
            android.util.Log.w(r8, r0)     // Catch: java.lang.Throwable -> L28
            com.heytap.accessory.utils.buffer.Buffer r8 = new com.heytap.accessory.utils.buffer.Buffer     // Catch: java.lang.Throwable -> L28
            byte[] r0 = new byte[r7]     // Catch: java.lang.Throwable -> L28
            r8.<init>(r0, r7)     // Catch: java.lang.Throwable -> L28
            goto Lcc
        L28:
            r7 = move-exception
            goto Lce
        L2b:
            if (r8 == 0) goto L2f
        L2d:
            r0 = r7
            goto L42
        L2f:
            java.util.TreeMap r0 = com.heytap.accessory.utils.buffer.BufferPoolImpl.b     // Catch: java.lang.Throwable -> L28
            java.lang.Integer r2 = java.lang.Integer.valueOf(r7)     // Catch: java.lang.Throwable -> L28
            java.lang.Object r0 = r0.ceilingKey(r2)     // Catch: java.lang.Throwable -> L28
            java.lang.Integer r0 = (java.lang.Integer) r0     // Catch: java.lang.Throwable -> L28
            if (r0 != 0) goto L3e
            goto L2d
        L3e:
            int r0 = r0.intValue()     // Catch: java.lang.Throwable -> L28
        L42:
            com.heytap.accessory.utils.buffer.Buffer r2 = a(r0, r7, r8)     // Catch: java.lang.Throwable -> L28
            if (r2 != 0) goto Lcb
            r3 = 1
            r4 = r0
        L4a:
            if (r2 != 0) goto La7
            r5 = 3
            if (r3 > r5) goto La7
            if (r8 == 0) goto L7c
            java.util.TreeMap r5 = com.heytap.accessory.utils.buffer.BufferPoolImpl.b     // Catch: java.lang.Throwable -> L28
            java.lang.Integer r6 = java.lang.Integer.valueOf(r7)     // Catch: java.lang.Throwable -> L28
            java.lang.Object r6 = r5.ceilingKey(r6)     // Catch: java.lang.Throwable -> L28
            java.lang.Integer r6 = (java.lang.Integer) r6     // Catch: java.lang.Throwable -> L28
            if (r6 != 0) goto L61
            r6 = r7
            goto L65
        L61:
            int r6 = r6.intValue()     // Catch: java.lang.Throwable -> L28
        L65:
            if (r7 != r6) goto L68
            goto L7c
        L68:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Throwable -> L28
            java.lang.Object r4 = r5.lowerKey(r4)     // Catch: java.lang.Throwable -> L28
            java.lang.Integer r4 = (java.lang.Integer) r4     // Catch: java.lang.Throwable -> L28
            if (r4 != 0) goto L77
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            goto L92
        L77:
            int r4 = r4.intValue()     // Catch: java.lang.Throwable -> L28
            goto L92
        L7c:
            java.util.TreeMap r5 = com.heytap.accessory.utils.buffer.BufferPoolImpl.b     // Catch: java.lang.Throwable -> L28
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Throwable -> L28
            java.lang.Object r4 = r5.higherKey(r4)     // Catch: java.lang.Throwable -> L28
            java.lang.Integer r4 = (java.lang.Integer) r4     // Catch: java.lang.Throwable -> L28
            if (r4 != 0) goto L8e
            r4 = 2147483647(0x7fffffff, float:NaN)
            goto L92
        L8e:
            int r4 = r4.intValue()     // Catch: java.lang.Throwable -> L28
        L92:
            r5 = 24
            if (r4 < r5) goto La7
            r5 = 66560(0x10400, float:9.327E-41)
            if (r4 > r5) goto La7
            int r5 = com.heytap.accessory.utils.buffer.BufferPoolImpl.f     // Catch: java.lang.Throwable -> L28
            if (r4 <= r5) goto La0
            goto La7
        La0:
            com.heytap.accessory.utils.buffer.Buffer r2 = a(r4, r7, r8)     // Catch: java.lang.Throwable -> L28
            int r3 = r3 + 1
            goto L4a
        La7:
            if (r2 != 0) goto Lcb
            com.heytap.accessory.utils.buffer.Buffer r8 = new com.heytap.accessory.utils.buffer.Buffer     // Catch: java.lang.Throwable -> L28
            byte[] r2 = new byte[r0]     // Catch: java.lang.Throwable -> L28
            r8.<init>(r2, r7)     // Catch: java.lang.Throwable -> L28
            com.heytap.accessory.utils.buffer.BufferPoolImpl$Chunk r7 = d(r0)     // Catch: java.lang.Throwable -> L28
            if (r7 == 0) goto Lba
            com.heytap.accessory.utils.buffer.BufferPoolImpl.Chunk.onObtained(r7)     // Catch: java.lang.Throwable -> L28
            goto Lcc
        Lba:
            b(r0)     // Catch: java.lang.Throwable -> L28
            com.heytap.accessory.utils.buffer.BufferPoolImpl$Chunk r7 = d(r0)     // Catch: java.lang.Throwable -> L28
            if (r7 == 0) goto Lcc
            com.heytap.accessory.utils.buffer.BufferPoolImpl$Chunk r7 = d(r0)     // Catch: java.lang.Throwable -> L28
            com.heytap.accessory.utils.buffer.BufferPoolImpl.Chunk.onObtained(r7)     // Catch: java.lang.Throwable -> L28
            goto Lcc
        Lcb:
            r8 = r2
        Lcc:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L28
            return r8
        Lce:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L28
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.accessory.utils.buffer.BufferPoolImpl.a(int, boolean):com.heytap.accessory.utils.buffer.Buffer");
    }

    public static void b(int i2) {
        synchronized (d) {
            try {
                if (i2 <= f) {
                    SparseArray sparseArray = c;
                    if (sparseArray.indexOfKey(i2) < 0) {
                        b.put(Integer.valueOf(i2), null);
                        Chunk chunk = new Chunk();
                        chunk.a = i2;
                        chunk.c = 0;
                        chunk.d = 0;
                        chunk.b = null;
                        chunk.e = 1;
                        VarHandle.storeStoreFence();
                        sparseArray.put(i2, chunk);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void c() {
        int i2;
        LinkedList linkedList;
        synchronized (d) {
            int i3 = i;
            int size = c.size();
            for (int i4 = 0; i4 < size; i4++) {
                Chunk chunk = (Chunk) c.valueAt(i4);
                if (chunk != null) {
                    float fH = chunk.h();
                    synchronized (chunk) {
                        i2 = chunk.a;
                    }
                    int i5 = (int) (fH / i2);
                    synchronized (chunk) {
                        linkedList = chunk.b;
                    }
                    int size2 = linkedList == null ? 0 : linkedList.size();
                    while (size2 > i5) {
                        if (linkedList != null) {
                            i -= ((byte[]) linkedList.removeLast()).length;
                            size2--;
                        }
                    }
                }
            }
            Log.w("BufferPoolImpl", "Pool Stabilized; Cache size reduced from  " + i3 + " -> " + i);
        }
    }

    public static Chunk d(int i2) {
        Chunk chunk;
        synchronized (d) {
            chunk = (Chunk) c.get(i2);
        }
        return chunk;
    }

    public static int getCurrentCacheSize() {
        int i2;
        if (!isInitialised()) {
            a$$ExternalSyntheticBUOutline0.m("Bufferpool not initialised!");
            return 0;
        }
        synchronized (d) {
            i2 = i;
        }
        return i2;
    }

    public static boolean isInitialised() {
        boolean z;
        synchronized (d) {
            z = j;
        }
        return z;
    }

    public static Buffer obtain(int i2) {
        if (isInitialised()) {
            return a(i2, false);
        }
        a$$ExternalSyntheticBUOutline0.m("Bufferpool not initialised!");
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.heytap.accessory.utils.buffer.Buffer a(int r5, int r6, boolean r7) {
        /*
            java.lang.Object r0 = com.heytap.accessory.utils.buffer.BufferPoolImpl.d
            monitor-enter(r0)
            com.heytap.accessory.utils.buffer.BufferPoolImpl$Chunk r1 = d(r5)     // Catch: java.lang.Throwable -> Lc
            r2 = 0
            if (r1 != 0) goto Le
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lc
            return r2
        Lc:
            r5 = move-exception
            goto L5d
        Le:
            monitor-enter(r1)     // Catch: java.lang.Throwable -> Lc
            java.util.LinkedList r3 = r1.b     // Catch: java.lang.Throwable -> L5a
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lc
            if (r3 == 0) goto L58
            boolean r4 = r3.isEmpty()     // Catch: java.lang.Throwable -> Lc
            if (r4 != 0) goto L58
            if (r7 == 0) goto L40
            if (r5 != r6) goto L2e
            java.lang.Object r5 = r3.getLast()     // Catch: java.lang.Throwable -> Lc
            byte[] r5 = (byte[]) r5     // Catch: java.lang.Throwable -> Lc
            int r5 = r5.length     // Catch: java.lang.Throwable -> Lc
            if (r5 != r6) goto L3e
            java.lang.Object r5 = r3.removeLast()     // Catch: java.lang.Throwable -> Lc
            byte[] r5 = (byte[]) r5     // Catch: java.lang.Throwable -> Lc
            goto L46
        L2e:
            java.lang.Object r5 = r3.getFirst()     // Catch: java.lang.Throwable -> Lc
            byte[] r5 = (byte[]) r5     // Catch: java.lang.Throwable -> Lc
            int r5 = r5.length     // Catch: java.lang.Throwable -> Lc
            if (r5 != r6) goto L3e
            java.lang.Object r5 = r3.removeFirst()     // Catch: java.lang.Throwable -> Lc
            byte[] r5 = (byte[]) r5     // Catch: java.lang.Throwable -> Lc
            goto L46
        L3e:
            r5 = r2
            goto L46
        L40:
            java.lang.Object r5 = r3.removeLast()     // Catch: java.lang.Throwable -> Lc
            byte[] r5 = (byte[]) r5     // Catch: java.lang.Throwable -> Lc
        L46:
            if (r5 == 0) goto L56
            int r7 = com.heytap.accessory.utils.buffer.BufferPoolImpl.i     // Catch: java.lang.Throwable -> Lc
            int r2 = r5.length     // Catch: java.lang.Throwable -> Lc
            int r7 = r7 - r2
            com.heytap.accessory.utils.buffer.BufferPoolImpl.i = r7     // Catch: java.lang.Throwable -> Lc
            com.heytap.accessory.utils.buffer.BufferPoolImpl.Chunk.onObtained(r1)     // Catch: java.lang.Throwable -> Lc
            com.heytap.accessory.utils.buffer.Buffer r2 = new com.heytap.accessory.utils.buffer.Buffer     // Catch: java.lang.Throwable -> Lc
            r2.<init>(r5, r6)     // Catch: java.lang.Throwable -> Lc
        L56:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lc
            return r2
        L58:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lc
            return r2
        L5a:
            r5 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L5a
            throw r5     // Catch: java.lang.Throwable -> Lc
        L5d:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lc
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.accessory.utils.buffer.BufferPoolImpl.a(int, int, boolean):com.heytap.accessory.utils.buffer.Buffer");
    }
}
