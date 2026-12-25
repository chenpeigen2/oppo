package com.oplus.vfxsdk.common.parameter;

import android.animation.TimeInterpolator;
import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class Param {
    public Object defaultValue;
    public final long delay;
    public final long duration;
    private TimeInterpolator interpolator;
    private final String ipol;
    private String name;

    public Param(String str, Object obj, TimeInterpolator timeInterpolator, long j, long j2, String str2) {
        this.name = str;
        this.defaultValue = obj;
        this.interpolator = timeInterpolator;
        this.duration = j;
        this.delay = j2;
        this.ipol = str2;
    }

    public final String component1() {
        return this.name;
    }

    public final TimeInterpolator component3() {
        return this.interpolator;
    }

    public final String component6() {
        return this.ipol;
    }

    public final Param copy(String str, Object obj, TimeInterpolator timeInterpolator, long j, long j2, String str2) {
        return new Param(str, obj, timeInterpolator, j, j2, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Param)) {
            return false;
        }
        Param param = (Param) obj;
        return Intrinsics.areEqual(this.name, param.name) && Intrinsics.areEqual(this.defaultValue, param.defaultValue) && Intrinsics.areEqual(this.interpolator, param.interpolator) && this.duration == param.duration && this.delay == param.delay && Intrinsics.areEqual(this.ipol, param.ipol);
    }

    public final Object getDefaultValue() {
        return this.defaultValue;
    }

    public final long getDelay() {
        return this.delay;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final TimeInterpolator getInterpolator() {
        return this.interpolator;
    }

    public final String getIpol() {
        return this.ipol;
    }

    public final String getName() {
        return this.name;
    }

    public final int hashCode() {
        int iHashCode = this.name.hashCode() * 31;
        Object obj = this.defaultValue;
        return this.ipol.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m((this.interpolator.hashCode() + ((iHashCode + (obj == null ? 0 : obj.hashCode())) * 31)) * 31, 31, this.duration), 31, this.delay);
    }

    public final void setDefaultValue(Object obj) {
        this.defaultValue = obj;
    }

    public final void setInterpolator(TimeInterpolator timeInterpolator) {
        this.interpolator = timeInterpolator;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public String toString() {
        String str = this.name;
        Object obj = this.defaultValue;
        TimeInterpolator timeInterpolator = this.interpolator;
        String str2 = this.ipol;
        StringBuilder sb = new StringBuilder("Param(name=");
        sb.append(str);
        sb.append(", defaultValue=");
        sb.append(obj);
        sb.append(", interpolator=");
        sb.append(timeInterpolator);
        sb.append(", duration=");
        sb.append(this.duration);
        DefaultTransitionHelper$$ExternalSyntheticOutline0.m(sb, ", delay=", this.delay, ", ipol=");
        return DebugInfo$$ExternalSyntheticOutline0.m(sb, str2, ")");
    }

    public /* synthetic */ Param(String str, Object obj, TimeInterpolator timeInterpolator, long j) {
        this(str, obj, timeInterpolator, j, 0L, "bezier");
    }
}
