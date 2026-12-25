package com.coui.appcompat.stepper;

import java.util.Observable;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ObservableStep extends Observable {
    public int mMax;
    public int mMini;
    public int mStep;

    public int getMaximum() {
        return this.mMax;
    }

    public int getMinimum() {
        return this.mMini;
    }

    public int getStep() {
        return this.mStep;
    }

    public void setMaximum(int i) {
        if (i < this.mMini) {
            Path$$ExternalSyntheticBUOutline0.m("maximum cannot be smaller than mMini");
            return;
        }
        if (i > 9999) {
            Path$$ExternalSyntheticBUOutline0.m("maximum cannot be bigger than '9999'");
            return;
        }
        this.mMax = i;
        if (this.mStep > i) {
            setStep(i);
        }
    }

    public void setMinimum(int i) {
        if (i > this.mMax) {
            Path$$ExternalSyntheticBUOutline0.m("minimum cannot be bigger than mMini");
            return;
        }
        if (i < -999) {
            Path$$ExternalSyntheticBUOutline0.m("minimum cannot be smaller than '-999'");
            return;
        }
        this.mMini = i;
        if (this.mStep < i) {
            setStep(i);
        }
    }

    public void setStep(int i) {
        int iMin = Math.min(Math.max(i, getMinimum()), getMaximum());
        int i2 = this.mStep;
        this.mStep = iMin;
        setChanged();
        notifyObservers(Integer.valueOf(i2));
    }
}
