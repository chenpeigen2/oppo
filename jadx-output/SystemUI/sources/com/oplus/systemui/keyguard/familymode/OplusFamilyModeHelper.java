package com.oplus.systemui.keyguard.familymode;

import android.content.Context;
import android.util.Log;
import com.android.systemui.R;
import com.oplus.keyguard.utils.OplusSwitchUserUtil;
import com.oplus.multiuser.OplusMultiUserManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusFamilyModeHelper {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusKeyguardFamilyTipExImpl";
    private final Context context;
    public boolean curFailSidefp;
    public boolean curFailUdfps;
    public boolean mShowFamilyOpenTip;
    private final OplusSwitchUserUtil oplusSwitchUserUtil;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusFamilyModeHelper(Context context, OplusSwitchUserUtil oplusSwitchUserUtil) {
        this.context = context;
        this.oplusSwitchUserUtil = oplusSwitchUserUtil;
    }

    public static boolean isKeyguardFamilyOpen(int i) {
        return SystemFamilyModeObserver.Companion.getInstance().mFamilyMode == 1 && i != 0;
    }

    public final Context getContext() {
        return this.context;
    }

    public final boolean getCurFailSidefp() {
        return this.curFailSidefp;
    }

    public final boolean getCurFailUdfps() {
        return this.curFailUdfps;
    }

    public final String getKeyguardFamilyOpenMsg(Context context) {
        return context.getString(R.string.keyguard_family_open_tip);
    }

    public final int getKeyguardFamilyOpenMsgId() {
        return R.string.keyguard_family_open_tip;
    }

    public final int getKeyguardFingerUserId(int i) {
        OplusSwitchUserUtil oplusSwitchUserUtil = this.oplusSwitchUserUtil;
        if (oplusSwitchUserUtil.isSubUserFingerprint$vendor__oplus__packages__apps__systemui__oplus_systemui__android_common__Oplus_SystemUI_application_domestic(oplusSwitchUserUtil.getMEnrolledFingerLists$vendor__oplus__packages__apps__systemui__oplus_systemui__android_common__Oplus_SystemUI_application_domestic(), i)) {
            return OplusMultiUserManager.getInstance().getMultiSystemUserId();
        }
        return 0;
    }

    public final OplusSwitchUserUtil getOplusSwitchUserUtil() {
        return this.oplusSwitchUserUtil;
    }

    public final boolean getShowFamilyOpenTip() {
        return this.mShowFamilyOpenTip;
    }

    public final void setCurFailSidefp(boolean z) {
        this.curFailSidefp = z;
    }

    public final void setCurFailUdfps(boolean z) {
        this.curFailUdfps = z;
    }

    public final void setShowFamilyOpenTip(boolean z) {
        boolean z2 = this.mShowFamilyOpenTip;
        if (z2 != z) {
            Log.d(TAG, "mShowFamilyOpenTip= " + z2 + ", isShowFamilyOpenTip= " + z);
            this.mShowFamilyOpenTip = z;
        }
    }
}
