package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotMutationPolicy;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface SnapshotMutableState extends MutableState {
    @Override // androidx.compose.runtime.MutableState
    /* synthetic */ Function1 component2();

    SnapshotMutationPolicy getPolicy();

    @Override // androidx.compose.runtime.MutableState, androidx.compose.runtime.State
    /* synthetic */ Object getValue();

    @Override // androidx.compose.runtime.MutableState
    /* synthetic */ void setValue(Object obj);
}
