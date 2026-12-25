package com.oplus.systemui.qs.slider;

import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger$$ExternalSyntheticOutline0;
import com.oplus.systemui.qs.base.seek.OplusQsBaseToggleSliderLayout;
import com.oplus.systemui.qs.base.seek.OplusQsVerticalSeekBar;
import com.oplus.systemui.qs.base.springtransition.BoundsTransition;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class DetailSliderBoundsTransition extends BoundsTransition {
    private final OplusQsDetailToggleSliderLayout detailSlider;
    private final Rect endRect;
    private final Float fromToggleCenterYRadio;
    private final OplusQsBaseToggleSliderLayout fromView;
    private final Rect originRect;
    private final Rect startRect;
    public final int toggleSize;

    public DetailSliderBoundsTransition(Rect rect, Rect rect2, OplusQsBaseToggleSliderLayout oplusQsBaseToggleSliderLayout, OplusQsBaseToggleSliderLayout oplusQsBaseToggleSliderLayout2) {
        OplusQsVerticalSeekBar slider;
        super(oplusQsBaseToggleSliderLayout2);
        this.startRect = rect;
        this.endRect = rect2;
        this.fromView = oplusQsBaseToggleSliderLayout;
        Object targetObject = getTargetObject();
        OplusQsDetailToggleSliderLayout oplusQsDetailToggleSliderLayout = targetObject instanceof OplusQsDetailToggleSliderLayout ? (OplusQsDetailToggleSliderLayout) targetObject : null;
        this.detailSlider = oplusQsDetailToggleSliderLayout;
        this.originRect = new Rect(oplusQsBaseToggleSliderLayout2.getLeft(), oplusQsBaseToggleSliderLayout2.getTop(), oplusQsBaseToggleSliderLayout2.getRight(), oplusQsBaseToggleSliderLayout2.getBottom());
        this.fromToggleCenterYRadio = oplusQsBaseToggleSliderLayout.getToggleView() != null ? Float.valueOf(((r1.getHeight() / 2.0f) + r1.getTop()) / oplusQsBaseToggleSliderLayout.getHeight()) : null;
        View toggleView = oplusQsBaseToggleSliderLayout.getToggleView();
        this.toggleSize = toggleView != null ? toggleView.getWidth() : 0;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            int width = oplusQsBaseToggleSliderLayout2.getWidth();
            StringBuilder sb = new StringBuilder("init: ");
            sb.append(rect);
            sb.append(" ");
            sb.append(rect2);
            sb.append(" ");
            MobileInputLogger$$ExternalSyntheticOutline0.m(width, "DetailSliderBoundsTransition-->", "SystemUi--QuickSettings", sb);
        }
        if (oplusQsDetailToggleSliderLayout == null || (slider = oplusQsDetailToggleSliderLayout.getSlider()) == null) {
            return;
        }
        slider.setEnableCustomEnlarge(true);
    }

    @Override // com.oplus.systemui.qs.base.springtransition.RectTransitionProperty, com.oplus.systemui.qs.base.springtransition.TransitionProperty
    public final void captureEndValue() {
        float fWidth = this.endRect.width() / 2.0f;
        float fHeight = this.endRect.height() / 2.0f;
        float fExactCenterX = this.originRect.exactCenterX();
        float fExactCenterY = this.originRect.exactCenterY();
        OplusQsDetailToggleSliderLayout oplusQsDetailToggleSliderLayout = this.detailSlider;
        if (oplusQsDetailToggleSliderLayout != null) {
            oplusQsDetailToggleSliderLayout.setLeftTopRightBottom(MathKt.roundToInt(fExactCenterX - fWidth), MathKt.roundToInt(fExactCenterY - fHeight), MathKt.roundToInt(fExactCenterX + fWidth), MathKt.roundToInt(fExactCenterY + fHeight));
        }
        super.captureEndValue();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "DetailSliderBoundsTransition-->".concat("captureEndValue: " + getEndValue() + " " + ((Rect) getEndValue()).width()));
        }
    }

    @Override // com.oplus.systemui.qs.base.springtransition.RectTransitionProperty, com.oplus.systemui.qs.base.springtransition.TransitionProperty
    public final void captureStartValue() {
        float fWidth = this.startRect.width() / 2.0f;
        float fHeight = this.startRect.height() / 2.0f;
        float fExactCenterX = this.originRect.exactCenterX();
        float fExactCenterY = this.originRect.exactCenterY();
        OplusQsDetailToggleSliderLayout oplusQsDetailToggleSliderLayout = this.detailSlider;
        if (oplusQsDetailToggleSliderLayout != null) {
            oplusQsDetailToggleSliderLayout.setLeftTopRightBottom(MathKt.roundToInt(fExactCenterX - fWidth), MathKt.roundToInt(fExactCenterY - fHeight), MathKt.roundToInt(fExactCenterX + fWidth), MathKt.roundToInt(fExactCenterY + fHeight));
        }
        super.captureStartValue();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "DetailSliderBoundsTransition-->".concat("captureStartValue: " + getStartValue() + " " + ((Rect) getStartValue()).width()));
        }
    }

    @Override // com.oplus.systemui.qs.base.springtransition.TransitionProperty
    public final void onTransitionEnd(boolean z) {
        OplusQsVerticalSeekBar slider;
        super.onTransitionEnd(z);
        OplusQsDetailToggleSliderLayout oplusQsDetailToggleSliderLayout = this.detailSlider;
        if (oplusQsDetailToggleSliderLayout == null || (slider = oplusQsDetailToggleSliderLayout.getSlider()) == null) {
            return;
        }
        slider.setEnableCustomEnlarge(false);
    }

    @Override // com.oplus.systemui.qs.base.springtransition.BoundsTransition, com.oplus.systemui.qs.base.springtransition.TransitionProperty
    public void setValue(Rect rect) {
        OplusQsVerticalSeekBar slider;
        super.setValue(rect);
        OplusQsDetailToggleSliderLayout oplusQsDetailToggleSliderLayout = this.detailSlider;
        if (oplusQsDetailToggleSliderLayout == null || (slider = oplusQsDetailToggleSliderLayout.getSlider()) == null) {
            return;
        }
        slider.setLeftTopRightBottom(0, 0, rect.width(), rect.height());
        slider.setBackgroundWidth(rect.width());
        OplusQsBaseToggleSliderLayout oplusQsBaseToggleSliderLayout = this.fromView;
        OplusQsDetailToggleSliderLayout oplusQsDetailToggleSliderLayout2 = this.detailSlider;
        if (this.fromToggleCenterYRadio != null) {
            float width = oplusQsDetailToggleSliderLayout2.getWidth() / 2.0f;
            float fFloatValue = this.fromToggleCenterYRadio.floatValue() * oplusQsDetailToggleSliderLayout2.getHeight();
            float f = this.toggleSize / 2.0f;
            int iRoundToInt = MathKt.roundToInt(width - f);
            int iRoundToInt2 = MathKt.roundToInt(fFloatValue - f);
            int iRoundToInt3 = MathKt.roundToInt(width + f);
            int iRoundToInt4 = MathKt.roundToInt(fFloatValue + f);
            View toggleView = oplusQsDetailToggleSliderLayout2.getToggleView();
            if (toggleView != null) {
                toggleView.setLeftTopRightBottom(iRoundToInt, iRoundToInt2, iRoundToInt3, iRoundToInt4);
                toggleView.setScaleX(oplusQsBaseToggleSliderLayout.getScaleX() / oplusQsDetailToggleSliderLayout2.getScaleX());
                toggleView.setScaleY(oplusQsBaseToggleSliderLayout.getScaleY() / oplusQsDetailToggleSliderLayout2.getScaleY());
            }
        }
    }

    @Override // com.oplus.systemui.qs.base.springtransition.BoundsTransition, com.oplus.systemui.qs.base.springtransition.TransitionProperty
    public Rect getValue() {
        return super.getValue();
    }
}
