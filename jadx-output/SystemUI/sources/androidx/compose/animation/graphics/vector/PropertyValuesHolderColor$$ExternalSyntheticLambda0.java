package androidx.compose.animation.graphics.vector;

import androidx.compose.animation.core.KeyframesSpec;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class PropertyValuesHolderColor$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ int f$0;
    public /* synthetic */ PropertyValuesHolderColor f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.f$0;
        PropertyValuesHolderColor propertyValuesHolderColor = this.f$1;
        KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig = (KeyframesSpec.KeyframesSpecConfig) obj;
        keyframesSpecConfig.setDurationMillis(i);
        List<Keyframe> animatorKeyframes = propertyValuesHolderColor.getAnimatorKeyframes();
        int size = animatorKeyframes.size();
        for (int i2 = 0; i2 < size; i2++) {
            Keyframe keyframe = animatorKeyframes.get(i2);
            keyframesSpecConfig.using(keyframesSpecConfig.at(keyframe.getValue(), (int) (keyframe.getFraction() * i)), keyframe.getInterpolator());
        }
        return Unit.INSTANCE;
    }
}
