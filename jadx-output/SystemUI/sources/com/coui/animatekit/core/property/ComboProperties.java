package com.coui.animatekit.core.property;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class ComboProperties implements IProperty {
    public final int componentCount;
    private final String name;

    public ComboProperties(String str, int i) {
        this.name = str;
        this.componentCount = i;
    }

    public final int getComponentCount() {
        return this.componentCount;
    }

    @Override // com.coui.animatekit.core.property.IProperty
    public int getKey() {
        return this.name.hashCode() + (this.componentCount * 31) + 23300;
    }

    public float getMinChange$1() {
        return 0.01f;
    }

    public final String getName() {
        return this.name;
    }

    @Override // com.coui.animatekit.core.property.IProperty
    public String getPropertyName() {
        return this.name;
    }

    public abstract void setValues(Object obj, float[] fArr);
}
