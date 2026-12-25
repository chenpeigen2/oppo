package androidx.compose.ui.input;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.platform.AndroidComposeView$_inputModeManager$1;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class InputModeManagerImpl implements InputModeManager {
    private final MutableState inputMode$delegate;
    private final InputModeChangeRequester onRequestInputModeChange;

    public InputModeManagerImpl(int i, AndroidComposeView$_inputModeManager$1 androidComposeView$_inputModeManager$1) {
        this.onRequestInputModeChange = androidComposeView$_inputModeManager$1;
        InputMode inputMode = new InputMode();
        inputMode.value = i;
        VarHandle.storeStoreFence();
        this.inputMode$delegate = SnapshotStateKt.mutableStateOf(inputMode, SnapshotStateKt.structuralEqualityPolicy());
    }

    @Override // androidx.compose.ui.input.InputModeManager
    /* renamed from: getInputMode-aOaMEAU */
    public int mo3382getInputModeaOaMEAU() {
        return ((InputMode) this.inputMode$delegate.getValue()).value;
    }

    /* renamed from: setInputMode-iuPiT84, reason: not valid java name */
    public void m3383setInputModeiuPiT84(int i) {
        MutableState mutableState = this.inputMode$delegate;
        InputMode inputMode = new InputMode();
        inputMode.value = i;
        VarHandle.storeStoreFence();
        mutableState.setValue(inputMode);
    }
}
