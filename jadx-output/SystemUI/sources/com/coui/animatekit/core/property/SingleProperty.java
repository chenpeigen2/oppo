package com.coui.animatekit.core.property;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class SingleProperty implements IProperty {
    private final String name;

    public SingleProperty(String str) {
        this.name = str;
    }

    @Override // com.coui.animatekit.core.property.IProperty
    public int getKey() {
        return this.name.hashCode() + 11200;
    }

    public float getMinChange() {
        return 0.01f;
    }

    public final String getName() {
        return this.name;
    }

    @Override // com.coui.animatekit.core.property.IProperty
    public String getPropertyName() {
        return this.name;
    }

    public abstract float getValue(Object obj);

    public abstract void setValue(Object obj, float f);
}
