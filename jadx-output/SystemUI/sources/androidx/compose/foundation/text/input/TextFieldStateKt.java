package androidx.compose.foundation.text.input;

import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.style.TextDecoration;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class TextFieldStateKt {
    /* renamed from: access$finalizeComposingAnnotations-itr0ztk, reason: not valid java name */
    public static final List m816access$finalizeComposingAnnotationsitr0ztk(TextRange textRange, MutableVector mutableVector) {
        if (mutableVector != null && mutableVector.getSize() != 0) {
            return CollectionsKt___CollectionsKt.toList(mutableVector.asMutableList());
        }
        if (textRange != null) {
            long j = textRange.packedValue;
            if (!TextRange.m4215getCollapsedimpl(j)) {
                return CollectionsKt__CollectionsJVMKt.listOf(new AnnotatedString.Range(new SpanStyle(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, TextDecoration.Companion.getUnderline(), null, 61439), TextRange.m4218getMinimpl(j), TextRange.m4217getMaximpl(j)));
            }
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static final void clearText(TextFieldState textFieldState) {
        TextFieldBuffer textFieldBufferStartEdit = textFieldState.startEdit();
        try {
            TextFieldBufferKt.delete(textFieldBufferStartEdit, 0, textFieldBufferStartEdit.getLength());
            TextFieldBufferKt.placeCursorAtEnd(textFieldBufferStartEdit);
            textFieldState.commitEdit(textFieldBufferStartEdit);
        } finally {
            textFieldState.finishEditing();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x005e  */
    /* renamed from: rememberTextFieldState-Le-punE, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.compose.foundation.text.input.TextFieldState m817rememberTextFieldStateLepunE(java.lang.String r7, long r8, androidx.compose.runtime.Composer r10, int r11, int r12) {
        /*
            r0 = r12 & 1
            if (r0 == 0) goto L6
            java.lang.String r7 = ""
        L6:
            r12 = r12 & 2
            if (r12 == 0) goto L12
            int r8 = r7.length()
            long r8 = androidx.compose.ui.text.TextRangeKt.TextRange(r8, r8)
        L12:
            boolean r12 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r12 == 0) goto L21
            r12 = -1
            java.lang.String r0 = "androidx.compose.foundation.text.input.rememberTextFieldState (TextFieldState.kt:673)"
            r1 = 1125389485(0x431414ad, float:148.08076)
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r11, r12, r0)
        L21:
            r12 = 0
            java.lang.Object[] r0 = new java.lang.Object[r12]
            androidx.compose.foundation.text.input.TextFieldState$Saver r1 = androidx.compose.foundation.text.input.TextFieldState.Saver.INSTANCE
            r2 = r11 & 14
            r2 = r2 ^ 6
            r3 = 4
            r4 = 1
            if (r2 <= r3) goto L34
            boolean r2 = r10.changed(r7)
            if (r2 != 0) goto L38
        L34:
            r2 = r11 & 6
            if (r2 != r3) goto L3a
        L38:
            r2 = r4
            goto L3b
        L3a:
            r2 = r12
        L3b:
            r3 = r11 & 112(0x70, float:1.57E-43)
            r5 = 48
            r3 = r3 ^ r5
            r6 = 32
            if (r3 <= r6) goto L4a
            boolean r3 = r10.changed(r8)
            if (r3 != 0) goto L4d
        L4a:
            r11 = r11 & r5
            if (r11 != r6) goto L4e
        L4d:
            r12 = r4
        L4e:
            r11 = r2 | r12
            java.lang.Object r12 = r10.rememberedValue()
            if (r11 != 0) goto L5e
            androidx.compose.runtime.Composer$Companion r11 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r11 = r11.getEmpty()
            if (r12 != r11) goto L6d
        L5e:
            androidx.compose.foundation.text.input.TextFieldStateKt$$ExternalSyntheticLambda0 r12 = new androidx.compose.foundation.text.input.TextFieldStateKt$$ExternalSyntheticLambda0
            r12.<init>()
            r12.f$0 = r7
            r12.f$1 = r8
            java.lang.invoke.VarHandle.storeStoreFence()
            r10.updateRememberedValue(r12)
        L6d:
            kotlin.jvm.functions.Function0 r12 = (kotlin.jvm.functions.Function0) r12
            java.lang.Object r7 = androidx.compose.runtime.saveable.RememberSaveableKt.m2701rememberSaveable(r0, r1, r12, r10, r5)
            androidx.compose.foundation.text.input.TextFieldState r7 = (androidx.compose.foundation.text.input.TextFieldState) r7
            boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r8 == 0) goto L7e
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L7e:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.input.TextFieldStateKt.m817rememberTextFieldStateLepunE(java.lang.String, long, androidx.compose.runtime.Composer, int, int):androidx.compose.foundation.text.input.TextFieldState");
    }

    public static final void setTextAndPlaceCursorAtEnd(TextFieldState textFieldState, String str) {
        TextFieldBuffer textFieldBufferStartEdit = textFieldState.startEdit();
        try {
            textFieldBufferStartEdit.replace(0, textFieldBufferStartEdit.getLength(), str);
            TextFieldBufferKt.placeCursorAtEnd(textFieldBufferStartEdit);
            textFieldState.commitEdit(textFieldBufferStartEdit);
        } finally {
            textFieldState.finishEditing();
        }
    }

    public static final void setTextAndSelectAll(TextFieldState textFieldState, String str) {
        TextFieldBuffer textFieldBufferStartEdit = textFieldState.startEdit();
        try {
            textFieldBufferStartEdit.replace(0, textFieldBufferStartEdit.getLength(), str);
            TextFieldBufferKt.selectAll(textFieldBufferStartEdit);
            textFieldState.commitEdit(textFieldBufferStartEdit);
        } finally {
            textFieldState.finishEditing();
        }
    }

    public static final TextFieldBuffer toTextFieldBuffer(TextFieldState textFieldState) {
        TextFieldBuffer textFieldBuffer = new TextFieldBuffer(textFieldState.getValue$foundation(), null, null, null, 14);
        textFieldBuffer.setCanCallAddStyle$foundation(true);
        return textFieldBuffer;
    }
}
