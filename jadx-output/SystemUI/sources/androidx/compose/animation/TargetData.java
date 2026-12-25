package androidx.compose.animation;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TargetData {
    private final MutableState currentMfrOffset$delegate;
    private final MutableState initialMfrOffset$delegate;
    private final MutableState size$delegate;
    private final MutableState targetStructuralOffset$delegate;

    public TargetData(long j, long j2, long j3) {
        this.size$delegate = SnapshotStateKt.mutableStateOf(Size.m2871boximpl(j), SnapshotStateKt.structuralEqualityPolicy());
        this.initialMfrOffset$delegate = SnapshotStateKt.mutableStateOf(Offset.m2828boximpl(j2), SnapshotStateKt.structuralEqualityPolicy());
        this.targetStructuralOffset$delegate = SnapshotStateKt.mutableStateOf(Offset.m2828boximpl(j3), SnapshotStateKt.structuralEqualityPolicy());
        this.currentMfrOffset$delegate = SnapshotStateKt.mutableStateOf(Offset.m2828boximpl(j2), SnapshotStateKt.structuralEqualityPolicy());
    }

    /* renamed from: getCurrentMfrOffset-F1C5BW0, reason: not valid java name */
    public final long m80getCurrentMfrOffsetF1C5BW0() {
        return ((Offset) this.currentMfrOffset$delegate.getValue()).packedValue;
    }

    /* renamed from: getInitialMfrOffset-F1C5BW0, reason: not valid java name */
    public final long m81getInitialMfrOffsetF1C5BW0() {
        return ((Offset) this.initialMfrOffset$delegate.getValue()).packedValue;
    }

    /* renamed from: getSize-NH-jbRc, reason: not valid java name */
    public final long m82getSizeNHjbRc() {
        return ((Size) this.size$delegate.getValue()).packedValue;
    }

    /* renamed from: getTargetStructuralOffset-F1C5BW0, reason: not valid java name */
    public final long m83getTargetStructuralOffsetF1C5BW0() {
        return ((Offset) this.targetStructuralOffset$delegate.getValue()).packedValue;
    }

    /* renamed from: setCurrentMfrOffset-k-4lQ0M, reason: not valid java name */
    public final void m84setCurrentMfrOffsetk4lQ0M(long j) {
        this.currentMfrOffset$delegate.setValue(Offset.m2828boximpl(j));
    }

    /* renamed from: setInitialMfrOffset-k-4lQ0M, reason: not valid java name */
    public final void m85setInitialMfrOffsetk4lQ0M(long j) {
        this.initialMfrOffset$delegate.setValue(Offset.m2828boximpl(j));
    }

    /* renamed from: setSize-uvyYCjk, reason: not valid java name */
    public final void m86setSizeuvyYCjk(long j) {
        this.size$delegate.setValue(Size.m2871boximpl(j));
    }

    /* renamed from: setTargetStructuralOffset-k-4lQ0M, reason: not valid java name */
    public final void m87setTargetStructuralOffsetk4lQ0M(long j) {
        this.targetStructuralOffset$delegate.setValue(Offset.m2828boximpl(j));
    }
}
