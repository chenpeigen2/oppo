package com.oplus.physicsengine.engine;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class FloatValueHolder extends FloatPropertyHolder {
    public float mValue;

    public FloatValueHolder() {
        this.mIsStartValueSet = false;
        this.mPropertyName = "floatValue";
        this.mValueThreshold = 1.0f;
        this.mPropertyType = 0;
        this.mValue = 0.0f;
    }

    public final String toString() {
        return "FloatValueHolder{mValue=" + this.mValue + ", mPropertyType=" + this.mPropertyType + ", mPropertyName=" + this.mPropertyName + ", mValueThreshold=" + this.mValueThreshold + ", mIsStartValueSet=" + this.mIsStartValueSet + "}@" + hashCode();
    }
}
