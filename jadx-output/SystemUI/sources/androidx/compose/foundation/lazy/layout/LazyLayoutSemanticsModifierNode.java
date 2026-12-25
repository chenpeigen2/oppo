package androidx.compose.foundation.lazy.layout;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.SemanticsModifierNode;
import androidx.compose.ui.node.SemanticsModifierNodeKt;
import androidx.compose.ui.semantics.CollectionInfo;
import androidx.compose.ui.semantics.ScrollAxisRange;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class LazyLayoutSemanticsModifierNode extends Modifier.Node implements SemanticsModifierNode {
    private final Function1 indexForKeyMapping;
    private Function0 itemProviderLambda;
    private Orientation orientation;
    public boolean reverseScrolling;
    public ScrollAxisRange scrollAxisRange;
    private Function1 scrollToIndexAction;
    private LazyLayoutSemanticState state;
    public boolean userScrollEnabled;

    public static void $r8$lambda$54BnwllRMmlaNc5qoxzZZxWk6uU(LazyLayoutSemanticsModifierNode lazyLayoutSemanticsModifierNode, int i) {
        LazyLayoutItemProvider lazyLayoutItemProvider = (LazyLayoutItemProvider) lazyLayoutSemanticsModifierNode.itemProviderLambda.invoke();
        if (i < 0 || i >= lazyLayoutItemProvider.getItemCount()) {
            StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Can't scroll to index ", ", it is out of bounds [0, ");
            sbM.append(lazyLayoutItemProvider.getItemCount());
            sbM.append(')');
            InlineClassHelperKt.throwIllegalArgumentException(sbM.toString());
        }
        BuildersKt.launch$default(lazyLayoutSemanticsModifierNode.getCoroutineScope(), null, null, new LazyLayoutSemanticsModifierNode$updateCachedSemanticsValues$3$2(lazyLayoutSemanticsModifierNode, i, null), 3);
    }

    /* renamed from: $r8$lambda$TqAdVpb-n3Gk9h2wuOQgZ8cf-NQ, reason: not valid java name */
    public static Float m594$r8$lambda$TqAdVpbn3Gk9h2wuOQgZ8cfNQ(LazyLayoutSemanticsModifierNode lazyLayoutSemanticsModifierNode) {
        return Float.valueOf(lazyLayoutSemanticsModifierNode.state.getViewport() - lazyLayoutSemanticsModifierNode.state.getContentPadding());
    }

    /* renamed from: $r8$lambda$f7Jt7dt2z3VU5SR0z-SaJh1cT94, reason: not valid java name */
    public static float m595$r8$lambda$f7Jt7dt2z3VU5SR0zSaJh1cT94(LazyLayoutSemanticsModifierNode lazyLayoutSemanticsModifierNode) {
        return lazyLayoutSemanticsModifierNode.state.getMaxScrollOffset();
    }

    public static float $r8$lambda$qcxgaCWdlBrgK9wCfBjdNvKxEj0(LazyLayoutSemanticsModifierNode lazyLayoutSemanticsModifierNode) {
        return lazyLayoutSemanticsModifierNode.state.getScrollOffset();
    }

    public static int $r8$lambda$zWaCZY0hIAdkGu4gzXo3l8wEasU(LazyLayoutSemanticsModifierNode lazyLayoutSemanticsModifierNode, Object obj) {
        LazyLayoutItemProvider lazyLayoutItemProvider = (LazyLayoutItemProvider) lazyLayoutSemanticsModifierNode.itemProviderLambda.invoke();
        int itemCount = lazyLayoutItemProvider.getItemCount();
        for (int i = 0; i < itemCount; i++) {
            if (Intrinsics.areEqual(lazyLayoutItemProvider.getKey(i), obj)) {
                return i;
            }
        }
        return -1;
    }

    public LazyLayoutSemanticsModifierNode(Function0 function0, LazyLayoutSemanticState lazyLayoutSemanticState, Orientation orientation, boolean z, boolean z2) {
        this.itemProviderLambda = function0;
        this.state = lazyLayoutSemanticState;
        this.orientation = orientation;
        this.userScrollEnabled = z;
        this.reverseScrolling = z2;
        LazyLayoutSemanticsModifierNode$$ExternalSyntheticLambda0 lazyLayoutSemanticsModifierNode$$ExternalSyntheticLambda0 = new LazyLayoutSemanticsModifierNode$$ExternalSyntheticLambda0(0);
        lazyLayoutSemanticsModifierNode$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.indexForKeyMapping = lazyLayoutSemanticsModifierNode$$ExternalSyntheticLambda0;
        updateCachedSemanticsValues();
    }

    private final CollectionInfo getCollectionInfo() {
        return this.state.collectionInfo();
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public void applySemantics(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        SemanticsPropertiesKt.setTraversalGroup(semanticsPropertyReceiver, true);
        SemanticsPropertiesKt.indexForKey(semanticsPropertyReceiver, this.indexForKeyMapping);
        Orientation orientation = this.orientation;
        Orientation orientation2 = Orientation.Vertical;
        ScrollAxisRange scrollAxisRange = this.scrollAxisRange;
        if (orientation == orientation2) {
            if (scrollAxisRange == null) {
                scrollAxisRange = null;
            }
            SemanticsPropertiesKt.setVerticalScrollAxisRange(semanticsPropertyReceiver, scrollAxisRange);
        } else {
            if (scrollAxisRange == null) {
                scrollAxisRange = null;
            }
            SemanticsPropertiesKt.setHorizontalScrollAxisRange(semanticsPropertyReceiver, scrollAxisRange);
        }
        Function1 function1 = this.scrollToIndexAction;
        if (function1 != null) {
            SemanticsPropertiesKt.scrollToIndex(semanticsPropertyReceiver, null, function1);
        }
        LazyLayoutSemanticsModifierNode$$ExternalSyntheticLambda1 lazyLayoutSemanticsModifierNode$$ExternalSyntheticLambda1 = new LazyLayoutSemanticsModifierNode$$ExternalSyntheticLambda1(2);
        lazyLayoutSemanticsModifierNode$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        SemanticsPropertiesKt.getScrollViewportLength(semanticsPropertyReceiver, null, lazyLayoutSemanticsModifierNode$$ExternalSyntheticLambda1);
        SemanticsPropertiesKt.setCollectionInfo(semanticsPropertyReceiver, getCollectionInfo());
    }

    @Override // androidx.compose.ui.Modifier.Node
    public boolean getShouldAutoInvalidate() {
        return false;
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public /* bridge */ /* synthetic */ boolean getShouldClearDescendantSemantics() {
        return super.getShouldClearDescendantSemantics();
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public /* bridge */ /* synthetic */ boolean getShouldMergeDescendantSemantics() {
        return super.getShouldMergeDescendantSemantics();
    }

    public final void update(Function0 function0, LazyLayoutSemanticState lazyLayoutSemanticState, Orientation orientation, boolean z, boolean z2) {
        this.itemProviderLambda = function0;
        this.state = lazyLayoutSemanticState;
        if (this.orientation != orientation) {
            this.orientation = orientation;
            SemanticsModifierNodeKt.invalidateSemantics(this);
        }
        if (this.userScrollEnabled == z && this.reverseScrolling == z2) {
            return;
        }
        this.userScrollEnabled = z;
        this.reverseScrolling = z2;
        updateCachedSemanticsValues();
        SemanticsModifierNodeKt.invalidateSemantics(this);
    }

    public final void updateCachedSemanticsValues() {
        LazyLayoutSemanticsModifierNode$$ExternalSyntheticLambda0 lazyLayoutSemanticsModifierNode$$ExternalSyntheticLambda0;
        LazyLayoutSemanticsModifierNode$$ExternalSyntheticLambda1 lazyLayoutSemanticsModifierNode$$ExternalSyntheticLambda1 = new LazyLayoutSemanticsModifierNode$$ExternalSyntheticLambda1(0);
        lazyLayoutSemanticsModifierNode$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        int i = 1;
        LazyLayoutSemanticsModifierNode$$ExternalSyntheticLambda1 lazyLayoutSemanticsModifierNode$$ExternalSyntheticLambda12 = new LazyLayoutSemanticsModifierNode$$ExternalSyntheticLambda1(i);
        lazyLayoutSemanticsModifierNode$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        this.scrollAxisRange = new ScrollAxisRange(lazyLayoutSemanticsModifierNode$$ExternalSyntheticLambda1, lazyLayoutSemanticsModifierNode$$ExternalSyntheticLambda12, this.reverseScrolling);
        if (this.userScrollEnabled) {
            lazyLayoutSemanticsModifierNode$$ExternalSyntheticLambda0 = new LazyLayoutSemanticsModifierNode$$ExternalSyntheticLambda0(i);
            lazyLayoutSemanticsModifierNode$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
        } else {
            lazyLayoutSemanticsModifierNode$$ExternalSyntheticLambda0 = null;
        }
        this.scrollToIndexAction = lazyLayoutSemanticsModifierNode$$ExternalSyntheticLambda0;
    }
}
