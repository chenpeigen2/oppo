package com.android.systemui.biometrics.shared.model;

import android.graphics.Rect;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import androidx.window.embedding.EmbeddedActivityWindowInfo$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class UdfpsOverlayParams {
    public final int logicalDisplayHeight;
    public final int logicalDisplayWidth;
    private final Rect nativeOverlayBounds;
    private final Rect nativeSensorBounds;
    public final int naturalDisplayHeight;
    public final int naturalDisplayWidth;
    private final Rect overlayBounds;
    public final int rotation;
    public final float scaleFactor;
    private final Rect sensorBounds;
    public final int sensorType;

    public UdfpsOverlayParams(Rect rect, Rect rect2, int i, int i2, float f, int i3, int i4) {
        this.sensorBounds = rect;
        this.overlayBounds = rect2;
        this.naturalDisplayWidth = i;
        this.naturalDisplayHeight = i2;
        this.scaleFactor = f;
        this.rotation = i3;
        this.sensorType = i4;
        Rect rect3 = new Rect(rect);
        rect3.scale(1.0f / f);
        this.nativeSensorBounds = rect3;
        Rect rect4 = new Rect(rect2);
        rect4.scale(1.0f / f);
        this.nativeOverlayBounds = rect4;
        this.logicalDisplayWidth = (i3 == 1 || i3 == 3) ? i2 : i;
        if (i3 != 1 && i3 != 3) {
            i = i2;
        }
        this.logicalDisplayHeight = i;
    }

    public final Rect component1() {
        return this.sensorBounds;
    }

    public final Rect component2() {
        return this.overlayBounds;
    }

    public final UdfpsOverlayParams copy(Rect rect, Rect rect2, int i, int i2, float f, int i3, int i4) {
        return new UdfpsOverlayParams(rect, rect2, i, i2, f, i3, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UdfpsOverlayParams)) {
            return false;
        }
        UdfpsOverlayParams udfpsOverlayParams = (UdfpsOverlayParams) obj;
        return Intrinsics.areEqual(this.sensorBounds, udfpsOverlayParams.sensorBounds) && Intrinsics.areEqual(this.overlayBounds, udfpsOverlayParams.overlayBounds) && this.naturalDisplayWidth == udfpsOverlayParams.naturalDisplayWidth && this.naturalDisplayHeight == udfpsOverlayParams.naturalDisplayHeight && Float.compare(this.scaleFactor, udfpsOverlayParams.scaleFactor) == 0 && this.rotation == udfpsOverlayParams.rotation && this.sensorType == udfpsOverlayParams.sensorType;
    }

    public final int getLogicalDisplayHeight() {
        return this.logicalDisplayHeight;
    }

    public final int getLogicalDisplayWidth() {
        return this.logicalDisplayWidth;
    }

    public final Rect getNativeOverlayBounds() {
        return this.nativeOverlayBounds;
    }

    public final Rect getNativeSensorBounds() {
        return this.nativeSensorBounds;
    }

    public final int getNaturalDisplayHeight() {
        return this.naturalDisplayHeight;
    }

    public final int getNaturalDisplayWidth() {
        return this.naturalDisplayWidth;
    }

    public final Rect getOverlayBounds() {
        return this.overlayBounds;
    }

    public final int getRotation() {
        return this.rotation;
    }

    public final float getScaleFactor() {
        return this.scaleFactor;
    }

    public final Rect getSensorBounds() {
        return this.sensorBounds;
    }

    public final int getSensorType() {
        return this.sensorType;
    }

    public final int hashCode() {
        return Integer.hashCode(this.sensorType) + MonoSpline$$ExternalSyntheticOutline0.m(this.rotation, ChangeSize$$ExternalSyntheticOutline0.m(this.scaleFactor, MonoSpline$$ExternalSyntheticOutline0.m(this.naturalDisplayHeight, MonoSpline$$ExternalSyntheticOutline0.m(this.naturalDisplayWidth, EmbeddedActivityWindowInfo$$ExternalSyntheticOutline0.m(this.overlayBounds, this.sensorBounds.hashCode() * 31, 31), 31), 31), 31), 31);
    }

    public String toString() {
        Rect rect = this.sensorBounds;
        Rect rect2 = this.overlayBounds;
        StringBuilder sb = new StringBuilder("UdfpsOverlayParams(sensorBounds=");
        sb.append(rect);
        sb.append(", overlayBounds=");
        sb.append(rect2);
        sb.append(", naturalDisplayWidth=");
        RectList$$ExternalSyntheticOutline0.m(this.naturalDisplayWidth, this.naturalDisplayHeight, ", naturalDisplayHeight=", ", scaleFactor=", sb);
        ChildHelper$$ExternalSyntheticOutline0.m(this.scaleFactor, this.rotation, ", rotation=", ", sensorType=", sb);
        return SurfaceContainer$$ExternalSyntheticOutline0.m(this.sensorType, ")", sb);
    }

    public /* synthetic */ UdfpsOverlayParams() {
        this(new Rect(), new Rect(), 0, 0, 1.0f, 0, 3);
    }
}
