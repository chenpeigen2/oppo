package com.coui.appcompat.stepper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface IStepper {
    int getCurStep();

    int getMaximum();

    int getMinimum();

    int getUnit();

    void setCurStep(int i);

    void setMaximum(int i);

    void setMinimum(int i);

    void setOnStepChangeListener(OnStepChangeListener onStepChangeListener);

    void setUnit(int i);
}
