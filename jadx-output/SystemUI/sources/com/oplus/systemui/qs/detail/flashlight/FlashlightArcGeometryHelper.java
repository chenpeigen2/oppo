package com.oplus.systemui.qs.detail.flashlight;

import android.content.Context;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FlashlightArcGeometryHelper {
    public static final FlashlightArcGeometryHelper INSTANCE = new FlashlightArcGeometryHelper();

    public final void applyToDashedArcView(OplusFlashlightDashedArcView oplusFlashlightDashedArcView, int i, int i2, float f, float f2, float f3, float f4) {
        ArcGeometry arcGeometry;
        Context context = oplusFlashlightDashedArcView.getContext();
        if (i <= 0 || i2 <= 0 || f2 <= 0.0f) {
            arcGeometry = null;
        } else {
            float f5 = i2;
            float f6 = f5 / f2;
            float fComputeUDensity = FlashlightSwipeGeometryHelper.Companion.computeUDensity(context, f, f5, f2);
            float f7 = 293.368f * fComputeUDensity;
            float f8 = fComputeUDensity * (-29.568012f);
            float f9 = i;
            float fSin = (f9 * 0.5f * f6) + (((float) Math.sin(0.0d)) * f8) + f3;
            float fCos = (0.5f * f5 * f6) + (f8 * ((float) Math.cos(0.0d))) + f4;
            float f10 = 1.0f - f6;
            arcGeometry = new ArcGeometry(fSin + ((f9 * f10) / 2.0f), fCos + ((f5 * f10) / 2.0f), f7, 0.82624793f);
        }
        if (arcGeometry != null) {
            arcGeometry.setCenterY(oplusFlashlightDashedArcView.getHeight() - arcGeometry.getCenterY());
            oplusFlashlightDashedArcView.setArcGeometry(arcGeometry);
        }
    }
}
