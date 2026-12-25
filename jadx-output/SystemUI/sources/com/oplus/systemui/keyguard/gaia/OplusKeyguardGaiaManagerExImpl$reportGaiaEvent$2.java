package com.oplus.systemui.keyguard.gaia;

import com.oplus.systemui.keyguard.gaia.OplusKeyguardGaiaManagerExImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKeyguardGaiaManagerExImpl$reportGaiaEvent$2 implements Runnable {
    public /* synthetic */ Object $event;
    public final /* synthetic */ int $r8$classId;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((OplusKeyguardGaiaManagerExImpl.KeyguardGaiaEvent) this.$event).sendToGaiaIfNeeded();
                break;
            default:
                ((OplusKeyguardGaiaManagerExImpl.KeyguardInvisibleEvent) this.$event).sendToGaiaIfNeeded();
                break;
        }
    }
}
