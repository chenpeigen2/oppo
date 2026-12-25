package com.android.systemui.display.shared.model;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.WindowManager;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class DisplayWindowProperties {
    private final Context context;
    public final int displayId;
    private final LayoutInflater layoutInflater;
    private final WindowManager windowManager;
    public final int windowType;

    public DisplayWindowProperties(int i, int i2, Context context, WindowManager windowManager, LayoutInflater layoutInflater) {
        this.displayId = i;
        this.windowType = i2;
        this.context = context;
        this.windowManager = windowManager;
        this.layoutInflater = layoutInflater;
    }

    public final Context component3() {
        return this.context;
    }

    public final WindowManager component4() {
        return this.windowManager;
    }

    public final LayoutInflater component5() {
        return this.layoutInflater;
    }

    public final DisplayWindowProperties copy(int i, int i2, Context context, WindowManager windowManager, LayoutInflater layoutInflater) {
        return new DisplayWindowProperties(i, i2, context, windowManager, layoutInflater);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DisplayWindowProperties)) {
            return false;
        }
        DisplayWindowProperties displayWindowProperties = (DisplayWindowProperties) obj;
        return this.displayId == displayWindowProperties.displayId && this.windowType == displayWindowProperties.windowType && Intrinsics.areEqual(this.context, displayWindowProperties.context) && Intrinsics.areEqual(this.windowManager, displayWindowProperties.windowManager) && Intrinsics.areEqual(this.layoutInflater, displayWindowProperties.layoutInflater);
    }

    public final Context getContext() {
        return this.context;
    }

    public final int getDisplayId() {
        return this.displayId;
    }

    public final LayoutInflater getLayoutInflater() {
        return this.layoutInflater;
    }

    public final WindowManager getWindowManager() {
        return this.windowManager;
    }

    public final int getWindowType() {
        return this.windowType;
    }

    public final int hashCode() {
        return this.layoutInflater.hashCode() + ((this.windowManager.hashCode() + ((this.context.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.windowType, Integer.hashCode(this.displayId) * 31, 31)) * 31)) * 31);
    }

    public String toString() {
        Context context = this.context;
        WindowManager windowManager = this.windowManager;
        LayoutInflater layoutInflater = this.layoutInflater;
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("DisplayWindowProperties(displayId=", this.displayId, this.windowType, ", windowType=", ", context=");
        sbM.append(context);
        sbM.append(", windowManager=");
        sbM.append(windowManager);
        sbM.append(", layoutInflater=");
        sbM.append(layoutInflater);
        sbM.append(")");
        return sbM.toString();
    }
}
