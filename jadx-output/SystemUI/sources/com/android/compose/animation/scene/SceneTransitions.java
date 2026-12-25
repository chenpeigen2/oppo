package com.android.compose.animation.scene;

import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SceneTransitions {
    public static final Companion Companion = new Companion();
    private static final SceneTransitions Empty = new SceneTransitions(null, CollectionsKt__CollectionsKt.emptyList(), DefaultInterruptionHandler.INSTANCE);
    private final DefaultTransitionSpec defaultTransitionSpec;
    private final InterruptionHandler interruptionHandler;
    private final Map<ContentKey, Map<ContentKey, Map<TransitionKey, TransitionSpecImpl>>> transitionCache = new LinkedHashMap();
    private final List<TransitionSpecImpl> transitionSpecs;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final SceneTransitions getEmpty() {
            return SceneTransitions.Empty;
        }
    }

    public SceneTransitions(DefaultTransitionSpec defaultTransitionSpec, List<TransitionSpecImpl> list, InterruptionHandler interruptionHandler) {
        this.defaultTransitionSpec = defaultTransitionSpec;
        this.transitionSpecs = list;
        this.interruptionHandler = interruptionHandler;
    }

    public final TransitionSpecImpl findSpec(ContentKey contentKey, ContentKey contentKey2, TransitionKey transitionKey) {
        Function1 emptyProvider$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout;
        SceneTransitions$$ExternalSyntheticLambda0 sceneTransitions$$ExternalSyntheticLambda0 = new SceneTransitions$$ExternalSyntheticLambda0(0);
        sceneTransitions$$ExternalSyntheticLambda0.f$0 = contentKey;
        sceneTransitions$$ExternalSyntheticLambda0.f$1 = contentKey2;
        VarHandle.storeStoreFence();
        TransitionSpecImpl transitionSpecImplTransition = transition(contentKey, contentKey2, transitionKey, sceneTransitions$$ExternalSyntheticLambda0);
        if (transitionSpecImplTransition != null) {
            return transitionSpecImplTransition;
        }
        SceneTransitions$$ExternalSyntheticLambda0 sceneTransitions$$ExternalSyntheticLambda02 = new SceneTransitions$$ExternalSyntheticLambda0(1);
        sceneTransitions$$ExternalSyntheticLambda02.f$0 = contentKey2;
        sceneTransitions$$ExternalSyntheticLambda02.f$1 = contentKey;
        VarHandle.storeStoreFence();
        TransitionSpecImpl transitionSpecImplTransition2 = transition(contentKey, contentKey2, transitionKey, sceneTransitions$$ExternalSyntheticLambda02);
        if (transitionSpecImplTransition2 != null) {
            return transitionSpecImplTransition2.reversed();
        }
        SceneTransitions$$ExternalSyntheticLambda0 sceneTransitions$$ExternalSyntheticLambda03 = new SceneTransitions$$ExternalSyntheticLambda0(2);
        sceneTransitions$$ExternalSyntheticLambda03.f$0 = contentKey;
        sceneTransitions$$ExternalSyntheticLambda03.f$1 = contentKey2;
        VarHandle.storeStoreFence();
        TransitionSpecImpl transitionSpecImplTransition3 = transition(contentKey, contentKey2, transitionKey, sceneTransitions$$ExternalSyntheticLambda03);
        if (transitionSpecImplTransition3 != null) {
            return transitionSpecImplTransition3;
        }
        SceneTransitions$$ExternalSyntheticLambda0 sceneTransitions$$ExternalSyntheticLambda04 = new SceneTransitions$$ExternalSyntheticLambda0(3);
        sceneTransitions$$ExternalSyntheticLambda04.f$0 = contentKey2;
        sceneTransitions$$ExternalSyntheticLambda04.f$1 = contentKey;
        VarHandle.storeStoreFence();
        TransitionSpecImpl transitionSpecImplTransition4 = transition(contentKey, contentKey2, transitionKey, sceneTransitions$$ExternalSyntheticLambda04);
        if (transitionSpecImplTransition4 != null) {
            return transitionSpecImplTransition4.reversed();
        }
        if (transitionKey != null) {
            return findSpec(contentKey, contentKey2, null);
        }
        Function1 previewTransformationSpec = null;
        DefaultTransitionSpec defaultTransitionSpec = this.defaultTransitionSpec;
        if (defaultTransitionSpec != null) {
            previewTransformationSpec = defaultTransitionSpec.getPreviewTransformationSpec();
        }
        Function1 function1 = previewTransformationSpec;
        DefaultTransitionSpec defaultTransitionSpec2 = this.defaultTransitionSpec;
        if (defaultTransitionSpec2 == null || (emptyProvider$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout = defaultTransitionSpec2.getTransformationSpec()) == null) {
            emptyProvider$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout = TransformationSpec.Companion.getEmptyProvider$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout();
        }
        return new TransitionSpecImpl(null, contentKey, contentKey2, null, null, function1, null, emptyProvider$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout);
    }

    public final DefaultTransitionSpec getDefaultTransitionSpec$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
        return this.defaultTransitionSpec;
    }

    public final InterruptionHandler getInterruptionHandler$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
        return this.interruptionHandler;
    }

    public final List<TransitionSpecImpl> getTransitionSpecs$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
        return this.transitionSpecs;
    }

    public final TransitionSpecImpl transition(ContentKey contentKey, ContentKey contentKey2, TransitionKey transitionKey, Function1 function1) {
        List<TransitionSpecImpl> list = this.transitionSpecs;
        int size = list.size();
        TransitionSpecImpl transitionSpecImpl = null;
        for (int i = 0; i < size; i++) {
            TransitionSpecImpl transitionSpecImpl2 = list.get(i);
            if (Intrinsics.areEqual(transitionSpecImpl2.getKey(), transitionKey) && ((Boolean) function1.invoke(transitionSpecImpl2)).booleanValue()) {
                if (transitionSpecImpl != null) {
                    throw new IllegalStateException(("Found multiple transition specs for transition " + contentKey + " => " + contentKey2).toString());
                }
                transitionSpecImpl = transitionSpecImpl2;
            }
        }
        return transitionSpecImpl;
    }

    public final TransitionSpecImpl transitionSpec$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(ContentKey contentKey, ContentKey contentKey2, TransitionKey transitionKey) {
        Map<ContentKey, Map<ContentKey, Map<TransitionKey, TransitionSpecImpl>>> map = this.transitionCache;
        Map<ContentKey, Map<TransitionKey, TransitionSpecImpl>> linkedHashMap = map.get(contentKey);
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap<>();
            map.put(contentKey, linkedHashMap);
        }
        Map<ContentKey, Map<TransitionKey, TransitionSpecImpl>> map2 = linkedHashMap;
        Map<TransitionKey, TransitionSpecImpl> linkedHashMap2 = map2.get(contentKey2);
        if (linkedHashMap2 == null) {
            linkedHashMap2 = new LinkedHashMap<>();
            map2.put(contentKey2, linkedHashMap2);
        }
        Map<TransitionKey, TransitionSpecImpl> map3 = linkedHashMap2;
        TransitionSpecImpl transitionSpecImplFindSpec = map3.get(transitionKey);
        if (transitionSpecImplFindSpec == null) {
            transitionSpecImplFindSpec = findSpec(contentKey, contentKey2, transitionKey);
            map3.put(transitionKey, transitionSpecImplFindSpec);
        }
        return transitionSpecImplFindSpec;
    }
}
