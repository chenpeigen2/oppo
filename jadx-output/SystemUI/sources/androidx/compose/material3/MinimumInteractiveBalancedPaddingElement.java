package androidx.compose.material3;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.foundation.ClickableElement$$ExternalSyntheticOutline0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.platform.InspectorInfo;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class MinimumInteractiveBalancedPaddingElement extends ModifierNodeElement {
    private final AnimationSpec animationSpec;
    public final boolean hasVisibleLeadingContent;
    public final boolean hasVisibleTrailingContent;

    public MinimumInteractiveBalancedPaddingElement(boolean z, boolean z2, AnimationSpec animationSpec) {
        this.hasVisibleLeadingContent = z;
        this.hasVisibleTrailingContent = z2;
        this.animationSpec = animationSpec;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ boolean all(Function1 function1) {
        return super.all(function1);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ boolean any(Function1 function1) {
        return super.any(function1);
    }

    public final AnimationSpec component3() {
        return this.animationSpec;
    }

    public final MinimumInteractiveBalancedPaddingElement copy(boolean z, boolean z2, AnimationSpec animationSpec) {
        return new MinimumInteractiveBalancedPaddingElement(z, z2, animationSpec);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public MinimumInteractiveBalancedPaddingNode create() {
        return new MinimumInteractiveBalancedPaddingNode(this.hasVisibleLeadingContent, this.hasVisibleTrailingContent, this.animationSpec);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MinimumInteractiveBalancedPaddingElement)) {
            return false;
        }
        MinimumInteractiveBalancedPaddingElement minimumInteractiveBalancedPaddingElement = (MinimumInteractiveBalancedPaddingElement) obj;
        return this.hasVisibleLeadingContent == minimumInteractiveBalancedPaddingElement.hasVisibleLeadingContent && this.hasVisibleTrailingContent == minimumInteractiveBalancedPaddingElement.hasVisibleTrailingContent && Intrinsics.areEqual(this.animationSpec, minimumInteractiveBalancedPaddingElement.animationSpec);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Object foldIn(Object obj, Function2 function2) {
        return super.foldIn(obj, function2);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Object foldOut(Object obj, Function2 function2) {
        return super.foldOut(obj, function2);
    }

    public final AnimationSpec getAnimationSpec() {
        return this.animationSpec;
    }

    public final boolean getHasVisibleLeadingContent() {
        return this.hasVisibleLeadingContent;
    }

    public final boolean getHasVisibleTrailingContent() {
        return this.hasVisibleTrailingContent;
    }

    public final int hashCode() {
        return this.animationSpec.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.hasVisibleLeadingContent) * 31, 31, this.hasVisibleTrailingContent);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(InspectorInfo inspectorInfo) {
        inspectorInfo.setName("minimumInteractiveBalancedPadding");
        ClickableElement$$ExternalSyntheticOutline0.m(this.hasVisibleTrailingContent, ClickableElement$$ExternalSyntheticOutline0.m(this.hasVisibleLeadingContent, inspectorInfo.getProperties(), "hasVisibleLeadingContent", inspectorInfo), "hasVisibleTrailingContent", inspectorInfo).set("animationSpec", this.animationSpec);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Modifier then(Modifier modifier) {
        return super.then(modifier);
    }

    public String toString() {
        return "MinimumInteractiveBalancedPaddingElement(hasVisibleLeadingContent=" + this.hasVisibleLeadingContent + ", hasVisibleTrailingContent=" + this.hasVisibleTrailingContent + ", animationSpec=" + this.animationSpec + ')';
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void update(MinimumInteractiveBalancedPaddingNode minimumInteractiveBalancedPaddingNode) {
        minimumInteractiveBalancedPaddingNode.setHasVisibleLeadingContent(this.hasVisibleLeadingContent);
        minimumInteractiveBalancedPaddingNode.setHasVisibleTrailingContent(this.hasVisibleTrailingContent);
        minimumInteractiveBalancedPaddingNode.setAnimationSpec(this.animationSpec);
        BuildersKt.launch$default(minimumInteractiveBalancedPaddingNode.getCoroutineScope(), null, null, new MinimumInteractiveBalancedPaddingNode$updateAnimation$1(minimumInteractiveBalancedPaddingNode, null), 3);
    }
}
