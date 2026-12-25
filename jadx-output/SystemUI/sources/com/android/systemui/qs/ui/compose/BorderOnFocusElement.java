package com.android.systemui.qs.ui.compose;

import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ClickableElement$$ExternalSyntheticOutline0;
import androidx.compose.foundation.shape.CornerSize;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import com.oplus.systemui.keyguard.helper.LauncherMessenger;
import kotlin.ULong;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class BorderOnFocusElement extends ModifierNodeElement {
    public final long color;
    private final CornerSize cornerSize;
    public final float paddingHorizontal;
    public final float paddingVertical;
    public final float strokeWidth;

    public BorderOnFocusElement(long j, CornerSize cornerSize, float f, float f2, float f3) {
        this.color = j;
        this.cornerSize = cornerSize;
        this.strokeWidth = f;
        this.paddingHorizontal = f2;
        this.paddingVertical = f3;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ boolean all(Function1 function1) {
        return super.all(function1);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ boolean any(Function1 function1) {
        return super.any(function1);
    }

    public final CornerSize component2() {
        return this.cornerSize;
    }

    /* renamed from: copy-3ggKYhI, reason: not valid java name */
    public final BorderOnFocusElement m6552copy3ggKYhI(long j, CornerSize cornerSize, float f, float f2, float f3) {
        return new BorderOnFocusElement(j, cornerSize, f, f2, f3);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public BorderOnFocusNode create() {
        return new BorderOnFocusNode(this.color, this.cornerSize, this.strokeWidth, this.paddingHorizontal, this.paddingVertical);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BorderOnFocusElement)) {
            return false;
        }
        BorderOnFocusElement borderOnFocusElement = (BorderOnFocusElement) obj;
        long j = borderOnFocusElement.color;
        Color.Companion companion = Color.Companion;
        return ULong.m10838equalsimpl0(this.color, j) && Intrinsics.areEqual(this.cornerSize, borderOnFocusElement.cornerSize) && Dp.m4515equalsimpl0(this.strokeWidth, borderOnFocusElement.strokeWidth) && Dp.m4515equalsimpl0(this.paddingHorizontal, borderOnFocusElement.paddingHorizontal) && Dp.m4515equalsimpl0(this.paddingVertical, borderOnFocusElement.paddingVertical);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Object foldIn(Object obj, Function2 function2) {
        return super.foldIn(obj, function2);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Object foldOut(Object obj, Function2 function2) {
        return super.foldOut(obj, function2);
    }

    /* renamed from: getColor-0d7_KjU, reason: not valid java name */
    public final long m6553getColor0d7_KjU() {
        return this.color;
    }

    public final CornerSize getCornerSize() {
        return this.cornerSize;
    }

    /* renamed from: getPaddingHorizontal-D9Ej5fM, reason: not valid java name */
    public final float m6554getPaddingHorizontalD9Ej5fM() {
        return this.paddingHorizontal;
    }

    /* renamed from: getPaddingVertical-D9Ej5fM, reason: not valid java name */
    public final float m6555getPaddingVerticalD9Ej5fM() {
        return this.paddingVertical;
    }

    /* renamed from: getStrokeWidth-D9Ej5fM, reason: not valid java name */
    public final float m6556getStrokeWidthD9Ej5fM() {
        return this.strokeWidth;
    }

    public final int hashCode() {
        Color.Companion companion = Color.Companion;
        int iHashCode = (this.cornerSize.hashCode() + (Long.hashCode(this.color) * 31)) * 31;
        Dp.Companion companion2 = Dp.Companion;
        return Float.hashCode(this.paddingVertical) + ChangeSize$$ExternalSyntheticOutline0.m(this.paddingHorizontal, ChangeSize$$ExternalSyntheticOutline0.m(this.strokeWidth, iHashCode, 31), 31);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(InspectorInfo inspectorInfo) {
        inspectorInfo.setName("borderOnFocus");
        inspectorInfo.getProperties().set(LauncherMessenger.KEY_COLOR, Color.m2994boximpl(this.color));
        inspectorInfo.getProperties().set("cornerSize", this.cornerSize);
        ClickableElement$$ExternalSyntheticOutline0.m(this.paddingHorizontal, ClickableElement$$ExternalSyntheticOutline0.m(this.strokeWidth, inspectorInfo.getProperties(), "strokeWidth", inspectorInfo), "paddingHorizontal", inspectorInfo).set("paddingVertical", Dp.m4512boximpl(this.paddingVertical));
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Modifier then(Modifier modifier) {
        return super.then(modifier);
    }

    public String toString() {
        String strM3003toStringimpl = Color.m3003toStringimpl(this.color);
        CornerSize cornerSize = this.cornerSize;
        String strM4516toStringimpl = Dp.m4516toStringimpl(this.strokeWidth);
        String strM4516toStringimpl2 = Dp.m4516toStringimpl(this.paddingHorizontal);
        String strM4516toStringimpl3 = Dp.m4516toStringimpl(this.paddingVertical);
        StringBuilder sb = new StringBuilder("BorderOnFocusElement(color=");
        sb.append(strM3003toStringimpl);
        sb.append(", cornerSize=");
        sb.append(cornerSize);
        sb.append(", strokeWidth=");
        ConstraintWidget$$ExternalSyntheticOutline0.m(sb, strM4516toStringimpl, ", paddingHorizontal=", strM4516toStringimpl2, ", paddingVertical=");
        return DebugInfo$$ExternalSyntheticOutline0.m(sb, strM4516toStringimpl3, ")");
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void update(BorderOnFocusNode borderOnFocusNode) {
        borderOnFocusNode.m6563setColor8_81llA(this.color);
        borderOnFocusNode.setCornerSize(this.cornerSize);
        borderOnFocusNode.m6566setStrokeWidth0680j_4(this.strokeWidth);
        borderOnFocusNode.m6564setPaddingHorizontal0680j_4(this.paddingHorizontal);
        borderOnFocusNode.m6565setPaddingVertical0680j_4(this.paddingVertical);
    }
}
