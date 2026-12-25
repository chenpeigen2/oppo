package com.android.systemui.notifications.ui.composable;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class HeadsUpLayoutElement extends ModifierNodeElement {
    private final NotificationScrollView view;

    public HeadsUpLayoutElement(NotificationScrollView notificationScrollView) {
        this.view = notificationScrollView;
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

    public final HeadsUpLayoutElement copy(NotificationScrollView notificationScrollView) {
        return new HeadsUpLayoutElement(notificationScrollView);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public HeadsUpLayoutNode create() {
        return new HeadsUpLayoutNode(this.view);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof HeadsUpLayoutElement) && Intrinsics.areEqual(this.view, ((HeadsUpLayoutElement) obj).view);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Object foldIn(Object obj, Function2 function2) {
        return super.foldIn(obj, function2);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Object foldOut(Object obj, Function2 function2) {
        return super.foldOut(obj, function2);
    }

    public final NotificationScrollView getView() {
        return this.view;
    }

    public final int hashCode() {
        return this.view.hashCode();
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Modifier then(Modifier modifier) {
        return super.then(modifier);
    }

    public String toString() {
        return "HeadsUpLayoutElement(view=" + this.view + ")";
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void update(HeadsUpLayoutNode headsUpLayoutNode) {
        if (Intrinsics.areEqual(this.view, headsUpLayoutNode.getView())) {
            return;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("Trying to reuse the node with a new View.");
    }
}
