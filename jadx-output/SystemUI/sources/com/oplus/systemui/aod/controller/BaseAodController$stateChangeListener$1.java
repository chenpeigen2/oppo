package com.oplus.systemui.aod.controller;

import android.os.Handler;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.android.systemui.aod.OplusDozeServiceEx;
import com.oplus.systemui.aod.aodclock.off.BaseRootLayout;
import com.oplus.systemui.aod.aodclock.util.CommonUtils;
import com.oplus.systemui.aod.display.AODDisplayUtil;
import com.oplus.systemui.subdisplay.OplusSubDisplayUtils;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.navigationbar.devicestate.DeviceStateController;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class BaseAodController$stateChangeListener$1 implements DeviceStateController.StateChangedListener {
    public /* synthetic */ BaseAodController this$0;

    @Override // com.oplusos.systemui.navigationbar.devicestate.DeviceStateController.StateChangedListener
    public final void onStateChanged(int i) {
        BaseAodController baseAodController = this.this$0;
        AODDisplayUtil.getInstance(baseAodController.getContext()).acquireWakeLockInWorkThread(5, 3000L);
        OplusDozeServiceEx oplusDozeService = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusDozeService();
        if (oplusDozeService.isDozing() && baseAodController.getDreamingStarted()) {
            LogUtil.i$default(LogUtil.TAG_AOD, baseAodController.getTAG(), ListPopupWindow$$ExternalSyntheticOutline0.m(i, "fold state changed to "), null, 8);
            if (i != 0) {
                if (i == 3) {
                    CommonUtils.notifyAodMode(baseAodController.getContext(), 0, true);
                    return;
                }
                return;
            }
            baseAodController.getAodSensorManager().unRegisterOrientationObserver();
            if (!baseAodController.getAodData().mAodOptionsMgr.isCurrentFullScreen()) {
                AODDisplayUtil.getInstance(baseAodController.getContext()).setBlockRequestState(true);
                AODDisplayUtil.getInstance(baseAodController.getContext()).updateDisplayStateWithoutAodClientPolicy("onStateChanged#closed");
            }
            if (!OplusSubDisplayUtils.Companion.getInstance(baseAodController.getContext()).getSupportSubDisplay() || !baseAodController.getAodData().mAodOptionsMgr.isSubAodSwitchEnable() || baseAodController.getAodData().mAodOptionsMgr.isMainAodSwitchEnable() || baseAodController.getAodData().isAodFullScreenEnable()) {
                BaseRootLayout rootLayout = baseAodController.getRootLayout();
                if (rootLayout != null) {
                    rootLayout.hideAllViewOrNot(true);
                }
            } else {
                Handler displayStateChangeHandler = baseAodController.getDisplayStateChangeHandler();
                BaseAodController$stateChangeListener$1$onStateChanged$1 baseAodController$stateChangeListener$1$onStateChanged$1 = new BaseAodController$stateChangeListener$1$onStateChanged$1();
                baseAodController$stateChangeListener$1$onStateChanged$1.$service = oplusDozeService;
                baseAodController$stateChangeListener$1$onStateChanged$1.this$0 = baseAodController;
                VarHandle.storeStoreFence();
                displayStateChangeHandler.post(baseAodController$stateChangeListener$1$onStateChanged$1);
            }
            baseAodController.maybeRecreateToSmallFoldAodIfNeeded("onStateChanged#closed");
        }
    }
}
