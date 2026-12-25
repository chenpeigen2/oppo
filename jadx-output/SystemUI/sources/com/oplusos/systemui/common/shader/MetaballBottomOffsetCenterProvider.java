package com.oplusos.systemui.common.shader;

import android.graphics.Rect;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class MetaballBottomOffsetCenterProvider implements MetaballLightCenterProvider {
    public static final MetaballBottomOffsetCenterProvider INSTANCE = new MetaballBottomOffsetCenterProvider();

    @Override // com.oplusos.systemui.common.shader.MetaballLightCenterProvider
    public MetaballLightCenter calculate(Rect rect, float f, MetaballLightConfig metaballLightConfig) {
        return new MetaballLightCenter((metaballLightConfig.getCenterXRatio() * rect.width()) + rect.left, metaballLightConfig.getCenterYOffsetPx() + rect.bottom);
    }
}
