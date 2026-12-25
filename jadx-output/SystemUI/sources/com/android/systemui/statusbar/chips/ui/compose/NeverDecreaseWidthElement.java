package com.android.systemui.statusbar.chips.ui.compose;

import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.unit.Density;
import java.util.Locale;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class NeverDecreaseWidthElement extends ModifierNodeElement {
    private final Density density;
    private final Locale locale;
    public final int textLength;

    public NeverDecreaseWidthElement(Density density, Locale locale, int i) {
        this.density = density;
        this.locale = locale;
        this.textLength = i;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ boolean all(Function1 function1) {
        return super.all(function1);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ boolean any(Function1 function1) {
        return super.any(function1);
    }

    public final Density component1() {
        return this.density;
    }

    public final Locale component2() {
        return this.locale;
    }

    public final NeverDecreaseWidthElement copy(Density density, Locale locale, int i) {
        return new NeverDecreaseWidthElement(density, locale, i);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public NeverDecreaseWidthNode create() {
        return new NeverDecreaseWidthNode(this.density, this.locale, this.textLength);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NeverDecreaseWidthElement)) {
            return false;
        }
        NeverDecreaseWidthElement neverDecreaseWidthElement = (NeverDecreaseWidthElement) obj;
        return Intrinsics.areEqual(this.density, neverDecreaseWidthElement.density) && Intrinsics.areEqual(this.locale, neverDecreaseWidthElement.locale) && this.textLength == neverDecreaseWidthElement.textLength;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Object foldIn(Object obj, Function2 function2) {
        return super.foldIn(obj, function2);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Object foldOut(Object obj, Function2 function2) {
        return super.foldOut(obj, function2);
    }

    public final Density getDensity() {
        return this.density;
    }

    public final Locale getLocale() {
        return this.locale;
    }

    public final int getTextLength() {
        return this.textLength;
    }

    public final int hashCode() {
        int iHashCode = this.density.hashCode() * 31;
        Locale locale = this.locale;
        return Integer.hashCode(this.textLength) + ((iHashCode + (locale == null ? 0 : locale.hashCode())) * 31);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Modifier then(Modifier modifier) {
        return super.then(modifier);
    }

    public String toString() {
        Density density = this.density;
        Locale locale = this.locale;
        StringBuilder sb = new StringBuilder("NeverDecreaseWidthElement(density=");
        sb.append(density);
        sb.append(", locale=");
        sb.append(locale);
        sb.append(", textLength=");
        return SurfaceContainer$$ExternalSyntheticOutline0.m(this.textLength, ")", sb);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void update(NeverDecreaseWidthNode neverDecreaseWidthNode) {
        neverDecreaseWidthNode.setTextLength(this.textLength);
        neverDecreaseWidthNode.setLocale(this.locale);
        neverDecreaseWidthNode.setDensity(this.density);
    }
}
