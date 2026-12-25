package androidx.compose.runtime;

import androidx.compose.runtime.snapshots.Snapshot;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.channels.SendChannel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class SnapshotFlowManagerImpl {
    private final Object lock = new Object();

    public abstract void clearWatchSet$runtime(SendChannel sendChannel);

    public abstract void commitSubscriptionChanges$runtime();

    public abstract void dispose$runtime();

    public final Object getLock() {
        return this.lock;
    }

    public abstract Function1 readObserverFor$runtime(SendChannel sendChannel);

    public final void reportSnapshotFlowCancellation$runtime(SendChannel sendChannel) {
        clearWatchSet$runtime(sendChannel);
        commitSubscriptionChanges$runtime();
    }

    public final <T> T runAndWatch$runtime(SendChannel sendChannel, Function0 function0) {
        Snapshot snapshotTakeSnapshot = Snapshot.Companion.takeSnapshot(readObserverFor$runtime(sendChannel));
        clearWatchSet$runtime(sendChannel);
        try {
            Snapshot snapshotMakeCurrent = snapshotTakeSnapshot.makeCurrent();
            try {
                T t = (T) function0.invoke();
                snapshotTakeSnapshot.dispose();
                commitSubscriptionChanges$runtime();
                return t;
            } finally {
                snapshotTakeSnapshot.restoreCurrent(snapshotMakeCurrent);
            }
        } catch (Throwable th) {
            snapshotTakeSnapshot.dispose();
            throw th;
        }
    }

    public abstract void watch$runtime(SendChannel sendChannel, Object obj);
}
