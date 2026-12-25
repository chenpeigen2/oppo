package androidx.compose.ui.platform;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.input.pointer.PointerKeyboardModifiers;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class LazyWindowInfo implements WindowInfo {
    private MutableState _containerSize;
    private final MutableState isWindowFocused$delegate = SnapshotStateKt.mutableStateOf(Boolean.FALSE, SnapshotStateKt.structuralEqualityPolicy());
    private Function0 onInitializeContainerSize;

    @Override // androidx.compose.ui.platform.WindowInfo
    /* renamed from: getContainerDpSize-MYxV2XQ, reason: not valid java name */
    public long mo4044getContainerDpSizeMYxV2XQ() {
        DerivedSize zero;
        if (this._containerSize == null) {
            Function0 function0 = this.onInitializeContainerSize;
            if (function0 == null || (zero = (DerivedSize) function0.invoke()) == null) {
                zero = DerivedSize.Companion.getZero();
            }
            this._containerSize = SnapshotStateKt.mutableStateOf(zero, SnapshotStateKt.structuralEqualityPolicy());
            this.onInitializeContainerSize = null;
        }
        MutableState mutableState = this._containerSize;
        mutableState.getClass();
        return ((DerivedSize) mutableState.getValue()).m4031getDpSizeMYxV2XQ();
    }

    @Override // androidx.compose.ui.platform.WindowInfo
    /* renamed from: getContainerSize-YbymL2g, reason: not valid java name */
    public long mo4045getContainerSizeYbymL2g() {
        DerivedSize zero;
        if (this._containerSize == null) {
            Function0 function0 = this.onInitializeContainerSize;
            if (function0 == null || (zero = (DerivedSize) function0.invoke()) == null) {
                zero = DerivedSize.Companion.getZero();
            }
            this._containerSize = SnapshotStateKt.mutableStateOf(zero, SnapshotStateKt.structuralEqualityPolicy());
            this.onInitializeContainerSize = null;
        }
        MutableState mutableState = this._containerSize;
        mutableState.getClass();
        return ((DerivedSize) mutableState.getValue()).m4032getPxSizeYbymL2g();
    }

    @Override // androidx.compose.ui.platform.WindowInfo
    /* renamed from: getKeyboardModifiers-k7X9c1A, reason: not valid java name */
    public int mo4046getKeyboardModifiersk7X9c1A() {
        return ((PointerKeyboardModifiers) WindowInfoImpl.Companion.getGlobalKeyboardModifiers$ui().getValue()).packedValue;
    }

    public final boolean isWindowFocused() {
        return ((Boolean) this.isWindowFocused$delegate.getValue()).booleanValue();
    }

    /* renamed from: setKeyboardModifiers-5xRPYO0, reason: not valid java name */
    public void m4047setKeyboardModifiers5xRPYO0(int i) {
        MutableState globalKeyboardModifiers$ui = WindowInfoImpl.Companion.getGlobalKeyboardModifiers$ui();
        PointerKeyboardModifiers pointerKeyboardModifiers = new PointerKeyboardModifiers();
        pointerKeyboardModifiers.packedValue = i;
        VarHandle.storeStoreFence();
        globalKeyboardModifiers$ui.setValue(pointerKeyboardModifiers);
    }

    public final void setOnInitializeContainerSize(Function0 function0) {
        if (this._containerSize == null) {
            this.onInitializeContainerSize = function0;
        }
    }

    public void setWindowFocused(boolean z) {
        this.isWindowFocused$delegate.setValue(Boolean.valueOf(z));
    }

    public final void updateContainerSizeIfObserved(Function0 function0) {
        MutableState mutableState = this._containerSize;
        if (mutableState != null) {
            mutableState.setValue(function0.invoke());
        }
    }
}
