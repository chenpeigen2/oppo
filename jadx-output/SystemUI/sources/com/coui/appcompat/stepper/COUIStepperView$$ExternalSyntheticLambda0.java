package com.coui.appcompat.stepper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class COUIStepperView$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ COUIStepperView f$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        COUIStepperView cOUIStepperView = this.f$0;
        switch (i) {
            case 0:
                int i2 = COUIStepperView.$r8$clinit;
                cOUIStepperView.performHapticFeedback(308, 0);
                ObservableStep observableStep = cOUIStepperView.mStep;
                observableStep.setStep(cOUIStepperView.getUnit() + observableStep.getStep());
                break;
            default:
                int i3 = COUIStepperView.$r8$clinit;
                cOUIStepperView.performHapticFeedback(308, 0);
                ObservableStep observableStep2 = cOUIStepperView.mStep;
                observableStep2.setStep(observableStep2.getStep() - cOUIStepperView.getUnit());
                break;
        }
    }
}
