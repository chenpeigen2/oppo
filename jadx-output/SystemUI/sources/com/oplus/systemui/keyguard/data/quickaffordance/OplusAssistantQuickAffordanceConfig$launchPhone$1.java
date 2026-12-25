package com.oplus.systemui.keyguard.data.quickaffordance;

import android.telecom.TelecomManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusAssistantQuickAffordanceConfig$launchPhone$1 implements Runnable {
    public /* synthetic */ TelecomManager $tm;

    @Override // java.lang.Runnable
    public final void run() {
        this.$tm.showInCallScreen(false);
    }
}
