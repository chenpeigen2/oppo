package com.oplus.systemui.flashlight.feature;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.qs.OplusQuickSettingsEx;
import com.oplus.systemui.qs.detail.flashlight.OplusFlashlightLiteEffectView;
import com.oplus.systemui.qs.detail.flashlight.OplusQSFlashlightDetailView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class FlashlightThreeFlashDetailView extends OplusQSFlashlightDetailView {
    public FlashlightThreeFlashDetailView(Context context) {
        super(context);
    }

    @Override // com.oplus.systemui.qs.detail.flashlight.OplusQSFlashlightDetailView, com.android.systemui.animation.view.LaunchableFrameLayout, com.android.systemui.animation.LaunchableView
    public /* bridge */ /* synthetic */ Rect getPaddingForLaunchAnimation() {
        return super.getPaddingForLaunchAnimation();
    }

    @Override // com.oplus.systemui.qs.detail.flashlight.OplusQSFlashlightDetailView
    public final void onThreeFlashConfigure() {
        FlashlightThreeFlashFeature flashlightThreeFlashFeature = FlashlightThreeFlashFeature.INSTANCE;
        flashlightThreeFlashFeature.configure(getContext());
        View viewFindViewById = findViewById(R.id.flashlight_icon_shell);
        if (viewFindViewById != null) {
            ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
            View viewInflate = null;
            ConstraintLayout.LayoutParams layoutParams2 = layoutParams instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                flashlightThreeFlashFeature.getClass();
                if (FlashlightThreeFlashFeature.enabled) {
                    View viewFindViewById2 = findViewById(R.id.oplus_color_temperture_layout);
                    if (viewFindViewById2 != null) {
                        viewInflate = viewFindViewById2;
                    } else {
                        ViewStub viewStub = (ViewStub) findViewById(R.id.oplus_color_temperture_layout_stub);
                        if (viewStub != null) {
                            viewInflate = viewStub.inflate();
                        }
                    }
                    if (viewInflate != null) {
                        viewInflate.setVisibility(0);
                    }
                    layoutParams2.bottomToTop = R.id.oplus_color_temperture_layout;
                    layoutParams2.bottomToBottom = -1;
                    ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = getResources().getDimensionPixelSize(R.dimen.qs_flashlight_three_flash_icon_margin_bottom);
                } else {
                    View viewFindViewById3 = findViewById(R.id.oplus_color_temperture_layout);
                    if (viewFindViewById3 != null) {
                        viewFindViewById3.setVisibility(8);
                    }
                    layoutParams2.bottomToBottom = 0;
                    layoutParams2.bottomToTop = -1;
                    ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = getResources().getDimensionPixelSize(R.dimen.qs_flashlight_detail_container_margin_bottom);
                }
                viewFindViewById.setLayoutParams(layoutParams2);
                viewFindViewById.requestLayout();
            }
        }
        if (getEffectsAttached()) {
            attachFlashlightEffectsInternal();
        }
    }

    @Override // com.oplus.systemui.qs.detail.flashlight.OplusQSFlashlightDetailView
    public final void onThreeFlashReset() {
        FlashlightThreeFlashFeature.INSTANCE.getClass();
        FlashlightThreeFlashFeature.reset();
    }

    @Override // com.oplus.systemui.qs.detail.flashlight.OplusQSFlashlightDetailView
    public final void onThreeFlashSecondaryViewDismissed() {
        FlashlightThreeFlashFeature.INSTANCE.getClass();
        if (FlashlightThreeFlashFeature.enabled) {
            ((OplusQuickSettingsEx) DependencyEx.sDependency.getDependency(OplusQuickSettingsEx.class)).getOplusFlashLightControllerEx().onSecondaryViewDismissed();
        }
    }

    @Override // com.oplus.systemui.qs.detail.flashlight.OplusQSFlashlightDetailView
    public final void onThreeFlashSecondaryViewShowed() {
        FlashlightThreeFlashFeature.INSTANCE.getClass();
        if (FlashlightThreeFlashFeature.enabled) {
            ((OplusQuickSettingsEx) DependencyEx.sDependency.getDependency(OplusQuickSettingsEx.class)).getOplusFlashLightControllerEx().onSecondaryViewShowed(this);
        }
    }

    @Override // com.oplus.systemui.qs.detail.flashlight.OplusQSFlashlightDetailView
    public final void updateLiteEffectColorTemperature(int i) {
        OplusFlashlightLiteEffectView oplusFlashlightLiteEffectView;
        FlashlightThreeFlashFeature.INSTANCE.getClass();
        if (FlashlightThreeFlashFeature.enabled && (oplusFlashlightLiteEffectView = (OplusFlashlightLiteEffectView) findViewById(R.id.qs_flashlight_lite_effect)) != null) {
            oplusFlashlightLiteEffectView.updateColorTemperatureOverlay(i);
        }
    }
}
