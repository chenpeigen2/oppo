package com.oplus.systemui.common.dialog;

import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.Dependency;
import com.android.systemui.plugins.qs.OplusQsDialogSupply;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.oplus.systemui.aod.anim.OplusAODMaskAnimController$getMaskOutAnim$2$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQsDialogSupplyExportApi implements OplusQsDialogSupply {
    public static final OplusQsDialogSupplyExportApi INSTANCE = new OplusQsDialogSupplyExportApi();
    private static final String TAG = "OplusQsDialogSupplyExportApi";
    private static KeyguardStateController mKeyguardStateController;
    private static String mMark;
    public static boolean mShowing;

    private final KeyguardStateController getKeyguardStateController() {
        if (mKeyguardStateController == null) {
            mKeyguardStateController = (KeyguardStateController) Dependency.sDependency.getDependencyInner(KeyguardStateController.class);
        }
        return mKeyguardStateController;
    }

    public static boolean isDialogShowing() {
        if (mShowing && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            OplusAODMaskAnimController$getMaskOutAnim$2$$ExternalSyntheticOutline0.m("isDialogShowing: ", mMark, " isShowing", "OplusQsDialogSupplyExportApi-->", "SystemUi--QuickSettings");
        }
        return mShowing;
    }

    public final String getDialogMark() {
        return mMark;
    }

    @Override // com.android.systemui.plugins.qs.OplusQsDialogSupply
    public void setDialogShowState(boolean z, String str) {
        KeyguardStateController keyguardStateController;
        boolean z2 = mShowing != z;
        mShowing = z;
        mMark = str;
        if (z2 && (keyguardStateController = getKeyguardStateController()) != null && keyguardStateController.isVisible()) {
            LogUtil.i$default(LogUtil.TAG_QS, TAG, " notifyOplusQsDialogIsShowChanged: ", null, 8);
            ((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).updateFingerprintListeningState(2);
        }
    }
}
