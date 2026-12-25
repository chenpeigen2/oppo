package com.oplus.systemui.subdisplay;

import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.keyguard.ViewMediatorCallback;
import com.android.systemui.DependencyEx;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import com.oplusos.systemui.navigationbar.devicestate.DeviceStateController;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SubDisplayUiController$foldStateListener$1 implements DeviceStateController.StateChangedListener {
    public /* synthetic */ SubDisplayUiController this$0;

    @Override // com.oplusos.systemui.navigationbar.devicestate.DeviceStateController.StateChangedListener
    public final void onStateChanged(int i) {
        int i2;
        ViewMediatorCallback viewMediatorCallback;
        SubDisplayUiController subDisplayUiController = this.this$0;
        if (i == 101 || (i2 = subDisplayUiController.lastFoldMode) == i) {
            return;
        }
        if (i2 == -1) {
            subDisplayUiController.lastFoldMode = i;
            return;
        }
        KgdLogUtil.i("SubDisplayUiControl", "FoldStateChanged: mLastFoldMode = " + i2 + " state = " + i);
        if (DeviceStateController.getInstance().isFolding()) {
            SubDisplayUiController$keyguardStated$1 subDisplayUiController$keyguardStated$1 = new SubDisplayUiController$keyguardStated$1(1);
            subDisplayUiController$keyguardStated$1.this$0 = subDisplayUiController;
            VarHandle.storeStoreFence();
            SystemUIThreadUtil.runOnUiThread(subDisplayUiController$keyguardStated$1);
            if (!subDisplayUiController.supportScreenRelay && (viewMediatorCallback = subDisplayUiController.viewMediatorCallback) != null) {
                KgdLogUtil.i("KeyguardViewMediator", "doKeyguardNotifyLock callback");
                ((KeyguardViewMediator.AnonymousClass5) viewMediatorCallback).this$0.doKeyguardLocked(null, true);
            }
            ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBlackScreenGestureControll().onEnableChanged(false);
        } else if (DeviceStateController.getInstance().isOpenOrHalfOpen()) {
            DeviceStateController deviceStateController = DeviceStateController.getInstance();
            int i3 = subDisplayUiController.lastFoldMode;
            deviceStateController.getClass();
            if (i3 != 2 && i3 != 3 && i3 != 99 && OplusPuttUtils.hasEnterPuttApp()) {
                synchronized (OplusPuttUtils.class) {
                    OplusPuttUtils.screenOn = true;
                }
                ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBlackScreenGestureControll().onEnableChanged(false);
            }
            if (subDisplayUiController.isSubKeyguardWindowShow) {
                SubDisplayUiController$showOrHideBouncer$1 subDisplayUiController$showOrHideBouncer$1 = new SubDisplayUiController$showOrHideBouncer$1();
                subDisplayUiController$showOrHideBouncer$1.this$0 = subDisplayUiController;
                subDisplayUiController$showOrHideBouncer$1.$show = false;
                subDisplayUiController$showOrHideBouncer$1.$isFromFold = true;
                VarHandle.storeStoreFence();
                SystemUIThreadUtil.runOnUiThread(subDisplayUiController$showOrHideBouncer$1);
                SubDisplayUiController$keyguardStated$1 subDisplayUiController$keyguardStated$12 = new SubDisplayUiController$keyguardStated$1(2);
                subDisplayUiController$keyguardStated$12.this$0 = subDisplayUiController;
                VarHandle.storeStoreFence();
                SystemUIThreadUtil.runOnUiThread(subDisplayUiController$keyguardStated$12);
            }
        }
        subDisplayUiController.lastFoldMode = i;
    }
}
