package com.android.systemui.notifications.ui.composable;

import android.util.Log;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class StackLayoutNode extends Modifier.Node implements LayoutModifierNode {
    public boolean constrainToMaxHeight;
    public float padding;
    private final Runnable stackHeightChangedListener;
    private final NotificationScrollView view;

    public StackLayoutNode(NotificationScrollView notificationScrollView, float f, boolean z) {
        this.view = notificationScrollView;
        this.padding = f;
        this.constrainToMaxHeight = z;
        StackLayoutNode$stackHeightChangedListener$1 stackLayoutNode$stackHeightChangedListener$1 = new StackLayoutNode$stackHeightChangedListener$1();
        stackLayoutNode$stackHeightChangedListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.stackHeightChangedListener = stackLayoutNode$stackHeightChangedListener$1;
    }

    public final boolean getConstrainToMaxHeight() {
        return this.constrainToMaxHeight;
    }

    /* renamed from: getPadding-D9Ej5fM, reason: not valid java name */
    public final float m6159getPaddingD9Ej5fM() {
        return this.padding;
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
        int iM4497getMaxHeightimpl;
        int intrinsicStackHeight = this.view.getIntrinsicStackHeight() + measureScope.mo233roundToPx0680j_4(this.padding);
        if (this.constrainToMaxHeight && intrinsicStackHeight > (iM4497getMaxHeightimpl = Constraints.m4497getMaxHeightimpl(j))) {
            intrinsicStackHeight = iM4497getMaxHeightimpl;
        }
        if (intrinsicStackHeight < 0) {
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("Attempted to lay out notification with negative height: intrinsicStackHeight = ", this.view.getIntrinsicStackHeight(), Constraints.m4497getMaxHeightimpl(j), " ; constraints.maxHeight = ", " ; StackLayoutNode = ");
            sbM.append(this);
            Log.wtf("StackLayoutNode", sbM.toString());
            intrinsicStackHeight = 0;
        }
        int i = intrinsicStackHeight;
        Placeable placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(Constraints.m4491copyZbe2FdA$default(j, 0, 0, i, i, 3, null));
        int width = placeableMo3825measureBRTryo0.getWidth();
        int height = placeableMo3825measureBRTryo0.getHeight();
        StackLayoutNode$$ExternalSyntheticLambda0 stackLayoutNode$$ExternalSyntheticLambda0 = new StackLayoutNode$$ExternalSyntheticLambda0();
        stackLayoutNode$$ExternalSyntheticLambda0.f$0 = placeableMo3825measureBRTryo0;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, width, height, null, stackLayoutNode$$ExternalSyntheticLambda0, 4, null);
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
        this.view.addStackHeightChangedListener(this.stackHeightChangedListener);
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onDetach() {
        this.view.removeStackHeightChangedListener(this.stackHeightChangedListener);
    }

    public final void setConstrainToMaxHeight(boolean z) {
        this.constrainToMaxHeight = z;
    }

    /* renamed from: setPadding-0680j_4, reason: not valid java name */
    public final void m6160setPadding0680j_4(float f) {
        this.padding = f;
    }

    public String toString() {
        NotificationScrollView notificationScrollView = this.view;
        String strM4516toStringimpl = Dp.m4516toStringimpl(this.padding);
        boolean z = this.constrainToMaxHeight;
        StringBuilder sb = new StringBuilder("StackLayoutNode(view=");
        sb.append(notificationScrollView);
        sb.append(" padding:");
        sb.append(strM4516toStringimpl);
        sb.append(" constrainToMaxHeight:");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sb, z);
    }
}
