package com.oplus.physicsengine.engine;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class FloatPropertyHolder {
    public boolean mIsStartValueSet;
    public String mPropertyName;
    public int mPropertyType;
    public float mStartValue;
    public float mValueThreshold;

    public FloatPropertyHolder setPropertyType(int i) {
        this.mPropertyType = i;
        return this;
    }

    public FloatPropertyHolder setStartValue(float f) {
        this.mStartValue = f;
        this.mIsStartValueSet = true;
        return this;
    }

    public FloatPropertyHolder setValueThreshold(float f) {
        this.mValueThreshold = f;
        return this;
    }
}
