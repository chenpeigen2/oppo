package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.BeyondBoundsLayout;
import androidx.compose.ui.layout.BeyondBoundsLayoutProviderModifierNode;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.node.LayoutModifierNodeKt;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class LazyLayoutBeyondBoundsProviderModifierNode extends Modifier.Node implements LayoutModifierNode, BeyondBoundsLayoutProviderModifierNode, BeyondBoundsLayout {
    public static final Companion Companion = new Companion();
    private static final LazyLayoutBeyondBoundsProviderModifierNode$Companion$emptyBeyondBoundsScope$1 emptyBeyondBoundsScope = new LazyLayoutBeyondBoundsProviderModifierNode$Companion$emptyBeyondBoundsScope$1();
    private LazyLayoutBeyondBoundsInfo beyondBoundsInfo;
    private Orientation orientation;
    public boolean reverseLayout;
    private LazyLayoutBeyondBoundsState state;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public LazyLayoutBeyondBoundsProviderModifierNode(LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsState, LazyLayoutBeyondBoundsInfo lazyLayoutBeyondBoundsInfo, boolean z, Orientation orientation) {
        this.state = lazyLayoutBeyondBoundsState;
        this.beyondBoundsInfo = lazyLayoutBeyondBoundsInfo;
        this.reverseLayout = z;
        this.orientation = orientation;
    }

    @Override // androidx.compose.ui.layout.BeyondBoundsLayoutProviderModifierNode
    public BeyondBoundsLayout getBeyondBoundsLayout() {
        return this;
    }

    /* renamed from: hasMoreContent-FR3nfPY, reason: not valid java name */
    public final boolean m571hasMoreContentFR3nfPY(LazyLayoutBeyondBoundsInfo.Interval interval, int i) {
        BeyondBoundsLayout.LayoutDirection.Companion companion = BeyondBoundsLayout.LayoutDirection.Companion;
        if (i != companion.m3817getAbovehoxUOeE() && i != companion.m3820getBelowhoxUOeE()) {
            if (i == companion.m3821getLefthoxUOeE() || i == companion.m3822getRighthoxUOeE()) {
                if (this.orientation != Orientation.Vertical) {
                }
            } else if (i != companion.m3819getBeforehoxUOeE() && i != companion.m3818getAfterhoxUOeE()) {
                Path$$ExternalSyntheticBUOutline0.m$1("Lazy list does not support beyond bounds layout for the specified direction");
                return false;
            }
            if (m572isForward4vf7U8o(i) ? interval.getStart() > 0 : interval.getEnd() < this.state.getItemCount() - 1) {
                return true;
            }
        } else if (this.orientation != Orientation.Horizontal) {
            if (m572isForward4vf7U8o(i)) {
            }
        }
        return false;
    }

    /* renamed from: isForward-4vf7U8o, reason: not valid java name */
    public final boolean m572isForward4vf7U8o(int i) {
        BeyondBoundsLayout.LayoutDirection.Companion companion = BeyondBoundsLayout.LayoutDirection.Companion;
        if (i != companion.m3819getBeforehoxUOeE()) {
            if (i != companion.m3818getAfterhoxUOeE()) {
                if (i == companion.m3817getAbovehoxUOeE()) {
                    return this.reverseLayout;
                }
                if (i == companion.m3820getBelowhoxUOeE()) {
                    if (!this.reverseLayout) {
                    }
                } else if (i == companion.m3821getLefthoxUOeE()) {
                    int iOrdinal = DelegatableNodeKt.requireLayoutDirection(this).ordinal();
                    if (iOrdinal == 0) {
                        return this.reverseLayout;
                    }
                    if (iOrdinal != 1) {
                        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                        return false;
                    }
                    if (!this.reverseLayout) {
                    }
                } else {
                    if (i != companion.m3822getRighthoxUOeE()) {
                        Path$$ExternalSyntheticBUOutline0.m$1("Lazy list does not support beyond bounds layout for the specified direction");
                        return false;
                    }
                    int iOrdinal2 = DelegatableNodeKt.requireLayoutDirection(this).ordinal();
                    if (iOrdinal2 != 0) {
                        if (iOrdinal2 == 1) {
                            return this.reverseLayout;
                        }
                        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                        return false;
                    }
                    if (!this.reverseLayout) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // androidx.compose.ui.layout.BeyondBoundsLayout
    /* renamed from: layout-o7g1Pn8, reason: not valid java name */
    public <T> T mo573layouto7g1Pn8(int i, Function1 function1) {
        if (this.state.getItemCount() <= 0 || !this.state.getHasVisibleItems() || !this.isAttached) {
            return (T) function1.invoke(emptyBeyondBoundsScope);
        }
        boolean zM572isForward4vf7U8o = m572isForward4vf7U8o(i);
        LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsState = this.state;
        int lastPlacedIndex = zM572isForward4vf7U8o ? lazyLayoutBeyondBoundsState.getLastPlacedIndex() : lazyLayoutBeyondBoundsState.getFirstPlacedIndex();
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = (T) this.beyondBoundsInfo.addInterval(lastPlacedIndex, lastPlacedIndex);
        int iItemsPerViewport = this.state.itemsPerViewport() * 2;
        int itemCount = this.state.getItemCount();
        if (iItemsPerViewport > itemCount) {
            iItemsPerViewport = itemCount;
        }
        T t = null;
        int i2 = 0;
        while (t == null && m571hasMoreContentFR3nfPY((LazyLayoutBeyondBoundsInfo.Interval) ref$ObjectRef.element, i) && i2 < iItemsPerViewport) {
            LazyLayoutBeyondBoundsInfo.Interval interval = (LazyLayoutBeyondBoundsInfo.Interval) ref$ObjectRef.element;
            int start = interval.getStart();
            int end = interval.getEnd();
            if (m572isForward4vf7U8o(i)) {
                end++;
            } else {
                start--;
            }
            T t2 = (T) this.beyondBoundsInfo.addInterval(start, end);
            this.beyondBoundsInfo.removeInterval((LazyLayoutBeyondBoundsInfo.Interval) ref$ObjectRef.element);
            ref$ObjectRef.element = t2;
            i2++;
            LayoutModifierNodeKt.remeasureSync(this);
            LazyLayoutBeyondBoundsProviderModifierNode$layout$2 lazyLayoutBeyondBoundsProviderModifierNode$layout$2 = new LazyLayoutBeyondBoundsProviderModifierNode$layout$2();
            lazyLayoutBeyondBoundsProviderModifierNode$layout$2.this$0 = this;
            lazyLayoutBeyondBoundsProviderModifierNode$layout$2.$interval = ref$ObjectRef;
            lazyLayoutBeyondBoundsProviderModifierNode$layout$2.$direction = i;
            VarHandle.storeStoreFence();
            t = (T) function1.invoke(lazyLayoutBeyondBoundsProviderModifierNode$layout$2);
        }
        this.beyondBoundsInfo.removeInterval((LazyLayoutBeyondBoundsInfo.Interval) ref$ObjectRef.element);
        LayoutModifierNodeKt.remeasureSync(this);
        return t;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public /* bridge */ /* synthetic */ int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.maxIntrinsicHeight(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public /* bridge */ /* synthetic */ int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.maxIntrinsicWidth(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    public MeasureResult mo50measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        Placeable placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(j);
        int width = placeableMo3825measureBRTryo0.getWidth();
        int height = placeableMo3825measureBRTryo0.getHeight();
        LazyLayoutBeyondBoundsProviderModifierNode$$ExternalSyntheticLambda0 lazyLayoutBeyondBoundsProviderModifierNode$$ExternalSyntheticLambda0 = new LazyLayoutBeyondBoundsProviderModifierNode$$ExternalSyntheticLambda0();
        lazyLayoutBeyondBoundsProviderModifierNode$$ExternalSyntheticLambda0.f$0 = placeableMo3825measureBRTryo0;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, width, height, null, lazyLayoutBeyondBoundsProviderModifierNode$$ExternalSyntheticLambda0, 4, null);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public /* bridge */ /* synthetic */ int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.minIntrinsicHeight(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public /* bridge */ /* synthetic */ int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.minIntrinsicWidth(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    public final void update(LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsState, LazyLayoutBeyondBoundsInfo lazyLayoutBeyondBoundsInfo, boolean z, Orientation orientation) {
        this.state = lazyLayoutBeyondBoundsState;
        this.beyondBoundsInfo = lazyLayoutBeyondBoundsInfo;
        this.reverseLayout = z;
        this.orientation = orientation;
    }
}
