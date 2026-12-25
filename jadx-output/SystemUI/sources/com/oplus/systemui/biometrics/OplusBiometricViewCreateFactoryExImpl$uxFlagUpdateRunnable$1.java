package com.oplus.systemui.biometrics;

import android.app.ActivityManager;
import android.app.IActivityManager;
import android.os.RemoteException;
import com.android.systemui.Dependency;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.sched.OplusSysUiSchedMgr;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusBiometricViewCreateFactoryExImpl$uxFlagUpdateRunnable$1 implements Runnable {
    public /* synthetic */ OplusBiometricViewCreateFactoryExImpl this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.OplusBiometricViewCreateFactoryExImpl$uxFlagUpdateRunnable$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ boolean $currentFlag;

        @Override // java.lang.Runnable
        public final void run() {
            try {
                IActivityManager service = ActivityManager.getService();
                if (service != null) {
                    service.setHasTopUi(this.$currentFlag);
                }
            } catch (RemoteException e) {
                KgdLogUtil.e(OplusBiometricViewCreateFactoryExImpl.TAG, "Failed to call setHasTopUi", e);
            }
            if (this.$currentFlag) {
                return;
            }
            OplusSysUiSchedMgr.Companion.getInstance().schedForSystemUiSwitched(0);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = this.this$0.upgradeUxFlag;
        if (z) {
            OplusSysUiSchedMgr.Companion.getInstance().schedForSystemUiSwitched(1);
        }
        Executor executor = (Executor) Dependency.sDependency.getDependencyInner(Dependency.DISPATCHER_BACKGROUND_EXECUTOR);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$currentFlag = z;
        VarHandle.storeStoreFence();
        executor.execute(anonymousClass1);
    }
}
