package com.oplus.systemui.keyguard;

import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusKeyguardCpuFrequencyController$wakefulnessLifeLifecycleListener$1 implements WakefulnessLifecycle.Observer {
    public /* synthetic */ OplusKeyguardCpuFrequencyController this$0;

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onFinishedGoingToSleep() {
    }

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onFinishedWakingUp() {
        KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
        OplusKeyguardCpuFrequencyController oplusKeyguardCpuFrequencyController = this.this$0;
        OplusKeyguardCpuFrequencyController$limitFreqTask$1 oplusKeyguardCpuFrequencyController$limitFreqTask$1 = new OplusKeyguardCpuFrequencyController$limitFreqTask$1(5);
        oplusKeyguardCpuFrequencyController$limitFreqTask$1.this$0 = oplusKeyguardCpuFrequencyController;
        VarHandle.storeStoreFence();
        companion.runOnWorkThread(oplusKeyguardCpuFrequencyController$limitFreqTask$1);
    }

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onStartedGoingToSleep() {
        KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
        OplusKeyguardCpuFrequencyController oplusKeyguardCpuFrequencyController = this.this$0;
        OplusKeyguardCpuFrequencyController$limitFreqTask$1 oplusKeyguardCpuFrequencyController$limitFreqTask$1 = new OplusKeyguardCpuFrequencyController$limitFreqTask$1(6);
        oplusKeyguardCpuFrequencyController$limitFreqTask$1.this$0 = oplusKeyguardCpuFrequencyController;
        VarHandle.storeStoreFence();
        companion.runOnWorkThread(oplusKeyguardCpuFrequencyController$limitFreqTask$1);
    }

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onStartedWakingUp() {
        KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
        OplusKeyguardCpuFrequencyController oplusKeyguardCpuFrequencyController = this.this$0;
        OplusKeyguardCpuFrequencyController$limitFreqTask$1 oplusKeyguardCpuFrequencyController$limitFreqTask$1 = new OplusKeyguardCpuFrequencyController$limitFreqTask$1(7);
        oplusKeyguardCpuFrequencyController$limitFreqTask$1.this$0 = oplusKeyguardCpuFrequencyController;
        VarHandle.storeStoreFence();
        companion.runOnWorkThread(oplusKeyguardCpuFrequencyController$limitFreqTask$1);
    }
}
