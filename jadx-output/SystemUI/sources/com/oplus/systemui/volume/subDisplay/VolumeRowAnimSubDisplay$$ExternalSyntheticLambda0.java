package com.oplus.systemui.volume.subDisplay;

import android.hardware.display.DisplayManager;
import com.oplus.systemui.subdisplay.OplusSubDisplayUtils;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class VolumeRowAnimSubDisplay$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ VolumeRowAnimSubDisplay f$0;

    public /* synthetic */ VolumeRowAnimSubDisplay$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        float f$r8$lambda$YpMgEyFMHZGLGw6gQCR3giy68oU;
        int i = this.$r8$classId;
        VolumeRowAnimSubDisplay volumeRowAnimSubDisplay = this.f$0;
        switch (i) {
            case 0:
                return ((DisplayManager) volumeRowAnimSubDisplay.view.getContext().getSystemService("display")).getDisplay(new OplusSubDisplayUtils(volumeRowAnimSubDisplay.view.getContext()).getSecondaryDisplayId());
            case 1:
                f$r8$lambda$YpMgEyFMHZGLGw6gQCR3giy68oU = VolumeRowAnimSubDisplay.$r8$lambda$YpMgEyFMHZGLGw6gQCR3giy68oU(volumeRowAnimSubDisplay);
                break;
        }
        return Float.valueOf(f$r8$lambda$YpMgEyFMHZGLGw6gQCR3giy68oU);
    }
}
