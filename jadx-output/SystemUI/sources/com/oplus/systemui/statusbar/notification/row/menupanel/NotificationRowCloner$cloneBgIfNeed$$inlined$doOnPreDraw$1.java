package com.oplus.systemui.statusbar.notification.row.menupanel;

import android.graphics.Bitmap;
import android.view.View;
import com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.NotificationBackgroundView;
import com.oplus.systemui.statusbar.notification.row.OplusExpandableNotificationRowExImpl;
import com.oplusos.systemui.common.blurability.BlurConfig;
import com.oplusos.systemui.common.blurability.ViewBlurProxy;
import com.oplusos.systemui.common.blurability.drawable.AutoBlurDrawable;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class NotificationRowCloner$cloneBgIfNeed$$inlined$doOnPreDraw$1 implements Runnable {
    public /* synthetic */ ViewBlurProxy $blurProxy$inlined;
    public /* synthetic */ ViewBlurProxy $originBlurProxy$inlined;
    public /* synthetic */ ExpandableNotificationRow $originView$inlined;
    public /* synthetic */ RoundClipView $this_cloneBgIfNeed$inlined;
    public /* synthetic */ RoundClipView $this_doOnPreDraw;
    public /* synthetic */ NotificationRowCloner this$0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v28, types: [android.view.View, com.oplus.systemui.statusbar.notification.row.menupanel.RoundClipView] */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.oplusos.systemui.common.blurability.screenshot.StaticBlurManager] */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r2v8 */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z = true;
        boolean z2 = this.this$0.getViewScreenPositionY(this.$originView$inlined) < 0 || this.$originView$inlined.getClipBottomAmount() > 0;
        NotificationMenuRowPlugin provider = this.$originView$inlined.getProvider();
        boolean z3 = provider != null && provider.isMenuVisible();
        if (this.$originView$inlined.isVisibleToUser() && !z2 && !z3) {
            z = false;
        }
        if (Intrinsics.areEqual(this.$originBlurProxy$inlined.getBlurType(), ViewBlurProxy.BlurType.BlurTypeNon.INSTANCE) && z) {
            RoundClipView roundClipView = this.$this_cloneBgIfNeed$inlined;
            NotificationBackgroundView notificationBackgroundView = this.$originView$inlined.mBackgroundNormal;
            roundClipView.setBackground(notificationBackgroundView != null ? notificationBackgroundView.getBaseBackgroundLayer() : null);
            return;
        }
        ViewBlurProxy.BlurType blurType = this.$originBlurProxy$inlined.getBlurType();
        ViewBlurProxy.BlurType.BlurTypeBlendWallpaper blurTypeBlendWallpaper = ViewBlurProxy.BlurType.BlurTypeBlendWallpaper.INSTANCE;
        int i = 28;
        if (!Intrinsics.areEqual(blurType, blurTypeBlendWallpaper) || !z) {
            if (Intrinsics.areEqual(this.$originBlurProxy$inlined.getBlurType(), ViewBlurProxy.BlurType.BlurTypeMotion.INSTANCE) || z) {
                View view = ((OplusExpandableNotificationRowExImpl) this.$originView$inlined.mRowEx).isHeadsUpView() ? this.$this_cloneBgIfNeed$inlined : this.$blurProxy$inlined.getView();
                BlurConfig blurConfig = this.$originBlurProxy$inlined.getBlurConfig();
                ViewBlurProxy viewBlurProxy = new ViewBlurProxy(view, blurConfig.copy(blurConfig.blurRadius, blurConfig.blurColor, blurConfig.leftTopCornerRadius, blurConfig.rightTopCornerRadius, blurConfig.rightBottomCornerRadius, blurConfig.leftBottomCornerRadius, blurConfig.radiusWeight, blurConfig.pathProvider, blurConfig.gradientStrokeLineParam, blurConfig.gradientStrokeCornerParam, blurConfig.innerShadowParams, blurConfig.opticsParams, blurConfig.enableStaticBlurCorner, blurConfig.enableMotionAmountWithAlphaToUser, blurConfig.enableMotionSmoothCorner, blurConfig.isFullScreen, blurConfig.platformMixConfig, blurConfig.platformBlurDrawableFullOpacity, blurConfig.scaleBlurRadiusWithAmount, blurConfig.motionBlurMixConfig, blurConfig.motionBlurRadius, blurConfig.windowBlurConfig, blurConfig.isSupportMetaBall, blurConfig.captureRegion, blurConfig.onBlurDrawableCreated), , i);
                viewBlurProxy.setBlurType(z ? ViewBlurProxy.BlurType.BlurTypePlatformStatic.INSTANCE : this.$originBlurProxy$inlined.getBlurType());
                this.$this_cloneBgIfNeed$inlined.setBackground(new AutoBlurDrawable(viewBlurProxy, null));
                return;
            }
            return;
        }
        Bitmap currentWallpaperBlurBitmap = this.$originBlurProxy$inlined.getCurrentWallpaperBlurBitmap();
        if (currentWallpaperBlurBitmap == null) {
            ?? r0 = this.$this_cloneBgIfNeed$inlined;
            NotificationBackgroundView notificationBackgroundView2 = this.$originView$inlined.mBackgroundNormal;
            r0.setBackground(notificationBackgroundView2 != null ? notificationBackgroundView2.getBaseBackgroundLayer() : 0);
            return;
        }
        RoundClipView roundClipView2 = this.$this_cloneBgIfNeed$inlined;
        BlurConfig blurConfig2 = this.$originBlurProxy$inlined.getBlurConfig();
        ViewBlurProxy viewBlurProxy2 = new ViewBlurProxy(roundClipView2, blurConfig2.copy(blurConfig2.blurRadius, blurConfig2.blurColor, blurConfig2.leftTopCornerRadius, blurConfig2.rightTopCornerRadius, blurConfig2.rightBottomCornerRadius, blurConfig2.leftBottomCornerRadius, blurConfig2.radiusWeight, blurConfig2.pathProvider, blurConfig2.gradientStrokeLineParam, blurConfig2.gradientStrokeCornerParam, blurConfig2.innerShadowParams, blurConfig2.opticsParams, blurConfig2.enableStaticBlurCorner, blurConfig2.enableMotionAmountWithAlphaToUser, blurConfig2.enableMotionSmoothCorner, blurConfig2.isFullScreen, blurConfig2.platformMixConfig, blurConfig2.platformBlurDrawableFullOpacity, blurConfig2.scaleBlurRadiusWithAmount, blurConfig2.motionBlurMixConfig, blurConfig2.motionBlurRadius, blurConfig2.windowBlurConfig, blurConfig2.isSupportMetaBall, blurConfig2.captureRegion, blurConfig2.onBlurDrawableCreated), , i);
        viewBlurProxy2.setCurrentWallpaperBlurBitmap(currentWallpaperBlurBitmap);
        viewBlurProxy2.setBlurType(blurTypeBlendWallpaper);
        viewBlurProxy2.applyBlurConfig();
        this.$this_cloneBgIfNeed$inlined.setBackground(new AutoBlurDrawable(viewBlurProxy2, null));
    }
}
