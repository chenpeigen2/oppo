package com.oplus.systemui.subdisplay;

import android.annotation.SuppressLint;
import android.content.Context;
import android.hardware.devicestate.DeviceStateManager;
import android.hardware.devicestate.DeviceStateRequest;
import android.os.RemoteException;
import com.android.keyguard.OplusBlackScreenGestureControllEx;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplus.putt.IPuttObserver;
import com.oplus.putt.OplusPuttEnterInfo;
import com.oplus.putt.OplusPuttExitInfo;
import com.oplus.putt.OplusPuttManager;
import com.oplusos.keyguard.utils.KgdLogUtil;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusPuttUtils {
    public static final OplusPuttUtils INSTANCE = new OplusPuttUtils();
    private static final String TAG = "OnePuttUtils";
    public static volatile boolean inPuttMode;
    public static boolean isRegister;
    private static OplusPuttManager puttManager;
    private static IPuttObserver puttObserver;
    public static boolean screenOn;

    static {
        try {
            puttManager = OplusPuttManager.getInstance();
            puttObserver = new IPuttObserver.Stub() { // from class: com.oplus.systemui.subdisplay.OplusPuttUtils.1
                @Override // com.oplus.putt.IPuttObserver
                public void onPuttEnter(OplusPuttEnterInfo oplusPuttEnterInfo) {
                    KgdLogUtil.i(OplusPuttUtils.TAG, "onPuttEnter");
                    OplusPuttUtils oplusPuttUtils = OplusPuttUtils.INSTANCE;
                    OplusPuttUtils.inPuttMode = true;
                    ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBlackScreenGestureControll().onEnableChanged(true);
                }

                @Override // com.oplus.putt.IPuttObserver
                public void onPuttExit(OplusPuttExitInfo oplusPuttExitInfo) {
                    KgdLogUtil.i(OplusPuttUtils.TAG, "onPuttExit");
                    OplusPuttUtils oplusPuttUtils = OplusPuttUtils.INSTANCE;
                    OplusPuttUtils.inPuttMode = false;
                    ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBlackScreenGestureControll().onEnableChanged(true);
                }

                @Override // com.oplus.putt.IPuttObserver
                public void onPuttReplace(OplusPuttEnterInfo oplusPuttEnterInfo, int i) {
                    KgdLogUtil.i(OplusPuttUtils.TAG, "onPuttReplace");
                }
            };
        } catch (NoClassDefFoundError unused) {
            KgdLogUtil.e(TAG, "NoClassDefFoundError");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final synchronized boolean enableBlackGesture() {
        /*
            java.lang.Class<com.oplus.systemui.subdisplay.OplusPuttUtils> r0 = com.oplus.systemui.subdisplay.OplusPuttUtils.class
            monitor-enter(r0)
            com.oplus.putt.OplusPuttManager r1 = com.oplus.systemui.subdisplay.OplusPuttUtils.puttManager     // Catch: java.lang.Throwable -> L11
            if (r1 == 0) goto L13
            boolean r1 = com.oplus.systemui.subdisplay.OplusPuttUtils.screenOn     // Catch: java.lang.Throwable -> L11
            if (r1 == 0) goto L13
            boolean r1 = com.oplus.systemui.subdisplay.OplusPuttUtils.inPuttMode     // Catch: java.lang.Throwable -> L11
            if (r1 == 0) goto L13
            r1 = 1
            goto L14
        L11:
            r1 = move-exception
            goto L16
        L13:
            r1 = 0
        L14:
            monitor-exit(r0)
            return r1
        L16:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L11
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.subdisplay.OplusPuttUtils.enableBlackGesture():boolean");
    }

    public static final synchronized boolean hasEnterPuttApp() {
        boolean z;
        try {
            z = false;
            if (puttManager != null) {
                try {
                    if (inPuttMode) {
                        OplusPuttManager oplusPuttManager = puttManager;
                        List<OplusPuttEnterInfo> enterPuttAppInfos = oplusPuttManager != null ? oplusPuttManager.getEnterPuttAppInfos() : null;
                        KgdLogUtil.i(TAG, "enterPuttApps:" + (enterPuttAppInfos != null ? Integer.valueOf(enterPuttAppInfos.size()) : null));
                        inPuttMode = (enterPuttAppInfos != null ? enterPuttAppInfos.size() : 0) > 0;
                        z = inPuttMode;
                    }
                } catch (RemoteException unused) {
                    KgdLogUtil.e(TAG, "hasEnterPuttApp fail: RemoteException");
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return z;
    }

    public static final synchronized void registerPuttObserver() {
        try {
            if (puttManager == null) {
                return;
            }
            try {
                screenOn = true;
                hasEnterPuttApp();
                if (inPuttMode) {
                    OplusBlackScreenGestureControllEx oplusBlackScreenGestureControll = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBlackScreenGestureControll();
                    oplusBlackScreenGestureControll.onEnableChanged(false);
                    oplusBlackScreenGestureControll.requestGestureMode(1, "OnePuttUtils#registerPuttObserver");
                }
            } catch (RemoteException unused) {
                KgdLogUtil.e(TAG, "registerPuttObserver fail: RemoteException");
            }
            if (isRegister) {
                return;
            }
            isRegister = true;
            OplusPuttManager oplusPuttManager = puttManager;
            if (oplusPuttManager != null) {
                oplusPuttManager.registerPuttObserver(puttObserver);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final synchronized boolean supportBlackGestureInPutt() {
        /*
            java.lang.Class<com.oplus.systemui.subdisplay.OplusPuttUtils> r0 = com.oplus.systemui.subdisplay.OplusPuttUtils.class
            monitor-enter(r0)
            boolean r1 = enableBlackGesture()     // Catch: java.lang.Throwable -> L15
            if (r1 == 0) goto L17
            com.oplusos.systemui.navigationbar.devicestate.DeviceStateController r1 = com.oplusos.systemui.navigationbar.devicestate.DeviceStateController.getInstance()     // Catch: java.lang.Throwable -> L15
            boolean r1 = r1.isOpenOrHalfOpen()     // Catch: java.lang.Throwable -> L15
            if (r1 == 0) goto L17
            r1 = 1
            goto L18
        L15:
            r1 = move-exception
            goto L1a
        L17:
            r1 = 0
        L18:
            monitor-exit(r0)
            return r1
        L1a:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L15
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.subdisplay.OplusPuttUtils.supportBlackGestureInPutt():boolean");
    }

    public static final synchronized void unregisterPuttObserver() {
        try {
            if (puttManager == null) {
                return;
            }
            try {
                screenOn = false;
                if (inPuttMode) {
                    ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBlackScreenGestureControll().onEnableChanged(false);
                }
            } catch (RemoteException unused) {
                KgdLogUtil.e(TAG, "unregisterPuttObserver fail: RemoteException");
            }
            if (isRegister) {
                isRegister = false;
                OplusPuttManager oplusPuttManager = puttManager;
                if (oplusPuttManager != null) {
                    oplusPuttManager.unregisterPuttObserver(puttObserver);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @SuppressLint({"WrongConstant"})
    public static final void wakeUpSubDisplay(Context context) {
        if (puttManager == null || ((KeyguardStateControllerImpl) ((KeyguardStateController) Dependency.sDependency.getDependencyInner(KeyguardStateController.class))).mShowing) {
            return;
        }
        try {
            ((DeviceStateManager) context.getSystemService("device_state")).requestState(DeviceStateRequest.newBuilder(99).build(), (Executor) null, (DeviceStateRequest.Callback) null);
        } catch (RemoteException unused) {
            KgdLogUtil.e(TAG, "wakeUpSubDisplay fail: RemoteException");
        }
    }

    public final boolean getInPuttMode() {
        return inPuttMode;
    }
}
