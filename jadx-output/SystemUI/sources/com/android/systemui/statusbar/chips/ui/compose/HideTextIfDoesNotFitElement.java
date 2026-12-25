package com.android.systemui.statusbar.chips.ui.compose;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.internal.RecordingInputConnection$$ExternalSyntheticOutline0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.text.TextMeasurer;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.Dp;
import androidx.core.provider.FontRequest$$ExternalSyntheticOutline0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class HideTextIfDoesNotFitElement extends ModifierNodeElement {
    public final float endPadding;
    public final float maxTextWidth;
    public final float startPadding;
    private final String text;
    private final TextMeasurer textMeasurer;
    private final TextStyle textStyle;

    public HideTextIfDoesNotFitElement(String str, TextStyle textStyle, TextMeasurer textMeasurer, float f, float f2, float f3) {
        this.text = str;
        this.textStyle = textStyle;
        this.textMeasurer = textMeasurer;
        this.maxTextWidth = f;
        this.startPadding = f2;
        this.endPadding = f3;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ boolean all(Function1 function1) {
        return super.all(function1);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ boolean any(Function1 function1) {
        return super.any(function1);
    }

    public final String component1() {
        return this.text;
    }

    public final TextStyle component2() {
        return this.textStyle;
    }

    public final TextMeasurer component3() {
        return this.textMeasurer;
    }

    /* renamed from: copy-K3kv9t0, reason: not valid java name */
    public final HideTextIfDoesNotFitElement m6716copyK3kv9t0(String str, TextStyle textStyle, TextMeasurer textMeasurer, float f, float f2, float f3) {
        return new HideTextIfDoesNotFitElement(str, textStyle, textMeasurer, f, f2, f3);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public HideTextIfDoesNotFitNode create() {
        return new HideTextIfDoesNotFitNode(this.text, this.textStyle, this.textMeasurer, this.maxTextWidth, this.startPadding, this.endPadding);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HideTextIfDoesNotFitElement)) {
            return false;
        }
        HideTextIfDoesNotFitElement hideTextIfDoesNotFitElement = (HideTextIfDoesNotFitElement) obj;
        return Intrinsics.areEqual(this.text, hideTextIfDoesNotFitElement.text) && Intrinsics.areEqual(this.textStyle, hideTextIfDoesNotFitElement.textStyle) && Intrinsics.areEqual(this.textMeasurer, hideTextIfDoesNotFitElement.textMeasurer) && Dp.m4515equalsimpl0(this.maxTextWidth, hideTextIfDoesNotFitElement.maxTextWidth) && Dp.m4515equalsimpl0(this.startPadding, hideTextIfDoesNotFitElement.startPadding) && Dp.m4515equalsimpl0(this.endPadding, hideTextIfDoesNotFitElement.endPadding);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Object foldIn(Object obj, Function2 function2) {
        return super.foldIn(obj, function2);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Object foldOut(Object obj, Function2 function2) {
        return super.foldOut(obj, function2);
    }

    /* renamed from: getEndPadding-D9Ej5fM, reason: not valid java name */
    public final float m6717getEndPaddingD9Ej5fM() {
        return this.endPadding;
    }

    /* renamed from: getMaxTextWidth-D9Ej5fM, reason: not valid java name */
    public final float m6718getMaxTextWidthD9Ej5fM() {
        return this.maxTextWidth;
    }

    /* renamed from: getStartPadding-D9Ej5fM, reason: not valid java name */
    public final float m6719getStartPaddingD9Ej5fM() {
        return this.startPadding;
    }

    public final String getText() {
        return this.text;
    }

    public final TextMeasurer getTextMeasurer() {
        return this.textMeasurer;
    }

    public final TextStyle getTextStyle() {
        return this.textStyle;
    }

    public final int hashCode() {
        int iHashCode = (this.textMeasurer.hashCode() + RecordingInputConnection$$ExternalSyntheticOutline0.m(this.textStyle, this.text.hashCode() * 31, 31)) * 31;
        Dp.Companion companion = Dp.Companion;
        return Float.hashCode(this.endPadding) + ChangeSize$$ExternalSyntheticOutline0.m(this.startPadding, ChangeSize$$ExternalSyntheticOutline0.m(this.maxTextWidth, iHashCode, 31), 31);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Modifier then(Modifier modifier) {
        return super.then(modifier);
    }

    public String toString() {
        String str = this.text;
        TextStyle textStyle = this.textStyle;
        TextMeasurer textMeasurer = this.textMeasurer;
        String strM4516toStringimpl = Dp.m4516toStringimpl(this.maxTextWidth);
        String strM4516toStringimpl2 = Dp.m4516toStringimpl(this.startPadding);
        String strM4516toStringimpl3 = Dp.m4516toStringimpl(this.endPadding);
        StringBuilder sb = new StringBuilder("HideTextIfDoesNotFitElement(text=");
        sb.append(str);
        sb.append(", textStyle=");
        sb.append(textStyle);
        sb.append(", textMeasurer=");
        sb.append(textMeasurer);
        sb.append(", maxTextWidth=");
        sb.append(strM4516toStringimpl);
        sb.append(", startPadding=");
        return FontRequest$$ExternalSyntheticOutline0.m(sb, strM4516toStringimpl2, ", endPadding=", strM4516toStringimpl3, ")");
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void update(HideTextIfDoesNotFitNode hideTextIfDoesNotFitNode) {
        hideTextIfDoesNotFitNode.setText(this.text);
        hideTextIfDoesNotFitNode.setTextStyle(this.textStyle);
        hideTextIfDoesNotFitNode.setTextMeasurer(this.textMeasurer);
        hideTextIfDoesNotFitNode.m6725setMaxTextWidth0680j_4(this.maxTextWidth);
        hideTextIfDoesNotFitNode.m6726setStartPadding0680j_4(this.startPadding);
        hideTextIfDoesNotFitNode.m6724setEndPadding0680j_4(this.endPadding);
    }
}
