package com.android.systemui.qs;

import android.app.KeyguardManager;
import android.app.trust.TrustManager;
import android.content.Context;
import com.android.internal.policy.IDeviceLockedStateListener;
import com.android.systemui.plugins.ActivityStarter;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class OplusQuickSettingsExKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.OplusQuickSettingsExKt$postQSRunnableUnlockDevice$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Runnable $action;
        public /* synthetic */ Context $context;

        @Override // java.lang.Runnable
        public final void run() {
            KeyguardManager keyguardManager = (KeyguardManager) this.$context.getSystemService(KeyguardManager.class);
            if (!(keyguardManager != null ? keyguardManager.isDeviceLocked() : false)) {
                this.$action.run();
                return;
            }
            final TrustManager trustManager = (TrustManager) this.$context.getSystemService(TrustManager.class);
            final Runnable runnable = this.$action;
            trustManager.registerDeviceLockedStateListener(new IDeviceLockedStateListener.Stub() { // from class: com.android.systemui.qs.OplusQuickSettingsExKt.postQSRunnableUnlockDevice.1.1
                public void onDeviceLockedStateChanged(boolean z) {
                    trustManager.unregisterDeviceLockedStateListener(this);
                    if (z) {
                        return;
                    }
                    runnable.run();
                }
            }, this.$context.getDeviceId());
        }
    }

    public static final void postQSRunnableUnlockDevice(ActivityStarter activityStarter, Context context, Runnable runnable) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$context = context;
        anonymousClass1.$action = runnable;
        VarHandle.storeStoreFence();
        activityStarter.postQSRunnableDismissingKeyguard(anonymousClass1);
    }
}
