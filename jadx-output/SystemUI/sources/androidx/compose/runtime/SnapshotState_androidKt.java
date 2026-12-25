package androidx.compose.runtime;

import androidx.compose.runtime.snapshots.SnapshotMutableState;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class SnapshotState_androidKt {
    public static final <T> SnapshotMutableState createSnapshotMutableState(T t, SnapshotMutationPolicy snapshotMutationPolicy) {
        return new ParcelableSnapshotMutableState(t, snapshotMutationPolicy);
    }
}
