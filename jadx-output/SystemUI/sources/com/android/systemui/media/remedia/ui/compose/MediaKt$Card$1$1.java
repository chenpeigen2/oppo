package com.android.systemui.media.remedia.ui.compose;

import com.android.compose.animation.scene.MutableSceneTransitionLayoutState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class MediaKt$Card$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ MediaPresentationStyle $cardStyle;
    final /* synthetic */ MutableSceneTransitionLayoutState $stlState;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaKt$Card$1$1(MutableSceneTransitionLayoutState mutableSceneTransitionLayoutState, MediaPresentationStyle mediaPresentationStyle, Continuation continuation) {
        super(2, continuation);
        this.$stlState = mutableSceneTransitionLayoutState;
        this.$cardStyle = mediaPresentationStyle;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        MediaKt$Card$1$1 mediaKt$Card$1$1 = new MediaKt$Card$1$1(this.$stlState, this.$cardStyle, continuation);
        mediaKt$Card$1$1.L$0 = obj;
        return mediaKt$Card$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MediaKt$Card$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
        MutableSceneTransitionLayoutState.setTargetScene$default(this.$stlState, MediaKt.toScene(this.$cardStyle), coroutineScope, 4);
        return Unit.INSTANCE;
    }
}
