package com.oplus.systemui.statusbar.notification.customcard.popupmenu;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin;
import com.android.systemui.statusbar.notification.row.NotificationBackgroundView;
import com.oplus.posteffect.drawable.MetaBallBlurDrawable;
import com.oplus.systemui.notification.row.NotificationBackgroundCustomRowHandler;
import com.oplus.systemui.notification.row.NotificationMenuRowProviderKt;
import com.oplus.systemui.statusbar.notification.customcard.OplusCustomRow;
import com.oplus.systemui.statusbar.notification.customcard.popupmenu.OplusCustomRowCloner;
import com.oplusos.systemui.common.blurability.BlurConfig;
import com.oplusos.systemui.common.blurability.ViewBlurProxy;
import com.oplusos.systemui.common.blurability.drawable.AutoBlurDrawable;
import com.oplusos.systemui.common.util.ScrimUtil;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusCustomRowCloner$cloneBgIfNeeded$$inlined$doOnPreDraw$1 implements Runnable {
    public /* synthetic */ ViewBlurProxy $originBlurProxy$inlined;
    public /* synthetic */ OplusCustomRow $originView$inlined;
    public /* synthetic */ OplusCustomViewRoundClipView $this_cloneBgIfNeeded$inlined;
    public /* synthetic */ OplusCustomViewRoundClipView $this_doOnPreDraw;
    public /* synthetic */ OplusCustomRowCloner this$0;

    @Override // java.lang.Runnable
    public final void run() {
        MetaBallBlurDrawable metaBallBlurDrawableTryGetMetaBallBlurDrawable;
        OplusCustomRow oplusCustomRow = this.$originView$inlined;
        OplusCustomRowCloner.Companion companion = OplusCustomRowCloner.Companion;
        int[] iArr = new int[2];
        oplusCustomRow.getLocationInWindow(iArr);
        boolean z = true;
        int i = iArr[1];
        boolean z2 = this.$originView$inlined.getActualHeight() + i > OplusCustomRowCloner.access$cloneBgIfNeeded$lambda$8$windowHeight(this.this$0) || i < 0;
        NotificationMenuRowPlugin provider = this.$originView$inlined.getProvider();
        boolean z3 = provider != null && provider.isMenuVisible();
        if (this.$originView$inlined.isVisibleToUser() && !z2 && !z3) {
            z = false;
        }
        if (!ScrimUtil.isMiddleOrHighAnimLevel(this.$this_cloneBgIfNeeded$inlined.getContext(), false) && this.$originView$inlined.getTranslation() != 0.0f) {
            OplusCustomViewRoundClipView oplusCustomViewRoundClipView = this.$this_cloneBgIfNeeded$inlined;
            NotificationBackgroundView mBackgroundNormal = this.$originView$inlined.getMBackgroundNormal();
            oplusCustomViewRoundClipView.setBackground(mBackgroundNormal != null ? mBackgroundNormal.getBaseBackgroundLayer() : null);
        } else if (Intrinsics.areEqual(this.$originBlurProxy$inlined.getBlurType(), ViewBlurProxy.BlurType.BlurTypeMotion.INSTANCE) || z) {
            View view = this.$originBlurProxy$inlined.getView();
            BlurConfig blurConfig = this.$originBlurProxy$inlined.getBlurConfig();
            ViewBlurProxy viewBlurProxy = new ViewBlurProxy(view, blurConfig.copy(blurConfig.blurRadius, blurConfig.blurColor, blurConfig.leftTopCornerRadius, blurConfig.rightTopCornerRadius, blurConfig.rightBottomCornerRadius, blurConfig.leftBottomCornerRadius, blurConfig.radiusWeight, blurConfig.pathProvider, blurConfig.gradientStrokeLineParam, blurConfig.gradientStrokeCornerParam, blurConfig.innerShadowParams, blurConfig.opticsParams, blurConfig.enableStaticBlurCorner, blurConfig.enableMotionAmountWithAlphaToUser, blurConfig.enableMotionSmoothCorner, blurConfig.isFullScreen, blurConfig.platformMixConfig, blurConfig.platformBlurDrawableFullOpacity, blurConfig.scaleBlurRadiusWithAmount, blurConfig.motionBlurMixConfig, blurConfig.motionBlurRadius, blurConfig.windowBlurConfig, blurConfig.isSupportMetaBall, blurConfig.captureRegion, blurConfig.onBlurDrawableCreated), null, 28);
            viewBlurProxy.setBlurType(z ? ViewBlurProxy.BlurType.BlurTypePlatformStatic.INSTANCE : this.$originBlurProxy$inlined.getBlurType());
            this.$this_cloneBgIfNeeded$inlined.setBackground(new AutoBlurDrawable(viewBlurProxy, null));
            Drawable blurDrawable = viewBlurProxy.getBlurDrawable(null);
            if (blurDrawable == null || (metaBallBlurDrawableTryGetMetaBallBlurDrawable = NotificationMenuRowProviderKt.tryGetMetaBallBlurDrawable(blurDrawable)) == null) {
                return;
            }
            NotificationBackgroundCustomRowHandler.INSTANCE.applyGradientColorsWithFade(metaBallBlurDrawableTryGetMetaBallBlurDrawable, this.$originView$inlined.getGradientColors(), 0.0f);
        }
    }
}
