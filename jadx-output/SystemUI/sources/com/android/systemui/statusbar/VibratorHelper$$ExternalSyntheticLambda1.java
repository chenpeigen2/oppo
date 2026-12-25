package com.android.systemui.statusbar;

import android.media.AudioAttributes;
import android.os.VibrationAttributes;
import android.os.VibrationEffect;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class VibratorHelper$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ VibratorHelper f$0;
    public /* synthetic */ VibrationEffect f$1;
    public /* synthetic */ Object f$2;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                VibratorHelper vibratorHelper = this.f$0;
                vibratorHelper.mVibrator.vibrate(this.f$1, (AudioAttributes) this.f$2);
                break;
            default:
                VibratorHelper vibratorHelper2 = this.f$0;
                vibratorHelper2.mVibrator.vibrate(this.f$1, (VibrationAttributes) this.f$2);
                break;
        }
    }
}
