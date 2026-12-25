package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.TwoWayConverter;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class AnimationDataConverter implements TwoWayConverter {
    public static final AnimationDataConverter INSTANCE = new AnimationDataConverter();

    @Override // androidx.compose.animation.core.TwoWayConverter
    public Function1 getConvertFromVector() {
        return new AnimationDataConverter$$ExternalSyntheticLambda0(1);
    }

    @Override // androidx.compose.animation.core.TwoWayConverter
    public Function1 getConvertToVector() {
        return new AnimationDataConverter$$ExternalSyntheticLambda0(0);
    }
}
