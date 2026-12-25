package com.android.compose.animation.scene;

import androidx.compose.runtime.snapshots.SnapshotStateMap;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AnimateSharedAsStateKt$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ SceneTransitionLayoutImpl f$0;
    public /* synthetic */ ValueKey f$1;
    public /* synthetic */ ElementKey f$2;
    public /* synthetic */ SharedTargetValue f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SceneTransitionLayoutImpl sceneTransitionLayoutImpl = this.f$0;
        ValueKey valueKey = this.f$1;
        ElementKey elementKey = this.f$2;
        SharedTargetValue sharedTargetValue = this.f$3;
        Map map = (Map) MapsKt__MapsKt.getValue(sceneTransitionLayoutImpl.getSharedValues$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(), valueKey);
        SharedValue sharedValue = (SharedValue) MapsKt__MapsKt.getValue(map, elementKey);
        SnapshotStateMap targetValues = sharedValue.getTargetValues();
        List<Ancestor> ancestors$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout = sceneTransitionLayoutImpl.getAncestors$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout();
        int size = ancestors$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout.size();
        for (int i = 0; i < size; i++) {
            Ancestor ancestor = ancestors$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout.get(i);
            SharedTargetValue sharedTargetValue2 = (SharedTargetValue) targetValues.get(ancestor.getInContent());
            if (sharedTargetValue2 == null || Intrinsics.areEqual(sharedTargetValue2.getSourceState(), sceneTransitionLayoutImpl.getState$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout())) {
                targetValues.put(ancestor.getInContent(), sharedTargetValue);
            }
        }
        AnimateSharedAsStateKt$animateSharedValueAsState$lambda$4$lambda$3$$inlined$onDispose$1 animateSharedAsStateKt$animateSharedValueAsState$lambda$4$lambda$3$$inlined$onDispose$1 = new AnimateSharedAsStateKt$animateSharedValueAsState$lambda$4$lambda$3$$inlined$onDispose$1(1);
        animateSharedAsStateKt$animateSharedValueAsState$lambda$4$lambda$3$$inlined$onDispose$1.$layoutImpl$inlined = sceneTransitionLayoutImpl;
        animateSharedAsStateKt$animateSharedValueAsState$lambda$4$lambda$3$$inlined$onDispose$1.$element$inlined = elementKey;
        animateSharedAsStateKt$animateSharedValueAsState$lambda$4$lambda$3$$inlined$onDispose$1.$key$inlined = valueKey;
        animateSharedAsStateKt$animateSharedValueAsState$lambda$4$lambda$3$$inlined$onDispose$1.$valueMap$inlined = map;
        animateSharedAsStateKt$animateSharedValueAsState$lambda$4$lambda$3$$inlined$onDispose$1.$sharedValue$inlined = sharedValue;
        animateSharedAsStateKt$animateSharedValueAsState$lambda$4$lambda$3$$inlined$onDispose$1.$targetValues$inlined = targetValues;
        animateSharedAsStateKt$animateSharedValueAsState$lambda$4$lambda$3$$inlined$onDispose$1.$content$inlined = sharedTargetValue;
        VarHandle.storeStoreFence();
        return animateSharedAsStateKt$animateSharedValueAsState$lambda$4$lambda$3$$inlined$onDispose$1;
    }
}
