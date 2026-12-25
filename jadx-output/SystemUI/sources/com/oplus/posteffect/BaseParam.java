package com.oplus.posteffect;

import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.oplus.posteffect.BlurParam;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class BaseParam {
    public int rotation;
    private BlurParam.Wrapping wrappingType;
    public float zoomScale;

    public BaseParam(float f, BlurParam.Wrapping wrapping, int i) {
        this.zoomScale = f;
        this.wrappingType = wrapping;
        this.rotation = i;
    }

    public final BlurParam.Wrapping component2() {
        return this.wrappingType;
    }

    public final BaseParam copy(float f, BlurParam.Wrapping wrapping, int i) {
        return new BaseParam(f, wrapping, i);
    }

    public final void copyFrom(BaseParam baseParam) {
        this.zoomScale = baseParam.zoomScale;
        this.wrappingType = baseParam.wrappingType;
        this.rotation = baseParam.rotation;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BaseParam)) {
            return false;
        }
        BaseParam baseParam = (BaseParam) obj;
        return !((this.wrappingType == baseParam.wrappingType && this.zoomScale == baseParam.zoomScale && this.rotation == baseParam.rotation) ? false : true);
    }

    public final int getRotation() {
        return this.rotation;
    }

    public final BlurParam.Wrapping getWrappingType() {
        return this.wrappingType;
    }

    public final float getZoomScale() {
        return this.zoomScale;
    }

    public final int hashCode() {
        return Integer.hashCode(this.rotation) + ((this.wrappingType.hashCode() + (Float.hashCode(this.zoomScale) * 31)) * 31);
    }

    public final void setRotation(int i) {
        this.rotation = i;
    }

    public final void setWrappingType(BlurParam.Wrapping wrapping) {
        this.wrappingType = wrapping;
    }

    public final void setZoomScale(float f) {
        this.zoomScale = f;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("BaseParam(zoomScale=");
        sb.append(this.zoomScale);
        sb.append(", wrappingType=");
        sb.append(this.wrappingType);
        sb.append(", rotation=");
        return FloatList$$ExternalSyntheticOutline0.m(sb, this.rotation, ')');
    }
}
