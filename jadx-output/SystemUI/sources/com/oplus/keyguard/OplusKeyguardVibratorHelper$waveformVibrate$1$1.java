package com.oplus.keyguard;

import com.oplus.os.LinearmotorVibrator;
import com.oplus.os.WaveformEffect;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusKeyguardVibratorHelper$waveformVibrate$1$1 implements Runnable {
    public /* synthetic */ WaveformEffect $effect;
    public /* synthetic */ OplusKeyguardVibratorHelper this$0;

    @Override // java.lang.Runnable
    public final void run() {
        LinearmotorVibrator linearVibrator = this.this$0.getLinearVibrator();
        if (linearVibrator != null) {
            linearVibrator.vibrate(this.$effect);
        }
    }
}
