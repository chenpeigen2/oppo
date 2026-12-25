package com.oplus.systemui.plugins.qs.customize.view.tile;

import android.content.Context;
import android.view.View;
import com.android.systemui.R;
import com.android.systemui.plugins.qs.QSIconView;
import com.android.systemui.plugins.qs.QSTile;
import com.oplus.systemui.qs.base.springtransition.DrawableTransitionAlphaTarget;
import com.oplus.systemui.qs.base.springtransition.IIntTarget;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusQSThreeStageIconView extends QSIconView {
    public static final /* synthetic */ int $r8$clinit = 0;
    public boolean disableTheme;
    private final DrawableTransitionAlphaTarget iconBgTransitionTarget;
    public float iconScaleRatio;
    private final IIntTarget iconViewTransitionTarget;
    private final Lazy segmentLayout$delegate;
    private Integer tileColorfulConfig;

    public OplusQSThreeStageIconView(Context context) {
        super(context);
        OplusQSThreeStageIconView$$ExternalSyntheticLambda0 oplusQSThreeStageIconView$$ExternalSyntheticLambda0 = new OplusQSThreeStageIconView$$ExternalSyntheticLambda0();
        oplusQSThreeStageIconView$$ExternalSyntheticLambda0.f$0 = context;
        VarHandle.storeStoreFence();
        this.segmentLayout$delegate = LazyKt__LazyJVMKt.lazy(oplusQSThreeStageIconView$$ExternalSyntheticLambda0);
        this.iconViewTransitionTarget = getSegmentLayout().getIconViewTransitionTarget();
        this.iconBgTransitionTarget = getSegmentLayout().getIconBgTransitionTarget();
        this.iconScaleRatio = 1.0f;
        setDuplicateParentStateEnabled(true);
        addView(getSegmentLayout(), -1, -1);
    }

    private final OplusQSThreeStageLayout getSegmentLayout() {
        return (OplusQSThreeStageLayout) this.segmentLayout$delegate.getValue();
    }

    private final void setDisableTheme(boolean z) {
        if (this.disableTheme == z) {
            return;
        }
        this.disableTheme = z;
        getSegmentLayout().disableTheme = z;
        onIconTintUpdate();
        getSegmentLayout().updateIconBgDrawable();
    }

    private final void setTileColorfulConfig(Integer num) {
        if (Intrinsics.areEqual(this.tileColorfulConfig, num)) {
            return;
        }
        this.tileColorfulConfig = num;
        onIconTintUpdate();
    }

    @Override // com.android.systemui.plugins.qs.QSIconView
    public final void disableAnimation() {
    }

    @Override // com.android.systemui.plugins.qs.QSIconView
    public final void disableTheme(boolean z) {
        setDisableTheme(z);
    }

    public final DrawableTransitionAlphaTarget getIconBgTransitionTarget() {
        return this.iconBgTransitionTarget;
    }

    public final float getIconScaleRatio() {
        return this.iconScaleRatio;
    }

    @Override // com.android.systemui.plugins.qs.QSIconView
    public View getIconView() {
        return getSegmentLayout();
    }

    public final IIntTarget getIconViewTransitionTarget() {
        return this.iconViewTransitionTarget;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getSegmentLayout().updateIconBgDrawable();
        onIconDrawableUpdate(false);
        onIconDrawableUpdate(true);
        onIconTintUpdate();
    }

    @Override // com.android.systemui.plugins.qs.QSIconView
    public final void onIconDrawableUpdate(boolean z) {
        getSegmentLayout().onIconDrawableUpdate(z);
    }

    @Override // com.android.systemui.plugins.qs.QSIconView
    public final void onIconTintUpdate() {
        getSegmentLayout().tintColor(this.tileColorfulConfig);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (getSegmentLayout().getVisibility() != 8) {
            getSegmentLayout().layout(0, 0, i3 - i, i4 - i2);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        measureChildren(i, i2);
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
    }

    @Override // com.android.systemui.plugins.qs.QSIconView
    public final void onThemeApplied(boolean z) {
        getSegmentLayout().updateIconBgDrawable();
    }

    @Override // com.android.systemui.plugins.qs.QSIconView
    public void setIcon(QSTile.State state, boolean z) {
        setTileColorfulConfig(Integer.valueOf(state.colorfulConfig));
    }

    public final void setIconScaleRatio(float f) {
        if (f != this.iconScaleRatio) {
            getSegmentLayout().updateIconViewSize(MathKt.roundToInt(getResources().getDimensionPixelSize(R.dimen.std_3_ring_icon_size) * f));
        }
        this.iconScaleRatio = f;
    }
}
