package com.android.compose.animation.scene;

import com.android.systemui.compose.ComposeInitializer$$ExternalSyntheticBUOutline0;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AnimateSharedAsStateKt$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ Object f$0;
    public /* synthetic */ SharedValueType f$1;
    public /* synthetic */ SceneTransitionLayoutImpl f$2;
    public /* synthetic */ ValueKey f$3;
    public /* synthetic */ ElementKey f$4;
    public /* synthetic */ ContentKey f$5;
    public /* synthetic */ SharedTargetValue f$6;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SharedValue sharedValue;
        Object obj = this.f$0;
        SharedValueType sharedValueType = this.f$1;
        SceneTransitionLayoutImpl sceneTransitionLayoutImpl = this.f$2;
        ValueKey valueKey = this.f$3;
        ElementKey elementKey = this.f$4;
        ContentKey contentKey = this.f$5;
        SharedTargetValue sharedTargetValue = this.f$6;
        if (Intrinsics.areEqual(obj, sharedValueType.getUnspecifiedValue())) {
            ComposeInitializer$$ExternalSyntheticBUOutline0.m("value is equal to ", obj, ", which is the undefined value for this type.");
            return null;
        }
        Map<ElementKey, SharedValue> map = sceneTransitionLayoutImpl.getSharedValues$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout().get(valueKey);
        if (map == null || (sharedValue = map.get(elementKey)) == null) {
            sharedValue = null;
        }
        if (sharedValue != null) {
            sharedValue.getTargetValues().put(contentKey, sharedTargetValue);
            return Unit.INSTANCE;
        }
        ComposeInitializer$$ExternalSyntheticBUOutline0.m("Animated value ", valueKey, " was read before its target values were set. This probably means that you are reading it during composition, which you should not do. See the documentation of AnimatedState for more information.");
        return null;
    }
}
