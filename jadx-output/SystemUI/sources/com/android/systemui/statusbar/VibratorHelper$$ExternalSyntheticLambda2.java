package com.android.systemui.statusbar;

import android.os.VibrationAttributes;
import android.os.VibrationEffect;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class VibratorHelper$$ExternalSyntheticLambda2 implements Runnable {
    public /* synthetic */ VibratorHelper f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ String f$2;
    public /* synthetic */ VibrationEffect f$3;
    public /* synthetic */ String f$4;
    public /* synthetic */ VibrationAttributes f$5;

    @Override // java.lang.Runnable
    public final void run() {
        VibratorHelper vibratorHelper = this.f$0;
        vibratorHelper.mVibrator.vibrate(this.f$1, this.f$2, this.f$3, this.f$4, this.f$5);
    }
}
