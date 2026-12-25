package com.android.systemui.media.remedia.data.repository;

import android.media.session.MediaSession;
import com.android.systemui.media.controls.shared.model.MediaData;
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
final class MediaRepositoryImpl$addToSortedMediaLocked$3$1$controller$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ MediaData $this_with;
    int label;
    final /* synthetic */ MediaRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaRepositoryImpl$addToSortedMediaLocked$3$1$controller$1(MediaData mediaData, MediaRepositoryImpl mediaRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.$this_with = mediaData;
        this.this$0 = mediaRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MediaRepositoryImpl$addToSortedMediaLocked$3$1$controller$1(this.$this_with, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MediaRepositoryImpl$addToSortedMediaLocked$3$1$controller$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        MediaSession.Token token = this.$this_with.getToken();
        if (token == null) {
            return null;
        }
        MediaRepositoryImpl mediaRepositoryImpl = this.this$0;
        return mediaRepositoryImpl.mediaControllerFactory.create(mediaRepositoryImpl.applicationContext, token);
    }
}
