package com.android.compose.animation.scene;

import com.android.compose.animation.scene.content.state.TransitionState;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SceneTransitionsBuilderImpl implements SceneTransitionsBuilder {
    private DefaultTransitionSpec defaultTransitionSpec;
    private InterruptionHandler interruptionHandler = DefaultInterruptionHandler.INSTANCE;
    private final List<TransitionSpecImpl> transitionSpecs = new ArrayList();

    public static TransformationSpecImpl transformationSpec(TransitionState.Transition transition, Function1 function1) {
        TransitionBuilderImpl transitionBuilderImpl = new TransitionBuilderImpl(transition);
        function1.invoke(transitionBuilderImpl);
        return new TransformationSpecImpl(transitionBuilderImpl.getSpec(), transitionBuilderImpl.getDistance(), transitionBuilderImpl.getIntrinsicDirection(), transitionBuilderImpl.getTransformationMatchers(), false);
    }

    @Override // com.android.compose.animation.scene.SceneTransitionsBuilder
    /* renamed from: default */
    public void mo4906default(Function1 function1, Function1 function12) {
        SceneTransitionsBuilderImpl$$ExternalSyntheticLambda0 sceneTransitionsBuilderImpl$$ExternalSyntheticLambda0;
        if (this.defaultTransitionSpec != null) {
            Path$$ExternalSyntheticBUOutline0.m$1("SceneTransitionsBuilder.default {} can only be defined once");
            return;
        }
        if (function1 != null) {
            sceneTransitionsBuilderImpl$$ExternalSyntheticLambda0 = new SceneTransitionsBuilderImpl$$ExternalSyntheticLambda0(0);
            sceneTransitionsBuilderImpl$$ExternalSyntheticLambda0.f$0 = this;
            sceneTransitionsBuilderImpl$$ExternalSyntheticLambda0.f$1 = function1;
            VarHandle.storeStoreFence();
        } else {
            sceneTransitionsBuilderImpl$$ExternalSyntheticLambda0 = null;
        }
        SceneTransitionsBuilderImpl$$ExternalSyntheticLambda0 sceneTransitionsBuilderImpl$$ExternalSyntheticLambda02 = new SceneTransitionsBuilderImpl$$ExternalSyntheticLambda0(1);
        sceneTransitionsBuilderImpl$$ExternalSyntheticLambda02.f$0 = this;
        sceneTransitionsBuilderImpl$$ExternalSyntheticLambda02.f$1 = function12;
        VarHandle.storeStoreFence();
        this.defaultTransitionSpec = new DefaultTransitionSpec(sceneTransitionsBuilderImpl$$ExternalSyntheticLambda0, sceneTransitionsBuilderImpl$$ExternalSyntheticLambda02);
    }

    @Override // com.android.compose.animation.scene.SceneTransitionsBuilder
    public void from(ContentKey contentKey, ContentKey contentKey2, TransitionKey transitionKey, Integer num, String str, Function1 function1, Function1 function12, Function1 function13) {
        transition(contentKey, contentKey2, transitionKey, num, str, function1, function12, function13);
    }

    public final DefaultTransitionSpec getDefaultTransitionSpec() {
        return this.defaultTransitionSpec;
    }

    @Override // com.android.compose.animation.scene.SceneTransitionsBuilder
    public InterruptionHandler getInterruptionHandler() {
        return this.interruptionHandler;
    }

    public final List<TransitionSpecImpl> getTransitionSpecs() {
        return this.transitionSpecs;
    }

    public final void setDefaultTransitionSpec(DefaultTransitionSpec defaultTransitionSpec) {
        this.defaultTransitionSpec = defaultTransitionSpec;
    }

    @Override // com.android.compose.animation.scene.SceneTransitionsBuilder
    public void setInterruptionHandler(InterruptionHandler interruptionHandler) {
        this.interruptionHandler = interruptionHandler;
    }

    @Override // com.android.compose.animation.scene.SceneTransitionsBuilder
    public void to(ContentKey contentKey, TransitionKey transitionKey, Integer num, String str, Function1 function1, Function1 function12, Function1 function13) {
        transition(null, contentKey, transitionKey, num, str, function1, function12, function13);
    }

    public final void transition(ContentKey contentKey, ContentKey contentKey2, TransitionKey transitionKey, Integer num, String str, Function1 function1, Function1 function12, Function1 function13) {
        SceneTransitionsBuilderImpl$$ExternalSyntheticLambda0 sceneTransitionsBuilderImpl$$ExternalSyntheticLambda0;
        SceneTransitionsBuilderImpl$$ExternalSyntheticLambda0 sceneTransitionsBuilderImpl$$ExternalSyntheticLambda02 = null;
        if (function1 != null) {
            SceneTransitionsBuilderImpl$$ExternalSyntheticLambda0 sceneTransitionsBuilderImpl$$ExternalSyntheticLambda03 = new SceneTransitionsBuilderImpl$$ExternalSyntheticLambda0(2);
            sceneTransitionsBuilderImpl$$ExternalSyntheticLambda03.f$0 = this;
            sceneTransitionsBuilderImpl$$ExternalSyntheticLambda03.f$1 = function1;
            VarHandle.storeStoreFence();
            sceneTransitionsBuilderImpl$$ExternalSyntheticLambda0 = sceneTransitionsBuilderImpl$$ExternalSyntheticLambda03;
        } else {
            sceneTransitionsBuilderImpl$$ExternalSyntheticLambda0 = null;
        }
        if (function12 != null) {
            sceneTransitionsBuilderImpl$$ExternalSyntheticLambda02 = new SceneTransitionsBuilderImpl$$ExternalSyntheticLambda0(3);
            sceneTransitionsBuilderImpl$$ExternalSyntheticLambda02.f$0 = this;
            sceneTransitionsBuilderImpl$$ExternalSyntheticLambda02.f$1 = function12;
            VarHandle.storeStoreFence();
        }
        SceneTransitionsBuilderImpl$$ExternalSyntheticLambda0 sceneTransitionsBuilderImpl$$ExternalSyntheticLambda04 = new SceneTransitionsBuilderImpl$$ExternalSyntheticLambda0(4);
        sceneTransitionsBuilderImpl$$ExternalSyntheticLambda04.f$0 = this;
        sceneTransitionsBuilderImpl$$ExternalSyntheticLambda04.f$1 = function13;
        VarHandle.storeStoreFence();
        this.transitionSpecs.add(new TransitionSpecImpl(transitionKey, contentKey, contentKey2, num, str, sceneTransitionsBuilderImpl$$ExternalSyntheticLambda0, sceneTransitionsBuilderImpl$$ExternalSyntheticLambda02, sceneTransitionsBuilderImpl$$ExternalSyntheticLambda04));
    }
}
