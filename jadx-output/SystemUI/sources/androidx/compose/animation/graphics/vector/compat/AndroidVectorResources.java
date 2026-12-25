package androidx.compose.animation.graphics.vector.compat;

import android.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class AndroidVectorResources {
    public static final AndroidVectorResources INSTANCE = new AndroidVectorResources();
    private static final int[] STYLEABLE_ANIMATED_VECTOR_DRAWABLE = {R.attr.drawable};
    private static final int[] STYLEABLE_ANIMATED_VECTOR_DRAWABLE_TARGET = {R.attr.name, R.attr.animation};
    private static final int[] STYLEABLE_ANIMATOR = {R.attr.interpolator, R.attr.duration, R.attr.startOffset, R.attr.repeatCount, R.attr.repeatMode, R.attr.valueFrom, R.attr.valueTo, R.attr.valueType};
    private static final int[] STYLEABLE_ANIMATOR_SET = {R.attr.ordering};
    private static final int[] STYLEABLE_PROPERTY_VALUES_HOLDER = {R.attr.valueFrom, R.attr.valueTo, R.attr.valueType, R.attr.propertyName};
    private static final int[] STYLEABLE_KEYFRAME = {R.attr.value, R.attr.interpolator, R.attr.valueType, R.attr.fraction};
    private static final int[] STYLEABLE_PROPERTY_ANIMATOR = {R.attr.propertyName, R.attr.pathData, R.attr.propertyXName, R.attr.propertyYName};
    private static final int[] STYLEABLE_ANTICIPATEOVERSHOOT_INTERPOLATOR = {R.attr.tension, R.attr.extraTension};
    private static final int[] STYLEABLE_ACCELERATE_INTERPOLATOR = {R.attr.factor};
    private static final int[] STYLEABLE_DECELERATE_INTERPOLATOR = {R.attr.factor};
    private static final int[] STYLEABLE_CYCLE_INTERPOLATOR = {R.attr.cycles};
    private static final int[] STYLEABLE_OVERSHOOT_INTERPOLATOR = {R.attr.tension};
    private static final int[] STYLEABLE_PATH_INTERPOLATOR = {R.attr.controlX1, R.attr.controlY1, R.attr.controlX2, R.attr.controlY2, R.attr.pathData};

    public final int[] getSTYLEABLE_ACCELERATE_INTERPOLATOR() {
        return STYLEABLE_ACCELERATE_INTERPOLATOR;
    }

    public final int[] getSTYLEABLE_ANIMATED_VECTOR_DRAWABLE() {
        return STYLEABLE_ANIMATED_VECTOR_DRAWABLE;
    }

    public final int[] getSTYLEABLE_ANIMATED_VECTOR_DRAWABLE_TARGET() {
        return STYLEABLE_ANIMATED_VECTOR_DRAWABLE_TARGET;
    }

    public final int[] getSTYLEABLE_ANIMATOR() {
        return STYLEABLE_ANIMATOR;
    }

    public final int[] getSTYLEABLE_ANIMATOR_SET() {
        return STYLEABLE_ANIMATOR_SET;
    }

    public final int[] getSTYLEABLE_ANTICIPATEOVERSHOOT_INTERPOLATOR() {
        return STYLEABLE_ANTICIPATEOVERSHOOT_INTERPOLATOR;
    }

    public final int[] getSTYLEABLE_CYCLE_INTERPOLATOR() {
        return STYLEABLE_CYCLE_INTERPOLATOR;
    }

    public final int[] getSTYLEABLE_DECELERATE_INTERPOLATOR() {
        return STYLEABLE_DECELERATE_INTERPOLATOR;
    }

    public final int[] getSTYLEABLE_KEYFRAME() {
        return STYLEABLE_KEYFRAME;
    }

    public final int[] getSTYLEABLE_OVERSHOOT_INTERPOLATOR() {
        return STYLEABLE_OVERSHOOT_INTERPOLATOR;
    }

    public final int[] getSTYLEABLE_PATH_INTERPOLATOR() {
        return STYLEABLE_PATH_INTERPOLATOR;
    }

    public final int[] getSTYLEABLE_PROPERTY_ANIMATOR() {
        return STYLEABLE_PROPERTY_ANIMATOR;
    }

    public final int[] getSTYLEABLE_PROPERTY_VALUES_HOLDER() {
        return STYLEABLE_PROPERTY_VALUES_HOLDER;
    }
}
