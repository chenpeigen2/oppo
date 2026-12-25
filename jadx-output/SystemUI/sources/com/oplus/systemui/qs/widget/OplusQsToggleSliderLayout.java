package com.oplus.systemui.qs.widget;

import android.content.Context;
import android.util.AttributeSet;
import com.oplus.systemui.qs.base.res.BaseQSResPool;
import com.oplus.systemui.qs.base.res.StdQSResPool;
import com.oplus.systemui.qs.base.res.model.ShapeConfig;
import com.oplus.systemui.qs.base.seek.OplusQsBaseToggleSliderLayout;
import com.oplus.systemui.qs.base.seek.OplusQsVerticalSeekBar;
import com.oplus.systemui.statusbar.seeding.OneHandedObserver;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQsToggleSliderLayout extends OplusQsBaseToggleSliderLayout {
    public /* synthetic */ OplusQsToggleSliderLayout(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }

    @Override // com.oplus.systemui.qs.base.seek.OplusQsBaseToggleSliderLayout
    public boolean getOneHandedEnable() {
        return OneHandedObserver.Companion.getInstance().getOneHandedEnable();
    }

    @Override // com.oplus.systemui.qs.base.seek.OplusQsBaseToggleSliderLayout
    public float getRadius() {
        OplusQsVerticalSeekBar slider = getSlider();
        return (slider == null || (BaseQSResPool.globalThemeApplied() && !slider.isThemeDisabled)) ? super.getRadius() : (!StdQSResPool.isHighlightDefaultShape() || getWidth() <= 0) ? ((ShapeConfig) StdQSResPool.tileShapeConfig.getValue()).getRadius(getContext()) : getWidth() / 2.0f;
    }

    @Override // com.oplus.systemui.qs.base.seek.OplusQsBaseToggleSliderLayout
    public final boolean isSupportStroke() {
        return StdQSResPool.isSupportStrokeCorner();
    }

    @Override // com.oplus.systemui.qs.base.seek.OplusQsBaseToggleSliderLayout, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setCornerRadius(((ShapeConfig) StdQSResPool.tileShapeConfig.getValue()).getRadius(getContext()));
    }

    @Override // com.oplus.systemui.qs.base.seek.OplusQsBaseToggleSliderLayout, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i <= 0 || i2 <= 0) {
            return;
        }
        updateCornerRadius();
    }

    @Override // com.oplus.systemui.qs.base.seek.OplusQsBaseToggleSliderLayout
    public final void updateCornerRadius() {
        setCornerRadius(getRadius());
    }

    public OplusQsToggleSliderLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
    }

    public OplusQsToggleSliderLayout(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
    }

    public OplusQsToggleSliderLayout(Context context) {
        this(context, null, 0, 0, 14, null);
    }

    public OplusQsToggleSliderLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
