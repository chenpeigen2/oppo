package androidx.compose.foundation.text.input;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.internal.ToCharArray_androidKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TextFieldCharSequence implements CharSequence {
    private final List<AnnotatedString.Range> composingAnnotations;
    private final TextRange composition;
    private final Pair<TextHighlightType, TextRange> highlight;
    private final List<AnnotatedString.Range> outputAnnotations;
    public final long selection;
    private final CharSequence text;

    public TextFieldCharSequence(CharSequence charSequence, long j, TextRange textRange, Pair pair, List list, List list2, int i) {
        textRange = (i & 4) != 0 ? null : textRange;
        pair = (i & 8) != 0 ? null : pair;
        list = (i & 16) != 0 ? null : list;
        list2 = (i & 32) != 0 ? null : list2;
        this.composingAnnotations = list;
        this.outputAnnotations = list2;
        this.text = charSequence instanceof TextFieldCharSequence ? ((TextFieldCharSequence) charSequence).text : charSequence;
        this.selection = TextRangeKt.m4222coerceIn8ffj60Q(charSequence.length(), j);
        this.composition = textRange != null ? TextRange.m4211boximpl(TextRangeKt.m4222coerceIn8ffj60Q(charSequence.length(), textRange.packedValue)) : null;
        this.highlight = pair != null ? Pair.copy$default(pair, null, TextRange.m4211boximpl(TextRangeKt.m4222coerceIn8ffj60Q(charSequence.length(), ((TextRange) pair.getSecond()).packedValue)), 1) : null;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        return this.text.charAt(i);
    }

    public final boolean contentEquals(CharSequence charSequence) {
        return StringsKt__StringsJVMKt.contentEquals(this.text, charSequence);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || TextFieldCharSequence.class != obj.getClass()) {
            return false;
        }
        TextFieldCharSequence textFieldCharSequence = (TextFieldCharSequence) obj;
        return TextRange.m4214equalsimpl0(this.selection, textFieldCharSequence.selection) && Intrinsics.areEqual(this.composition, textFieldCharSequence.composition) && Intrinsics.areEqual(this.highlight, textFieldCharSequence.highlight) && Intrinsics.areEqual(this.composingAnnotations, textFieldCharSequence.composingAnnotations) && contentEquals(textFieldCharSequence.text);
    }

    public final List<AnnotatedString.Range> getComposingAnnotations() {
        return this.composingAnnotations;
    }

    /* renamed from: getComposition-MzsxiRA, reason: not valid java name */
    public final TextRange m812getCompositionMzsxiRA() {
        return this.composition;
    }

    public final Pair<TextHighlightType, TextRange> getHighlight() {
        return this.highlight;
    }

    public int getLength() {
        return this.text.length();
    }

    public final List<AnnotatedString.Range> getOutputAnnotations() {
        return this.outputAnnotations;
    }

    /* renamed from: getSelection-d9O1mEE, reason: not valid java name */
    public final long m813getSelectiond9O1mEE() {
        return this.selection;
    }

    public final CharSequence getText() {
        return this.text;
    }

    public final int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        long j = this.selection;
        TextRange.Companion companion = TextRange.Companion;
        int iM = ChangeSize$$ExternalSyntheticOutline0.m(iHashCode, 31, j);
        TextRange textRange = this.composition;
        int iHashCode2 = (iM + (textRange != null ? Long.hashCode(textRange.packedValue) : 0)) * 31;
        Pair<TextHighlightType, TextRange> pair = this.highlight;
        int iHashCode3 = (iHashCode2 + (pair != null ? pair.hashCode() : 0)) * 31;
        List<AnnotatedString.Range> list = this.composingAnnotations;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ int length() {
        return getLength();
    }

    public final boolean shouldShowSelection() {
        return this.highlight == null;
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i, int i2) {
        return this.text.subSequence(i, i2);
    }

    public final void toCharArray(char[] cArr, int i, int i2, int i3) {
        ToCharArray_androidKt.toCharArray(this.text, cArr, i, i2, i3);
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return this.text.toString();
    }
}
