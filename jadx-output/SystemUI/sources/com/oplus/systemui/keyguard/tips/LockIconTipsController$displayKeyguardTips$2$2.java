package com.oplus.systemui.keyguard.tips;

import com.android.keyguard.KeyguardUpdateMonitor;
import com.oplus.systemui.keyguard.tips.view.LockIconTipsView;
import kotlin.Triple;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class LockIconTipsController$displayKeyguardTips$2$2 implements Runnable {
    public /* synthetic */ LockIconTipsView $it;
    public /* synthetic */ Triple $messageTriple;
    public /* synthetic */ int $state;
    public /* synthetic */ LockIconTipsController this$0;

    @Override // java.lang.Runnable
    public final void run() {
        if (19 == this.$state) {
            this.$it.announceForAccessibility(String.valueOf(this.$messageTriple.getThird()));
        }
        LockIconTipsController.access$showTips(this.this$0, (String) this.$messageTriple.getThird());
        if (!this.this$0.keyguardUpdateMonitor.getUserHasTrust(KeyguardUpdateMonitor.getCurrentUser()) || this.this$0.getTipsState() == 5) {
            postDelayed(this.this$0.hideTipsRun, 2000L);
        }
    }
}
