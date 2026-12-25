package androidx.compose.foundation.layout;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.platform.InspectorInfo;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
final class WrapContentElement extends ModifierNodeElement {
    public static final Companion Companion = new Companion();
    private final Object align;
    private final Function2 alignmentCallback;
    private final Direction direction;
    private final String inspectorName;
    public final boolean unbounded;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
        public final WrapContentElement height(Alignment.Vertical vertical, boolean z) {
            Direction direction = Direction.Vertical;
            WrapContentElement$Companion$$ExternalSyntheticLambda0 wrapContentElement$Companion$$ExternalSyntheticLambda0 = new WrapContentElement$Companion$$ExternalSyntheticLambda0(1);
            wrapContentElement$Companion$$ExternalSyntheticLambda0.f$0 = vertical;
            VarHandle.storeStoreFence();
            return new WrapContentElement(direction, z, wrapContentElement$Companion$$ExternalSyntheticLambda0, vertical, "wrapContentHeight");
        }

        public final WrapContentElement size(Alignment alignment, boolean z) {
            Direction direction = Direction.Both;
            WrapContentElement$Companion$$ExternalSyntheticLambda0 wrapContentElement$Companion$$ExternalSyntheticLambda0 = new WrapContentElement$Companion$$ExternalSyntheticLambda0(2);
            wrapContentElement$Companion$$ExternalSyntheticLambda0.f$0 = alignment;
            VarHandle.storeStoreFence();
            return new WrapContentElement(direction, z, wrapContentElement$Companion$$ExternalSyntheticLambda0, alignment, "wrapContentSize");
        }

        public final WrapContentElement width(Alignment.Horizontal horizontal, boolean z) {
            Direction direction = Direction.Horizontal;
            WrapContentElement$Companion$$ExternalSyntheticLambda0 wrapContentElement$Companion$$ExternalSyntheticLambda0 = new WrapContentElement$Companion$$ExternalSyntheticLambda0(0);
            wrapContentElement$Companion$$ExternalSyntheticLambda0.f$0 = horizontal;
            VarHandle.storeStoreFence();
            return new WrapContentElement(direction, z, wrapContentElement$Companion$$ExternalSyntheticLambda0, horizontal, "wrapContentWidth");
        }
    }

    public WrapContentElement(Direction direction, boolean z, Function2 function2, Object obj, String str) {
        this.direction = direction;
        this.unbounded = z;
        this.alignmentCallback = function2;
        this.align = obj;
        this.inspectorName = str;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ boolean all(Function1 function1) {
        return super.all(function1);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ boolean any(Function1 function1) {
        return super.any(function1);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public WrapContentNode create() {
        return new WrapContentNode(this.direction, this.unbounded, this.alignmentCallback);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || WrapContentElement.class != obj.getClass()) {
            return false;
        }
        WrapContentElement wrapContentElement = (WrapContentElement) obj;
        return this.direction == wrapContentElement.direction && this.unbounded == wrapContentElement.unbounded && Intrinsics.areEqual(this.align, wrapContentElement.align);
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
        return this.align.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(this.direction.hashCode() * 31, 31, this.unbounded);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(InspectorInfo inspectorInfo) {
        inspectorInfo.setName(this.inspectorName);
        inspectorInfo.getProperties().set("align", this.align);
        inspectorInfo.getProperties().set("unbounded", Boolean.valueOf(this.unbounded));
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Modifier then(Modifier modifier) {
        return super.then(modifier);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void update(WrapContentNode wrapContentNode) {
        wrapContentNode.setDirection(this.direction);
        wrapContentNode.setUnbounded(this.unbounded);
        wrapContentNode.setAlignmentCallback(this.alignmentCallback);
    }
}
