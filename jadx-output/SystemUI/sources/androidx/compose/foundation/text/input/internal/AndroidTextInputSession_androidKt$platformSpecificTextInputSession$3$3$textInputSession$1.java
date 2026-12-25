package androidx.compose.foundation.text.input.internal;

import android.os.CancellationSignal;
import android.view.KeyEvent;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.PreviewableHandwritingGesture;
import androidx.compose.foundation.content.TransferableContent;
import androidx.compose.foundation.content.internal.ReceiveContentConfiguration;
import androidx.compose.foundation.text.input.TextFieldCharSequence;
import androidx.compose.ui.platform.ViewConfiguration;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$3$textInputSession$1 implements TextInputSession, ImeEditCommandScope {
    public /* synthetic */ DefaultImeEditCommandScope $$delegate_0;
    public /* synthetic */ ComposeInputMethodManager $composeImm;
    public /* synthetic */ CursorAnchorInfoController $cursorUpdatesController;
    public /* synthetic */ DefaultImeEditCommandScope $imeEditCommandScope;
    public /* synthetic */ TextLayoutState $layoutState;
    public /* synthetic */ Function1 $onImeAction;
    public /* synthetic */ ReceiveContentConfiguration $receiveContentConfiguration;
    public /* synthetic */ TransformedTextFieldState $state;
    public /* synthetic */ Function0 $updateSelectionState;
    public /* synthetic */ Function1 $updateTouchMode;
    public /* synthetic */ ViewConfiguration $viewConfiguration;

    @Override // androidx.compose.foundation.text.input.internal.TextInputSession, androidx.compose.foundation.text.input.internal.ImeEditCommandScope
    public final void edit(Function1 function1) {
        this.$$delegate_0.edit(function1);
    }

    @Override // androidx.compose.foundation.text.input.internal.TextInputSession
    public TextFieldCharSequence getText() {
        return this.$state.getVisualText();
    }

    @Override // androidx.compose.foundation.text.input.internal.TextInputSession, androidx.compose.foundation.text.input.internal.ImeEditCommandScope
    public int getTransformedLength() {
        return this.$imeEditCommandScope.getTransformedLength();
    }

    @Override // androidx.compose.foundation.text.input.internal.ImeEditCommandScope
    /* renamed from: mapFromTransformed-GEjPoXI, reason: not valid java name */
    public final long mo824mapFromTransformedGEjPoXI(long j) {
        return this.$$delegate_0.mo824mapFromTransformedGEjPoXI(j);
    }

    @Override // androidx.compose.foundation.text.input.internal.ImeEditCommandScope
    /* renamed from: mapToTransformed-GEjPoXI, reason: not valid java name */
    public final long mo825mapToTransformedGEjPoXI(long j) {
        return this.$$delegate_0.mo825mapToTransformedGEjPoXI(j);
    }

    @Override // androidx.compose.foundation.text.input.internal.TextInputSession
    public final boolean onCommitContent(TransferableContent transferableContent) {
        ReceiveContentConfiguration receiveContentConfiguration = this.$receiveContentConfiguration;
        if (receiveContentConfiguration != null) {
            return receiveContentConfiguration.onCommitContent(transferableContent);
        }
        return false;
    }

    @Override // androidx.compose.foundation.text.input.internal.TextInputSession
    public final int performHandwritingGesture(HandwritingGesture handwritingGesture) {
        return HandwritingGestureApi34.INSTANCE.performHandwritingGesture$foundation(this.$state, handwritingGesture, this.$layoutState, this.$updateSelectionState, this.$viewConfiguration);
    }

    @Override // androidx.compose.foundation.text.input.internal.TextInputSession
    public final boolean previewHandwritingGesture(PreviewableHandwritingGesture previewableHandwritingGesture, CancellationSignal cancellationSignal) {
        return HandwritingGestureApi34.INSTANCE.previewHandwritingGesture$foundation(this.$state, previewableHandwritingGesture, this.$layoutState, cancellationSignal);
    }

    @Override // androidx.compose.foundation.text.input.internal.TextInputSession
    public final void sendKeyEvent(KeyEvent keyEvent) {
        this.$composeImm.sendKeyEvent(keyEvent);
    }
}
