package com.android.systemui.notifications.ui.composable;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.unit.Constraints;
import com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class HeadsUpLayoutNode extends Modifier.Node implements LayoutModifierNode {
    private final Runnable headsUpHeightChangedListener;
    private final NotificationScrollView view;

    public HeadsUpLayoutNode(NotificationScrollView notificationScrollView) {
        this.view = notificationScrollView;
        HeadsUpLayoutNode$headsUpHeightChangedListener$1 headsUpLayoutNode$headsUpHeightChangedListener$1 = new HeadsUpLayoutNode$headsUpHeightChangedListener$1();
        headsUpLayoutNode$headsUpHeightChangedListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.headsUpHeightChangedListener = headsUpLayoutNode$headsUpHeightChangedListener$1;
    }

    public final NotificationScrollView getView() {
        return this.view;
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
        int topHeadsUpHeight = this.view.getTopHeadsUpHeight();
        Placeable placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(Constraints.m4491copyZbe2FdA$default(j, 0, 0, topHeadsUpHeight, topHeadsUpHeight, 3, null));
        int width = placeableMo3825measureBRTryo0.getWidth();
        int height = placeableMo3825measureBRTryo0.getHeight();
        HeadsUpLayoutNode$$ExternalSyntheticLambda0 headsUpLayoutNode$$ExternalSyntheticLambda0 = new HeadsUpLayoutNode$$ExternalSyntheticLambda0();
        headsUpLayoutNode$$ExternalSyntheticLambda0.f$0 = placeableMo3825measureBRTryo0;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, width, height, null, headsUpLayoutNode$$ExternalSyntheticLambda0, 4, null);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public /* bridge */ /* synthetic */ int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.minIntrinsicHeight(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public /* bridge */ /* synthetic */ int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.minIntrinsicWidth(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onAttach() {
        this.view.addHeadsUpHeightChangedListener(this.headsUpHeightChangedListener);
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onDetach() {
        this.view.removeHeadsUpHeightChangedListener(this.headsUpHeightChangedListener);
    }

    public String toString() {
        return "HeadsUpLayoutNode(view=" + this.view + ")";
    }
}
