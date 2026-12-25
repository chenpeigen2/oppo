package androidx.compose.runtime.saveable;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.snapshots.SnapshotMutableState;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class RememberSaveableKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ Saver f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Saver saver = this.f$0;
        SaverScope saverScope = (SaverScope) obj;
        MutableState mutableState = (MutableState) obj2;
        if (!(mutableState instanceof SnapshotMutableState)) {
            Path$$ExternalSyntheticBUOutline0.m("If you use a custom MutableState implementation you have to write a custom Saver and pass it as a saver param to rememberSaveable()");
            return null;
        }
        SnapshotMutableState snapshotMutableState = (SnapshotMutableState) mutableState;
        Object objSave = saver.save(saverScope, snapshotMutableState.getValue());
        if (objSave != null) {
            return SnapshotStateKt.mutableStateOf(objSave, snapshotMutableState.getPolicy());
        }
        return null;
    }
}
