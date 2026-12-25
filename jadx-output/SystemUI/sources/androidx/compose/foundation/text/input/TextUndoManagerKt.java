package androidx.compose.foundation.text.input;

import androidx.compose.foundation.text.UndoManagerKt;
import androidx.compose.foundation.text.input.TextFieldBuffer;
import androidx.compose.foundation.text.input.internal.ChangeTracker;
import androidx.compose.foundation.text.input.internal.undo.TextDeleteType;
import androidx.compose.foundation.text.input.internal.undo.TextEditType;
import androidx.compose.foundation.text.input.internal.undo.TextUndoOperation;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class TextUndoManagerKt {
    public static final TextUndoOperation merge(TextUndoOperation textUndoOperation, TextUndoOperation textUndoOperation2) {
        if (textUndoOperation.getCanMerge() && textUndoOperation2.getCanMerge() && textUndoOperation2.getTimeInMillis() >= textUndoOperation.getTimeInMillis() && textUndoOperation2.getTimeInMillis() - textUndoOperation.getTimeInMillis() < UndoManagerKt.getSNAPSHOTS_INTERVAL_MILLIS() && !Intrinsics.areEqual(textUndoOperation.getPostText(), OplusKeyguardSimInputViewController.LINE_BREAKS) && !Intrinsics.areEqual(textUndoOperation.getPostText(), "\r\n") && !Intrinsics.areEqual(textUndoOperation2.getPostText(), OplusKeyguardSimInputViewController.LINE_BREAKS) && !Intrinsics.areEqual(textUndoOperation2.getPostText(), "\r\n") && textUndoOperation.getTextEditType() == textUndoOperation2.getTextEditType()) {
            if (textUndoOperation.getTextEditType() == TextEditType.Insert) {
                if (textUndoOperation.getPostText().length() + textUndoOperation.getIndex() == textUndoOperation2.getIndex()) {
                    return new TextUndoOperation(textUndoOperation.getIndex(), "", textUndoOperation.getPostText() + textUndoOperation2.getPostText(), textUndoOperation.m920getPreSelectiond9O1mEE(), textUndoOperation2.m919getPostSelectiond9O1mEE(), textUndoOperation.getTimeInMillis(), false, 64);
                }
            }
            if (textUndoOperation.getTextEditType() == TextEditType.Delete && textUndoOperation.getDeletionType() == textUndoOperation2.getDeletionType() && (textUndoOperation.getDeletionType() == TextDeleteType.Start || textUndoOperation.getDeletionType() == TextDeleteType.End)) {
                if (textUndoOperation.getIndex() == textUndoOperation2.getPreText().length() + textUndoOperation2.getIndex()) {
                    return new TextUndoOperation(textUndoOperation2.getIndex(), textUndoOperation2.getPreText() + textUndoOperation.getPreText(), "", textUndoOperation.m920getPreSelectiond9O1mEE(), textUndoOperation2.m919getPostSelectiond9O1mEE(), textUndoOperation.getTimeInMillis(), false, 64);
                }
                if (textUndoOperation.getIndex() == textUndoOperation2.getIndex()) {
                    return new TextUndoOperation(textUndoOperation.getIndex(), textUndoOperation.getPreText() + textUndoOperation2.getPreText(), "", textUndoOperation.m920getPreSelectiond9O1mEE(), textUndoOperation2.m919getPostSelectiond9O1mEE(), textUndoOperation.getTimeInMillis(), false, 64);
                }
            }
        }
        return null;
    }

    public static final void recordChanges(TextUndoManager textUndoManager, TextFieldCharSequence textFieldCharSequence, TextFieldCharSequence textFieldCharSequence2, TextFieldBuffer.ChangeList changeList, boolean z) {
        if (changeList.getChangeCount() > 1) {
            textUndoManager.record(new TextUndoOperation(0, textFieldCharSequence.toString(), textFieldCharSequence2.toString(), textFieldCharSequence.m813getSelectiond9O1mEE(), textFieldCharSequence2.m813getSelectiond9O1mEE(), 0L, false, 32));
            return;
        }
        if (changeList.getChangeCount() == 1) {
            ChangeTracker changeTracker = (ChangeTracker) changeList;
            long jM826getOriginalRangejx7JFs = changeTracker.m826getOriginalRangejx7JFs(0);
            long jM827getRangejx7JFs = changeTracker.m827getRangejx7JFs(0);
            if (TextRange.m4215getCollapsedimpl(jM826getOriginalRangejx7JFs) && TextRange.m4215getCollapsedimpl(jM827getRangejx7JFs)) {
                return;
            }
            textUndoManager.record(new TextUndoOperation(TextRange.m4218getMinimpl(jM826getOriginalRangejx7JFs), TextRangeKt.m4223substringFDrldGo(textFieldCharSequence, jM826getOriginalRangejx7JFs), TextRangeKt.m4223substringFDrldGo(textFieldCharSequence2, jM827getRangejx7JFs), textFieldCharSequence.m813getSelectiond9O1mEE(), textFieldCharSequence2.m813getSelectiond9O1mEE(), 0L, z, 32));
        }
    }
}
