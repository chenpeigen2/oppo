package com.android.systemui.controls.ui;

import android.content.ComponentName;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.ArrayMap;
import android.util.SparseArray;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RenderInfo {
    public final int enabledBackground;
    public final int foreground;
    private final Drawable icon;
    public static final Companion Companion = new Companion();
    private static final SparseArray<Drawable> iconMap = new SparseArray<>();
    private static final ArrayMap<ComponentName, Drawable> appIconMap = new ArrayMap<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final RenderInfo lookup(Context context, ComponentName componentName, int i, int i2) throws Resources.NotFoundException {
            Drawable drawable;
            if (i2 > 0) {
                i = (i * 1000) + i2;
            }
            Pair pair = (Pair) MapsKt__MapsKt.getValue(RenderInfoKt.deviceColorMap, Integer.valueOf(i));
            int iIntValue = ((Number) pair.component1()).intValue();
            int iIntValue2 = ((Number) pair.component2()).intValue();
            int iIntValue3 = ((Number) MapsKt__MapsKt.getValue(RenderInfoKt.deviceIconMap, Integer.valueOf(i))).intValue();
            if (iIntValue3 == -1) {
                drawable = (Drawable) RenderInfo.appIconMap.get(componentName);
                if (drawable == null) {
                    drawable = context.getResources().getDrawable(R.drawable.ic_device_unknown_on, null);
                    RenderInfo.appIconMap.put(componentName, drawable);
                }
            } else {
                Drawable drawable2 = (Drawable) RenderInfo.iconMap.get(iIntValue3);
                if (drawable2 == null) {
                    drawable2 = context.getResources().getDrawable(iIntValue3, null);
                    RenderInfo.iconMap.put(iIntValue3, drawable2);
                }
                drawable = drawable2;
            }
            Drawable.ConstantState constantState = drawable != null ? drawable.getConstantState() : null;
            if (constantState != null) {
                return new RenderInfo(constantState.newDrawable(context.getResources()), iIntValue, iIntValue2);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("Required value was null.");
            return null;
        }

        public final void registerComponentIcon(ComponentName componentName, Drawable drawable) {
            RenderInfo.appIconMap.put(componentName, drawable);
        }
    }

    public RenderInfo(Drawable drawable, int i, int i2) {
        this.icon = drawable;
        this.foreground = i;
        this.enabledBackground = i2;
    }

    public final Drawable component1() {
        return this.icon;
    }

    public final RenderInfo copy(Drawable drawable, int i, int i2) {
        return new RenderInfo(drawable, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RenderInfo)) {
            return false;
        }
        RenderInfo renderInfo = (RenderInfo) obj;
        return Intrinsics.areEqual(this.icon, renderInfo.icon) && this.foreground == renderInfo.foreground && this.enabledBackground == renderInfo.enabledBackground;
    }

    public final int getEnabledBackground() {
        return this.enabledBackground;
    }

    public final int getForeground() {
        return this.foreground;
    }

    public final Drawable getIcon() {
        return this.icon;
    }

    public final int hashCode() {
        return Integer.hashCode(this.enabledBackground) + MonoSpline$$ExternalSyntheticOutline0.m(this.foreground, this.icon.hashCode() * 31, 31);
    }

    public String toString() {
        Drawable drawable = this.icon;
        StringBuilder sb = new StringBuilder("RenderInfo(icon=");
        sb.append(drawable);
        sb.append(", foreground=");
        sb.append(this.foreground);
        sb.append(", enabledBackground=");
        return SurfaceContainer$$ExternalSyntheticOutline0.m(this.enabledBackground, ")", sb);
    }
}
