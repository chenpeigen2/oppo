package com.android.compose.animation.scene;

import androidx.compose.runtime.snapshots.SnapshotStateMap;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AnimateSharedAsStateKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ SceneTransitionLayoutImpl f$0;
    public /* synthetic */ ValueKey f$1;
    public /* synthetic */ ElementKey f$2;
    public /* synthetic */ ContentKey f$3;
    public /* synthetic */ SharedTargetValue f$4;
    public /* synthetic */ SharedValueType f$5;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SceneTransitionLayoutImpl sceneTransitionLayoutImpl = this.f$0;
        ValueKey valueKey = this.f$1;
        ElementKey elementKey = this.f$2;
        ContentKey contentKey = this.f$3;
        SharedTargetValue sharedTargetValue = this.f$4;
        SharedValueType sharedValueType = this.f$5;
        Map<ValueKey, Map<ElementKey, SharedValue>> sharedValues$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout = sceneTransitionLayoutImpl.getSharedValues$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout();
        Map<ElementKey, SharedValue> linkedHashMap = sharedValues$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout.get(valueKey);
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap<>();
            sharedValues$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout.put(valueKey, linkedHashMap);
        }
        Map<ElementKey, SharedValue> map = linkedHashMap;
        SharedValue sharedValue = map.get(elementKey);
        if (sharedValue == null) {
            sharedValue = new SharedValue(sharedValueType);
            map.put(elementKey, sharedValue);
        }
        SharedValue sharedValue2 = sharedValue;
        SnapshotStateMap targetValues = sharedValue2.getTargetValues();
        targetValues.put(contentKey, sharedTargetValue);
        AnimateSharedAsStateKt$animateSharedValueAsState$lambda$4$lambda$3$$inlined$onDispose$1 animateSharedAsStateKt$animateSharedValueAsState$lambda$4$lambda$3$$inlined$onDispose$1 = new AnimateSharedAsStateKt$animateSharedValueAsState$lambda$4$lambda$3$$inlined$onDispose$1(0);
        animateSharedAsStateKt$animateSharedValueAsState$lambda$4$lambda$3$$inlined$onDispose$1.$targetValues$inlined = targetValues;
        animateSharedAsStateKt$animateSharedValueAsState$lambda$4$lambda$3$$inlined$onDispose$1.$content$inlined = contentKey;
        animateSharedAsStateKt$animateSharedValueAsState$lambda$4$lambda$3$$inlined$onDispose$1.$layoutImpl$inlined = sceneTransitionLayoutImpl;
        animateSharedAsStateKt$animateSharedValueAsState$lambda$4$lambda$3$$inlined$onDispose$1.$element$inlined = elementKey;
        animateSharedAsStateKt$animateSharedValueAsState$lambda$4$lambda$3$$inlined$onDispose$1.$key$inlined = valueKey;
        animateSharedAsStateKt$animateSharedValueAsState$lambda$4$lambda$3$$inlined$onDispose$1.$valueMap$inlined = map;
        animateSharedAsStateKt$animateSharedValueAsState$lambda$4$lambda$3$$inlined$onDispose$1.$sharedValue$inlined = sharedValue2;
        VarHandle.storeStoreFence();
        return animateSharedAsStateKt$animateSharedValueAsState$lambda$4$lambda$3$$inlined$onDispose$1;
    }
}
