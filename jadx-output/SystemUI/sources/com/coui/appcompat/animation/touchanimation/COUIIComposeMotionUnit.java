package com.coui.appcompat.animation.touchanimation;

import com.coui.appcompat.animation.dynamicanimation.COUIComposeMotionAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface COUIIComposeMotionUnit {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface ContributeSink {
        float getAlpha();

        float getScaleX();

        float getScaleY();

        float getTranslateX();

        float getTranslateY();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class Property {
        public static final /* synthetic */ Property[] $VALUES;
        public static final Property ALPHA;
        public static final Property SCALE_X;
        public static final Property SCALE_Y;
        public static final Property TRANSLATE_X;
        public static final Property TRANSLATE_Y;

        static {
            Property property = new Property("TRANSLATE_X", 0);
            TRANSLATE_X = property;
            Property property2 = new Property("TRANSLATE_Y", 1);
            TRANSLATE_Y = property2;
            Property property3 = new Property("TRANSLATE_Z", 2);
            Property property4 = new Property("SCALE_X", 3);
            SCALE_X = property4;
            Property property5 = new Property("SCALE_Y", 4);
            SCALE_Y = property5;
            Property property6 = new Property("ALPHA", 5);
            ALPHA = property6;
            $VALUES = new Property[]{property, property2, property3, property4, property5, property6, new Property("ROTATION_Z", 6)};
        }

        public static Property valueOf(String str) {
            return (Property) Enum.valueOf(Property.class, str);
        }

        public static Property[] values() {
            return (Property[]) $VALUES.clone();
        }
    }

    void addEndListener(OnAnimationEndListener onAnimationEndListener);

    void bind(COUIComposeMotionAnimator cOUIComposeMotionAnimator);

    void cancel();

    void contribute(ContributeSink contributeSink);

    CharSequence getTag();

    boolean isAnimationEnded();

    void onSizeChanged(int i, int i2);

    void reset(boolean z);

    void unbind();
}
