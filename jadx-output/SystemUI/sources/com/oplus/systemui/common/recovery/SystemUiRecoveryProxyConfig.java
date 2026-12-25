package com.oplus.systemui.common.recovery;

import androidx.collection.ArraySet;
import com.oplus.keyguard.settings.proxy.KeyguardSettingRecoveryProxy;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.util.QLRecoveryProxy;
import com.oplus.systemui.navigationbar.gesture.proxy.NavBarRecoveryProxy;
import com.oplus.systemui.notification.envelope.proxy.EnvelopeRecoveryProxy;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SystemUiRecoveryProxyConfig {
    private final AtomicBoolean initialized = new AtomicBoolean(false);
    private final Set<AbsRecoveryProxy> recoveryProxys;

    public SystemUiRecoveryProxyConfig(Set<AbsRecoveryProxy> set) {
        this.recoveryProxys = set;
    }

    public final void init() {
        if (this.initialized.compareAndSet(false, true)) {
            SystemUIRecoveryProxyManager companion = SystemUIRecoveryProxyManager.Companion.getInstance();
            ArraySet arraySet = new ArraySet(0);
            arraySet.add(new QLRecoveryProxy());
            arraySet.add(new EnvelopeRecoveryProxy());
            arraySet.add(new KeyguardSettingRecoveryProxy());
            arraySet.add(new NavBarRecoveryProxy());
            arraySet.addAll(this.recoveryProxys);
            companion.init(arraySet);
        }
    }
}
