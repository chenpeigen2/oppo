package com.oplus.vfxsdk.common;

import androidx.annotation.Keep;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.compose.foundation.gestures.DefaultDraggableAnchors$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@Keep
/* loaded from: classes8.dex */
public final class UniformValue {
    private final float[] bezier;
    private final int delay;
    private final long duration;
    private final String ipol;
    private final String name;
    private final float[] spring;
    private final UniformType type;
    private Object[] values;

    public /* synthetic */ UniformValue(String str, UniformType uniformType, Object[] objArr, int i, long j, String str2, float[] fArr, float[] fArr2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, uniformType, objArr, (i2 & 8) != 0 ? 0 : i, (i2 & 16) != 0 ? 400L : j, str2, (i2 & 64) != 0 ? COEParseKt.getDefaultBezier() : fArr, (i2 & 128) != 0 ? COEParseKt.getDefaultSpring() : fArr2);
    }

    public static /* synthetic */ UniformValue copy$default(UniformValue uniformValue, String str, UniformType uniformType, Object[] objArr, int i, long j, String str2, float[] fArr, float[] fArr2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = uniformValue.name;
        }
        if ((i2 & 2) != 0) {
            uniformType = uniformValue.type;
        }
        if ((i2 & 4) != 0) {
            objArr = uniformValue.values;
        }
        if ((i2 & 8) != 0) {
            i = uniformValue.delay;
        }
        if ((i2 & 16) != 0) {
            j = uniformValue.duration;
        }
        if ((i2 & 32) != 0) {
            str2 = uniformValue.ipol;
        }
        if ((i2 & 64) != 0) {
            fArr = uniformValue.bezier;
        }
        if ((i2 & 128) != 0) {
            fArr2 = uniformValue.spring;
        }
        float[] fArr3 = fArr2;
        String str3 = str2;
        long j2 = j;
        Object[] objArr2 = objArr;
        int i3 = i;
        return uniformValue.copy(str, uniformType, objArr2, i3, j2, str3, fArr, fArr3);
    }

    public final String component1() {
        return this.name;
    }

    public final UniformType component2() {
        return this.type;
    }

    public final Object[] component3() {
        return this.values;
    }

    public final int component4() {
        return this.delay;
    }

    public final long component5() {
        return this.duration;
    }

    public final String component6() {
        return this.ipol;
    }

    public final float[] component7() {
        return this.bezier;
    }

    public final float[] component8() {
        return this.spring;
    }

    public final UniformValue copy(String str, UniformType uniformType, Object[] objArr, int i, long j, String str2, float[] fArr, float[] fArr2) {
        return new UniformValue(str, uniformType, objArr, i, j, str2, fArr, fArr2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UniformValue)) {
            return false;
        }
        UniformValue uniformValue = (UniformValue) obj;
        return Intrinsics.areEqual(this.name, uniformValue.name) && this.type == uniformValue.type && Intrinsics.areEqual(this.values, uniformValue.values) && this.delay == uniformValue.delay && this.duration == uniformValue.duration && Intrinsics.areEqual(this.ipol, uniformValue.ipol) && Intrinsics.areEqual(this.bezier, uniformValue.bezier) && Intrinsics.areEqual(this.spring, uniformValue.spring);
    }

    public final float[] getBezier() {
        return this.bezier;
    }

    public final int getDelay() {
        return this.delay;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final String getIpol() {
        return this.ipol;
    }

    public final String getName() {
        return this.name;
    }

    public final float[] getSpring() {
        return this.spring;
    }

    public final UniformType getType() {
        return this.type;
    }

    public final Object[] getValues() {
        return this.values;
    }

    public int hashCode() {
        return Arrays.hashCode(this.spring) + DefaultDraggableAnchors$$ExternalSyntheticOutline0.m(this.bezier, PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.delay, (Arrays.hashCode(this.values) + ((this.type.hashCode() + (this.name.hashCode() * 31)) * 31)) * 31, 31), 31, this.duration), 31, this.ipol), 31);
    }

    public final void setValues(Object[] objArr) {
        this.values = objArr;
    }

    public String toString() {
        String str = this.name;
        UniformType uniformType = this.type;
        String string = Arrays.toString(this.values);
        int i = this.delay;
        long j = this.duration;
        String str2 = this.ipol;
        String string2 = Arrays.toString(this.bezier);
        String string3 = Arrays.toString(this.spring);
        StringBuilder sb = new StringBuilder("UniformValue(name=");
        sb.append(str);
        sb.append(", type=");
        sb.append(uniformType);
        sb.append(", values=");
        ConstraintWidget$$ExternalSyntheticOutline0.m(i, string, ", delay=", ", duration=", sb);
        sb.append(j);
        sb.append(", ipol=");
        sb.append(str2);
        ConstraintWidget$$ExternalSyntheticOutline0.m(sb, ", bezier=", string2, ", spring=", string3);
        sb.append(")");
        return sb.toString();
    }

    public UniformValue(String str, UniformType uniformType, Object[] objArr, int i, long j, String str2, float[] fArr, float[] fArr2) {
        this.name = str;
        this.type = uniformType;
        this.values = objArr;
        this.delay = i;
        this.duration = j;
        this.ipol = str2;
        this.bezier = fArr;
        this.spring = fArr2;
    }
}
