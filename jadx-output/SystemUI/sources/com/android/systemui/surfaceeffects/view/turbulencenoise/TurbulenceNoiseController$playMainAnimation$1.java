package com.android.systemui.surfaceeffects.view.turbulencenoise;

import com.android.systemui.surfaceeffects.view.turbulencenoise.TurbulenceNoiseController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class TurbulenceNoiseController$playMainAnimation$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TurbulenceNoiseController $tmp0;

    public /* synthetic */ TurbulenceNoiseController$playMainAnimation$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                TurbulenceNoiseController.access$playFadeOutAnimation(this.$tmp0);
                break;
            case 1:
                TurbulenceNoiseController.access$playMainAnimation(this.$tmp0);
                break;
            default:
                this.$tmp0.setState(TurbulenceNoiseController.Companion.AnimationState.NOT_PLAYING);
                break;
        }
    }
}
