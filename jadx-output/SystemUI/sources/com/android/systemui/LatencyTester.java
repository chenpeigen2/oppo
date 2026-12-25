package com.android.systemui;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.hardware.biometrics.BiometricSourceType;
import android.os.Build;
import android.provider.DeviceConfig;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.util.DeviceConfigProxy;
import com.android.systemui.util.concurrency.DelayableExecutor;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class LatencyTester implements CoreStartable {
    public static final boolean DEFAULT_ENABLED = Build.IS_ENG;
    public final BroadcastDispatcher mBroadcastDispatcher;
    public final AnonymousClass1 mBroadcastReceiver = new BroadcastReceiver() { // from class: com.android.systemui.LatencyTester.1
        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if ("com.android.systemui.latency.ACTION_FINGERPRINT_WAKE".equals(action)) {
                LatencyTester.m5408$$Nest$mfakeWakeAndUnlock(LatencyTester.this, BiometricSourceType.FINGERPRINT);
            } else if ("com.android.systemui.latency.ACTION_FACE_WAKE".equals(action)) {
                LatencyTester.m5408$$Nest$mfakeWakeAndUnlock(LatencyTester.this, BiometricSourceType.FACE);
            }
        }
    };
    public final DeviceConfigProxy mDeviceConfigProxy;
    public boolean mEnabled;
    public final KeyguardUpdateMonitor mKeyguardUpdateMonitor;
    public final SelectedUserInteractor mSelectedUserInteractor;

    /* renamed from: -$$Nest$mfakeWakeAndUnlock, reason: not valid java name */
    public static void m5408$$Nest$mfakeWakeAndUnlock(LatencyTester latencyTester, BiometricSourceType biometricSourceType) {
        SelectedUserInteractor selectedUserInteractor = latencyTester.mSelectedUserInteractor;
        KeyguardUpdateMonitor keyguardUpdateMonitor = latencyTester.mKeyguardUpdateMonitor;
        if (latencyTester.mEnabled) {
            if (biometricSourceType == BiometricSourceType.FACE) {
                keyguardUpdateMonitor.onFaceAuthenticated(selectedUserInteractor.getSelectedUserId(), true);
            } else if (biometricSourceType == BiometricSourceType.FINGERPRINT) {
                keyguardUpdateMonitor.onFingerprintAuthenticated(selectedUserInteractor.getSelectedUserId(), true);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.android.systemui.LatencyTester$1] */
    public LatencyTester(BroadcastDispatcher broadcastDispatcher, DeviceConfigProxy deviceConfigProxy, DelayableExecutor delayableExecutor, KeyguardUpdateMonitor keyguardUpdateMonitor, SelectedUserInteractor selectedUserInteractor) {
        this.mBroadcastDispatcher = broadcastDispatcher;
        this.mDeviceConfigProxy = deviceConfigProxy;
        this.mKeyguardUpdateMonitor = keyguardUpdateMonitor;
        this.mSelectedUserInteractor = selectedUserInteractor;
        updateEnabled();
        LatencyTester$$ExternalSyntheticLambda0 latencyTester$$ExternalSyntheticLambda0 = new LatencyTester$$ExternalSyntheticLambda0();
        latencyTester$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        deviceConfigProxy.getClass();
        DeviceConfig.addOnPropertiesChangedListener("latency_tracker", delayableExecutor, latencyTester$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder("mEnabled="), this.mEnabled, printWriter);
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateEnabled() {
        /*
            r4 = this;
            boolean r0 = r4.mEnabled
            boolean r1 = android.os.Build.IS_DEBUGGABLE
            if (r1 == 0) goto L19
            com.android.systemui.util.DeviceConfigProxy r1 = r4.mDeviceConfigProxy
            r1.getClass()
            java.lang.String r1 = "latency_tracker"
            java.lang.String r2 = "enabled"
            boolean r3 = com.android.systemui.LatencyTester.DEFAULT_ENABLED
            boolean r1 = android.provider.DeviceConfig.getBoolean(r1, r2, r3)
            if (r1 == 0) goto L19
            r1 = 1
            goto L1a
        L19:
            r1 = 0
        L1a:
            r4.mEnabled = r1
            if (r1 == r0) goto L3a
            com.android.systemui.LatencyTester$1 r0 = r4.mBroadcastReceiver
            com.android.systemui.broadcast.BroadcastDispatcher r4 = r4.mBroadcastDispatcher
            if (r1 == 0) goto L37
            android.content.IntentFilter r1 = new android.content.IntentFilter
            r1.<init>()
            java.lang.String r2 = "com.android.systemui.latency.ACTION_FINGERPRINT_WAKE"
            r1.addAction(r2)
            java.lang.String r2 = "com.android.systemui.latency.ACTION_FACE_WAKE"
            r1.addAction(r2)
            r4.registerReceiver(r0, r1)
            return
        L37:
            r4.unregisterReceiver(r0)
        L3a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.LatencyTester.updateEnabled():void");
    }
}
