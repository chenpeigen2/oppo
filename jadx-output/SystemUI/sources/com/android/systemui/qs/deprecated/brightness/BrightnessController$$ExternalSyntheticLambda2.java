package com.android.systemui.qs.deprecated.brightness;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class BrightnessController$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BrightnessController f$0;

    public /* synthetic */ BrightnessController$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        BrightnessController brightnessController = this.f$0;
        switch (i) {
            case 0:
                brightnessController.getOplusBrightnessControllerEx().unregisterIncreaseBrightnessObserver();
                break;
            default:
                brightnessController.getOplusBrightnessControllerEx().registerIncreaseBrightnessObserver();
                break;
        }
    }
}
