package com.android.compose.animation.scene;

import androidx.compose.material3.MotionScheme;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SceneTransitionLayoutStateKt$$ExternalSyntheticLambda8 implements Function0 {
    public /* synthetic */ SceneTransitionLayoutStateKt$rememberMutableSceneTransitionLayoutState$uiDelegate$1$1 f$0;
    public /* synthetic */ SceneTransitions f$1;
    public /* synthetic */ Function1 f$10;
    public /* synthetic */ boolean f$11;
    public /* synthetic */ MotionScheme f$2;
    public /* synthetic */ MutableSceneTransitionLayoutStateImpl f$3;
    public /* synthetic */ Function1 f$4;
    public /* synthetic */ Function1 f$5;
    public /* synthetic */ Function1 f$6;
    public /* synthetic */ Function2 f$7;
    public /* synthetic */ Function1 f$8;
    public /* synthetic */ Function1 f$9;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SceneTransitionLayoutStateKt$rememberMutableSceneTransitionLayoutState$uiDelegate$1$1 sceneTransitionLayoutStateKt$rememberMutableSceneTransitionLayoutState$uiDelegate$1$1 = this.f$0;
        SceneTransitions sceneTransitions = this.f$1;
        MotionScheme motionScheme = this.f$2;
        MutableSceneTransitionLayoutStateImpl mutableSceneTransitionLayoutStateImpl = this.f$3;
        Function1 function1 = this.f$4;
        Function1 function12 = this.f$5;
        Function1 function13 = this.f$6;
        Function2 function2 = this.f$7;
        Function1 function14 = this.f$8;
        Function1 function15 = this.f$9;
        Function1 function16 = this.f$10;
        boolean z = this.f$11;
        sceneTransitionLayoutStateKt$rememberMutableSceneTransitionLayoutState$uiDelegate$1$1.setTransitions(sceneTransitions);
        sceneTransitionLayoutStateKt$rememberMutableSceneTransitionLayoutState$uiDelegate$1$1.setMotionScheme(motionScheme);
        mutableSceneTransitionLayoutStateImpl.setCanChangeScene$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(function1);
        mutableSceneTransitionLayoutStateImpl.setCanShowOverlay$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(function12);
        mutableSceneTransitionLayoutStateImpl.setCanHideOverlay$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(function13);
        mutableSceneTransitionLayoutStateImpl.setCanReplaceOverlay$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(function2);
        mutableSceneTransitionLayoutStateImpl.setOnTransitionStart$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(function14);
        mutableSceneTransitionLayoutStateImpl.setOnTransitionEnd$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(function15);
        mutableSceneTransitionLayoutStateImpl.setOnSnap$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(function16);
        mutableSceneTransitionLayoutStateImpl.setDeferTransitionProgress$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(z);
        return Unit.INSTANCE;
    }
}
