package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.TextLayoutResultProxy;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.CommitTextCommand;
import androidx.compose.ui.text.input.EditCommand;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.SetSelectionCommand;
import androidx.compose.ui.text.input.TextFieldValue;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TextFieldPreparedSelection extends BaseTextPreparedSelection {
    private final TextFieldValue currentValue;
    private final TextLayoutResultProxy layoutResultProxy;

    public TextFieldPreparedSelection(TextFieldValue textFieldValue, OffsetMapping offsetMapping, TextLayoutResultProxy textLayoutResultProxy, TextPreparedSelectionState textPreparedSelectionState) {
        super(textFieldValue.getAnnotatedString(), textFieldValue.m4363getSelectiond9O1mEE(), textLayoutResultProxy != null ? textLayoutResultProxy.getValue() : null, offsetMapping, textPreparedSelectionState);
        this.currentValue = textFieldValue;
        this.layoutResultProxy = textLayoutResultProxy;
    }

    public final List<EditCommand> deleteIfSelectedOr(Function1 function1) {
        if (!TextRange.m4215getCollapsedimpl(m959getSelectiond9O1mEE())) {
            return CollectionsKt__CollectionsKt.listOf((Object[]) new EditCommand[]{new CommitTextCommand("", 0), new SetSelectionCommand(TextRange.m4218getMinimpl(m959getSelectiond9O1mEE()), TextRange.m4218getMinimpl(m959getSelectiond9O1mEE()))});
        }
        EditCommand editCommand = (EditCommand) function1.invoke(this);
        if (editCommand != null) {
            return CollectionsKt__CollectionsJVMKt.listOf(editCommand);
        }
        return null;
    }

    public final TextFieldValue getCurrentValue() {
        return this.currentValue;
    }

    public final TextLayoutResultProxy getLayoutResultProxy() {
        return this.layoutResultProxy;
    }

    public final TextFieldValue getValue() {
        return TextFieldValue.m4358copy3r_uNRQ$default(this.currentValue, getAnnotatedString(), m959getSelectiond9O1mEE(), 4);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int jumpByPagesOffset(androidx.compose.foundation.text.TextLayoutResultProxy r9, int r10) {
        /*
            r8 = this;
            androidx.compose.ui.layout.LayoutCoordinates r0 = r9.getInnerTextFieldCoordinates()
            if (r0 == 0) goto L15
            androidx.compose.ui.layout.LayoutCoordinates r1 = r9.getDecorationBoxCoordinates()
            if (r1 == 0) goto L12
            r2 = 1
            androidx.compose.ui.geometry.Rect r0 = r1.localBoundingBoxOf(r0, r2)
            goto L13
        L12:
            r0 = 0
        L13:
            if (r0 != 0) goto L1b
        L15:
            androidx.compose.ui.geometry.Rect$Companion r0 = androidx.compose.ui.geometry.Rect.Companion
            androidx.compose.ui.geometry.Rect r0 = r0.getZero()
        L1b:
            androidx.compose.ui.text.input.OffsetMapping r1 = r8.getOffsetMapping()
            androidx.compose.ui.text.input.TextFieldValue r2 = r8.currentValue
            long r2 = r2.m4363getSelectiond9O1mEE()
            androidx.compose.ui.text.TextRange$Companion r4 = androidx.compose.ui.text.TextRange.Companion
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r4
            int r2 = (int) r2
            int r1 = r1.originalToTransformed(r2)
            androidx.compose.ui.text.TextLayoutResult r2 = r9.getValue()
            androidx.compose.ui.geometry.Rect r1 = r2.getCursorRect(r1)
            float r2 = r1.getLeft()
            float r1 = r1.getTop()
            long r6 = r0.m2854getSizeNHjbRc()
            long r6 = r6 & r4
            int r0 = (int) r6
            float r0 = java.lang.Float.intBitsToFloat(r0)
            float r10 = (float) r10
            float r0 = r0 * r10
            float r0 = r0 + r1
            androidx.compose.ui.text.input.OffsetMapping r8 = r8.getOffsetMapping()
            androidx.compose.ui.text.TextLayoutResult r9 = r9.getValue()
            int r10 = java.lang.Float.floatToRawIntBits(r2)
            long r1 = (long) r10
            int r10 = java.lang.Float.floatToRawIntBits(r0)
            long r6 = (long) r10
            r10 = 32
            long r0 = r1 << r10
            long r2 = r6 & r4
            long r0 = r0 | r2
            int r9 = r9.m4204getOffsetForPositionk4lQ0M(r0)
            int r8 = r8.transformedToOriginal(r9)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.TextFieldPreparedSelection.jumpByPagesOffset(androidx.compose.foundation.text.TextLayoutResultProxy, int):int");
    }

    public final TextFieldPreparedSelection moveCursorDownByPage() {
        TextLayoutResultProxy textLayoutResultProxy;
        if (getText$foundation().length() > 0 && (textLayoutResultProxy = this.layoutResultProxy) != null) {
            setCursor(jumpByPagesOffset(textLayoutResultProxy, 1));
        }
        return this;
    }

    public final TextFieldPreparedSelection moveCursorUpByPage() {
        TextLayoutResultProxy textLayoutResultProxy;
        if (getText$foundation().length() > 0 && (textLayoutResultProxy = this.layoutResultProxy) != null) {
            setCursor(jumpByPagesOffset(textLayoutResultProxy, -1));
        }
        return this;
    }
}
