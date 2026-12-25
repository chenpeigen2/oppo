package com.oplus.posteffect.params;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.PathSegment$$ExternalSyntheticOutline0;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ClipShaderParams {
    public boolean enableClipShape;
    private float[] paramsArray;
    private String shaderParamName;

    public ClipShaderParams(String str, float[] fArr, boolean z) {
        this.shaderParamName = str;
        this.paramsArray = fArr;
        this.enableClipShape = z;
    }

    public final String component1() {
        return this.shaderParamName;
    }

    public final float[] component2() {
        return this.paramsArray;
    }

    public final ClipShaderParams copy(String str, float[] fArr, boolean z) {
        return new ClipShaderParams(str, fArr, z);
    }

    public final void copyFrom(ClipShaderParams clipShaderParams) {
        String str;
        float[] fArr;
        if (clipShaderParams == null || (str = clipShaderParams.shaderParamName) == null) {
            str = "";
        }
        this.shaderParamName = str;
        this.paramsArray = (clipShaderParams == null || (fArr = clipShaderParams.paramsArray) == null) ? new float[0] : Arrays.copyOf(fArr, fArr.length);
        this.enableClipShape = clipShaderParams != null ? clipShaderParams.enableClipShape : false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!ClipShaderParams.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        ClipShaderParams clipShaderParams = (ClipShaderParams) obj;
        return Intrinsics.areEqual(this.shaderParamName, clipShaderParams.shaderParamName) && Arrays.equals(this.paramsArray, clipShaderParams.paramsArray) && this.enableClipShape == clipShaderParams.enableClipShape;
    }

    public final boolean getEnableClipShape() {
        return this.enableClipShape;
    }

    public final float[] getParamsArray() {
        return this.paramsArray;
    }

    public final String getShaderParamName() {
        return this.shaderParamName;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.paramsArray) + (this.shaderParamName.hashCode() * 31);
    }

    public final void setEnableClipShape(boolean z) {
        this.enableClipShape = z;
    }

    public final void setParamsArray(float[] fArr) {
        this.paramsArray = fArr;
    }

    public final void setShaderParamName(String str) {
        this.shaderParamName = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ClipShaderParams(shaderParamName=");
        sb.append(this.shaderParamName);
        sb.append(", paramsArray=");
        PathSegment$$ExternalSyntheticOutline0.m(this.paramsArray, sb, ", enableClipShape=");
        return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.enableClipShape, ')');
    }

    public /* synthetic */ ClipShaderParams() {
        this("", new float[0], false);
    }
}
