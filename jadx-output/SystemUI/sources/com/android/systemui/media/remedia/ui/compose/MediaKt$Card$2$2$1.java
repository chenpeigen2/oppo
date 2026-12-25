package com.android.systemui.media.remedia.ui.compose;

import com.android.compose.animation.scene.MutableSceneTransitionLayoutState;
import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.media.remedia.ui.compose.Media;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class MediaKt$Card$2$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ MediaPresentationStyle $cardStyle;
    final /* synthetic */ MediaPresentationStyle $carouselStyle;
    final /* synthetic */ Function0 $expansion;
    final /* synthetic */ MutableSceneTransitionLayoutState $stlState;
    private /* synthetic */ Object L$0;
    int label;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.remedia.ui.compose.MediaKt$Card$2$2$1$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ MediaPresentationStyle $cardStyle;
        final /* synthetic */ MediaPresentationStyle $carouselStyle;
        final /* synthetic */ Function0 $expansion;
        final /* synthetic */ MutableSceneTransitionLayoutState $stlState;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(MediaPresentationStyle mediaPresentationStyle, MediaPresentationStyle mediaPresentationStyle2, MutableSceneTransitionLayoutState mutableSceneTransitionLayoutState, Function0 function0, Continuation continuation) {
            super(2, continuation);
            this.$cardStyle = mediaPresentationStyle;
            this.$carouselStyle = mediaPresentationStyle2;
            this.$stlState = mutableSceneTransitionLayoutState;
            this.$expansion = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$cardStyle, this.$carouselStyle, this.$stlState, this.$expansion, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$cardStyle != MediaPresentationStyle.Thumbnail && this.$carouselStyle == MediaPresentationStyle.Compressed) {
                    MutableSceneTransitionLayoutState mutableSceneTransitionLayoutState = this.$stlState;
                    Function0 function0 = this.$expansion;
                    Media.Scenes scenes = Media.Scenes.INSTANCE;
                    SceneKey compressed = scenes.getCompressed();
                    SceneKey sceneKey = scenes.getDefault();
                    this.label = 1;
                    if (MediaTransitionAnimationKt.synchronizeMediaState(mutableSceneTransitionLayoutState, function0, compressed, sceneKey, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaKt$Card$2$2$1(MediaPresentationStyle mediaPresentationStyle, MediaPresentationStyle mediaPresentationStyle2, MutableSceneTransitionLayoutState mutableSceneTransitionLayoutState, Function0 function0, Continuation continuation) {
        super(2, continuation);
        this.$cardStyle = mediaPresentationStyle;
        this.$carouselStyle = mediaPresentationStyle2;
        this.$stlState = mutableSceneTransitionLayoutState;
        this.$expansion = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        MediaKt$Card$2$2$1 mediaKt$Card$2$2$1 = new MediaKt$Card$2$2$1(this.$cardStyle, this.$carouselStyle, this.$stlState, this.$expansion, continuation);
        mediaKt$Card$2$2$1.L$0 = obj;
        return mediaKt$Card$2$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MediaKt$Card$2$2$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(this.$cardStyle, this.$carouselStyle, this.$stlState, this.$expansion, null), 3);
        return Unit.INSTANCE;
    }
}
