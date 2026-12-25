package com.oplus.glcomponent.utils;

import java.util.ArrayDeque;
import java.util.Queue;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class IdPool {
    public static final IdPool INSTANCE = new IdPool();
    private static final Queue<int[]> IdList = new ArrayDeque();
    private static final int POOL_LIMIT = 1024;

    private IdPool() {
    }

    public static final synchronized int[] getBufferId() {
        int[] iArrRemove;
        try {
            Queue<int[]> queue = IdList;
            iArrRemove = queue.isEmpty() ? new int[1] : queue.remove();
            iArrRemove[0] = -1;
        } catch (Throwable th) {
            throw th;
        }
        return iArrRemove;
    }

    public static /* synthetic */ void getBufferId$annotations() {
    }

    public static final synchronized int[] getTextureId() {
        int[] iArrRemove;
        try {
            Queue<int[]> queue = IdList;
            iArrRemove = queue.isEmpty() ? new int[1] : queue.remove();
            iArrRemove[0] = 0;
        } catch (Throwable th) {
            throw th;
        }
        return iArrRemove;
    }

    public static /* synthetic */ void getTextureId$annotations() {
    }

    public static final synchronized void recycleId(int[] iArr) {
        if (iArr == null) {
            return;
        }
        if (iArr.length != 1) {
            return;
        }
        Queue<int[]> queue = IdList;
        if (queue.size() >= 1024) {
            return;
        }
        queue.offer(iArr);
    }

    public final synchronized void clean() {
        IdList.clear();
    }

    public final synchronized int[] getStateId() {
        int[] iArrRemove;
        try {
            Queue<int[]> queue = IdList;
            iArrRemove = queue.isEmpty() ? new int[1] : queue.remove();
            iArrRemove[0] = -1;
        } catch (Throwable th) {
            throw th;
        }
        return iArrRemove;
    }
}
