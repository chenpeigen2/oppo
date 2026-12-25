package com.android.systemui.battery.unified;

import android.graphics.RectF;
import com.android.systemui.battery.unified.BatteryLayersDrawable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BatteryLayersDrawable$Companion$Metrics$1 implements BatteryLayersDrawable.M {
    public RectF AttrFullCanvasInsets;
    public RectF AttrRightCanvasInsets;
    public RectF AttrRightCanvasInsetsRtl;

    @Override // com.android.systemui.battery.unified.BatteryLayersDrawable.M
    public RectF getAttrFullCanvasInsets() {
        return this.AttrFullCanvasInsets;
    }

    @Override // com.android.systemui.battery.unified.BatteryLayersDrawable.M
    public RectF getAttrRightCanvasInsets() {
        return this.AttrRightCanvasInsets;
    }

    @Override // com.android.systemui.battery.unified.BatteryLayersDrawable.M
    public RectF getAttrRightCanvasInsetsRtl() {
        return this.AttrRightCanvasInsetsRtl;
    }

    @Override // com.android.systemui.battery.unified.BatteryLayersDrawable.M
    public float getViewportHeight() {
        return 14.0f;
    }

    @Override // com.android.systemui.battery.unified.BatteryLayersDrawable.M
    public float getViewportWidth() {
        return 24.0f;
    }
}
