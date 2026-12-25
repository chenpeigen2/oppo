package com.coui.animatekit.core.property;

import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class AnimatedComboProperty implements IAnimatedProperty {
    private final float[] cacheValues;
    private final ComboProperties definition;
    private final Object owner;

    public AnimatedComboProperty(ComboProperties comboProperties, Object obj) {
        this.definition = comboProperties;
        this.owner = obj;
        this.cacheValues = new float[comboProperties.getComponentCount()];
    }

    @Override // com.coui.animatekit.core.property.IAnimatedProperty
    public IProperty getBaseProperty() {
        return this.definition;
    }

    public final float[] getCacheValues() {
        return this.cacheValues;
    }

    public final int getComponentCount() {
        return this.definition.getComponentCount();
    }

    public final float getMinChange$1() {
        return this.definition.getMinChange$1();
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

    public final float[] getValues() {
        return this.cacheValues;
    }

    public void setValues(float[] fArr) {
        if (fArr.length != getComponentCount()) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) TextFieldBuffer$$ExternalSyntheticOutline0.m(fArr.length, getComponentCount(), "setValues size ", " != componentCount "));
            return;
        }
        float[] fArr2 = this.cacheValues;
        System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
        this.definition.setValues(this.owner, fArr);
    }
}
