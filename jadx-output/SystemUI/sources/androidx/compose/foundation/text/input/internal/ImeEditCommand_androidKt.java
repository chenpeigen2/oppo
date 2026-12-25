package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.text.input.TextFieldBuffer;
import androidx.compose.foundation.text.input.TextFieldBufferKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import java.lang.invoke.VarHandle;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class ImeEditCommand_androidKt {
    public static final void commitText(ImeEditCommandScope imeEditCommandScope, String str, int i) {
        ImeEditCommand_androidKt$$ExternalSyntheticLambda3 imeEditCommand_androidKt$$ExternalSyntheticLambda3 = new ImeEditCommand_androidKt$$ExternalSyntheticLambda3();
        imeEditCommand_androidKt$$ExternalSyntheticLambda3.f$0 = str;
        imeEditCommand_androidKt$$ExternalSyntheticLambda3.f$1 = i;
        VarHandle.storeStoreFence();
        imeEditCommandScope.edit(imeEditCommand_androidKt$$ExternalSyntheticLambda3);
    }

    public static final void deleteSurroundingText(ImeEditCommandScope imeEditCommandScope, int i, int i2) {
        ImeEditCommand_androidKt$$ExternalSyntheticLambda1 imeEditCommand_androidKt$$ExternalSyntheticLambda1 = new ImeEditCommand_androidKt$$ExternalSyntheticLambda1(1);
        imeEditCommand_androidKt$$ExternalSyntheticLambda1.f$1 = i;
        imeEditCommand_androidKt$$ExternalSyntheticLambda1.f$2 = i2;
        imeEditCommand_androidKt$$ExternalSyntheticLambda1.f$0 = imeEditCommandScope;
        VarHandle.storeStoreFence();
        imeEditCommandScope.edit(imeEditCommand_androidKt$$ExternalSyntheticLambda1);
    }

    public static final void deleteSurroundingTextInCodePoints(ImeEditCommandScope imeEditCommandScope, int i, int i2) {
        ImeEditCommand_androidKt$$ExternalSyntheticLambda0 imeEditCommand_androidKt$$ExternalSyntheticLambda0 = new ImeEditCommand_androidKt$$ExternalSyntheticLambda0();
        imeEditCommand_androidKt$$ExternalSyntheticLambda0.f$0 = i;
        imeEditCommand_androidKt$$ExternalSyntheticLambda0.f$1 = i2;
        VarHandle.storeStoreFence();
        imeEditCommandScope.edit(imeEditCommand_androidKt$$ExternalSyntheticLambda0);
    }

    public static final void finishComposingText(ImeEditCommandScope imeEditCommandScope) {
        imeEditCommandScope.edit(new ImeEditCommand_androidKt$$ExternalSyntheticLambda5());
    }

    public static final void imeDelete(TextFieldBuffer textFieldBuffer, int i, int i2) {
        TextRange textRangeM805getCompositionMzsxiRA$foundation = textFieldBuffer.m805getCompositionMzsxiRA$foundation();
        int iMin = Math.min(i, i2);
        int iMax = Math.max(i, i2);
        TextFieldBufferKt.delete(textFieldBuffer, iMin, iMax);
        if (textRangeM805getCompositionMzsxiRA$foundation != null) {
            long jM811adjustTextRangevJH6DeI = TextFieldBufferKt.m811adjustTextRangevJH6DeI(iMin, iMax, 0, textRangeM805getCompositionMzsxiRA$foundation.packedValue);
            if (TextRange.m4215getCollapsedimpl(jM811adjustTextRangevJH6DeI)) {
                textFieldBuffer.commitComposition$foundation();
            } else {
                textFieldBuffer.setComposition$foundation(TextRange.m4218getMinimpl(jM811adjustTextRangevJH6DeI), TextRange.m4217getMaximpl(jM811adjustTextRangevJH6DeI), null);
            }
        }
    }

    public static final void imeReplace(TextFieldBuffer textFieldBuffer, int i, int i2, CharSequence charSequence) {
        int iMin = Math.min(i, i2);
        int iMax = Math.max(i, i2);
        int i3 = 0;
        int i4 = iMin;
        while (i4 < iMax && i3 < charSequence.length() && charSequence.charAt(i3) == textFieldBuffer.asCharSequence().charAt(i4)) {
            i3++;
            i4++;
        }
        int length = charSequence.length();
        while (iMax > i4 && length > i3 && charSequence.charAt(length - 1) == textFieldBuffer.asCharSequence().charAt(iMax - 1)) {
            length--;
            iMax--;
        }
        if (i4 == iMax && i3 == length) {
            textFieldBuffer.commitComposition$foundation();
            textFieldBuffer.clearHighlight$foundation();
        } else {
            textFieldBuffer.replace(i4, iMax, charSequence.subSequence(i3, length));
        }
        int length2 = charSequence.length() + iMin;
        textFieldBuffer.m809setSelection5zctL8(TextRangeKt.TextRange(length2, length2));
    }

    public static final void setComposingRegion(ImeEditCommandScope imeEditCommandScope, int i, int i2) {
        ImeEditCommand_androidKt$$ExternalSyntheticLambda1 imeEditCommand_androidKt$$ExternalSyntheticLambda1 = new ImeEditCommand_androidKt$$ExternalSyntheticLambda1(2);
        imeEditCommand_androidKt$$ExternalSyntheticLambda1.f$1 = i;
        imeEditCommand_androidKt$$ExternalSyntheticLambda1.f$2 = i2;
        imeEditCommand_androidKt$$ExternalSyntheticLambda1.f$0 = imeEditCommandScope;
        VarHandle.storeStoreFence();
        imeEditCommandScope.edit(imeEditCommand_androidKt$$ExternalSyntheticLambda1);
    }

    public static final void setComposingText(ImeEditCommandScope imeEditCommandScope, String str, int i, List<AnnotatedString.Range> list) {
        ImeEditCommand_androidKt$$ExternalSyntheticLambda2 imeEditCommand_androidKt$$ExternalSyntheticLambda2 = new ImeEditCommand_androidKt$$ExternalSyntheticLambda2();
        imeEditCommand_androidKt$$ExternalSyntheticLambda2.f$0 = str;
        imeEditCommand_androidKt$$ExternalSyntheticLambda2.f$1 = list;
        imeEditCommand_androidKt$$ExternalSyntheticLambda2.f$2 = i;
        VarHandle.storeStoreFence();
        imeEditCommandScope.edit(imeEditCommand_androidKt$$ExternalSyntheticLambda2);
    }

    public static final void setSelection(ImeEditCommandScope imeEditCommandScope, int i, int i2) {
        ImeEditCommand_androidKt$$ExternalSyntheticLambda1 imeEditCommand_androidKt$$ExternalSyntheticLambda1 = new ImeEditCommand_androidKt$$ExternalSyntheticLambda1(0);
        imeEditCommand_androidKt$$ExternalSyntheticLambda1.f$0 = imeEditCommandScope;
        imeEditCommand_androidKt$$ExternalSyntheticLambda1.f$1 = i;
        imeEditCommand_androidKt$$ExternalSyntheticLambda1.f$2 = i2;
        VarHandle.storeStoreFence();
        imeEditCommandScope.edit(imeEditCommand_androidKt$$ExternalSyntheticLambda1);
    }
}
