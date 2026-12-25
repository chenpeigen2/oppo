package com.coui.appcompat.seekbar.feedback;

import com.coui.appcompat.vibrateutil.VibrateUtils;
import com.oplus.os.LinearmotorVibrator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class VibrationFeedbackHandler$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ VibrationFeedbackHandler f$0;
    public /* synthetic */ LinearmotorVibrator f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ int f$3;

    @Override // java.lang.Runnable
    public final void run() {
        VibrationFeedbackHandler vibrationFeedbackHandler = this.f$0;
        LinearmotorVibrator linearmotorVibrator = this.f$1;
        int i = this.f$2;
        int i2 = this.f$3;
        if (vibrationFeedbackHandler.mIsDragging) {
            VibrateUtils.setLinearMotorVibratorStrength(linearmotorVibrator, 152, i, i2, 200, 2000);
        }
    }
}
