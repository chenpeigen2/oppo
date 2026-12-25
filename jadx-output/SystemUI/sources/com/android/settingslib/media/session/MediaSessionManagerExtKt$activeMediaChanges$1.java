package com.android.settingslib.media.session;

import android.media.session.MediaSessionManager;
import android.os.UserHandle;
import androidx.concurrent.futures.DirectExecutor;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class MediaSessionManagerExtKt$activeMediaChanges$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ MediaSessionManager $this_activeMediaChanges;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaSessionManagerExtKt$activeMediaChanges$1(MediaSessionManager mediaSessionManager, Continuation continuation) {
        super(2, continuation);
        this.$this_activeMediaChanges = mediaSessionManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        MediaSessionManagerExtKt$activeMediaChanges$1 mediaSessionManagerExtKt$activeMediaChanges$1 = new MediaSessionManagerExtKt$activeMediaChanges$1(this.$this_activeMediaChanges, continuation);
        mediaSessionManagerExtKt$activeMediaChanges$1.L$0 = obj;
        return mediaSessionManagerExtKt$activeMediaChanges$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MediaSessionManagerExtKt$activeMediaChanges$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ProducerScope producerScope = (ProducerScope) this.L$0;
            MediaSessionManagerExtKt$activeMediaChanges$1$$ExternalSyntheticLambda0 mediaSessionManagerExtKt$activeMediaChanges$1$$ExternalSyntheticLambda0 = new MediaSessionManagerExtKt$activeMediaChanges$1$$ExternalSyntheticLambda0();
            mediaSessionManagerExtKt$activeMediaChanges$1$$ExternalSyntheticLambda0.f$0 = producerScope;
            VarHandle.storeStoreFence();
            this.$this_activeMediaChanges.addOnActiveSessionsChangedListener(null, UserHandle.of(UserHandle.myUserId()), DirectExecutor.INSTANCE, mediaSessionManagerExtKt$activeMediaChanges$1$$ExternalSyntheticLambda0);
            MediaSessionManager mediaSessionManager = this.$this_activeMediaChanges;
            MediaSessionManagerExtKt$activeMediaChanges$1$$ExternalSyntheticLambda1 mediaSessionManagerExtKt$activeMediaChanges$1$$ExternalSyntheticLambda1 = new MediaSessionManagerExtKt$activeMediaChanges$1$$ExternalSyntheticLambda1(0);
            mediaSessionManagerExtKt$activeMediaChanges$1$$ExternalSyntheticLambda1.f$0 = mediaSessionManager;
            mediaSessionManagerExtKt$activeMediaChanges$1$$ExternalSyntheticLambda1.f$1 = mediaSessionManagerExtKt$activeMediaChanges$1$$ExternalSyntheticLambda0;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, mediaSessionManagerExtKt$activeMediaChanges$1$$ExternalSyntheticLambda1, this) == coroutine_suspended) {
                return coroutine_suspended;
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
