package com.oplus.anim.parser;

import com.oplus.anim.EffectiveAnimationComposition;
import com.oplus.anim.model.animatable.AnimatableColorValue;
import com.oplus.anim.model.animatable.AnimatableFloatValue;
import com.oplus.anim.model.animatable.AnimatableGradientColorValue;
import com.oplus.anim.model.animatable.AnimatableIntegerValue;
import com.oplus.anim.model.animatable.AnimatablePointValue;
import com.oplus.anim.model.content.GradientColor;
import com.oplus.anim.parser.moshi.JsonReader;
import com.oplus.anim.parser.moshi.JsonUtf8Reader;
import com.oplus.anim.utils.Utils;
import com.oplus.anim.value.Keyframe;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class AnimatableValueParser {
    public static AnimatableColorValue parseColor(JsonUtf8Reader jsonUtf8Reader, EffectiveAnimationComposition effectiveAnimationComposition) {
        return new AnimatableColorValue(KeyframesParser.parse(jsonUtf8Reader, effectiveAnimationComposition, 1.0f, ColorParser.INSTANCE, false));
    }

    public static AnimatableFloatValue parseFloat(JsonReader jsonReader, EffectiveAnimationComposition effectiveAnimationComposition, boolean z) {
        return new AnimatableFloatValue(KeyframesParser.parse(jsonReader, effectiveAnimationComposition, z ? Utils.dpScale() : 1.0f, FloatParser.INSTANCE, false));
    }

    public static AnimatableGradientColorValue parseGradientColor(JsonUtf8Reader jsonUtf8Reader, EffectiveAnimationComposition effectiveAnimationComposition, int i) {
        GradientColorParser gradientColorParser = new GradientColorParser();
        gradientColorParser.colorPoints = i;
        List list = KeyframesParser.parse(jsonUtf8Reader, effectiveAnimationComposition, 1.0f, gradientColorParser, false);
        int i2 = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) list;
            if (i2 >= arrayList.size()) {
                return new AnimatableGradientColorValue(list);
            }
            Keyframe keyframe = (Keyframe) arrayList.get(i2);
            GradientColor gradientColor = (GradientColor) keyframe.startValue;
            GradientColor gradientColor2 = (GradientColor) keyframe.endValue;
            if (gradientColor != null && gradientColor2 != null && gradientColor.getPositions().length != gradientColor2.getPositions().length) {
                float[] positions = gradientColor.getPositions();
                float[] positions2 = gradientColor2.getPositions();
                int length = positions.length + positions2.length;
                float[] fArr = new float[length];
                System.arraycopy(positions, 0, fArr, 0, positions.length);
                System.arraycopy(positions2, 0, fArr, positions.length, positions2.length);
                Arrays.sort(fArr);
                float f = Float.NaN;
                int i3 = 0;
                for (int i4 = 0; i4 < length; i4++) {
                    float f2 = fArr[i4];
                    if (f2 != f) {
                        fArr[i3] = f2;
                        i3++;
                        f = fArr[i4];
                    }
                }
                float[] fArrCopyOfRange = Arrays.copyOfRange(fArr, 0, i3);
                GradientColor gradientColorCopyWithPositions = gradientColor.copyWithPositions(fArrCopyOfRange);
                GradientColor gradientColorCopyWithPositions2 = gradientColor2.copyWithPositions(fArrCopyOfRange);
                Keyframe keyframe2 = new Keyframe();
                keyframe2.startValueFloat = -3987645.8f;
                keyframe2.endValueFloat = -3987645.8f;
                keyframe2.startValueInt = 784923401;
                keyframe2.endValueInt = 784923401;
                keyframe2.startProgress = Float.MIN_VALUE;
                keyframe2.endProgress = Float.MIN_VALUE;
                keyframe2.pathCp1 = null;
                keyframe2.pathCp2 = null;
                keyframe2.composition = null;
                keyframe2.startValue = gradientColorCopyWithPositions;
                keyframe2.endValue = gradientColorCopyWithPositions2;
                keyframe2.interpolator = null;
                keyframe2.xInterpolator = null;
                keyframe2.yInterpolator = null;
                keyframe2.startFrame = Float.MIN_VALUE;
                keyframe2.endFrame = Float.valueOf(Float.MAX_VALUE);
                VarHandle.storeStoreFence();
                keyframe = keyframe2;
            }
            list.set(i2, keyframe);
            i2++;
        }
    }

    public static AnimatableIntegerValue parseInteger(JsonUtf8Reader jsonUtf8Reader, EffectiveAnimationComposition effectiveAnimationComposition) {
        return new AnimatableIntegerValue(KeyframesParser.parse(jsonUtf8Reader, effectiveAnimationComposition, 1.0f, IntegerParser.INSTANCE, false));
    }

    public static AnimatablePointValue parsePoint(JsonUtf8Reader jsonUtf8Reader, EffectiveAnimationComposition effectiveAnimationComposition) {
        return new AnimatablePointValue(KeyframesParser.parse(jsonUtf8Reader, effectiveAnimationComposition, Utils.dpScale(), PointFParser.INSTANCE, true));
    }
}
