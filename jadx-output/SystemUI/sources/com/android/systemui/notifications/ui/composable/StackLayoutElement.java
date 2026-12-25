package com.android.systemui.notifications.ui.composable;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.LayoutModifierNodeKt;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class StackLayoutElement extends ModifierNodeElement {
    public final boolean constrainToMaxHeight;
    public final float padding;
    private final NotificationScrollView view;

    public StackLayoutElement(NotificationScrollView notificationScrollView, float f, boolean z) {
        this.view = notificationScrollView;
        this.padding = f;
        this.constrainToMaxHeight = z;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ boolean all(Function1 function1) {
        return super.all(function1);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ boolean any(Function1 function1) {
        return super.any(function1);
    }

    public final NotificationScrollView component1() {
        return this.view;
    }

    /* renamed from: copy-lG28NQ4, reason: not valid java name */
    public final StackLayoutElement m6157copylG28NQ4(NotificationScrollView notificationScrollView, float f, boolean z) {
        return new StackLayoutElement(notificationScrollView, f, z);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public StackLayoutNode create() {
        return new StackLayoutNode(this.view, this.padding, this.constrainToMaxHeight);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StackLayoutElement)) {
            return false;
        }
        StackLayoutElement stackLayoutElement = (StackLayoutElement) obj;
        return Intrinsics.areEqual(this.view, stackLayoutElement.view) && Dp.m4515equalsimpl0(this.padding, stackLayoutElement.padding) && this.constrainToMaxHeight == stackLayoutElement.constrainToMaxHeight;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Object foldIn(Object obj, Function2 function2) {
        return super.foldIn(obj, function2);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Object foldOut(Object obj, Function2 function2) {
        return super.foldOut(obj, function2);
    }

    public final boolean getConstrainToMaxHeight() {
        return this.constrainToMaxHeight;
    }

    /* renamed from: getPadding-D9Ej5fM, reason: not valid java name */
    public final float m6158getPaddingD9Ej5fM() {
        return this.padding;
    }

    public final NotificationScrollView getView() {
        return this.view;
    }

    public final int hashCode() {
        int iHashCode = this.view.hashCode() * 31;
        Dp.Companion companion = Dp.Companion;
        return Boolean.hashCode(this.constrainToMaxHeight) + ChangeSize$$ExternalSyntheticOutline0.m(this.padding, iHashCode, 31);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Modifier then(Modifier modifier) {
        return super.then(modifier);
    }

    public String toString() {
        NotificationScrollView notificationScrollView = this.view;
        String strM4516toStringimpl = Dp.m4516toStringimpl(this.padding);
        StringBuilder sb = new StringBuilder("StackLayoutElement(view=");
        sb.append(notificationScrollView);
        sb.append(", padding=");
        sb.append(strM4516toStringimpl);
        sb.append(", constrainToMaxHeight=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sb, this.constrainToMaxHeight);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void update(StackLayoutNode stackLayoutNode) {
        if (!Intrinsics.areEqual(this.view, stackLayoutNode.getView())) {
            Path$$ExternalSyntheticBUOutline0.m$1("Trying to reuse the node with a new View.");
            return;
        }
        float fM6159getPaddingD9Ej5fM = stackLayoutNode.m6159getPaddingD9Ej5fM();
        float f = this.padding;
        boolean zM4515equalsimpl0 = Dp.m4515equalsimpl0(fM6159getPaddingD9Ej5fM, f);
        boolean z = this.constrainToMaxHeight;
        if (zM4515equalsimpl0 && stackLayoutNode.getConstrainToMaxHeight() == z) {
            return;
        }
        stackLayoutNode.m6160setPadding0680j_4(f);
        stackLayoutNode.setConstrainToMaxHeight(z);
        if (stackLayoutNode.isAttached) {
            LayoutModifierNodeKt.invalidateMeasurement(stackLayoutNode);
        }
    }
}
