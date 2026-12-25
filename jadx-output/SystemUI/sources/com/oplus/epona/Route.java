package com.oplus.epona;

import com.oplus.epona.internal.RealCall;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class Route {
    public ExecutorService mExecutorService;
    public ArrayDeque mReadyAsyncCalls;
    public ArrayDeque mRunningAsyncCalls;

    public final void finished(RealCall.AsyncCall asyncCall, boolean z) {
        synchronized (this) {
            try {
                this.mRunningAsyncCalls.remove(asyncCall);
                if (!z) {
                    this.mReadyAsyncCalls.add(asyncCall);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this) {
            if (this.mRunningAsyncCalls.size() >= 64) {
                return;
            }
            if (this.mReadyAsyncCalls.isEmpty()) {
                return;
            }
            Iterator it = this.mReadyAsyncCalls.iterator();
            while (it.hasNext()) {
                RealCall.AsyncCall asyncCall2 = (RealCall.AsyncCall) it.next();
                this.mRunningAsyncCalls.add(asyncCall2);
                this.mExecutorService.execute(asyncCall2);
                this.mReadyAsyncCalls.remove(asyncCall2);
                if (this.mRunningAsyncCalls.size() >= 64) {
                    return;
                }
            }
        }
    }
}
