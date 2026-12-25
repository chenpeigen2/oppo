package com.android.systemui.statusbar.quickactions.av.ui.viewmodel;

import android.graphics.drawable.Drawable;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.quickactions.av.shared.model.Sensor;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class AppDetailUiState {
    private final String appName;
    private final Drawable icon;
    private final String packageName;
    private final List<Sensor> sensorUsages;

    /* JADX WARN: Multi-variable type inference failed */
    public AppDetailUiState(Drawable drawable, String str, String str2, List<? extends Sensor> list) {
        this.icon = drawable;
        this.appName = str;
        this.packageName = str2;
        this.sensorUsages = list;
    }

    public final Drawable component1() {
        return this.icon;
    }

    public final String component2() {
        return this.appName;
    }

    public final String component3() {
        return this.packageName;
    }

    public final List<Sensor> component4() {
        return this.sensorUsages;
    }

    public final AppDetailUiState copy(Drawable drawable, String str, String str2, List<? extends Sensor> list) {
        return new AppDetailUiState(drawable, str, str2, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppDetailUiState)) {
            return false;
        }
        AppDetailUiState appDetailUiState = (AppDetailUiState) obj;
        return Intrinsics.areEqual(this.icon, appDetailUiState.icon) && Intrinsics.areEqual(this.appName, appDetailUiState.appName) && Intrinsics.areEqual(this.packageName, appDetailUiState.packageName) && Intrinsics.areEqual(this.sensorUsages, appDetailUiState.sensorUsages);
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

    public final List<Sensor> getSensorUsages() {
        return this.sensorUsages;
    }

    public final int hashCode() {
        Drawable drawable = this.icon;
        return this.sensorUsages.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((drawable == null ? 0 : drawable.hashCode()) * 31, 31, this.appName), 31, this.packageName);
    }

    public String toString() {
        return "AppDetailUiState(icon=" + this.icon + ", appName=" + this.appName + ", packageName=" + this.packageName + ", sensorUsages=" + this.sensorUsages + ")";
    }
}
