package com.oplus.systemui.plugins.qs.util;

import android.util.FloatProperty;
import android.util.Property;
import android.view.View;
import java.lang.invoke.VarHandle;
import java.util.function.BiConsumer;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class AnimatableProperty {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* JADX WARN: Type inference failed for: r0v1, types: [com.oplus.systemui.plugins.qs.util.AnimatableProperty$Companion$from$property$1] */
        public final AnimatableProperty from(final String str, final BiConsumer<View, Float> biConsumer, final Function<View, Float> function, int i, int i2, int i3) {
            ?? r0 = new FloatProperty(str) { // from class: com.oplus.systemui.plugins.qs.util.AnimatableProperty$Companion$from$property$1
                @Override // android.util.Property
                public final Float get(Object obj) {
                    return (Float) function.apply((View) obj);
                }

                @Override // android.util.FloatProperty
                public final void setValue(Object obj, float f) {
                    biConsumer.accept((View) obj, Float.valueOf(f));
                }
            };
            AnimatableProperty$Companion$from$1 animatableProperty$Companion$from$1 = new AnimatableProperty$Companion$from$1();
            animatableProperty$Companion$from$1.$startValueTag = i2;
            animatableProperty$Companion$from$1.$endValueTag = i3;
            animatableProperty$Companion$from$1.$animatorTag = i;
            animatableProperty$Companion$from$1.$property = r0;
            VarHandle.storeStoreFence();
            return animatableProperty$Companion$from$1;
        }
    }

    public abstract int getAnimationEndTag();

    public abstract int getAnimationStartTag();

    public abstract int getAnimatorTag();

    public abstract Property<View, Float> getProperty();
}
