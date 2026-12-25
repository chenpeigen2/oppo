package androidx.compose.foundation.text.input.internal;

import android.os.CancellationSignal;
import android.view.KeyEvent;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.PreviewableHandwritingGesture;
import androidx.compose.foundation.content.TransferableContent;
import androidx.compose.foundation.text.input.TextFieldCharSequence;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface TextInputSession extends ImeEditCommandScope {
    @Override // androidx.compose.foundation.text.input.internal.ImeEditCommandScope
    /* synthetic */ void edit(Function1 function1);

    TextFieldCharSequence getText();

    @Override // androidx.compose.foundation.text.input.internal.ImeEditCommandScope
    /* synthetic */ int getTransformedLength();

    boolean onCommitContent(TransferableContent transferableContent);

    int performHandwritingGesture(HandwritingGesture handwritingGesture);

    boolean previewHandwritingGesture(PreviewableHandwritingGesture previewableHandwritingGesture, CancellationSignal cancellationSignal);

    void sendKeyEvent(KeyEvent keyEvent);
}
