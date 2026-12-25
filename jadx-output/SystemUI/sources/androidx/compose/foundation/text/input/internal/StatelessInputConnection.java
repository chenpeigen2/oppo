package androidx.compose.foundation.text.input.internal;

import android.R;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Parcelable;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;
import android.view.inputmethod.PreviewableHandwritingGesture;
import androidx.compose.foundation.text.input.TextFieldCharSequence;
import androidx.compose.foundation.text.input.TextFieldCharSequenceKt;
import androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$3$textInputSession$1;
import androidx.compose.foundation.text.input.internal.StatelessInputConnection;
import androidx.compose.foundation.text.input.internal.StatelessInputConnection$commitContentDelegateInputConnection$1;
import androidx.compose.foundation.text.input.internal.StatelessInputConnection_androidKt;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.ImeAction;
import androidx.core.util.ObjectsCompat;
import androidx.core.view.inputmethod.InputContentInfoCompat;
import java.lang.invoke.VarHandle;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.function.IntConsumer;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class StatelessInputConnection implements InputConnection {
    private final InputConnection commitContentDelegateInputConnection;
    private final MutableVector editCommands = new MutableVector(new Function1[16], 0);
    private final TextInputSession session;
    private final StatelessInputConnection$terminalInputConnection$1 terminalInputConnection;

    public StatelessInputConnection(TextInputSession textInputSession, EditorInfo editorInfo) {
        this.session = textInputSession;
        final StatelessInputConnection$terminalInputConnection$1 statelessInputConnection$terminalInputConnection$1 = new StatelessInputConnection$terminalInputConnection$1(this, false);
        this.terminalInputConnection = statelessInputConnection$terminalInputConnection$1;
        final StatelessInputConnection$commitContentDelegateInputConnection$1 statelessInputConnection$commitContentDelegateInputConnection$1 = new StatelessInputConnection$commitContentDelegateInputConnection$1();
        statelessInputConnection$commitContentDelegateInputConnection$1.this$0 = this;
        VarHandle.storeStoreFence();
        ObjectsCompat.requireNonNull(editorInfo, "editorInfo must be non-null");
        this.commitContentDelegateInputConnection = new InputConnectionWrapper(statelessInputConnection$terminalInputConnection$1) { // from class: androidx.core.view.inputmethod.InputConnectionCompat$1
            @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
            public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
                InputContentInfoCompat inputContentInfoCompat;
                boolean zOnCommitContent;
                Bundle bundle2;
                StatelessInputConnection$commitContentDelegateInputConnection$1 statelessInputConnection$commitContentDelegateInputConnection$12 = statelessInputConnection$commitContentDelegateInputConnection$1;
                if (inputContentInfo == null) {
                    inputContentInfoCompat = null;
                } else {
                    InputContentInfoCompat.InputContentInfoCompatApi25Impl inputContentInfoCompatApi25Impl = new InputContentInfoCompat.InputContentInfoCompatApi25Impl();
                    inputContentInfoCompatApi25Impl.mObject = inputContentInfo;
                    VarHandle.storeStoreFence();
                    inputContentInfoCompat = new InputContentInfoCompat();
                    inputContentInfoCompat.mImpl = inputContentInfoCompatApi25Impl;
                    VarHandle.storeStoreFence();
                }
                StatelessInputConnection statelessInputConnection = statelessInputConnection$commitContentDelegateInputConnection$12.this$0;
                if ((i & 1) != 0) {
                    try {
                        inputContentInfoCompat.mImpl.mObject.requestPermission();
                        Parcelable parcelable = (Parcelable) inputContentInfoCompat.mImpl.getInputContentInfo();
                        bundle2 = bundle == null ? new Bundle() : new Bundle(bundle);
                        bundle2.putParcelable("EXTRA_INPUT_CONTENT_INFO", parcelable);
                    } catch (Exception e) {
                        e.toString();
                        zOnCommitContent = false;
                    }
                } else {
                    bundle2 = bundle;
                }
                zOnCommitContent = ((AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$3$textInputSession$1) statelessInputConnection.session).onCommitContent(StatelessInputConnection_androidKt.toTransferableContent(inputContentInfoCompat, bundle2));
                if (zOnCommitContent) {
                    return true;
                }
                return super.commitContent(inputContentInfo, i, bundle);
            }
        };
    }

    private static /* synthetic */ void getCommitContentDelegateInputConnection$annotations() {
    }

    private final TextFieldCharSequence getText() {
        return ((AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$3$textInputSession$1) this.session).getText();
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean beginBatchEdit() {
        ((AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$3$textInputSession$1) this.session).$$delegate_0.batchDepth++;
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean clearMetaKeyStates(int i) {
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final void closeConnection() {
        this.editCommands.clear();
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitCompletion(CompletionInfo completionInfo) {
        Objects.toString(completionInfo != null ? completionInfo.getText() : null);
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        Objects.toString(inputContentInfo);
        Objects.toString(bundle);
        return Api25CommitContentImpl.INSTANCE.commitContent(this.commitContentDelegateInputConnection, inputContentInfo, i, bundle);
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitCorrection(CorrectionInfo correctionInfo) {
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitText(CharSequence charSequence, int i) {
        Objects.toString(charSequence);
        if (charSequence == null) {
            return true;
        }
        ImeEditCommand_androidKt.commitText(this.session, charSequence.toString(), i);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i, int i2) {
        ImeEditCommand_androidKt.deleteSurroundingText(this.session, i, i2);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i, int i2) {
        ImeEditCommand_androidKt.deleteSurroundingTextInCodePoints(this.session, i, i2);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean endBatchEdit() {
        return ((AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$3$textInputSession$1) this.session).$$delegate_0.endBatchEdit();
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean finishComposingText() {
        ImeEditCommand_androidKt.finishComposingText(this.session);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final int getCursorCapsMode(int i) {
        return TextUtils.getCapsMode(getText(), TextRange.m4218getMinimpl(getText().m813getSelectiond9O1mEE()), i);
    }

    @Override // android.view.inputmethod.InputConnection
    public ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest, int i) {
        Objects.toString(extractedTextRequest);
        TextFieldCharSequence text = getText();
        ExtractedText extractedText = new ExtractedText();
        extractedText.text = text;
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = text.getLength();
        extractedText.partialStartOffset = -1;
        extractedText.selectionStart = TextRange.m4218getMinimpl(text.m813getSelectiond9O1mEE());
        extractedText.selectionEnd = TextRange.m4217getMaximpl(text.m813getSelectiond9O1mEE());
        extractedText.flags = !StringsKt__StringsKt.contains((CharSequence) text, '\n', false) ? 1 : 0;
        return extractedText;
    }

    @Override // android.view.inputmethod.InputConnection
    public Handler getHandler() {
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public CharSequence getSelectedText(int i) {
        if (TextRange.m4215getCollapsedimpl(getText().m813getSelectiond9O1mEE())) {
            return null;
        }
        return TextFieldCharSequenceKt.getSelectedText(getText()).toString();
    }

    @Override // android.view.inputmethod.InputConnection
    public CharSequence getTextAfterCursor(int i, int i2) {
        return TextFieldCharSequenceKt.getTextAfterSelection(getText(), i).toString();
    }

    @Override // android.view.inputmethod.InputConnection
    public CharSequence getTextBeforeCursor(int i, int i2) {
        return TextFieldCharSequenceKt.getTextBeforeSelection(getText(), i).toString();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.inputmethod.InputConnection
    public final boolean performContextMenuAction(int i) {
        switch (i) {
            case R.id.selectAll:
                ImeEditCommand_androidKt.setSelection(this.session, 0, getText().getLength());
                return false;
            case R.id.cut:
                sendSynthesizedKeyEvent(277);
                return false;
            case R.id.copy:
                sendSynthesizedKeyEvent(278);
                return false;
            case R.id.paste:
                sendSynthesizedKeyEvent(279);
                return false;
            default:
                return false;
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performEditorAction(int i) {
        int iM4313getDefaulteUduSuo;
        if (i != 0) {
            switch (i) {
                case 2:
                    iM4313getDefaulteUduSuo = ImeAction.Companion.m4315getGoeUduSuo();
                    break;
                case 3:
                    iM4313getDefaulteUduSuo = ImeAction.Companion.m4319getSearcheUduSuo();
                    break;
                case 4:
                    iM4313getDefaulteUduSuo = ImeAction.Companion.m4320getSendeUduSuo();
                    break;
                case 5:
                    iM4313getDefaulteUduSuo = ImeAction.Companion.m4316getNexteUduSuo();
                    break;
                case 6:
                    iM4313getDefaulteUduSuo = ImeAction.Companion.m4314getDoneeUduSuo();
                    break;
                case 7:
                    iM4313getDefaulteUduSuo = ImeAction.Companion.m4318getPreviouseUduSuo();
                    break;
                default:
                    iM4313getDefaulteUduSuo = ImeAction.Companion.m4313getDefaulteUduSuo();
                    break;
            }
        } else {
            iM4313getDefaulteUduSuo = ImeAction.Companion.m4313getDefaulteUduSuo();
        }
        Function1 function1 = ((AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$3$textInputSession$1) this.session).$onImeAction;
        if (function1 == null) {
            return true;
        }
        function1.invoke(ImeAction.m4302boximpl(iM4313getDefaulteUduSuo));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public void performHandwritingGesture(HandwritingGesture handwritingGesture, Executor executor, IntConsumer intConsumer) {
        Objects.toString(handwritingGesture);
        Objects.toString(executor);
        Objects.toString(intConsumer);
        Api34PerformHandwritingGestureImpl.INSTANCE.performHandwritingGesture(this.session, handwritingGesture, executor, intConsumer);
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean performPrivateCommand(String str, Bundle bundle) {
        Objects.toString(bundle);
        return this.commitContentDelegateInputConnection.performPrivateCommand(str, bundle);
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean previewHandwritingGesture(PreviewableHandwritingGesture previewableHandwritingGesture, CancellationSignal cancellationSignal) {
        Objects.toString(previewableHandwritingGesture);
        Objects.toString(cancellationSignal);
        return Api34PerformHandwritingGestureImpl.INSTANCE.previewHandwritingGesture(this.session, previewableHandwritingGesture, cancellationSignal);
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean reportFullscreenMode(boolean z) {
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean requestCursorUpdates(int i) {
        ((AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$3$textInputSession$1) this.session).$cursorUpdatesController.requestUpdates(i);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean sendKeyEvent(KeyEvent keyEvent) {
        Objects.toString(keyEvent);
        ((AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$3$textInputSession$1) this.session).sendKeyEvent(keyEvent);
        return true;
    }

    public final void sendSynthesizedKeyEvent(int i) {
        sendKeyEvent(new KeyEvent(0, i));
        sendKeyEvent(new KeyEvent(1, i));
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingRegion(int i, int i2) {
        ImeEditCommand_androidKt.setComposingRegion(this.session, i, i2);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean setComposingText(CharSequence charSequence, int i) {
        Objects.toString(charSequence);
        if (charSequence == null) {
            return true;
        }
        TextInputSession textInputSession = this.session;
        String string = charSequence.toString();
        Spanned spanned = charSequence instanceof Spanned ? (Spanned) charSequence : null;
        ImeEditCommand_androidKt.setComposingText(textInputSession, string, i, spanned != null ? StatelessInputConnection_androidKt.toAnnotationList(spanned) : null);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setSelection(int i, int i2) {
        ImeEditCommand_androidKt.setSelection(this.session, i, i2);
        ((AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$3$textInputSession$1) this.session).$updateTouchMode.invoke(Boolean.FALSE);
        return true;
    }
}
