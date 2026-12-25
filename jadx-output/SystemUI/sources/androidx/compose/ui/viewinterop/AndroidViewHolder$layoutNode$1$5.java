package androidx.compose.ui.viewinterop;

import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.unit.Constraints;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AndroidViewHolder$layoutNode$1$5 implements MeasurePolicy {
    public /* synthetic */ LayoutNode $layoutNode;
    public /* synthetic */ AndroidViewHolder $this_run;

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        AndroidViewHolder androidViewHolder = this.$this_run;
        ViewGroup.LayoutParams layoutParams = androidViewHolder.getLayoutParams();
        layoutParams.getClass();
        androidViewHolder.measure(AndroidViewHolder.access$obtainMeasureSpec(androidViewHolder, 0, i, layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
        return androidViewHolder.getMeasuredHeight();
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        AndroidViewHolder androidViewHolder = this.$this_run;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup.LayoutParams layoutParams = androidViewHolder.getLayoutParams();
        layoutParams.getClass();
        androidViewHolder.measure(iMakeMeasureSpec, AndroidViewHolder.access$obtainMeasureSpec(androidViewHolder, 0, i, layoutParams.height));
        return androidViewHolder.getMeasuredWidth();
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* renamed from: measure-3p2s80s */
    public final MeasureResult mo33measure3p2s80s(MeasureScope measureScope, List list, long j) {
        final AndroidViewHolder androidViewHolder = this.$this_run;
        if (androidViewHolder.getChildCount() == 0) {
            return MeasureScope.layout$default(measureScope, Constraints.m4500getMinWidthimpl(j), Constraints.m4499getMinHeightimpl(j), null, new Function1() { // from class: androidx.compose.ui.viewinterop.AndroidViewHolder$layoutNode$1$5$measure$1
                @Override // kotlin.jvm.functions.Function1
                public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return Unit.INSTANCE;
                }
            }, 4, null);
        }
        if (Constraints.m4500getMinWidthimpl(j) != 0) {
            androidViewHolder.getChildAt(0).setMinimumWidth(Constraints.m4500getMinWidthimpl(j));
        }
        if (Constraints.m4499getMinHeightimpl(j) != 0) {
            androidViewHolder.getChildAt(0).setMinimumHeight(Constraints.m4499getMinHeightimpl(j));
        }
        int iM4500getMinWidthimpl = Constraints.m4500getMinWidthimpl(j);
        int iM4498getMaxWidthimpl = Constraints.m4498getMaxWidthimpl(j);
        ViewGroup.LayoutParams layoutParams = androidViewHolder.getLayoutParams();
        layoutParams.getClass();
        int iAccess$obtainMeasureSpec = AndroidViewHolder.access$obtainMeasureSpec(androidViewHolder, iM4500getMinWidthimpl, iM4498getMaxWidthimpl, layoutParams.width);
        int iM4499getMinHeightimpl = Constraints.m4499getMinHeightimpl(j);
        int iM4497getMaxHeightimpl = Constraints.m4497getMaxHeightimpl(j);
        ViewGroup.LayoutParams layoutParams2 = androidViewHolder.getLayoutParams();
        layoutParams2.getClass();
        androidViewHolder.measure(iAccess$obtainMeasureSpec, AndroidViewHolder.access$obtainMeasureSpec(androidViewHolder, iM4499getMinHeightimpl, iM4497getMaxHeightimpl, layoutParams2.height));
        int measuredWidth = androidViewHolder.getMeasuredWidth();
        int measuredHeight = androidViewHolder.getMeasuredHeight();
        final LayoutNode layoutNode = this.$layoutNode;
        return MeasureScope.layout$default(measureScope, measuredWidth, measuredHeight, null, new Function1() { // from class: androidx.compose.ui.viewinterop.AndroidViewHolder$layoutNode$1$5$measure$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                AndroidViewHolder_androidKt.access$layoutAccordingTo(androidViewHolder, layoutNode);
                return Unit.INSTANCE;
            }
        }, 4, null);
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        AndroidViewHolder androidViewHolder = this.$this_run;
        ViewGroup.LayoutParams layoutParams = androidViewHolder.getLayoutParams();
        layoutParams.getClass();
        androidViewHolder.measure(AndroidViewHolder.access$obtainMeasureSpec(androidViewHolder, 0, i, layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
        return androidViewHolder.getMeasuredHeight();
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        AndroidViewHolder androidViewHolder = this.$this_run;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup.LayoutParams layoutParams = androidViewHolder.getLayoutParams();
        layoutParams.getClass();
        androidViewHolder.measure(iMakeMeasureSpec, AndroidViewHolder.access$obtainMeasureSpec(androidViewHolder, 0, i, layoutParams.height));
        return androidViewHolder.getMeasuredWidth();
    }
}
