package com.android.systemui.statusbar.phone;

import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.blurability.ViewBlurProxy;
import java.io.PrintWriter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class ScrimBlurStateUtilEx {
    public static final Companion Companion = new Companion();
    public float controlCenterFraction;
    public float currentFrontBlurAmount;
    public boolean frontScrimBlurAnimRunning;
    public boolean isNeedClearScrimAlphaWhenUnlock = true;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public interface ScrimBlurAnimListener {
        void onAnimEnd();
    }

    public boolean couldFrontScrimBlurAnim() {
        return true;
    }

    public void dump(PrintWriter printWriter, String[] strArr) {
    }

    public float getControlCenterFraction() {
        return this.controlCenterFraction;
    }

    public float getCurrentFrontBlurAmount() {
        return this.currentFrontBlurAmount;
    }

    public boolean getFrontScrimBlurAnimRunning() {
        return this.frontScrimBlurAnimRunning;
    }

    public ViewBlurProxy.BlurType getFrontScrimBlurType() {
        return ViewBlurProxy.BlurType.BlurTypeNon.INSTANCE;
    }

    public void setControlCenterFraction(float f) {
        this.controlCenterFraction = f;
    }

    public void setCurrentFrontBlurAmount(float f) {
        this.currentFrontBlurAmount = f;
    }

    public void setFrontScrimBlurAmount(float f, String str) {
    }

    public void setFrontScrimBlurAnimRunning(boolean z) {
        this.frontScrimBlurAnimRunning = z;
    }

    public void setKeyguardPanelAlpha(float f) {
    }

    public void setKeyguardPanelAlphaForFbe(float f) {
    }

    public void setNeedClearScrimAlphaWhenUnlock(boolean z) {
        OplusLockIconView$$ExternalSyntheticOutline0.m5137m("isNeedClearScrimAlphaWhenUnlock = ", "ScrimBlurStateUtilEx", z);
        this.isNeedClearScrimAlphaWhenUnlock = z;
    }

    public void startFrontScrimBlurAnim(float f, long j, ScrimBlurAnimListener scrimBlurAnimListener) {
    }
}
