package androidx.compose.foundation.text.input.internal;

import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.ExtractedText;
import androidx.core.view.SoftwareKeyboardControllerCompat;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class InputMethodManagerImpl implements InputMethodManager {
    private final Lazy imm$delegate;
    private final SoftwareKeyboardControllerCompat softwareKeyboardControllerCompat;
    private final View view;

    public static android.view.inputmethod.InputMethodManager $r8$lambda$qDKzEDjgALcAYesM4UJqxJCaKKc(InputMethodManagerImpl inputMethodManagerImpl) {
        return (android.view.inputmethod.InputMethodManager) inputMethodManagerImpl.view.getContext().getSystemService("input_method");
    }

    public InputMethodManagerImpl(View view) {
        this.view = view;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        InputMethodManagerImpl$$ExternalSyntheticLambda0 inputMethodManagerImpl$$ExternalSyntheticLambda0 = new InputMethodManagerImpl$$ExternalSyntheticLambda0();
        inputMethodManagerImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.imm$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) inputMethodManagerImpl$$ExternalSyntheticLambda0);
        this.softwareKeyboardControllerCompat = new SoftwareKeyboardControllerCompat(view);
    }

    private final android.view.inputmethod.InputMethodManager getImm() {
        return (android.view.inputmethod.InputMethodManager) this.imm$delegate.getValue();
    }

    public final boolean isActive() {
        return getImm().isActive(this.view);
    }

    public final void restartInput() {
        getImm().restartInput(this.view);
    }

    public final void startStylusHandwriting() {
        Api34StartStylusHandwriting.INSTANCE.startStylusHandwriting(getImm(), this.view);
    }

    @Override // androidx.compose.foundation.text.input.internal.InputMethodManager
    public void updateCursorAnchorInfo(CursorAnchorInfo cursorAnchorInfo) {
        getImm().updateCursorAnchorInfo(this.view, cursorAnchorInfo);
    }

    @Override // androidx.compose.foundation.text.input.internal.InputMethodManager
    public void updateExtractedText(int i, ExtractedText extractedText) {
        getImm().updateExtractedText(this.view, i, extractedText);
    }

    public final void updateSelection(int i, int i2, int i3, int i4) {
        getImm().updateSelection(this.view, i, i2, i3, i4);
    }
}
