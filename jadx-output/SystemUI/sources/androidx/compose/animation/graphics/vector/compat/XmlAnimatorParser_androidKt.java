package androidx.compose.animation.graphics.vector.compat;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.animation.PathInterpolator;
import androidx.compose.animation.core.CubicBezierEasing;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.animation.graphics.res.AnimatorResources_androidKt;
import androidx.compose.animation.graphics.vector.AnimatorSet;
import androidx.compose.animation.graphics.vector.Keyframe;
import androidx.compose.animation.graphics.vector.ObjectAnimator;
import androidx.compose.animation.graphics.vector.Ordering;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder1D;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D;
import androidx.compose.animation.graphics.vector.PropertyValuesHolderColor;
import androidx.compose.animation.graphics.vector.PropertyValuesHolderFloat;
import androidx.compose.animation.graphics.vector.PropertyValuesHolderInt;
import androidx.compose.animation.graphics.vector.PropertyValuesHolderPath;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.vector.VectorKt;
import androidx.core.graphics.PathParser;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class XmlAnimatorParser_androidKt {
    private static final ValueType FallbackValueType = ValueType.Float;
    private static final String TagKeyframe = "keyframe";
    public static final String TagObjectAnimator = "objectAnimator";
    private static final String TagPropertyValuesHolder = "propertyValuesHolder";
    public static final String TagSet = "set";

    public static ValueType $r8$lambda$KkiqSnxk_hOprB1lFxxnrwIZ62E(XmlPullParser xmlPullParser, Resources resources, Resources.Theme theme, AttributeSet attributeSet, Easing easing, ValueType valueType, List list) throws XmlPullParserException, IOException {
        TypedArray typedArrayObtainAttributes;
        ValueType valueTypeInferValueType;
        xmlPullParser.next();
        ValueType valueType2 = null;
        while (!XmlPullParserUtils_androidKt.isAtEnd(xmlPullParser) && (xmlPullParser.getEventType() != 3 || !Intrinsics.areEqual(xmlPullParser.getName(), TagPropertyValuesHolder))) {
            if (xmlPullParser.getEventType() == 2 && Intrinsics.areEqual(xmlPullParser.getName(), TagKeyframe)) {
                int[] styleable_keyframe = AndroidVectorResources.INSTANCE.getSTYLEABLE_KEYFRAME();
                if (theme == null || (typedArrayObtainAttributes = theme.obtainStyledAttributes(attributeSet, styleable_keyframe, 0, 0)) == null) {
                    typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, styleable_keyframe);
                }
                if (valueType == null) {
                    try {
                        valueTypeInferValueType = inferValueType(typedArrayObtainAttributes.getInt(2, 4), typedArrayObtainAttributes.peekValue(0).type);
                        if (valueTypeInferValueType == null) {
                            valueTypeInferValueType = FallbackValueType;
                        }
                    } catch (Throwable th) {
                        typedArrayObtainAttributes.recycle();
                        throw th;
                    }
                } else {
                    valueTypeInferValueType = valueType;
                }
                float f = typedArrayObtainAttributes.getFloat(3, 0.0f);
                int resourceId = typedArrayObtainAttributes.getResourceId(1, 0);
                Pair pair = TuplesKt.to(getKeyframe(typedArrayObtainAttributes, f, resourceId == 0 ? easing : AnimatorResources_androidKt.loadInterpolatorResource(theme, resources, resourceId), valueTypeInferValueType, 0), valueTypeInferValueType);
                typedArrayObtainAttributes.recycle();
                Keyframe keyframe = (Keyframe) pair.component1();
                ValueType valueType3 = (ValueType) pair.component2();
                if (valueType2 == null) {
                    valueType2 = valueType3;
                }
                list.add(keyframe);
            }
            xmlPullParser.next();
        }
        return valueType2 == null ? valueType == null ? FallbackValueType : valueType : valueType2;
    }

    public static ValueType $r8$lambda$nrgclhJMdePhNiXd0IU5GhKd1EM(ValueType valueType) {
        return valueType == null ? FallbackValueType : valueType;
    }

    public static final Keyframe getKeyframe(TypedArray typedArray, float f, Easing easing, ValueType valueType, int i) {
        int iOrdinal = valueType.ordinal();
        if (iOrdinal == 0) {
            return new Keyframe(f, Float.valueOf(typedArray.getFloat(i, 0.0f)), easing);
        }
        if (iOrdinal == 1) {
            return new Keyframe(f, Integer.valueOf(typedArray.getInt(i, 0)), easing);
        }
        if (iOrdinal == 2) {
            return new Keyframe(f, Color.m2994boximpl(ColorKt.Color(typedArray.getColor(i, 0))), easing);
        }
        if (iOrdinal == 3) {
            return new Keyframe(f, VectorKt.addPathNodes(typedArray.getString(i)), easing);
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    public static final PropertyValuesHolder1D getPropertyValuesHolder1D(TypedArray typedArray, String str, int i, int i2, int i3, Easing easing, Function2 function2) {
        int i4 = typedArray.getInt(i, 4);
        TypedValue typedValuePeekValue = typedArray.peekValue(i2);
        boolean z = typedValuePeekValue != null;
        int i5 = typedValuePeekValue != null ? typedValuePeekValue.type : 4;
        TypedValue typedValuePeekValue2 = typedArray.peekValue(i3);
        boolean z2 = typedValuePeekValue2 != null;
        ValueType valueTypeInferValueType = inferValueType(i4, i5, typedValuePeekValue2 != null ? typedValuePeekValue2.type : 4);
        ArrayList arrayList = new ArrayList();
        if (valueTypeInferValueType == null && (z || z2)) {
            valueTypeInferValueType = ValueType.Float;
        }
        if (z) {
            valueTypeInferValueType.getClass();
            arrayList.add(getKeyframe(typedArray, 0.0f, easing, valueTypeInferValueType, i2));
        }
        if (z2) {
            valueTypeInferValueType.getClass();
            arrayList.add(getKeyframe(typedArray, 1.0f, easing, valueTypeInferValueType, i3));
        }
        ValueType valueType = (ValueType) function2.invoke(valueTypeInferValueType, arrayList);
        if (arrayList.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new XmlAnimatorParser_androidKt$getPropertyValuesHolder1D$$inlined$sortBy$1());
        }
        int iOrdinal = valueType.ordinal();
        if (iOrdinal == 0) {
            return new PropertyValuesHolderFloat(str, arrayList);
        }
        if (iOrdinal == 1) {
            return new PropertyValuesHolderInt(str, arrayList);
        }
        if (iOrdinal == 2) {
            return new PropertyValuesHolderColor(str, arrayList);
        }
        if (iOrdinal == 3) {
            return new PropertyValuesHolderPath(str, arrayList);
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    public static final ValueType inferValueType(int i, int... iArr) {
        if (i == 0) {
            return ValueType.Float;
        }
        if (i == 1) {
            return ValueType.Int;
        }
        if (i == 2) {
            return ValueType.Path;
        }
        if (i == 3) {
            return ValueType.Color;
        }
        for (int i2 : iArr) {
            if (28 > i2 || i2 >= 32) {
                return null;
            }
        }
        return ValueType.Color;
    }

    public static final AnimatorSet parseAnimatorSet(XmlPullParser xmlPullParser, Resources resources, Resources.Theme theme, AttributeSet attributeSet) {
        TypedArray typedArrayObtainAttributes;
        int[] styleable_animator_set = AndroidVectorResources.INSTANCE.getSTYLEABLE_ANIMATOR_SET();
        if (theme == null || (typedArrayObtainAttributes = theme.obtainStyledAttributes(attributeSet, styleable_animator_set, 0, 0)) == null) {
            typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, styleable_animator_set);
        }
        try {
            int i = typedArrayObtainAttributes.getInt(0, 0);
            ArrayList arrayList = new ArrayList();
            xmlPullParser.next();
            while (!XmlPullParserUtils_androidKt.isAtEnd(xmlPullParser) && (xmlPullParser.getEventType() != 3 || !Intrinsics.areEqual(xmlPullParser.getName(), TagSet))) {
                if (xmlPullParser.getEventType() == 2) {
                    String name = xmlPullParser.getName();
                    if (Intrinsics.areEqual(name, TagSet)) {
                        arrayList.add(parseAnimatorSet(xmlPullParser, resources, theme, attributeSet));
                    } else if (Intrinsics.areEqual(name, TagObjectAnimator)) {
                        arrayList.add(parseObjectAnimator(xmlPullParser, resources, theme, attributeSet));
                    }
                }
                xmlPullParser.next();
            }
            AnimatorSet animatorSet = new AnimatorSet(arrayList, i != 0 ? Ordering.Sequentially : Ordering.Together);
            typedArrayObtainAttributes.recycle();
            return animatorSet;
        } catch (Throwable th) {
            typedArrayObtainAttributes.recycle();
            throw th;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Easing parseInterpolator(XmlPullParser xmlPullParser, Resources resources, Resources.Theme theme, AttributeSet attributeSet) {
        TypedArray typedArrayObtainAttributes;
        String name = xmlPullParser.getName();
        if (name != null) {
            switch (name.hashCode()) {
                case -2140409460:
                    if (name.equals("pathInterpolator")) {
                        int[] styleable_path_interpolator = AndroidVectorResources.INSTANCE.getSTYLEABLE_PATH_INTERPOLATOR();
                        if (theme == null || (typedArrayObtainAttributes = theme.obtainStyledAttributes(attributeSet, styleable_path_interpolator, 0, 0)) == null) {
                            TypedArray typedArrayObtainAttributes2 = resources.obtainAttributes(attributeSet, styleable_path_interpolator);
                        }
                        try {
                            String string = typedArrayObtainAttributes.getString(4);
                            return string != null ? AnimatorResources_androidKt.toEasing(new PathInterpolator(PathParser.createPathFromPathData(string))) : (typedArrayObtainAttributes.hasValue(2) && typedArrayObtainAttributes.hasValue(3)) ? new CubicBezierEasing(typedArrayObtainAttributes.getFloat(0, 0.0f), typedArrayObtainAttributes.getFloat(1, 0.0f), typedArrayObtainAttributes.getFloat(2, 1.0f), typedArrayObtainAttributes.getFloat(3, 1.0f)) : AnimatorResources_androidKt.toEasing(new PathInterpolator(typedArrayObtainAttributes.getFloat(0, 0.0f), typedArrayObtainAttributes.getFloat(1, 0.0f)));
                        } finally {
                        }
                    }
                    break;
                case -2120889007:
                    if (name.equals("anticipateInterpolator")) {
                        int[] styleable_anticipateovershoot_interpolator = AndroidVectorResources.INSTANCE.getSTYLEABLE_ANTICIPATEOVERSHOOT_INTERPOLATOR();
                        if (theme == null || (typedArrayObtainAttributes = theme.obtainStyledAttributes(attributeSet, styleable_anticipateovershoot_interpolator, 0, 0)) == null) {
                            typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, styleable_anticipateovershoot_interpolator);
                        }
                        try {
                            return AnimatorResources_androidKt.AnticipateEasing(typedArrayObtainAttributes.getFloat(0, 2.0f));
                        } finally {
                        }
                    }
                    break;
                case -1248486260:
                    if (name.equals("linearInterpolator")) {
                        return EasingKt.getLinearEasing();
                    }
                    break;
                case -935873468:
                    if (name.equals("accelerateInterpolator")) {
                        int[] styleable_accelerate_interpolator = AndroidVectorResources.INSTANCE.getSTYLEABLE_ACCELERATE_INTERPOLATOR();
                        if (theme == null || (typedArrayObtainAttributes = theme.obtainStyledAttributes(attributeSet, styleable_accelerate_interpolator, 0, 0)) == null) {
                            TypedArray typedArrayObtainAttributes3 = resources.obtainAttributes(attributeSet, styleable_accelerate_interpolator);
                        }
                        try {
                            float f = typedArrayObtainAttributes.getFloat(0, 1.0f);
                            return f == 1.0f ? AnimatorResources_androidKt.getAccelerateEasing() : AnimatorResources_androidKt.AccelerateEasing(f);
                        } finally {
                        }
                    }
                    break;
                case -425326737:
                    if (name.equals("bounceInterpolator")) {
                        return AnimatorResources_androidKt.getBounceEasing();
                    }
                    break;
                case 1192587314:
                    if (name.equals("overshootInterpolator")) {
                        int[] styleable_overshoot_interpolator = AndroidVectorResources.INSTANCE.getSTYLEABLE_OVERSHOOT_INTERPOLATOR();
                        if (theme == null || (typedArrayObtainAttributes = theme.obtainStyledAttributes(attributeSet, styleable_overshoot_interpolator, 0, 0)) == null) {
                            TypedArray typedArrayObtainAttributes4 = resources.obtainAttributes(attributeSet, styleable_overshoot_interpolator);
                        }
                        try {
                            return AnimatorResources_androidKt.OvershootEasing(typedArrayObtainAttributes.getFloat(0, 2.0f));
                        } finally {
                        }
                    }
                    break;
                case 1472030440:
                    if (name.equals("anticipateOvershootInterpolator")) {
                        int[] styleable_anticipateovershoot_interpolator2 = AndroidVectorResources.INSTANCE.getSTYLEABLE_ANTICIPATEOVERSHOOT_INTERPOLATOR();
                        if (theme == null || (typedArrayObtainAttributes = theme.obtainStyledAttributes(attributeSet, styleable_anticipateovershoot_interpolator2, 0, 0)) == null) {
                            TypedArray typedArrayObtainAttributes5 = resources.obtainAttributes(attributeSet, styleable_anticipateovershoot_interpolator2);
                        }
                        try {
                            return AnimatorResources_androidKt.AnticipateOvershootEasing(typedArrayObtainAttributes.getFloat(0, 2.0f), typedArrayObtainAttributes.getFloat(1, 1.5f));
                        } finally {
                        }
                    }
                    break;
                case 1962594083:
                    if (name.equals("decelerateInterpolator")) {
                        int[] styleable_decelerate_interpolator = AndroidVectorResources.INSTANCE.getSTYLEABLE_DECELERATE_INTERPOLATOR();
                        if (theme == null || (typedArrayObtainAttributes = theme.obtainStyledAttributes(attributeSet, styleable_decelerate_interpolator, 0, 0)) == null) {
                            TypedArray typedArrayObtainAttributes6 = resources.obtainAttributes(attributeSet, styleable_decelerate_interpolator);
                        }
                        try {
                            float f2 = typedArrayObtainAttributes.getFloat(0, 1.0f);
                            return f2 == 1.0f ? AnimatorResources_androidKt.getDecelerateEasing() : AnimatorResources_androidKt.DecelerateEasing(f2);
                        } finally {
                        }
                    }
                    break;
                case 2019672672:
                    if (name.equals("accelerateDecelerateInterpolator")) {
                        return AnimatorResources_androidKt.getAccelerateDecelerateEasing();
                    }
                    break;
                case 2038238413:
                    if (name.equals("cycleInterpolator")) {
                        int[] styleable_cycle_interpolator = AndroidVectorResources.INSTANCE.getSTYLEABLE_CYCLE_INTERPOLATOR();
                        if (theme == null || (typedArrayObtainAttributes = theme.obtainStyledAttributes(attributeSet, styleable_cycle_interpolator, 0, 0)) == null) {
                            TypedArray typedArrayObtainAttributes7 = resources.obtainAttributes(attributeSet, styleable_cycle_interpolator);
                        }
                        try {
                            return AnimatorResources_androidKt.CycleEasing(typedArrayObtainAttributes.getFloat(0, 1.0f));
                        } finally {
                        }
                    }
                    break;
            }
        }
        throw new RuntimeException("Unknown interpolator: " + xmlPullParser.getName());
    }

    public static final ObjectAnimator parseObjectAnimator(XmlPullParser xmlPullParser, Resources resources, Resources.Theme theme, AttributeSet attributeSet) {
        TypedArray typedArrayObtainAttributes;
        TypedArray typedArrayObtainAttributes2;
        XmlPullParser xmlPullParser2;
        AndroidVectorResources androidVectorResources = AndroidVectorResources.INSTANCE;
        int[] styleable_animator = androidVectorResources.getSTYLEABLE_ANIMATOR();
        if (theme == null || (typedArrayObtainAttributes = theme.obtainStyledAttributes(attributeSet, styleable_animator, 0, 0)) == null) {
            typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, styleable_animator);
        }
        TypedArray typedArray = typedArrayObtainAttributes;
        try {
            int[] styleable_property_animator = androidVectorResources.getSTYLEABLE_PROPERTY_ANIMATOR();
            if (theme == null || (typedArrayObtainAttributes2 = theme.obtainStyledAttributes(attributeSet, styleable_property_animator, 0, 0)) == null) {
                typedArrayObtainAttributes2 = resources.obtainAttributes(attributeSet, styleable_property_animator);
            }
            try {
                Easing accelerateDecelerateEasing = AnimatorResources_androidKt.getAccelerateDecelerateEasing();
                int resourceId = typedArray.getResourceId(0, 0);
                if (resourceId != 0) {
                    accelerateDecelerateEasing = AnimatorResources_androidKt.loadInterpolatorResource(theme, resources, resourceId);
                }
                Easing easing = accelerateDecelerateEasing;
                ArrayList arrayList = new ArrayList();
                String string = typedArrayObtainAttributes2.getString(1);
                if (string != null) {
                    String string2 = typedArrayObtainAttributes2.getString(2);
                    string2.getClass();
                    String string3 = typedArrayObtainAttributes2.getString(3);
                    string3.getClass();
                    arrayList.add(new PropertyValuesHolder2D(string2, string3, VectorKt.addPathNodes(string), easing));
                } else {
                    String string4 = typedArrayObtainAttributes2.getString(0);
                    if (string4 != null) {
                        arrayList.add(getPropertyValuesHolder1D(typedArray, string4, 7, 5, 6, easing, new XmlAnimatorParser_androidKt$$ExternalSyntheticLambda1()));
                    }
                    xmlPullParser.next();
                    while (!XmlPullParserUtils_androidKt.isAtEnd(xmlPullParser) && (xmlPullParser.getEventType() != 3 || !Intrinsics.areEqual(xmlPullParser.getName(), TagObjectAnimator))) {
                        if (xmlPullParser.getEventType() == 2 && Intrinsics.areEqual(xmlPullParser.getName(), TagPropertyValuesHolder)) {
                            xmlPullParser2 = xmlPullParser;
                            arrayList.add(parsePropertyValuesHolder(xmlPullParser2, resources, theme, attributeSet, easing));
                        } else {
                            xmlPullParser2 = xmlPullParser;
                        }
                        xmlPullParser2.next();
                    }
                }
                ObjectAnimator objectAnimator = new ObjectAnimator(typedArray.getInt(1, 300), typedArray.getInt(2, 0), typedArray.getInt(3, 0), typedArray.getInt(4, 0) == 2 ? RepeatMode.Reverse : RepeatMode.Restart, arrayList);
                typedArrayObtainAttributes2.recycle();
                typedArray.recycle();
                return objectAnimator;
            } catch (Throwable th) {
                typedArrayObtainAttributes2.recycle();
                throw th;
            }
        } catch (Throwable th2) {
            typedArray.recycle();
            throw th2;
        }
    }

    public static final PropertyValuesHolder1D parsePropertyValuesHolder(XmlPullParser xmlPullParser, Resources resources, Resources.Theme theme, AttributeSet attributeSet, Easing easing) {
        TypedArray typedArrayObtainAttributes;
        int[] styleable_property_values_holder = AndroidVectorResources.INSTANCE.getSTYLEABLE_PROPERTY_VALUES_HOLDER();
        if (theme == null || (typedArrayObtainAttributes = theme.obtainStyledAttributes(attributeSet, styleable_property_values_holder, 0, 0)) == null) {
            typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, styleable_property_values_holder);
        }
        TypedArray typedArray = typedArrayObtainAttributes;
        try {
            String string = typedArray.getString(3);
            string.getClass();
            XmlAnimatorParser_androidKt$$ExternalSyntheticLambda0 xmlAnimatorParser_androidKt$$ExternalSyntheticLambda0 = new XmlAnimatorParser_androidKt$$ExternalSyntheticLambda0();
            xmlAnimatorParser_androidKt$$ExternalSyntheticLambda0.f$0 = xmlPullParser;
            xmlAnimatorParser_androidKt$$ExternalSyntheticLambda0.f$1 = resources;
            xmlAnimatorParser_androidKt$$ExternalSyntheticLambda0.f$2 = theme;
            xmlAnimatorParser_androidKt$$ExternalSyntheticLambda0.f$3 = attributeSet;
            xmlAnimatorParser_androidKt$$ExternalSyntheticLambda0.f$4 = easing;
            VarHandle.storeStoreFence();
            return getPropertyValuesHolder1D(typedArray, string, 2, 0, 1, easing, xmlAnimatorParser_androidKt$$ExternalSyntheticLambda0);
        } finally {
            typedArray.recycle();
        }
    }
}
