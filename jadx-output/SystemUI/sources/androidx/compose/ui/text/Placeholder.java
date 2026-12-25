package androidx.compose.ui.text;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.ui.text.internal.InlineClassHelperKt;
import androidx.compose.ui.unit.TextUnit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class Placeholder {
    public final long height;
    public final int placeholderVerticalAlign;
    public final long width;

    public Placeholder(long j, long j2, int i) {
        this.width = j;
        this.height = j2;
        this.placeholderVerticalAlign = i;
        TextUnit.Companion companion = TextUnit.Companion;
        if ((j & 1095216660480L) == 0) {
            InlineClassHelperKt.throwIllegalArgumentException("width cannot be TextUnit.Unspecified");
        }
        if ((j2 & 1095216660480L) == 0) {
            InlineClassHelperKt.throwIllegalArgumentException("height cannot be TextUnit.Unspecified");
        }
    }

    /* renamed from: copy-K8Q-__8, reason: not valid java name */
    public final Placeholder m4165copyK8Q__8(long j, long j2, int i) {
        return new Placeholder(j, j2, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Placeholder)) {
            return false;
        }
        Placeholder placeholder = (Placeholder) obj;
        return TextUnit.m4583equalsimpl0(this.width, placeholder.width) && TextUnit.m4583equalsimpl0(this.height, placeholder.height) && this.placeholderVerticalAlign == placeholder.placeholderVerticalAlign;
    }

    /* renamed from: getHeight-XSAIIZE, reason: not valid java name */
    public final long m4166getHeightXSAIIZE() {
        return this.height;
    }

    /* renamed from: getPlaceholderVerticalAlign-J6kI3mc, reason: not valid java name */
    public final int m4167getPlaceholderVerticalAlignJ6kI3mc() {
        return this.placeholderVerticalAlign;
    }

    /* renamed from: getWidth-XSAIIZE, reason: not valid java name */
    public final long m4168getWidthXSAIIZE() {
        return this.width;
    }

    public final int hashCode() {
        TextUnit.Companion companion = TextUnit.Companion;
        return Integer.hashCode(this.placeholderVerticalAlign) + ChangeSize$$ExternalSyntheticOutline0.m(Long.hashCode(this.width) * 31, 31, this.height);
    }

    public String toString() {
        return "Placeholder(width=" + ((Object) TextUnit.m4587toStringimpl(this.width)) + ", height=" + ((Object) TextUnit.m4587toStringimpl(this.height)) + ", placeholderVerticalAlign=" + ((Object) PlaceholderVerticalAlign.m4169toStringimpl(this.placeholderVerticalAlign)) + ')';
    }
}
