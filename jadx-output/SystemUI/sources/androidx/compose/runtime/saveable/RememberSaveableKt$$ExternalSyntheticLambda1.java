package androidx.compose.runtime.saveable;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.snapshots.SnapshotMutableState;
import kotlin.jvm.functions.Function1;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class RememberSaveableKt$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ Saver f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Saver saver = this.f$0;
        MutableState mutableState = (MutableState) obj;
        Object objRestore = null;
        if (!(mutableState instanceof SnapshotMutableState)) {
            Path$$ExternalSyntheticBUOutline0.m("Failed requirement.");
            return null;
        }
        SnapshotMutableState snapshotMutableState = (SnapshotMutableState) mutableState;
        if (snapshotMutableState.getValue() != null) {
            Object value = snapshotMutableState.getValue();
            value.getClass();
            objRestore = saver.restore(value);
        }
        return SnapshotStateKt.mutableStateOf(objRestore, snapshotMutableState.getPolicy());
    }
}
