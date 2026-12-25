package com.android.systemui.statusbar.disableflags.shared.model;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.disableflags.DisableFlagsLogger;
import com.oplus.transition.ShellContinuousTransitionController;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class DisableFlagsModel {
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String TAG = "DisableFlagsModel";
    public final boolean animate;
    public final boolean areNotificationIconsEnabled;
    public final int disable1;
    public final int disable2;
    public final boolean isClockEnabled;
    public final boolean isSystemInfoEnabled;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    public DisableFlagsModel(int i, int i2, boolean z) {
        this.disable1 = i;
        this.disable2 = i2;
        this.animate = z;
        boolean z2 = false;
        this.isClockEnabled = (8388608 & i) == 0;
        this.areNotificationIconsEnabled = (131072 & i) == 0;
        if ((i & ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE) == 0 && (i2 & 2) == 0) {
            z2 = true;
        }
        this.isSystemInfoEnabled = z2;
    }

    public final DisableFlagsModel copy(int i, int i2, boolean z) {
        return new DisableFlagsModel(i, i2, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DisableFlagsModel)) {
            return false;
        }
        DisableFlagsModel disableFlagsModel = (DisableFlagsModel) obj;
        return this.disable1 == disableFlagsModel.disable1 && this.disable2 == disableFlagsModel.disable2 && this.animate == disableFlagsModel.animate;
    }

    public final boolean getAnimate() {
        return this.animate;
    }

    public final boolean getAreNotificationIconsEnabled() {
        return this.areNotificationIconsEnabled;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.animate) + MonoSpline$$ExternalSyntheticOutline0.m(this.disable2, Integer.hashCode(this.disable1) * 31, 31);
    }

    public final boolean isQuickSettingsEnabled() {
        return (this.disable2 & 1) == 0;
    }

    public final void logChange(LogBuffer logBuffer, DisableFlagsLogger disableFlagsLogger) {
        LogLevel logLevel = LogLevel.INFO;
        DisableFlagsModel$$ExternalSyntheticLambda0 disableFlagsModel$$ExternalSyntheticLambda0 = new DisableFlagsModel$$ExternalSyntheticLambda0();
        disableFlagsModel$$ExternalSyntheticLambda0.f$0 = disableFlagsLogger;
        VarHandle.storeStoreFence();
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, disableFlagsModel$$ExternalSyntheticLambda0, null);
        logMessageObtain.setInt1(this.disable1);
        logMessageObtain.setInt2(this.disable2);
        logBuffer.commit(logMessageObtain);
    }

    public String toString() {
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", FloatList$$ExternalSyntheticOutline0.m("DisableFlagsModel(disable1=", this.disable1, this.disable2, ", disable2=", ", animate="), this.animate);
    }
}
