package com.oplus.vfxsdk.common;

import android.support.v4.media.session.MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0;
import androidx.annotation.Keep;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@Keep
/* loaded from: classes8.dex */
public final class Anim {
    private final Float[] bezier;
    private final long duration;
    private final String type;
    private final String uniformName;
    private final Object value;

    public Anim(String str, String str2, Float[] fArr, Object obj, long j) {
        this.uniformName = str;
        this.type = str2;
        this.bezier = fArr;
        this.value = obj;
        this.duration = j;
    }

    public static /* synthetic */ Anim copy$default(Anim anim, String str, String str2, Float[] fArr, Object obj, long j, int i, Object obj2) {
        if ((i & 1) != 0) {
            str = anim.uniformName;
        }
        if ((i & 2) != 0) {
            str2 = anim.type;
        }
        if ((i & 4) != 0) {
            fArr = anim.bezier;
        }
        if ((i & 8) != 0) {
            obj = anim.value;
        }
        if ((i & 16) != 0) {
            j = anim.duration;
        }
        long j2 = j;
        return anim.copy(str, str2, fArr, obj, j2);
    }

    public final String component1() {
        return this.uniformName;
    }

    public final String component2() {
        return this.type;
    }

    public final Float[] component3() {
        return this.bezier;
    }

    public final Object component4() {
        return this.value;
    }

    public final long component5() {
        return this.duration;
    }

    public final Anim copy(String str, String str2, Float[] fArr, Object obj, long j) {
        return new Anim(str, str2, fArr, obj, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Anim)) {
            return false;
        }
        Anim anim = (Anim) obj;
        return Intrinsics.areEqual(this.uniformName, anim.uniformName) && Intrinsics.areEqual(this.type, anim.type) && Intrinsics.areEqual(this.bezier, anim.bezier) && Intrinsics.areEqual(this.value, anim.value) && this.duration == anim.duration;
    }

    public final Float[] getBezier() {
        return this.bezier;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final String getType() {
        return this.type;
    }

    public final String getUniformName() {
        return this.uniformName;
    }

    public final Object getValue() {
        return this.value;
    }

    public int hashCode() {
        return Long.hashCode(this.duration) + ((this.value.hashCode() + ((PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.uniformName.hashCode() * 31, 31, this.type) + Arrays.hashCode(this.bezier)) * 31)) * 31);
    }

    public String toString() {
        String str = this.uniformName;
        String str2 = this.type;
        String string = Arrays.toString(this.bezier);
        Object obj = this.value;
        long j = this.duration;
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("Anim(uniformName=", str, ", type=", str2, ", bezier=");
        sbM.append(string);
        sbM.append(", value=");
        sbM.append(obj);
        sbM.append(", duration=");
        return MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0.m(j, ")", sbM);
    }
}
