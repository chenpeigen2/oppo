package androidx.compose.foundation.text.selection;

import android.view.textclassifier.TextClassification;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.ui.text.TextRange;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TextClassificationResult {
    public final long selection;
    private final CharSequence text;
    private final TextClassification textClassification;

    public TextClassificationResult(CharSequence charSequence, long j, TextClassification textClassification) {
        this.text = charSequence;
        this.selection = j;
        this.textClassification = textClassification;
    }

    public final CharSequence component1() {
        return this.text;
    }

    public final TextClassification component3() {
        return this.textClassification;
    }

    /* renamed from: copy-Sb-Bc2M, reason: not valid java name */
    public final TextClassificationResult m1005copySbBc2M(CharSequence charSequence, long j, TextClassification textClassification) {
        return new TextClassificationResult(charSequence, j, textClassification);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextClassificationResult)) {
            return false;
        }
        TextClassificationResult textClassificationResult = (TextClassificationResult) obj;
        return Intrinsics.areEqual(this.text, textClassificationResult.text) && TextRange.m4214equalsimpl0(this.selection, textClassificationResult.selection) && Intrinsics.areEqual(this.textClassification, textClassificationResult.textClassification);
    }

    /* renamed from: getSelection-d9O1mEE, reason: not valid java name */
    public final long m1006getSelectiond9O1mEE() {
        return this.selection;
    }

    public final CharSequence getText() {
        return this.text;
    }

    public final TextClassification getTextClassification() {
        return this.textClassification;
    }

    public final int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        TextRange.Companion companion = TextRange.Companion;
        return this.textClassification.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(iHashCode, 31, this.selection);
    }

    public String toString() {
        return "TextClassificationResult(text=" + ((Object) this.text) + ", selection=" + ((Object) TextRange.m4220toStringimpl(this.selection)) + ", textClassification=" + this.textClassification + ')';
    }
}
