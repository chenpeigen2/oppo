package androidx.compose.material3;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.platform.InspectorInfo;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class FabVisibleModifier extends ModifierNodeElement {
    private final Alignment alignment;
    private final AnimationSpec alphaAnimationSpec;
    private final AnimationSpec scaleAnimationSpec;
    public final float targetScale;
    public final boolean visible;

    public FabVisibleModifier(boolean z, Alignment alignment, float f, AnimationSpec animationSpec, AnimationSpec animationSpec2) {
        this.visible = z;
        this.alignment = alignment;
        this.targetScale = f;
        this.scaleAnimationSpec = animationSpec;
        this.alphaAnimationSpec = animationSpec2;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ boolean all(Function1 function1) {
        return super.all(function1);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ boolean any(Function1 function1) {
        return super.any(function1);
    }

    public final FabVisibleModifier copy(boolean z, Alignment alignment, float f, AnimationSpec animationSpec, AnimationSpec animationSpec2) {
        return new FabVisibleModifier(z, alignment, f, animationSpec, animationSpec2);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public FabVisibleNode create() {
        return new FabVisibleNode(this.visible, this.alignment, this.targetScale, this.scaleAnimationSpec, this.alphaAnimationSpec);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FabVisibleModifier)) {
            return false;
        }
        FabVisibleModifier fabVisibleModifier = (FabVisibleModifier) obj;
        return this.visible == fabVisibleModifier.visible && Intrinsics.areEqual(this.alignment, fabVisibleModifier.alignment) && Float.compare(this.targetScale, fabVisibleModifier.targetScale) == 0 && Intrinsics.areEqual(this.scaleAnimationSpec, fabVisibleModifier.scaleAnimationSpec) && Intrinsics.areEqual(this.alphaAnimationSpec, fabVisibleModifier.alphaAnimationSpec);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Object foldIn(Object obj, Function2 function2) {
        return super.foldIn(obj, function2);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Object foldOut(Object obj, Function2 function2) {
        return super.foldOut(obj, function2);
    }

    public final int hashCode() {
        int iM = ChangeSize$$ExternalSyntheticOutline0.m(this.targetScale, (this.alignment.hashCode() + (Boolean.hashCode(this.visible) * 31)) * 31, 31);
        AnimationSpec animationSpec = this.scaleAnimationSpec;
        int iHashCode = (iM + (animationSpec == null ? 0 : animationSpec.hashCode())) * 31;
        AnimationSpec animationSpec2 = this.alphaAnimationSpec;
        return iHashCode + (animationSpec2 != null ? animationSpec2.hashCode() : 0);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(InspectorInfo inspectorInfo) {
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Modifier then(Modifier modifier) {
        return super.then(modifier);
    }

    public String toString() {
        return "FabVisibleModifier(visible=" + this.visible + ", alignment=" + this.alignment + ", targetScale=" + this.targetScale + ", scaleAnimationSpec=" + this.scaleAnimationSpec + ", alphaAnimationSpec=" + this.alphaAnimationSpec + ')';
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void update(FabVisibleNode fabVisibleNode) {
        fabVisibleNode.updateNode(this.visible, this.alignment, this.targetScale, this.scaleAnimationSpec, this.alphaAnimationSpec);
    }
}
