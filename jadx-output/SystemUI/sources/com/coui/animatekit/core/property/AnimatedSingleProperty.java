package com.coui.animatekit.core.property;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class AnimatedSingleProperty implements IAnimatedProperty {
    private final SingleProperty definition;
    private final Object owner;

    public AnimatedSingleProperty(SingleProperty singleProperty, Object obj) {
        this.definition = singleProperty;
        this.owner = obj;
    }

    @Override // com.coui.animatekit.core.property.IAnimatedProperty
    public IProperty getBaseProperty() {
        return this.definition;
    }

    public float getMinChange() {
        return this.definition.getMinChange();
    }

    @Override // com.coui.animatekit.core.property.IAnimatedProperty
    public String getName() {
        return this.definition.getName();
    }

    public final Object getOwner() {
        return this.owner;
    }

    @Override // com.coui.animatekit.core.property.IAnimatedProperty
    public Object getTarget() {
        return this.owner;
    }

    public float getValue() {
        return this.definition.getValue(this.owner);
    }

    public void setValue(float f) {
        this.definition.setValue(this.owner, f);
    }
}
