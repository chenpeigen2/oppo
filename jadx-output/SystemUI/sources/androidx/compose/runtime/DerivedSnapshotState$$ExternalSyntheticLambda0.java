package androidx.compose.runtime;

import androidx.collection.MutableObjectIntMap;
import androidx.compose.runtime.internal.IntRef;
import androidx.compose.runtime.snapshots.StateObject;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class DerivedSnapshotState$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ DerivedSnapshotState f$0;
    public /* synthetic */ IntRef f$1;
    public /* synthetic */ MutableObjectIntMap f$2;
    public /* synthetic */ int f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        DerivedSnapshotState derivedSnapshotState = this.f$0;
        IntRef intRef = this.f$1;
        MutableObjectIntMap mutableObjectIntMap = this.f$2;
        int i = this.f$3;
        if (obj == derivedSnapshotState) {
            Path$$ExternalSyntheticBUOutline0.m$1("A derived state calculation cannot read itself");
            return null;
        }
        if (obj instanceof StateObject) {
            int element = intRef.getElement() - i;
            int iFindKeyIndex = mutableObjectIntMap.findKeyIndex(obj);
            mutableObjectIntMap.set(Math.min(element, iFindKeyIndex >= 0 ? mutableObjectIntMap.values[iFindKeyIndex] : Integer.MAX_VALUE), obj);
        }
        return Unit.INSTANCE;
    }
}
