package com.android.systemui.notifications.intelligence.rules.ui.viewmodel;

import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextStyle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class TextStyles {
    private final SpanStyle ambiguousValueSpanStyle;
    private final TextStyle defaultStyle;
    private final SpanStyle specifiedValueSpanStyle;

    public TextStyles(TextStyle textStyle, SpanStyle spanStyle, SpanStyle spanStyle2) {
        this.defaultStyle = textStyle;
        this.specifiedValueSpanStyle = spanStyle;
        this.ambiguousValueSpanStyle = spanStyle2;
    }

    public final TextStyle component1() {
        return this.defaultStyle;
    }

    public final SpanStyle component2() {
        return this.specifiedValueSpanStyle;
    }

    public final SpanStyle component3() {
        return this.ambiguousValueSpanStyle;
    }

    public final TextStyles copy(TextStyle textStyle, SpanStyle spanStyle, SpanStyle spanStyle2) {
        return new TextStyles(textStyle, spanStyle, spanStyle2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextStyles)) {
            return false;
        }
        TextStyles textStyles = (TextStyles) obj;
        return Intrinsics.areEqual(this.defaultStyle, textStyles.defaultStyle) && Intrinsics.areEqual(this.specifiedValueSpanStyle, textStyles.specifiedValueSpanStyle) && Intrinsics.areEqual(this.ambiguousValueSpanStyle, textStyles.ambiguousValueSpanStyle);
    }

    public final SpanStyle getAmbiguousValueSpanStyle() {
        return this.ambiguousValueSpanStyle;
    }

    public final TextStyle getDefaultStyle() {
        return this.defaultStyle;
    }

    public final SpanStyle getSpecifiedValueSpanStyle() {
        return this.specifiedValueSpanStyle;
    }

    public final int hashCode() {
        return this.ambiguousValueSpanStyle.hashCode() + ((this.specifiedValueSpanStyle.hashCode() + (this.defaultStyle.hashCode() * 31)) * 31);
    }

    public String toString() {
        return "TextStyles(defaultStyle=" + this.defaultStyle + ", specifiedValueSpanStyle=" + this.specifiedValueSpanStyle + ", ambiguousValueSpanStyle=" + this.ambiguousValueSpanStyle + ")";
    }
}
