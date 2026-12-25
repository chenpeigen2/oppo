package com.coui.animatekit.core.property;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class CacheSingleProperty extends AnimatedSingleProperty {
    public float cachedValue;

    public CacheSingleProperty(SingleProperty singleProperty, Object obj) {
        super(singleProperty, obj);
    }

    public final float getCachedValue() {
        return this.cachedValue;
    }

    @Override // com.coui.animatekit.core.property.AnimatedSingleProperty
    public float getValue() {
        return this.cachedValue;
    }

    public final void setCachedValue(float f) {
        this.cachedValue = f;
    }

    @Override // com.coui.animatekit.core.property.AnimatedSingleProperty
    public void setValue(float f) {
        super.setValue(f);
        this.cachedValue = f;
    }
}
