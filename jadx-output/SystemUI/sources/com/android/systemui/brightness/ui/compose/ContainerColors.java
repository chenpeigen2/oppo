package com.android.systemui.brightness.ui.compose;

import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.res.ColorResources_androidKt;
import com.android.systemui.R;
import kotlin.ULong;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ContainerColors {
    public static final Companion Companion = new Companion();
    public final long idleColor;
    public final long mirrorColor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final long getDefaultContainerColor(Composer composer, int i) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-387282667, i, -1, "com.android.systemui.brightness.ui.compose.ContainerColors.Companion.<get-defaultContainerColor> (BrightnessSlider.kt:456)");
            }
            long jColorResource = ColorResources_androidKt.colorResource(R.color.shade_panel_fallback, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            return jColorResource;
        }

        /* renamed from: singleColor-8_81llA, reason: not valid java name */
        public final ContainerColors m5550singleColor8_81llA(long j) {
            return new ContainerColors(j, j);
        }
    }

    public ContainerColors(long j, long j2) {
        this.idleColor = j;
        this.mirrorColor = j2;
    }

    /* renamed from: copy--OWjLjI, reason: not valid java name */
    public final ContainerColors m5547copyOWjLjI(long j, long j2) {
        return new ContainerColors(j, j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ContainerColors)) {
            return false;
        }
        ContainerColors containerColors = (ContainerColors) obj;
        long j = containerColors.idleColor;
        Color.Companion companion = Color.Companion;
        return ULong.m10838equalsimpl0(this.idleColor, j) && ULong.m10838equalsimpl0(this.mirrorColor, containerColors.mirrorColor);
    }

    /* renamed from: getIdleColor-0d7_KjU, reason: not valid java name */
    public final long m5548getIdleColor0d7_KjU() {
        return this.idleColor;
    }

    /* renamed from: getMirrorColor-0d7_KjU, reason: not valid java name */
    public final long m5549getMirrorColor0d7_KjU() {
        return this.mirrorColor;
    }

    public final int hashCode() {
        Color.Companion companion = Color.Companion;
        return Long.hashCode(this.mirrorColor) + (Long.hashCode(this.idleColor) * 31);
    }

    public String toString() {
        return CarZone$$ExternalSyntheticOutline0.m("ContainerColors(idleColor=", Color.m3003toStringimpl(this.idleColor), ", mirrorColor=", Color.m3003toStringimpl(this.mirrorColor), ")");
    }
}
