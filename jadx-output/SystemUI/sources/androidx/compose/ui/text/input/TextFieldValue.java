package androidx.compose.ui.text.input;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.saveable.SaverKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class TextFieldValue {
    public static final Companion Companion = new Companion();
    private static final Saver Saver = SaverKt.Saver(new TextFieldValue$$ExternalSyntheticLambda0(), new TextFieldValue$$ExternalSyntheticLambda1());
    private final AnnotatedString annotatedString;
    private final TextRange composition;
    public final long selection;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final Saver getSaver() {
            return TextFieldValue.Saver;
        }
    }

    public TextFieldValue(AnnotatedString annotatedString, long j, TextRange textRange) {
        TextRange textRangeM4211boximpl;
        this.annotatedString = annotatedString;
        this.selection = TextRangeKt.m4222coerceIn8ffj60Q(getText().length(), j);
        if (textRange != null) {
            textRangeM4211boximpl = TextRange.m4211boximpl(TextRangeKt.m4222coerceIn8ffj60Q(getText().length(), textRange.packedValue));
        } else {
            textRangeM4211boximpl = null;
        }
        this.composition = textRangeM4211boximpl;
    }

    /* renamed from: copy-3r_uNRQ$default, reason: not valid java name */
    public static /* synthetic */ TextFieldValue m4358copy3r_uNRQ$default(TextFieldValue textFieldValue, AnnotatedString annotatedString, long j, int i) {
        if ((i & 1) != 0) {
            annotatedString = textFieldValue.annotatedString;
        }
        if ((i & 2) != 0) {
            j = textFieldValue.selection;
        }
        return textFieldValue.m4360copy3r_uNRQ(annotatedString, j, (i & 4) != 0 ? textFieldValue.composition : null);
    }

    /* renamed from: copy-3r_uNRQ, reason: not valid java name */
    public final TextFieldValue m4361copy3r_uNRQ(String str, long j, TextRange textRange) {
        return new TextFieldValue(new AnnotatedString(str), j, textRange);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextFieldValue)) {
            return false;
        }
        TextFieldValue textFieldValue = (TextFieldValue) obj;
        return TextRange.m4214equalsimpl0(this.selection, textFieldValue.selection) && Intrinsics.areEqual(this.composition, textFieldValue.composition) && Intrinsics.areEqual(this.annotatedString, textFieldValue.annotatedString);
    }

    public final AnnotatedString getAnnotatedString() {
        return this.annotatedString;
    }

    /* renamed from: getComposition-MzsxiRA, reason: not valid java name */
    public final TextRange m4362getCompositionMzsxiRA() {
        return this.composition;
    }

    /* renamed from: getSelection-d9O1mEE, reason: not valid java name */
    public final long m4363getSelectiond9O1mEE() {
        return this.selection;
    }

    public final String getText() {
        return this.annotatedString.getText();
    }

    public final int hashCode() {
        int iHashCode = this.annotatedString.hashCode() * 31;
        TextRange.Companion companion = TextRange.Companion;
        int iM = ChangeSize$$ExternalSyntheticOutline0.m(iHashCode, 31, this.selection);
        TextRange textRange = this.composition;
        return iM + (textRange != null ? Long.hashCode(textRange.packedValue) : 0);
    }

    public String toString() {
        return "TextFieldValue(text='" + ((Object) this.annotatedString) + "', selection=" + ((Object) TextRange.m4220toStringimpl(this.selection)) + ", composition=" + this.composition + ')';
    }

    /* renamed from: copy-3r_uNRQ, reason: not valid java name */
    public final TextFieldValue m4360copy3r_uNRQ(AnnotatedString annotatedString, long j, TextRange textRange) {
        return new TextFieldValue(annotatedString, j, textRange);
    }

    public TextFieldValue(int i, String str, long j) {
        this(new AnnotatedString((i & 1) != 0 ? "" : str), (i & 2) != 0 ? TextRange.Companion.m4221getZerod9O1mEE() : j, (TextRange) null);
    }
}
