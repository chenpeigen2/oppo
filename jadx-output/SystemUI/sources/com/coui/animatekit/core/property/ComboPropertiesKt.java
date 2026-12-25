package com.coui.animatekit.core.property;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class ComboPropertiesKt {
    public static final <T> AnimatedComboProperty on(ComboProperties comboProperties, T t, float[] fArr) {
        AnimatedComboProperty animatedComboProperty = new AnimatedComboProperty(comboProperties, t);
        if (fArr != null) {
            float[] cacheValues = animatedComboProperty.getCacheValues();
            System.arraycopy(fArr, 0, cacheValues, 0, cacheValues.length);
        }
        return animatedComboProperty;
    }

    public static final <T> AnimatedComboProperty on(ComboProperties comboProperties, T t) {
        return new AnimatedComboProperty(comboProperties, t);
    }
}
