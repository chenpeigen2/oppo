package com.oplus.posteffect.params;

import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ClipShader {
    private String shaderHeader;
    private String shaderInfo;
    private String shaderMainMethod;
    private String shaderMethodBody;

    public ClipShader(String str, String str2, String str3, String str4) {
        this.shaderHeader = str;
        this.shaderMethodBody = str2;
        this.shaderMainMethod = str3;
        this.shaderInfo = str4;
    }

    public final String component1() {
        return this.shaderHeader;
    }

    public final String component2() {
        return this.shaderMethodBody;
    }

    public final String component3() {
        return this.shaderMainMethod;
    }

    public final String component4() {
        return this.shaderInfo;
    }

    public final ClipShader copy(String str, String str2, String str3, String str4) {
        return new ClipShader(str, str2, str3, str4);
    }

    public final void copyFrom(ClipShader clipShader) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5 = "";
        if (clipShader == null || (str = clipShader.shaderHeader) == null) {
            str = "";
        }
        this.shaderHeader = str;
        if (clipShader == null || (str2 = clipShader.shaderMethodBody) == null) {
            str2 = "";
        }
        this.shaderMethodBody = str2;
        if (clipShader != null && (str4 = clipShader.shaderMainMethod) != null) {
            str5 = str4;
        }
        this.shaderMainMethod = str5;
        if (clipShader == null || (str3 = clipShader.shaderInfo) == null) {
            str3 = "default";
        }
        this.shaderInfo = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClipShader)) {
            return false;
        }
        ClipShader clipShader = (ClipShader) obj;
        return Intrinsics.areEqual(this.shaderHeader, clipShader.shaderHeader) && Intrinsics.areEqual(this.shaderMethodBody, clipShader.shaderMethodBody) && Intrinsics.areEqual(this.shaderMainMethod, clipShader.shaderMainMethod) && Intrinsics.areEqual(this.shaderInfo, clipShader.shaderInfo);
    }

    public final String getShaderHeader() {
        return this.shaderHeader;
    }

    public final String getShaderInfo() {
        return this.shaderInfo;
    }

    public final String getShaderMainMethod() {
        return this.shaderMainMethod;
    }

    public final String getShaderMethodBody() {
        return this.shaderMethodBody;
    }

    public final String getSimpleInfo() {
        return this.shaderInfo;
    }

    public final int hashCode() {
        return this.shaderInfo.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.shaderHeader.hashCode() * 31, 31, this.shaderMethodBody), 31, this.shaderMainMethod);
    }

    public final boolean isValid() {
        return this.shaderMainMethod.length() > 0;
    }

    public final void setShaderHeader(String str) {
        this.shaderHeader = str;
    }

    public final void setShaderInfo(String str) {
        this.shaderInfo = str;
    }

    public final void setShaderMainMethod(String str) {
        this.shaderMainMethod = str;
    }

    public final void setShaderMethodBody(String str) {
        this.shaderMethodBody = str;
    }

    public String toString() {
        return "ClipShader(" + getSimpleInfo() + ')';
    }
}
