package com.oplus.systemui.statusbar.phone;

import android.content.Context;
import com.android.systemui.statusbar.phone.ScrimStateEx;
import com.oplus.keyguard.decorator.KeyguardBouncerScrimDecorator;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplus.systemui.blur.GaussBlurUtils;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplus.util.OplusDarkModeUtil;
import com.oplusos.systemui.common.feature.NotificationFeatureOption;
import com.oplusos.systemui.common.util.ScrimUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ScrimStateExImp extends ScrimStateEx {
    public static final Companion Companion = new Companion();
    private final Context context;
    public final boolean isOplusLogic;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public ScrimStateExImp(Context context) {
        super(context);
        this.context = context;
        this.isOplusLogic = true;
    }

    @Override // com.android.systemui.statusbar.phone.ScrimStateEx
    public final int adjustBouncerBehindTint(int i) {
        return KeyguardBouncerScrimDecorator.Companion.getBouncerScrimTintLegacy();
    }

    @Override // com.android.systemui.statusbar.phone.ScrimStateEx
    public final float adjustBouncerNotifAlpha(float f) {
        return 0.0f;
    }

    @Override // com.android.systemui.statusbar.phone.ScrimStateEx
    public final float adjustBouncerScrimmedFrontAlpha(float f) {
        return KeyguardBouncerScrimDecorator.Companion.getBouncerScrimAlpha();
    }

    @Override // com.android.systemui.statusbar.phone.ScrimStateEx
    public final int adjustBouncerScrimmedFrontTint(int i) {
        return KeyguardBouncerScrimDecorator.Companion.getBouncerScrimTintLegacy();
    }

    @Override // com.android.systemui.statusbar.phone.ScrimStateEx
    public float getScrimAlpha() {
        if (GaussBlurUtils.isGaussBlurDisabled()) {
            return 1.0f;
        }
        NotificationFeatureOption.INSTANCE.getClass();
        if (NotificationFeatureOption.isPanViewBlurDisabled || ScrimUtil.isLowGaussianLevel(this.context, false)) {
            return 1.0f;
        }
        if (OplusDarkModeUtil.isNightMode(this.context)) {
            return 0.5f;
        }
        return QsColorUtil.isGlobalThemeApplied(this.context) ? 0.8f : 0.15f;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @Override // com.android.systemui.statusbar.phone.ScrimStateEx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final float getScrimAlphaWhenLeaveOpenOnKeyguard(boolean r3) {
        /*
            r2 = this;
            boolean r0 = com.oplus.systemui.blur.GaussBlurUtils.isGaussBlurDisabled()
            if (r0 != 0) goto L18
            com.oplusos.systemui.common.feature.NotificationFeatureOption r0 = com.oplusos.systemui.common.feature.NotificationFeatureOption.INSTANCE
            r0.getClass()
            boolean r0 = com.oplusos.systemui.common.feature.NotificationFeatureOption.isPanViewBlurDisabled
            if (r0 != 0) goto L18
            android.content.Context r0 = r2.context
            r1 = 0
            boolean r0 = com.oplusos.systemui.common.util.ScrimUtil.isLowGaussianLevel(r0, r1)
            if (r0 == 0) goto L1e
        L18:
            if (r3 != 0) goto L1e
            r2 = 1041865114(0x3e19999a, float:0.15)
            return r2
        L1e:
            float r2 = r2.getScrimAlpha()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.phone.ScrimStateExImp.getScrimAlphaWhenLeaveOpenOnKeyguard(boolean):float");
    }

    @Override // com.android.systemui.statusbar.phone.ScrimStateEx
    public long getScrimAnimDurationWhileSmoothTransition() {
        return SmoothTransitionController.Companion.getInstance(this.context).getScrimAnimDurationWhileSmoothTransition();
    }

    @Override // com.android.systemui.statusbar.phone.ScrimStateEx
    public final boolean isOplusLogic() {
        return this.isOplusLogic;
    }

    @Override // com.android.systemui.statusbar.phone.ScrimStateEx
    public final boolean shouldShowKGClockWhileEnterAod() {
        SmoothTransitionController.Companion companion = SmoothTransitionController.Companion;
        return companion.getInstance(this.context).isWorkShopAod() || companion.getInstance(this.context).isPanoramicAod();
    }
}
