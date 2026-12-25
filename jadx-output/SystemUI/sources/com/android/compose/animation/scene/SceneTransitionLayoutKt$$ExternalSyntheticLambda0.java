package com.android.compose.animation.scene;

import androidx.compose.animation.core.DecayAnimationSpec;
import androidx.compose.ui.layout.LookaheadScope;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SceneTransitionLayoutKt$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ MutableSceneTransitionLayoutStateImpl f$0;
    public /* synthetic */ SceneTransitionLayoutImpl f$1;
    public /* synthetic */ DecayAnimationSpec f$10;
    public /* synthetic */ Map f$2;
    public /* synthetic */ List f$3;
    public /* synthetic */ LookaheadScope f$4;
    public /* synthetic */ Density f$5;
    public /* synthetic */ LayoutDirection f$6;
    public /* synthetic */ SwipeSourceDetector f$7;
    public /* synthetic */ SwipeDetector f$8;
    public /* synthetic */ float f$9;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        MutableSceneTransitionLayoutStateImpl mutableSceneTransitionLayoutStateImpl = this.f$0;
        SceneTransitionLayoutImpl sceneTransitionLayoutImpl = this.f$1;
        Map map = this.f$2;
        List list = this.f$3;
        LookaheadScope lookaheadScope = this.f$4;
        Density density = this.f$5;
        LayoutDirection layoutDirection = this.f$6;
        SwipeSourceDetector swipeSourceDetector = this.f$7;
        SwipeDetector swipeDetector = this.f$8;
        float f = this.f$9;
        DecayAnimationSpec decayAnimationSpec = this.f$10;
        if (!Intrinsics.areEqual(mutableSceneTransitionLayoutStateImpl, sceneTransitionLayoutImpl.getState$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout())) {
            Path$$ExternalSyntheticBUOutline0.m$1("This SceneTransitionLayout was bound to a different SceneTransitionLayoutState that was used when creating it, which is not supported");
            return null;
        }
        if (!Intrinsics.areEqual(sceneTransitionLayoutImpl.getElements$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(), map)) {
            Path$$ExternalSyntheticBUOutline0.m$1("This SceneTransitionLayout was bound to a different elements map that was used when creating it, which is not supported");
            return null;
        }
        if (!Intrinsics.areEqual(sceneTransitionLayoutImpl.getAncestors$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(), list)) {
            Path$$ExternalSyntheticBUOutline0.m$1("This SceneTransitionLayout was bound to a different ancestors that was used when creating it, which is not supported");
            return null;
        }
        if (lookaheadScope != null && !Intrinsics.areEqual(sceneTransitionLayoutImpl.getLookaheadScope$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(), lookaheadScope)) {
            Path$$ExternalSyntheticBUOutline0.m$1("This SceneTransitionLayout was bound to a different lookaheadScope that was used when creating it, which is not supported");
            return null;
        }
        sceneTransitionLayoutImpl.setDensity$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(density);
        sceneTransitionLayoutImpl.setLayoutDirection$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(layoutDirection);
        sceneTransitionLayoutImpl.setSwipeSourceDetector$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(swipeSourceDetector);
        sceneTransitionLayoutImpl.setSwipeDetector$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(swipeDetector);
        sceneTransitionLayoutImpl.setTransitionInterceptionThreshold$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(f);
        sceneTransitionLayoutImpl.setDecayAnimationSpec$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(decayAnimationSpec);
        return Unit.INSTANCE;
    }
}
