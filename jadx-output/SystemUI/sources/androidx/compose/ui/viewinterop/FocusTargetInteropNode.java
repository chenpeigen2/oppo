package androidx.compose.ui.viewinterop;

import androidx.compose.foundation.lazy.layout.LazyLayoutPinnableItem;
import androidx.compose.ui.focus.FocusState;
import androidx.compose.ui.focus.FocusStateImpl;
import androidx.compose.ui.focus.FocusTargetNode;
import androidx.compose.ui.layout.PinnableContainer;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.ObserverModifierNode;
import androidx.compose.ui.node.ObserverModifierNodeKt;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class FocusTargetInteropNode extends DelegatingNode implements ObserverModifierNode, CompositionLocalConsumerModifierNode {
    private final FocusTargetNode focusTargetNode = (FocusTargetNode) delegate(new FocusTargetNode(0, 9, new FocusTargetInteropNode$focusTargetNode$1(2, this, FocusTargetInteropNode.class, "onFocusStateChange", "onFocusStateChange(Landroidx/compose/ui/focus/FocusState;Landroidx/compose/ui/focus/FocusState;)V", 0)));
    private PinnableContainer.PinnedHandle pinnedHandle;

    public static final void access$onFocusStateChange(FocusTargetInteropNode focusTargetInteropNode, FocusState focusState, FocusState focusState2) {
        boolean zIsFocused;
        if (focusTargetInteropNode.isAttached && (zIsFocused = ((FocusStateImpl) focusState2).isFocused()) != ((FocusStateImpl) focusState).isFocused()) {
            if (zIsFocused) {
                Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                ObserverModifierNodeKt.observeReads(focusTargetInteropNode, new FocusTargetInteropNode$retrievePinnableContainer$1(ref$ObjectRef, focusTargetInteropNode));
                PinnableContainer pinnableContainer = (PinnableContainer) ref$ObjectRef.element;
                focusTargetInteropNode.pinnedHandle = pinnableContainer != null ? pinnableContainer.pin() : null;
                return;
            }
            PinnableContainer.PinnedHandle pinnedHandle = focusTargetInteropNode.pinnedHandle;
            if (pinnedHandle != null) {
                ((LazyLayoutPinnableItem) pinnedHandle).release();
            }
            focusTargetInteropNode.pinnedHandle = null;
        }
    }

    @Override // androidx.compose.ui.node.ObserverModifierNode
    public final void onObservedReadsChanged() {
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ObserverModifierNodeKt.observeReads(this, new FocusTargetInteropNode$retrievePinnableContainer$1(ref$ObjectRef, this));
        PinnableContainer pinnableContainer = (PinnableContainer) ref$ObjectRef.element;
        if (this.focusTargetNode.getFocusState().isFocused()) {
            PinnableContainer.PinnedHandle pinnedHandle = this.pinnedHandle;
            if (pinnedHandle != null) {
                ((LazyLayoutPinnableItem) pinnedHandle).release();
            }
            this.pinnedHandle = pinnableContainer != null ? pinnableContainer.pin() : null;
        }
    }
}
