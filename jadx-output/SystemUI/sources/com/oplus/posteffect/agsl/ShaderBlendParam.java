package com.oplus.posteffect.agsl;

import android.graphics.Color;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ShaderBlendParam {
    public static final Companion Companion = new Companion();
    public int color;
    public int mode;

    public ShaderBlendParam(int i, int i2) {
        this.mode = i;
        this.color = i2;
    }

    public final ShaderBlendParam copy(int i, int i2) {
        return new ShaderBlendParam(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShaderBlendParam)) {
            return false;
        }
        ShaderBlendParam shaderBlendParam = (ShaderBlendParam) obj;
        return this.mode == shaderBlendParam.mode && this.color == shaderBlendParam.color;
    }

    public final int getColor() {
        return this.color;
    }

    public final int getMode() {
        return this.mode;
    }

    public final int hashCode() {
        return Integer.hashCode(this.color) + (Integer.hashCode(this.mode) * 31);
    }

    public final void setColor(int i) {
        this.color = i;
    }

    public final void setMode(int i) {
        this.mode = i;
    }

    public String toString() {
        return "ShaderBlendParam{Mode: " + Companion.getModeString(this.mode) + ", RGBA=(" + (Color.red(this.color) / 255.0f) + ',' + (Color.green(this.color) / 255.0f) + ',' + (Color.blue(this.color) / 255.0f) + ',' + (Color.alpha(this.color) / 255.0f) + ")}";
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public final String getModeString(int i) {
            switch (i) {
                case 0:
                    return "NONE";
                case 1:
                    return "MIX";
                case 2:
                    return "OVERLAY";
                case 3:
                    return "DODGE_BG";
                case 4:
                    return "DODGE";
                case 5:
                    return "LUMINOSITY";
                case 6:
                    return "LIGHTEN";
                case 7:
                    return "SATURATION";
                case 8:
                    return "SOFT_LIGHT";
                case 9:
                    return "PLUS_DARKER";
                case 10:
                    return "PLUS_LIGHTER";
                default:
                    return "MODE_UNKNOWN";
            }
        }

        public final boolean isDiff(ShaderBlendParam shaderBlendParam, ShaderBlendParam shaderBlendParam2) {
            if (Intrinsics.areEqual(shaderBlendParam != null ? Integer.valueOf(shaderBlendParam.getMode()) : null, shaderBlendParam2 != null ? Integer.valueOf(shaderBlendParam2.getMode()) : null)) {
                return !Intrinsics.areEqual(shaderBlendParam != null ? Integer.valueOf(shaderBlendParam.getColor()) : null, shaderBlendParam2 != null ? Integer.valueOf(shaderBlendParam2.getColor()) : null);
            }
            return true;
        }

        public final float[] toFloatArray(ArrayList<ShaderBlendParam> arrayList) {
            float[] fArr = new float[arrayList.size() * 5];
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                int i2 = i * 5;
                fArr[i2] = arrayList.get(i).getMode() * 1.0f;
                fArr[i2 + 1] = Color.red(arrayList.get(i).getColor()) / 255.0f;
                fArr[i2 + 2] = Color.green(arrayList.get(i).getColor()) / 255.0f;
                fArr[i2 + 3] = Color.blue(arrayList.get(i).getColor()) / 255.0f;
                fArr[i2 + 4] = Color.alpha(arrayList.get(i).getColor()) / 255.0f;
            }
            return fArr;
        }

        public final boolean isDiff(ArrayList<ShaderBlendParam> arrayList, ArrayList<ShaderBlendParam> arrayList2) {
            if ((arrayList != null ? arrayList.size() : 0) != (arrayList2 != null ? arrayList2.size() : 0)) {
                return true;
            }
            int size = arrayList != null ? arrayList.size() : 0;
            for (int i = 0; i < size; i++) {
                if (isDiff(arrayList != null ? arrayList.get(i) : null, arrayList2 != null ? arrayList2.get(i) : null)) {
                    return true;
                }
            }
            return false;
        }
    }
}
