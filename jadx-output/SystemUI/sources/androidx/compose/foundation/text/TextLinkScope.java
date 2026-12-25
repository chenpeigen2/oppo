package androidx.compose.foundation.text;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextLayoutInput;
import androidx.compose.ui.text.TextLayoutResult;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TextLinkScope {
    private final AnnotatedString initialText;
    private AnnotatedString text;
    private final MutableState textLayoutResult$delegate = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy());
    private final SnapshotStateList annotators = SnapshotStateKt.mutableStateListOf();

    /* renamed from: $r8$lambda$HsvqaTf9wcDE7-Vw2EsaDS-SXLM, reason: not valid java name */
    public static TextLinkScope$StyleAnnotation$lambda$0$0$$inlined$onDispose$1 m787$r8$lambda$HsvqaTf9wcDE7Vw2EsaDSSXLM(TextLinkScope textLinkScope, Function1 function1) {
        textLinkScope.annotators.add(function1);
        TextLinkScope$StyleAnnotation$lambda$0$0$$inlined$onDispose$1 textLinkScope$StyleAnnotation$lambda$0$0$$inlined$onDispose$1 = new TextLinkScope$StyleAnnotation$lambda$0$0$$inlined$onDispose$1();
        textLinkScope$StyleAnnotation$lambda$0$0$$inlined$onDispose$1.this$0 = textLinkScope;
        textLinkScope$StyleAnnotation$lambda$0$0$$inlined$onDispose$1.$block$inlined = function1;
        VarHandle.storeStoreFence();
        return textLinkScope$StyleAnnotation$lambda$0$0$$inlined$onDispose$1;
    }

    /* renamed from: $r8$lambda$valozLAQ1W9dglD2AaXYMtyG-E4, reason: not valid java name */
    public static boolean m788$r8$lambda$valozLAQ1W9dglD2AaXYMtyGE4(TextLinkScope textLinkScope) {
        TextLayoutInput layoutInput;
        AnnotatedString annotatedString = textLinkScope.text;
        TextLayoutResult textLayoutResult = textLinkScope.getTextLayoutResult();
        return Intrinsics.areEqual(annotatedString, (textLayoutResult == null || (layoutInput = textLayoutResult.getLayoutInput()) == null) ? null : layoutInput.getText());
    }

    public TextLinkScope(AnnotatedString annotatedString) {
        this.initialText = annotatedString;
        this.text = annotatedString.flatMapAnnotations(new TextLinkScope$$ExternalSyntheticLambda0(0));
    }

    public static AnnotatedString.Range calculateVisibleLinkRange(AnnotatedString.Range range, TextLayoutResult textLayoutResult) {
        int lineEnd = textLayoutResult.multiParagraph.getLineEnd(textLayoutResult.getLineCount() - 1, false);
        if (range.getStart() < lineEnd) {
            return AnnotatedString.Range.copy$default(range, null, 0, Math.min(range.getEnd(), lineEnd), 11);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01ee  */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LinksComposables(androidx.compose.runtime.Composer r24, int r25) {
        /*
            Method dump skipped, instructions count: 586
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.TextLinkScope.LinksComposables(androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void StyleAnnotation(java.lang.Object[] r9, kotlin.jvm.functions.Function1 r10, androidx.compose.runtime.Composer r11, int r12) {
        /*
            Method dump skipped, instructions count: 235
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.TextLinkScope.StyleAnnotation(java.lang.Object[], kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int):void");
    }

    public final AnnotatedString applyAnnotators$foundation() {
        boolean zIsEmpty = this.annotators.isEmpty();
        AnnotatedString styledText = this.text;
        if (!zIsEmpty) {
            TextAnnotatorScope textAnnotatorScope = new TextAnnotatorScope(styledText);
            SnapshotStateList snapshotStateList = this.annotators;
            int size = snapshotStateList.size();
            for (int i = 0; i < size; i++) {
                ((Function1) snapshotStateList.get(i)).invoke(textAnnotatorScope);
            }
            styledText = textAnnotatorScope.getStyledText();
        }
        this.text = styledText;
        return styledText;
    }

    public final AnnotatedString getInitialText$foundation() {
        return this.initialText;
    }

    public final Function0 getShouldMeasureLinks() {
        TextLinkScope$$ExternalSyntheticLambda5 textLinkScope$$ExternalSyntheticLambda5 = new TextLinkScope$$ExternalSyntheticLambda5(0);
        textLinkScope$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        return textLinkScope$$ExternalSyntheticLambda5;
    }

    public final AnnotatedString getText$foundation() {
        return this.text;
    }

    public final TextLayoutResult getTextLayoutResult() {
        return (TextLayoutResult) this.textLayoutResult$delegate.getValue();
    }

    public final void setText$foundation(AnnotatedString annotatedString) {
        this.text = annotatedString;
    }

    public final void setTextLayoutResult(TextLayoutResult textLayoutResult) {
        this.textLayoutResult$delegate.setValue(textLayoutResult);
    }
}
