package com.oplus.systemui.statusbar.phone;

import android.content.res.Resources;
import android.util.MathUtils;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.statusbar.phone.KeyguardClockPositionAlgorithm;
import com.android.systemui.statusbar.phone.KeyguardClockPositionAlgorithmEx;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class KeyguardClockPositionAlgorithmExImpl extends KeyguardClockPositionAlgorithmEx {
    public static final Companion Companion = new Companion();
    private static final String TAG = "KeyguardClockPositionAl";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    @Override // com.android.systemui.statusbar.phone.KeyguardClockPositionAlgorithmEx
    public float getClockScale() {
        return (getBase() == null || !getCanScaleFadePanel()) ? super.getClockScale() : MathUtils.lerp(0.9f, 1.0f, getFinalPanelExpansion());
    }

    @Override // com.android.systemui.statusbar.phone.KeyguardClockPositionAlgorithmEx
    public int getStatusViewBottomMargin(Resources resources) {
        return ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusLockScreenWallpaperController().getWallpaperType() == 2 ? resources.getDimensionPixelSize(R.dimen.keyguard_status_view_bottom_margin_third_theme) : super.getStatusViewBottomMargin(resources);
    }

    @Override // com.android.systemui.statusbar.phone.KeyguardClockPositionAlgorithmEx
    public void runAddition(KeyguardClockPositionAlgorithm.Result result) {
        KeyguardClockPositionAlgorithm base = getBase();
        if (base == null || !LogUtil.getNormalDebug()) {
            return;
        }
        KeyguardClockPositionAlgorithmExImpl$$ExternalSyntheticLambda0 keyguardClockPositionAlgorithmExImpl$$ExternalSyntheticLambda0 = new KeyguardClockPositionAlgorithmExImpl$$ExternalSyntheticLambda0();
        keyguardClockPositionAlgorithmExImpl$$ExternalSyntheticLambda0.f$0 = this;
        keyguardClockPositionAlgorithmExImpl$$ExternalSyntheticLambda0.f$1 = base;
        keyguardClockPositionAlgorithmExImpl$$ExternalSyntheticLambda0.f$2 = result;
        VarHandle.storeStoreFence();
        KgdLogUtil.d$default(TAG, "ClockPosition", 10, false, keyguardClockPositionAlgorithmExImpl$$ExternalSyntheticLambda0, 8);
    }

    @Override // com.android.systemui.statusbar.phone.KeyguardClockPositionAlgorithmEx
    public final void setupAfter(float f, float f2) {
        KeyguardClockPositionAlgorithm base;
        setOriginalPanelExpansion(f);
        if (getCanScaleFadePanel() && (base = getBase()) != null && base.mIsSplitShade) {
            f = f2;
        }
        setFinalPanelExpansion(f);
    }
}
