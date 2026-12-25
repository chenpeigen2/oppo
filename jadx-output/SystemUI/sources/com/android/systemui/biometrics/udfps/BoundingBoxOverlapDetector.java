package com.android.systemui.biometrics.udfps;

import android.graphics.Rect;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class BoundingBoxOverlapDetector implements OverlapDetector {
    private final String TAG = "BoundingBoxOverlapDetector";
    public final float targetSize;

    public BoundingBoxOverlapDetector(float f) {
        this.targetSize = f;
    }

    @Override // com.android.systemui.biometrics.udfps.OverlapDetector
    public boolean isGoodOverlap(NormalizedTouchData normalizedTouchData, Rect rect, Rect rect2) {
        float fWidth = (rect.width() / 2) * this.targetSize;
        return normalizedTouchData.isWithinBounds(new Rect((int) (rect.centerX() - fWidth), (int) (rect.centerY() - fWidth), (int) (rect.centerX() + fWidth), (int) (rect.centerY() + fWidth)));
    }
}
