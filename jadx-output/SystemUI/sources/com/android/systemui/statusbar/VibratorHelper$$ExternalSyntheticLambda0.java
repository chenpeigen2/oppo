package com.android.systemui.statusbar;

import android.os.VibrationEffect;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class VibratorHelper$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ VibratorHelper f$0;
    public /* synthetic */ VibrationEffect f$1;

    @Override // java.lang.Runnable
    public final void run() {
        VibratorHelper vibratorHelper = this.f$0;
        vibratorHelper.mVibrator.vibrate(this.f$1);
    }
}
