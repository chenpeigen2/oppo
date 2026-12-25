package com.android.compose.gesture;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ClickableElement$$ExternalSyntheticOutline0;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.platform.InspectorInfo;
import com.android.systemui.qs.composefragment.FrameLayoutTouchPassthrough;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class OverscrollToDismissElement extends ModifierNodeElement {
    public final boolean enabled;
    private final Function0 onDismissed;
    private final Orientation orientation;

    public OverscrollToDismissElement(Orientation orientation, boolean z, Function0 function0) {
        this.orientation = orientation;
        this.enabled = z;
        this.onDismissed = function0;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ boolean all(Function1 function1) {
        return super.all(function1);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ boolean any(Function1 function1) {
        return super.any(function1);
    }

    public final Orientation component1() {
        return this.orientation;
    }

    public final Function0 component3() {
        return this.onDismissed;
    }

    public final OverscrollToDismissElement copy(Orientation orientation, boolean z, Function0 function0) {
        return new OverscrollToDismissElement(orientation, z, function0);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public OverscrollToDismissNode create() {
        return new OverscrollToDismissNode(this.orientation, this.enabled, this.onDismissed);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OverscrollToDismissElement)) {
            return false;
        }
        OverscrollToDismissElement overscrollToDismissElement = (OverscrollToDismissElement) obj;
        return this.orientation == overscrollToDismissElement.orientation && this.enabled == overscrollToDismissElement.enabled && Intrinsics.areEqual(this.onDismissed, overscrollToDismissElement.onDismissed);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Object foldIn(Object obj, Function2 function2) {
        return super.foldIn(obj, function2);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Object foldOut(Object obj, Function2 function2) {
        return super.foldOut(obj, function2);
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final Function0 getOnDismissed() {
        return this.onDismissed;
    }

    public final Orientation getOrientation() {
        return this.orientation;
    }

    public final int hashCode() {
        return this.onDismissed.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(this.orientation.hashCode() * 31, 31, this.enabled);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(InspectorInfo inspectorInfo) {
        inspectorInfo.setName("overscrollToDismiss");
        ClickableElement$$ExternalSyntheticOutline0.m(this.enabled, inspectorInfo.getProperties(), FrameLayoutTouchPassthrough.COL_CLIP_ENABLED, inspectorInfo).set("orientation", this.orientation);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Modifier then(Modifier modifier) {
        return super.then(modifier);
    }

    public String toString() {
        return "OverscrollToDismissElement(orientation=" + this.orientation + ", enabled=" + this.enabled + ", onDismissed=" + this.onDismissed + ")";
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void update(OverscrollToDismissNode overscrollToDismissNode) {
        overscrollToDismissNode.update(this.orientation, this.enabled, this.onDismissed);
    }
}
