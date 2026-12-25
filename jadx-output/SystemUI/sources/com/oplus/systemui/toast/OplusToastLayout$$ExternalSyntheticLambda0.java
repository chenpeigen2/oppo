package com.oplus.systemui.toast;

import android.content.res.Resources;
import com.android.systemui.R;
import com.oplus.systemui.toast.OplusToastLayout;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusToastLayout$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ OplusToastLayout f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ OplusToastContainer f$3;
    public /* synthetic */ int f$4;

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        OplusToastLayout oplusToastLayout = this.f$0;
        boolean z = this.f$1;
        boolean z2 = this.f$2;
        OplusToastContainer oplusToastContainer = this.f$3;
        int i = this.f$4;
        int i2 = OplusToastLayout.$r8$clinit;
        OplusToastLayout.LineStyle lineStyle = OplusToastLayout.LineStyle.MULTI;
        OplusToastLayout.LineStyle lineStyle2 = OplusToastLayout.LineStyle.ONE;
        OplusToastLayout.LineStyle lineStyle3 = z ? lineStyle : z2 ? OplusToastLayout.LineStyle.TWO : lineStyle2;
        if (oplusToastLayout.mMotionBlurEnable && oplusToastLayout.mDrawableShowListener != null && !oplusToastLayout.mIsSubDisPlayShow) {
            float dimensionPixelSize = i == 2 ? oplusToastContainer.getResources().getDimensionPixelSize(R.dimen.oplus_toast_double_line_radius) : oplusToastContainer.getResources().getDimensionPixelSize(R.dimen.oplus_toast_mutl_line_radius);
            if (dimensionPixelSize != oplusToastContainer.strokeCornerRadius) {
                oplusToastContainer.strokeCornerRadius = dimensionPixelSize;
                oplusToastContainer.applyStrokeCorner();
            }
            oplusToastLayout.setContainerParams(oplusToastContainer, lineStyle3);
            if (lineStyle3 == lineStyle || lineStyle3 == lineStyle2) {
                oplusToastLayout.mDrawableShowListener.accept(oplusToastLayout.getResources().getDrawable(R.drawable.toast_mutl_line_bg));
            } else {
                oplusToastLayout.mDrawableShowListener.accept(oplusToastLayout.getResources().getDrawable(R.drawable.toast_double_line_bg));
            }
            oplusToastContainer.setElevation(0.0f);
            oplusToastContainer.setOutlineSpotShadowColor(0);
            oplusToastContainer.setOutlineAmbientShadowColor(0);
            oplusToastLayout.setVisibility(0);
            return;
        }
        if (lineStyle3 == lineStyle || lineStyle3 == lineStyle2) {
            if (oplusToastLayout.mIsSubDisPlayShow) {
                oplusToastContainer.setBackgroundResource(R.drawable.toast_sub_mutl_line_bg);
            } else {
                oplusToastContainer.setBackgroundResource(R.drawable.toast_mutl_line_bg);
            }
        } else if (oplusToastLayout.mIsSubDisPlayShow) {
            oplusToastContainer.setBackgroundResource(R.drawable.toast_sub_double_line_bg);
        } else {
            oplusToastContainer.setBackgroundResource(R.drawable.toast_double_line_bg);
        }
        oplusToastLayout.setContainerParams(oplusToastContainer, lineStyle3);
        int i3 = oplusToastLayout.mShadowSize;
        int color = oplusToastLayout.getResources().getColor(R.color.coui_popup_outline_spot_shadow_color);
        oplusToastContainer.getResources().getDimensionPixelOffset(R.dimen.support_shadow_size_level_for_lowerP);
        oplusToastContainer.setOutlineSpotShadowColor(color);
        oplusToastContainer.setElevation(i3);
        oplusToastLayout.setVisibility(0);
    }
}
