package com.oplus.anim.parser;

import com.oplus.anim.EffectiveAnimationComposition;
import com.oplus.anim.animation.keyframe.PathKeyframe;
import com.oplus.anim.parser.moshi.JsonReader;
import com.oplus.anim.value.Keyframe;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class KeyframesParser {
    public static final JsonReader.Options NAMES = JsonReader.Options.of("k");

    public static List parse(JsonReader jsonReader, EffectiveAnimationComposition effectiveAnimationComposition, float f, ValueParser valueParser, boolean z) {
        JsonReader jsonReader2;
        EffectiveAnimationComposition effectiveAnimationComposition2;
        float f2;
        ValueParser valueParser2;
        boolean z2;
        ArrayList arrayList = new ArrayList();
        if (jsonReader.peek() == JsonReader.Token.STRING) {
            effectiveAnimationComposition.addWarning("Effective doesn't support expressions.");
            return arrayList;
        }
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            if (jsonReader.selectName(NAMES) != 0) {
                jsonReader.skipValue();
            } else if (jsonReader.peek() == JsonReader.Token.BEGIN_ARRAY) {
                jsonReader.beginArray();
                if (jsonReader.peek() == JsonReader.Token.NUMBER) {
                    JsonReader jsonReader3 = jsonReader;
                    EffectiveAnimationComposition effectiveAnimationComposition3 = effectiveAnimationComposition;
                    float f3 = f;
                    ValueParser valueParser3 = valueParser;
                    boolean z3 = z;
                    Keyframe keyframe = KeyframeParser.parse(jsonReader3, effectiveAnimationComposition3, f3, valueParser3, false, z3);
                    jsonReader2 = jsonReader3;
                    effectiveAnimationComposition2 = effectiveAnimationComposition3;
                    f2 = f3;
                    valueParser2 = valueParser3;
                    z2 = z3;
                    arrayList.add(keyframe);
                } else {
                    jsonReader2 = jsonReader;
                    effectiveAnimationComposition2 = effectiveAnimationComposition;
                    f2 = f;
                    valueParser2 = valueParser;
                    z2 = z;
                    while (jsonReader2.hasNext()) {
                        arrayList.add(KeyframeParser.parse(jsonReader2, effectiveAnimationComposition2, f2, valueParser2, true, z2));
                    }
                }
                jsonReader2.endArray();
                jsonReader = jsonReader2;
                effectiveAnimationComposition = effectiveAnimationComposition2;
                f = f2;
                valueParser = valueParser2;
                z = z2;
            } else {
                JsonReader jsonReader4 = jsonReader;
                arrayList.add(KeyframeParser.parse(jsonReader4, effectiveAnimationComposition, f, valueParser, false, z));
                jsonReader = jsonReader4;
            }
        }
        jsonReader.endObject();
        setEndFrames(arrayList);
        return arrayList;
    }

    public static <T> void setEndFrames(List<? extends Keyframe> list) {
        int i;
        Object obj;
        int size = list.size();
        int i2 = 0;
        while (true) {
            i = size - 1;
            if (i2 >= i) {
                break;
            }
            Keyframe keyframe = list.get(i2);
            i2++;
            Keyframe keyframe2 = list.get(i2);
            keyframe.endFrame = Float.valueOf(keyframe2.startFrame);
            if (keyframe.endValue == null && (obj = keyframe2.startValue) != null) {
                keyframe.endValue = obj;
                if (keyframe instanceof PathKeyframe) {
                    ((PathKeyframe) keyframe).createPath();
                }
            }
        }
        Keyframe keyframe3 = list.get(i);
        if ((keyframe3.startValue == null || keyframe3.endValue == null) && list.size() > 1) {
            list.remove(keyframe3);
        }
    }
}
