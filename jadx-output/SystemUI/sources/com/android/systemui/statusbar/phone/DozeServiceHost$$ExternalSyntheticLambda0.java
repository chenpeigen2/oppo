package com.android.systemui.statusbar.phone;

import com.android.systemui.doze.DozeHost;
import com.android.systemui.keyguard.shared.model.HelpFingerprintAuthenticationStatus;
import java.util.Iterator;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class DozeServiceHost$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ DozeServiceHost f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        HelpFingerprintAuthenticationStatus helpFingerprintAuthenticationStatus = (HelpFingerprintAuthenticationStatus) obj;
        Iterator it = this.f$0.mCallbacks.iterator();
        while (it.hasNext()) {
            ((DozeHost.Callback) it.next()).onFingerprintPulseWhileScreenOff(helpFingerprintAuthenticationStatus);
        }
    }
}
