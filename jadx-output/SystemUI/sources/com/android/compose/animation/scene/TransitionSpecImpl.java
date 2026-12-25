package com.android.compose.animation.scene;

import androidx.compose.animation.core.AnimationSpec;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.compose.animation.scene.transformation.Transformation;
import com.android.compose.animation.scene.transformation.TransformationMatcher;
import com.android.compose.animation.scene.transformation.TransformationRange;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class TransitionSpecImpl implements TransitionSpec {
    private final Integer cuj;
    private final String cujTag;
    private final ContentKey from;
    private final TransitionKey key;
    private final Function1 previewTransformationSpec;
    private final Function1 reversePreviewTransformationSpec;
    private final ContentKey to;
    private final Function1 transformationSpec;

    public static TransformationSpecImpl $r8$lambda$7dbEQyQREBflDqbERdmvAYylMUA(TransitionSpecImpl transitionSpecImpl, TransitionState.Transition transition) {
        TransformationSpecImpl transformationSpecImpl = (TransformationSpecImpl) transitionSpecImpl.transformationSpec.invoke(transition);
        AnimationSpec progressSpec = transformationSpecImpl.getProgressSpec();
        UserActionDistance distance = transformationSpecImpl.getDistance();
        SwipeDirection intrinsicDirection = transformationSpecImpl.getIntrinsicDirection();
        SwipeDirection swipeDirectionReversed = intrinsicDirection != null ? intrinsicDirection.reversed() : null;
        List<TransformationMatcher> transformationMatchers = transformationSpecImpl.getTransformationMatchers();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(transformationMatchers, 10));
        for (TransformationMatcher transformationMatcher : transformationMatchers) {
            ElementMatcher matcher = transformationMatcher.getMatcher();
            Transformation.Factory factory = transformationMatcher.getFactory();
            TransformationRange range = transformationMatcher.getRange();
            arrayList.add(new TransformationMatcher(matcher, factory, range != null ? range.reversed$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() : null));
        }
        return new TransformationSpecImpl(progressSpec, distance, swipeDirectionReversed, arrayList, !transformationSpecImpl.isReversed);
    }

    public TransitionSpecImpl(TransitionKey transitionKey, ContentKey contentKey, ContentKey contentKey2, Integer num, String str, Function1 function1, Function1 function12, Function1 function13) {
        this.key = transitionKey;
        this.from = contentKey;
        this.to = contentKey2;
        this.cuj = num;
        this.cujTag = str;
        this.previewTransformationSpec = function1;
        this.reversePreviewTransformationSpec = function12;
        this.transformationSpec = function13;
    }

    @Override // com.android.compose.animation.scene.TransitionSpec
    public Integer getCuj() {
        return this.cuj;
    }

    @Override // com.android.compose.animation.scene.TransitionSpec
    public String getCujTag() {
        return this.cujTag;
    }

    @Override // com.android.compose.animation.scene.TransitionSpec
    public ContentKey getFrom() {
        return this.from;
    }

    @Override // com.android.compose.animation.scene.TransitionSpec
    public TransitionKey getKey() {
        return this.key;
    }

    @Override // com.android.compose.animation.scene.TransitionSpec
    public ContentKey getTo() {
        return this.to;
    }

    @Override // com.android.compose.animation.scene.TransitionSpec
    public TransformationSpecImpl previewTransformationSpec(TransitionState.Transition transition) {
        Function1 function1 = this.previewTransformationSpec;
        if (function1 != null) {
            return (TransformationSpecImpl) function1.invoke(transition);
        }
        return null;
    }

    @Override // com.android.compose.animation.scene.TransitionSpec
    public TransitionSpecImpl reversed() {
        TransitionKey key = getKey();
        ContentKey to = getTo();
        ContentKey from = getFrom();
        Integer cuj = getCuj();
        String cujTag = getCujTag();
        Function1 function1 = this.reversePreviewTransformationSpec;
        Function1 function12 = this.previewTransformationSpec;
        TransitionSpecImpl$$ExternalSyntheticLambda0 transitionSpecImpl$$ExternalSyntheticLambda0 = new TransitionSpecImpl$$ExternalSyntheticLambda0();
        transitionSpecImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        return new TransitionSpecImpl(key, to, from, cuj, cujTag, function1, function12, transitionSpecImpl$$ExternalSyntheticLambda0);
    }

    @Override // com.android.compose.animation.scene.TransitionSpec
    public TransformationSpecImpl transformationSpec(TransitionState.Transition transition) {
        return (TransformationSpecImpl) this.transformationSpec.invoke(transition);
    }
}
