package com.coui.animatekit.progressive.internal;

import com.coui.animatekit.core.property.SingleProperty;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ProgressiveAnimationController$logicalOffsetProperty$1 extends SingleProperty {
    @Override // com.coui.animatekit.core.property.SingleProperty
    public float getMinChange() {
        return 0.5f;
    }

    @Override // com.coui.animatekit.core.property.SingleProperty
    public void setValue(ProgressiveProgressDriver progressiveProgressDriver, float f) {
        progressiveProgressDriver.onAnimatedValue(f);
    }

    @Override // com.coui.animatekit.core.property.SingleProperty
    public float getValue(ProgressiveProgressDriver progressiveProgressDriver) {
        return progressiveProgressDriver.getLogicalOffset();
    }
}
