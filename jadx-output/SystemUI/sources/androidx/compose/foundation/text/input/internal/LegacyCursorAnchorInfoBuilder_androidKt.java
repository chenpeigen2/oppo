package androidx.compose.foundation.text.input.internal;

import androidx.compose.ui.geometry.Rect;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class LegacyCursorAnchorInfoBuilder_androidKt {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0104  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final android.view.inputmethod.CursorAnchorInfo build(android.view.inputmethod.CursorAnchorInfo.Builder r14, androidx.compose.ui.text.input.TextFieldValue r15, androidx.compose.ui.text.input.OffsetMapping r16, androidx.compose.ui.text.TextLayoutResult r17, android.graphics.Matrix r18, androidx.compose.ui.geometry.Rect r19, androidx.compose.ui.geometry.Rect r20, boolean r21, boolean r22, boolean r23, boolean r24) {
        /*
            Method dump skipped, instructions count: 314
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.input.internal.LegacyCursorAnchorInfoBuilder_androidKt.build(android.view.inputmethod.CursorAnchorInfo$Builder, androidx.compose.ui.text.input.TextFieldValue, androidx.compose.ui.text.input.OffsetMapping, androidx.compose.ui.text.TextLayoutResult, android.graphics.Matrix, androidx.compose.ui.geometry.Rect, androidx.compose.ui.geometry.Rect, boolean, boolean, boolean, boolean):android.view.inputmethod.CursorAnchorInfo");
    }

    public static final boolean containsInclusive(Rect rect, float f, float f2) {
        float left = rect.getLeft();
        if (f > rect.getRight() || left > f) {
            return false;
        }
        return f2 <= rect.getBottom() && rect.getTop() <= f2;
    }
}
