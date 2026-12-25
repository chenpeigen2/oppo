package com.oplus.anim.parser;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import com.oplus.anim.EffectiveAnimationComposition;
import com.oplus.anim.animation.keyframe.PathKeyframe;
import com.oplus.anim.model.animatable.AnimatableFloatValue;
import com.oplus.anim.model.animatable.AnimatablePathValue;
import com.oplus.anim.model.animatable.AnimatableSplitDimensionPathValue;
import com.oplus.anim.model.animatable.AnimatableValue;
import com.oplus.anim.parser.moshi.JsonEncodingException;
import com.oplus.anim.parser.moshi.JsonReader;
import com.oplus.anim.parser.moshi.JsonUtf8Reader;
import com.oplus.anim.utils.Utils;
import com.oplus.anim.value.Keyframe;
import com.oplus.flexibletask.animation.SurfaceAnimValueHolder;
import java.io.EOFException;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class AnimatablePathValueParser {
    public static final JsonReader.Options NAMES = JsonReader.Options.of("k", SurfaceAnimValueHolder.PROPERTY_X, SurfaceAnimValueHolder.PROPERTY_Y);

    public static AnimatablePathValue parse(JsonUtf8Reader jsonUtf8Reader, EffectiveAnimationComposition effectiveAnimationComposition) throws JsonEncodingException, EOFException {
        ArrayList arrayList = new ArrayList();
        if (jsonUtf8Reader.peek() == JsonReader.Token.BEGIN_ARRAY) {
            jsonUtf8Reader.beginArray();
            while (jsonUtf8Reader.hasNext()) {
                JsonUtf8Reader jsonUtf8Reader2 = jsonUtf8Reader;
                EffectiveAnimationComposition effectiveAnimationComposition2 = effectiveAnimationComposition;
                Keyframe keyframe = KeyframeParser.parse(jsonUtf8Reader2, effectiveAnimationComposition2, Utils.dpScale(), PathParser.INSTANCE, jsonUtf8Reader.peek() == JsonReader.Token.BEGIN_OBJECT, false);
                PointF pointF = (PointF) keyframe.startValue;
                PointF pointF2 = (PointF) keyframe.endValue;
                Interpolator interpolator = keyframe.interpolator;
                Interpolator interpolator2 = keyframe.xInterpolator;
                Interpolator interpolator3 = keyframe.yInterpolator;
                float f = keyframe.startFrame;
                Float f2 = keyframe.endFrame;
                PathKeyframe pathKeyframe = new PathKeyframe();
                pathKeyframe.startValueFloat = -3987645.8f;
                pathKeyframe.endValueFloat = -3987645.8f;
                pathKeyframe.startValueInt = 784923401;
                pathKeyframe.endValueInt = 784923401;
                pathKeyframe.startProgress = Float.MIN_VALUE;
                pathKeyframe.endProgress = Float.MIN_VALUE;
                pathKeyframe.pathCp1 = null;
                pathKeyframe.pathCp2 = null;
                pathKeyframe.composition = effectiveAnimationComposition2;
                pathKeyframe.startValue = pointF;
                pathKeyframe.endValue = pointF2;
                pathKeyframe.interpolator = interpolator;
                pathKeyframe.xInterpolator = interpolator2;
                pathKeyframe.yInterpolator = interpolator3;
                pathKeyframe.startFrame = f;
                pathKeyframe.endFrame = f2;
                pathKeyframe.pointKeyFrame = keyframe;
                pathKeyframe.createPath();
                VarHandle.storeStoreFence();
                arrayList.add(pathKeyframe);
                jsonUtf8Reader = jsonUtf8Reader2;
                effectiveAnimationComposition = effectiveAnimationComposition2;
            }
            jsonUtf8Reader.endArray();
            KeyframesParser.setEndFrames(arrayList);
        } else {
            arrayList.add(new Keyframe(JsonUtils.jsonToPoint(jsonUtf8Reader, Utils.dpScale())));
        }
        AnimatablePathValue animatablePathValue = new AnimatablePathValue();
        animatablePathValue.keyframes = arrayList;
        VarHandle.storeStoreFence();
        return animatablePathValue;
    }

    public static AnimatableValue parseSplitPath(JsonUtf8Reader jsonUtf8Reader, EffectiveAnimationComposition effectiveAnimationComposition) throws JsonEncodingException, EOFException {
        jsonUtf8Reader.beginObject();
        AnimatablePathValue animatablePathValue = null;
        AnimatableFloatValue animatableFloatValue = null;
        boolean z = false;
        AnimatableFloatValue animatableFloatValue2 = null;
        while (jsonUtf8Reader.peek() != JsonReader.Token.END_OBJECT) {
            int iSelectName = jsonUtf8Reader.selectName(NAMES);
            if (iSelectName != 0) {
                JsonReader.Token token = JsonReader.Token.STRING;
                if (iSelectName != 1) {
                    if (iSelectName != 2) {
                        jsonUtf8Reader.skipName();
                        jsonUtf8Reader.skipValue();
                    } else if (jsonUtf8Reader.peek() == token) {
                        jsonUtf8Reader.skipValue();
                        z = true;
                    } else {
                        animatableFloatValue = AnimatableValueParser.parseFloat(jsonUtf8Reader, effectiveAnimationComposition, true);
                    }
                } else if (jsonUtf8Reader.peek() == token) {
                    jsonUtf8Reader.skipValue();
                    z = true;
                } else {
                    animatableFloatValue2 = AnimatableValueParser.parseFloat(jsonUtf8Reader, effectiveAnimationComposition, true);
                }
            } else {
                animatablePathValue = parse(jsonUtf8Reader, effectiveAnimationComposition);
            }
        }
        jsonUtf8Reader.endObject();
        if (z) {
            effectiveAnimationComposition.addWarning("EffectiveAnimation doesn't support expressions.");
        }
        if (animatablePathValue != null) {
            return animatablePathValue;
        }
        AnimatableSplitDimensionPathValue animatableSplitDimensionPathValue = new AnimatableSplitDimensionPathValue();
        animatableSplitDimensionPathValue.animatableXDimension = animatableFloatValue2;
        animatableSplitDimensionPathValue.animatableYDimension = animatableFloatValue;
        VarHandle.storeStoreFence();
        return animatableSplitDimensionPathValue;
    }
}
