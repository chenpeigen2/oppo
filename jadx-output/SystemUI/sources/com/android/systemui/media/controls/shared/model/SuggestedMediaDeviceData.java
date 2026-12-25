package com.android.systemui.media.controls.shared.model;

import android.graphics.drawable.Drawable;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SuggestedMediaDeviceData {
    private final Function0 connect;
    public final int connectionState;
    private final Drawable icon;
    private final String name;

    public SuggestedMediaDeviceData(String str, int i, Drawable drawable, Function0 function0) {
        this.name = str;
        this.connectionState = i;
        this.icon = drawable;
        this.connect = function0;
    }

    public final String component1() {
        return this.name;
    }

    public final Drawable component3() {
        return this.icon;
    }

    public final Function0 component4() {
        return this.connect;
    }

    public final SuggestedMediaDeviceData copy(String str, int i, Drawable drawable, Function0 function0) {
        return new SuggestedMediaDeviceData(str, i, drawable, function0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SuggestedMediaDeviceData)) {
            return false;
        }
        SuggestedMediaDeviceData suggestedMediaDeviceData = (SuggestedMediaDeviceData) obj;
        return Intrinsics.areEqual(this.name, suggestedMediaDeviceData.name) && this.connectionState == suggestedMediaDeviceData.connectionState && Intrinsics.areEqual(this.icon, suggestedMediaDeviceData.icon) && Intrinsics.areEqual(this.connect, suggestedMediaDeviceData.connect);
    }

    public final boolean equalsWithoutConnect(SuggestedMediaDeviceData suggestedMediaDeviceData) {
        return suggestedMediaDeviceData != null && Intrinsics.areEqual(this.name, suggestedMediaDeviceData.name) && this.connectionState == suggestedMediaDeviceData.connectionState && Intrinsics.areEqual(this.icon, suggestedMediaDeviceData.icon);
    }

    public final Function0 getConnect() {
        return this.connect;
    }

    public final int getConnectionState() {
        return this.connectionState;
    }

    public final Drawable getIcon() {
        return this.icon;
    }

    public final String getName() {
        return this.name;
    }

    public final int hashCode() {
        return this.connect.hashCode() + ((this.icon.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.connectionState, this.name.hashCode() * 31, 31)) * 31);
    }

    public String toString() {
        String str = this.name;
        Drawable drawable = this.icon;
        Function0 function0 = this.connect;
        StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(this.connectionState, "SuggestedMediaDeviceData(name=", str, ", connectionState=", ", icon=");
        sbM4621m.append(drawable);
        sbM4621m.append(", connect=");
        sbM4621m.append(function0);
        sbM4621m.append(")");
        return sbM4621m.toString();
    }
}
