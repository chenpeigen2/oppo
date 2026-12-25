package com.oplus.systemui.keyguard.underagemode;

import android.content.Context;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class UnderageModeHelper {
    public static final Companion Companion = new Companion();
    private static final String TAG = "UnderageModeHelper";
    private final Context context;
    public boolean curFailUdfps;
    public boolean showUnderageTip;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    public UnderageModeHelper(Context context) {
        this.context = context;
    }

    public static boolean isKeyguardUnderageOpen() {
        boolean z = UnderageModeObserver.Companion.getInstance().minorsMode == 1;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("minorsModeEnabled= ", "UnderageModeHelper-->", "SystemUi--Keyguard", z);
        }
        return z;
    }

    public final Context getContext() {
        return this.context;
    }

    public final boolean getCurFailUdfps() {
        return this.curFailUdfps;
    }

    public final String getKeyguardUnderageOpenMsg(Context context) {
        return context.getString(R.string.keyguard_underage_switch_system_tip);
    }

    public final boolean getShowUnderageTip() {
        return this.showUnderageTip;
    }

    public final void setCurFailUdfps(boolean z) {
        this.curFailUdfps = z;
    }

    public final void setShowUnderageTip(boolean z) {
        this.showUnderageTip = z;
    }
}
