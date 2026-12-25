package com.android.systemui.broadcast;

import android.content.BroadcastReceiver;
import android.util.IndentingPrintWriter;
import android.util.SparseSetArray;
import com.android.systemui.Dumpable;
import com.android.systemui.broadcast.logging.BroadcastDispatcherLogger;
import java.io.PrintWriter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PendingRemovalStore implements Dumpable {
    private final BroadcastDispatcherLogger logger;
    private final SparseSetArray<BroadcastReceiver> pendingRemoval = new SparseSetArray<>();

    public PendingRemovalStore(BroadcastDispatcherLogger broadcastDispatcherLogger) {
        this.logger = broadcastDispatcherLogger;
    }

    public final void clearPendingRemoval(BroadcastReceiver broadcastReceiver, int i) {
        synchronized (this.pendingRemoval) {
            this.pendingRemoval.remove(i, broadcastReceiver);
        }
        this.logger.logClearedAfterRemoval(i, broadcastReceiver);
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        synchronized (this.pendingRemoval) {
            try {
                if (printWriter instanceof IndentingPrintWriter) {
                    ((IndentingPrintWriter) printWriter).increaseIndent();
                }
                int size = this.pendingRemoval.size();
                for (int i = 0; i < size; i++) {
                    int iKeyAt = this.pendingRemoval.keyAt(i);
                    printWriter.print(iKeyAt);
                    printWriter.print("->");
                    printWriter.println(this.pendingRemoval.get(iKeyAt));
                }
                if (printWriter instanceof IndentingPrintWriter) {
                    ((IndentingPrintWriter) printWriter).decreaseIndent();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean isPendingRemoval(android.content.BroadcastReceiver r3, int r4) {
        /*
            r2 = this;
            android.util.SparseSetArray<android.content.BroadcastReceiver> r0 = r2.pendingRemoval
            monitor-enter(r0)
            android.util.SparseSetArray<android.content.BroadcastReceiver> r1 = r2.pendingRemoval     // Catch: java.lang.Throwable -> L17
            boolean r4 = r1.contains(r4, r3)     // Catch: java.lang.Throwable -> L17
            if (r4 != 0) goto L19
            android.util.SparseSetArray<android.content.BroadcastReceiver> r2 = r2.pendingRemoval     // Catch: java.lang.Throwable -> L17
            r4 = -1
            boolean r2 = r2.contains(r4, r3)     // Catch: java.lang.Throwable -> L17
            if (r2 == 0) goto L15
            goto L19
        L15:
            r2 = 0
            goto L1a
        L17:
            r2 = move-exception
            goto L1c
        L19:
            r2 = 1
        L1a:
            monitor-exit(r0)
            return r2
        L1c:
            monitor-exit(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.broadcast.PendingRemovalStore.isPendingRemoval(android.content.BroadcastReceiver, int):boolean");
    }

    public final void tagForRemoval(BroadcastReceiver broadcastReceiver, int i) {
        this.logger.logTagForRemoval(i, broadcastReceiver);
        synchronized (this.pendingRemoval) {
            this.pendingRemoval.add(i, broadcastReceiver);
        }
    }
}
