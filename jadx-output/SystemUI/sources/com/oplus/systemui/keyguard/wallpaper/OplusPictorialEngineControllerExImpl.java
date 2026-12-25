package com.oplus.systemui.keyguard.wallpaper;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.android.keyguard.wallpaper.KeyguardWallpaperInfo;
import com.android.keyguard.wallpaper.OplusPictorialEngineControllerEx;
import com.android.systemui.R;
import com.oplus.systemui.keyguard.wallpaper.pictorial.dynamic.PictorialEngineContainerController;
import com.oplus.systemui.keyguard.wallpaper.pictorial.slider.KeyguardSliderLayout;
import com.oplus.systemui.keyguard.wallpaper.uiengine.KeyguardEngineContainerController;
import com.oplus.util.OplusPlatformLevelUtils;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusPictorialEngineControllerExImpl extends OplusPictorialEngineControllerEx {
    public static final Companion Companion = new Companion();
    public static final String TAG = "OplusPictorialEngineControllerExImpl";
    private final Context context;
    private final KeyguardEngineContainerController keyguardEngineContainerController;
    private final PictorialEngineContainerController keyguardPictorialContainerController;
    private final KeyguardSliderLayout keyguardSliderLayout;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public OplusPictorialEngineControllerExImpl(Context context, KeyguardEngineContainerController keyguardEngineContainerController, PictorialEngineContainerController pictorialEngineContainerController, KeyguardSliderLayout keyguardSliderLayout) {
        this.context = context;
        this.keyguardEngineContainerController = keyguardEngineContainerController;
        this.keyguardPictorialContainerController = pictorialEngineContainerController;
        this.keyguardSliderLayout = keyguardSliderLayout;
    }

    @Override // com.android.keyguard.wallpaper.OplusPictorialEngineControllerEx
    public final boolean allowEngineInterceptTouch() {
        return this.keyguardEngineContainerController.allowInterceptTouch();
    }

    @Override // com.android.keyguard.wallpaper.OplusPictorialEngineControllerEx
    public View getEngineView() {
        return this.keyguardEngineContainerController.getMKeyguardEngineContainer();
    }

    @Override // com.android.keyguard.wallpaper.OplusPictorialEngineControllerEx
    public void setEngineViewVisible(int i) {
        this.keyguardEngineContainerController.setVisibility(i);
    }

    @Override // com.android.keyguard.wallpaper.OplusPictorialEngineControllerEx
    public void setImmersive(boolean z) {
        KeyguardSliderLayout keyguardSliderLayout = this.keyguardSliderLayout;
        if (keyguardSliderLayout != null) {
            keyguardSliderLayout.setImmersive(z);
        }
    }

    @Override // com.android.keyguard.wallpaper.OplusPictorialEngineControllerEx
    public final void updateKeyguardSlideAndEngineAlpha(float f) {
        KeyguardSliderLayout keyguardSliderLayout = this.keyguardSliderLayout;
        if (keyguardSliderLayout != null) {
            keyguardSliderLayout.setLayoutAlpha(f);
        }
        this.keyguardEngineContainerController.setProcessY(f);
        this.keyguardPictorialContainerController.setProcessY(f);
    }

    @Override // com.android.keyguard.wallpaper.OplusPictorialEngineControllerEx
    public void updatePictorialDync(ViewGroup viewGroup, KeyguardWallpaperInfo keyguardWallpaperInfo) {
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isExpRegion()) {
            return;
        }
        if (!FeatureOption.isFoldDevice() || FeatureOption.isFoldRemapDisabled()) {
            if ((OplusPlatformLevelUtils.getInstance(this.context).getPlatformLevel(2) == 3 || KeyguardFeatureOption.INSTANCE.getSSupportDynamicPictorial()) && keyguardWallpaperInfo != null) {
                FrameLayout frameLayout = viewGroup != null ? (FrameLayout) viewGroup.findViewById(R.id.pictorial_dynamic_view) : null;
                KgdLogUtil.i(TAG, "updatePictorialDync windowRootView: " + viewGroup + ", pictorialDynamicView: " + frameLayout);
                if (!keyguardWallpaperInfo.isPictorialType() || keyguardWallpaperInfo.getPictorialImageType() != 11) {
                    this.keyguardPictorialContainerController.setVisibility(8);
                    if (frameLayout != null) {
                        frameLayout.removeView(this.keyguardPictorialContainerController.getMPictorialEngineContainer());
                    }
                    if (frameLayout != null) {
                        frameLayout.setVisibility(8);
                        return;
                    }
                    return;
                }
                if (this.keyguardPictorialContainerController.getMPictorialEngineContainer().getParent() == null && frameLayout != null) {
                    frameLayout.addView(this.keyguardPictorialContainerController.getMPictorialEngineContainer());
                }
                if (frameLayout != null) {
                    frameLayout.setVisibility(0);
                }
                this.keyguardPictorialContainerController.setMFileUnzipUri(keyguardWallpaperInfo.getFileUnzipUri());
                this.keyguardPictorialContainerController.reloadOplusKeyguard();
            }
        }
    }
}
