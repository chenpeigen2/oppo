package androidx.compose.foundation.text.input;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.foundation.text.input.internal.ChangeTracker;
import androidx.compose.foundation.text.input.internal.OffsetMappingCalculator;
import androidx.compose.foundation.text.input.internal.PartialGapBuffer;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.ParagraphStyle;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TextFieldBuffer implements Appendable {
    private ChangeTracker backingChangeTracker;
    private final PartialGapBuffer buffer;
    public boolean canCallAddStyle;
    private MutableVector composingAnnotations;
    private TextRange composition;
    private Pair<TextHighlightType, TextRange> highlight;
    private final OffsetMappingCalculator offsetMappingCalculator;
    private final TextFieldCharSequence originalValue;
    private List<AnnotatedString.Range> outputTransformationAnnotations;
    public long selectionInChars;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface ChangeList {
        int getChangeCount();
    }

    public TextFieldBuffer(TextFieldCharSequence textFieldCharSequence, ChangeTracker changeTracker, TextFieldCharSequence textFieldCharSequence2, OffsetMappingCalculator offsetMappingCalculator) {
        this.originalValue = textFieldCharSequence2;
        this.offsetMappingCalculator = offsetMappingCalculator;
        this.buffer = new PartialGapBuffer(textFieldCharSequence);
        MutableVector mutableVector = null;
        this.backingChangeTracker = changeTracker != null ? new ChangeTracker(changeTracker) : null;
        this.selectionInChars = textFieldCharSequence.m813getSelectiond9O1mEE();
        this.composition = textFieldCharSequence.m812getCompositionMzsxiRA();
        List<AnnotatedString.Range> composingAnnotations = textFieldCharSequence.getComposingAnnotations();
        if (composingAnnotations != null && !composingAnnotations.isEmpty()) {
            int size = textFieldCharSequence.getComposingAnnotations().size();
            AnnotatedString.Range[] rangeArr = new AnnotatedString.Range[size];
            for (int i = 0; i < size; i++) {
                rangeArr[i] = textFieldCharSequence.getComposingAnnotations().get(i);
            }
            mutableVector = new MutableVector(rangeArr, size);
        }
        this.composingAnnotations = mutableVector;
        this.canCallAddStyle = this.offsetMappingCalculator != null;
    }

    public static /* synthetic */ void getChanges$annotations() {
    }

    /* renamed from: setComposition-OEnZFl4, reason: not valid java name */
    private final void m803setCompositionOEnZFl4(TextRange textRange) {
        if (textRange != null && !TextRange.m4215getCollapsedimpl(textRange.packedValue)) {
            this.composition = textRange;
            return;
        }
        this.composition = null;
        MutableVector mutableVector = this.composingAnnotations;
        if (mutableVector != null) {
            mutableVector.clear();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: toTextFieldCharSequence-wFTz33Y$foundation$default, reason: not valid java name */
    public static /* synthetic */ TextFieldCharSequence m804toTextFieldCharSequencewFTz33Y$foundation$default(TextFieldBuffer textFieldBuffer, long j, TextRange textRange, List list, int i) {
        List listAsMutableList;
        if ((i & 1) != 0) {
            j = textFieldBuffer.m807getSelectiond9O1mEE();
        }
        long j2 = j;
        if ((i & 2) != 0) {
            textRange = textFieldBuffer.composition;
        }
        TextRange textRange2 = textRange;
        MutableVector mutableVector = textFieldBuffer.composingAnnotations;
        return textFieldBuffer.m810toTextFieldCharSequencewFTz33Y$foundation(j2, textRange2, (mutableVector == null || (listAsMutableList = mutableVector.asMutableList()) == null || listAsMutableList.isEmpty()) ? null : listAsMutableList, (i & 8) != 0 ? null : list);
    }

    public final void addAnnotation$foundation(AnnotatedString.Annotation annotation, int i, int i2) {
        if (!this.canCallAddStyle) {
            InlineClassHelperKt.throwIllegalStateException("You can add styling to a [TextFieldBuffer] only from an [OutputTransformation].");
        }
        if (this.outputTransformationAnnotations == null) {
            this.outputTransformationAnnotations = new ArrayList();
        }
        List<AnnotatedString.Range> list = this.outputTransformationAnnotations;
        if (list != null) {
            list.add(new AnnotatedString.Range(annotation, i, i2));
        }
    }

    public final void addStyle(SpanStyle spanStyle, int i, int i2) {
        addAnnotation$foundation(spanStyle, i, i2);
    }

    @Override // java.lang.Appendable
    public Appendable append(CharSequence charSequence) {
        if (charSequence != null) {
            onTextWillChange(getLength(), getLength(), charSequence.length());
            PartialGapBuffer partialGapBuffer = this.buffer;
            partialGapBuffer.replace(partialGapBuffer.getLength(), this.buffer.getLength(), charSequence, 0, charSequence.length());
        }
        return this;
    }

    public final CharSequence asCharSequence() {
        return this.buffer;
    }

    public final void clearHighlight$foundation() {
        this.highlight = null;
    }

    public final void commitComposition$foundation() {
        m803setCompositionOEnZFl4(null);
    }

    public final boolean getCanCallAddStyle$foundation() {
        return this.canCallAddStyle;
    }

    public final ChangeTracker getChangeTracker$foundation() {
        ChangeTracker changeTracker = this.backingChangeTracker;
        if (changeTracker != null) {
            return changeTracker;
        }
        ChangeTracker changeTracker2 = new ChangeTracker(null);
        this.backingChangeTracker = changeTracker2;
        return changeTracker2;
    }

    public final ChangeList getChanges() {
        return getChangeTracker$foundation();
    }

    public final MutableVector getComposingAnnotations$foundation() {
        return this.composingAnnotations;
    }

    /* renamed from: getComposition-MzsxiRA$foundation, reason: not valid java name */
    public final TextRange m805getCompositionMzsxiRA$foundation() {
        return this.composition;
    }

    public final Pair<TextHighlightType, TextRange> getHighlight$foundation() {
        return this.highlight;
    }

    public final int getLength() {
        return this.buffer.getLength();
    }

    /* renamed from: getOriginalSelection-d9O1mEE, reason: not valid java name */
    public final long m806getOriginalSelectiond9O1mEE() {
        return this.originalValue.m813getSelectiond9O1mEE();
    }

    public final CharSequence getOriginalText() {
        return this.originalValue.getText();
    }

    public final TextFieldCharSequence getOriginalValue$foundation() {
        return this.originalValue;
    }

    public final List<AnnotatedString.Range> getOutputTransformationAnnotations$foundation() {
        return this.outputTransformationAnnotations;
    }

    /* renamed from: getSelection-d9O1mEE, reason: not valid java name */
    public final long m807getSelectiond9O1mEE() {
        return this.selectionInChars;
    }

    public final boolean hasComposition$foundation() {
        return this.composition != null;
    }

    public final void onTextWillChange(int i, int i2, int i3) {
        getChangeTracker$foundation().trackChange(i, i2, i3);
        OffsetMappingCalculator offsetMappingCalculator = this.offsetMappingCalculator;
        if (offsetMappingCalculator != null) {
            offsetMappingCalculator.recordEditOperation(i, i2, i3);
        }
        this.selectionInChars = TextFieldBufferKt.m811adjustTextRangevJH6DeI(i, i2, i3, m807getSelectiond9O1mEE());
    }

    public final void replace(int i, int i2, CharSequence charSequence) {
        replace$foundation(i, i2, charSequence, 0, charSequence.length());
    }

    public final void replace$foundation(int i, int i2, CharSequence charSequence, int i3, int i4) {
        if (!(i <= i2)) {
            InlineClassHelperKt.throwIllegalArgumentException("Expected start=" + i + " <= end=" + i2);
        }
        if (!(i3 <= i4)) {
            InlineClassHelperKt.throwIllegalArgumentException("Expected textStart=" + i3 + " <= textEnd=" + i4);
        }
        int iCoerceIn = RangesKt___RangesKt.coerceIn(i, 0, getLength());
        int iCoerceIn2 = RangesKt___RangesKt.coerceIn(i2, 0, getLength());
        int iCoerceIn3 = RangesKt___RangesKt.coerceIn(i3, 0, charSequence.length());
        int iCoerceIn4 = RangesKt___RangesKt.coerceIn(i4, 0, charSequence.length());
        onTextWillChange(iCoerceIn, iCoerceIn2, iCoerceIn4 - iCoerceIn3);
        this.buffer.replace(iCoerceIn, iCoerceIn2, charSequence, iCoerceIn3, iCoerceIn4);
        m803setCompositionOEnZFl4(null);
        this.highlight = null;
    }

    public final void revertAllChanges() {
        replace(0, getLength(), this.originalValue.toString());
        m809setSelection5zctL8(this.originalValue.m813getSelectiond9O1mEE());
        getChangeTracker$foundation().clearChanges();
    }

    public final void setCanCallAddStyle$foundation(boolean z) {
        this.canCallAddStyle = z;
    }

    public final void setComposition$foundation(int i, int i2, List<AnnotatedString.Range> list) {
        if (i < 0 || i > this.buffer.getLength()) {
            Regex$$ExternalSyntheticBUOutline0.m(this.buffer.getLength(), ListPopupWindow$$ExternalSyntheticOutline0.m(i, "start (", ") offset is outside of text region "));
            return;
        }
        if (i2 < 0 || i2 > this.buffer.getLength()) {
            Regex$$ExternalSyntheticBUOutline0.m(this.buffer.getLength(), ListPopupWindow$$ExternalSyntheticOutline0.m(i2, "end (", ") offset is outside of text region "));
            return;
        }
        if (i >= i2) {
            Path$$ExternalSyntheticBUOutline0.m(TextFieldBuffer$$ExternalSyntheticOutline0.m(i, i2, "Do not set reversed or empty range: ", " > "));
            return;
        }
        m803setCompositionOEnZFl4(TextRange.m4211boximpl(TextRangeKt.TextRange(i, i2)));
        MutableVector mutableVector = this.composingAnnotations;
        if (mutableVector != null) {
            mutableVector.clear();
        }
        List<AnnotatedString.Range> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        if (this.composingAnnotations == null) {
            this.composingAnnotations = new MutableVector(new AnnotatedString.Range[16], 0);
        }
        int size = list2.size();
        for (int i3 = 0; i3 < size; i3++) {
            AnnotatedString.Range range = list.get(i3);
            MutableVector mutableVector2 = this.composingAnnotations;
            if (mutableVector2 != null) {
                mutableVector2.add(AnnotatedString.Range.copy$default(range, null, range.getStart() + i, range.getEnd() + i, 9));
            }
        }
    }

    /* renamed from: setHighlight-K7f2yys$foundation, reason: not valid java name */
    public final void m808setHighlightK7f2yys$foundation(int i, int i2, int i3) {
        if (i2 >= i3) {
            Path$$ExternalSyntheticBUOutline0.m(TextFieldBuffer$$ExternalSyntheticOutline0.m(i2, i3, "Do not set reversed or empty range: ", " > "));
            return;
        }
        int iCoerceIn = RangesKt___RangesKt.coerceIn(i2, 0, getLength());
        int iCoerceIn2 = RangesKt___RangesKt.coerceIn(i3, 0, getLength());
        TextHighlightType textHighlightType = new TextHighlightType();
        textHighlightType.value = i;
        VarHandle.storeStoreFence();
        this.highlight = new Pair<>(textHighlightType, TextRange.m4211boximpl(TextRangeKt.TextRange(iCoerceIn, iCoerceIn2)));
    }

    public final void setOutputTransformationAnnotations$foundation(List<AnnotatedString.Range> list) {
        this.outputTransformationAnnotations = list;
    }

    /* renamed from: setSelection-5zc-tL8, reason: not valid java name */
    public final void m809setSelection5zctL8(long j) {
        long jTextRange = TextRangeKt.TextRange(0, getLength());
        if (!TextRange.m4212contains5zctL8(jTextRange, j)) {
            InlineClassHelperKt.throwIllegalArgumentException("Expected " + ((Object) TextRange.m4220toStringimpl(j)) + " to be in " + ((Object) TextRange.m4220toStringimpl(jTextRange)));
        }
        this.selectionInChars = j;
        this.highlight = null;
    }

    public final void setTextIfChanged$foundation(CharSequence charSequence) {
        int i;
        int i2;
        PartialGapBuffer partialGapBuffer = this.buffer;
        int length = partialGapBuffer.length();
        int length2 = charSequence.length();
        boolean z = false;
        if (partialGapBuffer.length() <= 0 || charSequence.length() <= 0) {
            i = 0;
            i2 = 0;
        } else {
            int i3 = 0;
            int i4 = 0;
            boolean z2 = false;
            while (true) {
                if (!z) {
                    if (partialGapBuffer.charAt(i3) == charSequence.charAt(i4)) {
                        i3++;
                        i4++;
                    } else {
                        z = true;
                    }
                }
                if (!z2) {
                    if (partialGapBuffer.charAt(length - 1) == charSequence.charAt(length2 - 1)) {
                        length--;
                        length2--;
                    } else {
                        z2 = true;
                    }
                }
                if (i3 >= length || i4 >= length2 || (z && z2)) {
                    break;
                }
            }
            i = i3;
            i2 = i4;
        }
        int i5 = length;
        int i6 = length2;
        if (i < i5 || i2 < i6) {
            replace$foundation(i, i5, charSequence, i2, i6);
        }
    }

    public String toString() {
        return this.buffer.toString();
    }

    /* renamed from: toTextFieldCharSequence-wFTz33Y$foundation, reason: not valid java name */
    public final TextFieldCharSequence m810toTextFieldCharSequencewFTz33Y$foundation(long j, TextRange textRange, List<AnnotatedString.Range> list, List<AnnotatedString.Range> list2) {
        return new TextFieldCharSequence(this.buffer.toString(), j, textRange, null, list, list2, 8);
    }

    public final void addStyle(ParagraphStyle paragraphStyle, int i, int i2) {
        addAnnotation$foundation(paragraphStyle, i, i2);
    }

    @Override // java.lang.Appendable
    public Appendable append(CharSequence charSequence, int i, int i2) {
        if (charSequence != null) {
            onTextWillChange(getLength(), getLength(), i2 - i);
            PartialGapBuffer partialGapBuffer = this.buffer;
            int length = partialGapBuffer.getLength();
            int length2 = this.buffer.getLength();
            CharSequence charSequenceSubSequence = charSequence.subSequence(i, i2);
            partialGapBuffer.replace(length, length2, charSequenceSubSequence, 0, charSequenceSubSequence.length());
        }
        return this;
    }

    @Override // java.lang.Appendable
    public Appendable append(char c) {
        onTextWillChange(getLength(), getLength(), 1);
        PartialGapBuffer partialGapBuffer = this.buffer;
        int length = partialGapBuffer.getLength();
        int length2 = this.buffer.getLength();
        String strValueOf = String.valueOf(c);
        partialGapBuffer.replace(length, length2, strValueOf, 0, strValueOf.length());
        return this;
    }

    public /* synthetic */ TextFieldBuffer(TextFieldCharSequence textFieldCharSequence, ChangeTracker changeTracker, TextFieldCharSequence textFieldCharSequence2, OffsetMappingCalculator offsetMappingCalculator, int i) {
        this(textFieldCharSequence, (i & 2) != 0 ? null : changeTracker, (i & 4) != 0 ? textFieldCharSequence : textFieldCharSequence2, (i & 8) != 0 ? null : offsetMappingCalculator);
    }
}
