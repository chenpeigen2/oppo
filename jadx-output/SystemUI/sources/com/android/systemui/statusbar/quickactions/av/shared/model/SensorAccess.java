package com.android.systemui.statusbar.quickactions.av.shared.model;

import android.graphics.drawable.Drawable;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class SensorAccess {
    private final String appName;
    private final Drawable icon;
    private final String packageName;
    private final Sensor sensor;

    public SensorAccess(String str, String str2, Sensor sensor, Drawable drawable) {
        this.packageName = str;
        this.appName = str2;
        this.sensor = sensor;
        this.icon = drawable;
    }

    public final String component1() {
        return this.packageName;
    }

    public final String component2() {
        return this.appName;
    }

    public final Sensor component3() {
        return this.sensor;
    }

    public final Drawable component4() {
        return this.icon;
    }

    public final SensorAccess copy(String str, String str2, Sensor sensor, Drawable drawable) {
        return new SensorAccess(str, str2, sensor, drawable);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SensorAccess)) {
            return false;
        }
        SensorAccess sensorAccess = (SensorAccess) obj;
        return Intrinsics.areEqual(this.packageName, sensorAccess.packageName) && Intrinsics.areEqual(this.appName, sensorAccess.appName) && this.sensor == sensorAccess.sensor && Intrinsics.areEqual(this.icon, sensorAccess.icon);
    }

    public final String getAppName() {
        return this.appName;
    }

    public final Drawable getIcon() {
        return this.icon;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final Sensor getSensor() {
        return this.sensor;
    }

    public final int hashCode() {
        int iHashCode = (this.sensor.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.packageName.hashCode() * 31, 31, this.appName)) * 31;
        Drawable drawable = this.icon;
        return iHashCode + (drawable == null ? 0 : drawable.hashCode());
    }

    public String toString() {
        String str = this.packageName;
        String str2 = this.appName;
        Sensor sensor = this.sensor;
        Drawable drawable = this.icon;
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("SensorAccess(packageName=", str, ", appName=", str2, ", sensor=");
        sbM.append(sensor);
        sbM.append(", icon=");
        sbM.append(drawable);
        sbM.append(")");
        return sbM.toString();
    }
}
