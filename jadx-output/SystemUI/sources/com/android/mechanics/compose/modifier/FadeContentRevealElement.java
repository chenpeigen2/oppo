package com.android.mechanics.compose.modifier;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.platform.InspectorInfo;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class FadeContentRevealElement extends ModifierNodeElement {
    public final float deltaY;
    private final String label;

    public FadeContentRevealElement(float f, String str) {
        this.deltaY = f;
        this.label = str;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ boolean all(Function1 function1) {
        return super.all(function1);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ boolean any(Function1 function1) {
        return super.any(function1);
    }

    public final String component2() {
        return this.label;
    }

    public final FadeContentRevealElement copy(float f, String str) {
        return new FadeContentRevealElement(f, str);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public FadeContentRevealNode create() {
        return new FadeContentRevealNode(this.deltaY, this.label);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FadeContentRevealElement)) {
            return false;
        }
        FadeContentRevealElement fadeContentRevealElement = (FadeContentRevealElement) obj;
        return Float.compare(this.deltaY, fadeContentRevealElement.deltaY) == 0 && Intrinsics.areEqual(this.label, fadeContentRevealElement.label);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Object foldIn(Object obj, Function2 function2) {
        return super.foldIn(obj, function2);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Object foldOut(Object obj, Function2 function2) {
        return super.foldOut(obj, function2);
    }

    public final float getDeltaY() {
        return this.deltaY;
    }

    public final String getLabel() {
        return this.label;
    }

    public final int hashCode() {
        int iHashCode = Float.hashCode(this.deltaY) * 31;
        String str = this.label;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(InspectorInfo inspectorInfo) {
        inspectorInfo.setName("fadeContentReveal");
        inspectorInfo.getProperties().set("deltaY", Float.valueOf(this.deltaY));
        inspectorInfo.getProperties().set("label", this.label);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Modifier then(Modifier modifier) {
        return super.then(modifier);
    }

    public String toString() {
        return "FadeContentRevealElement(deltaY=" + this.deltaY + ", label=" + this.label + ")";
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void update(FadeContentRevealNode fadeContentRevealNode) {
        float deltaY = fadeContentRevealNode.getDeltaY();
        float f = this.deltaY;
        if (deltaY == f) {
            return;
        }
        throw new IllegalStateException(("Cannot update deltaY from " + fadeContentRevealNode.getDeltaY() + " to " + f).toString());
    }
}
