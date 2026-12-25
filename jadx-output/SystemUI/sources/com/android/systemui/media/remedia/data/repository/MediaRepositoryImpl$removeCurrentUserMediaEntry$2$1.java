package com.android.systemui.media.remedia.data.repository;

import com.android.systemui.media.controls.shared.model.MediaData;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class MediaRepositoryImpl$removeCurrentUserMediaEntry$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ MediaData $data;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ MediaRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaRepositoryImpl$removeCurrentUserMediaEntry$2$1(MediaData mediaData, MediaRepositoryImpl mediaRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = mediaRepositoryImpl;
        this.$data = mediaData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MediaRepositoryImpl$removeCurrentUserMediaEntry$2$1(this.$data, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MediaRepositoryImpl$removeCurrentUserMediaEntry$2$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MediaRepositoryImpl mediaRepositoryImpl;
        Mutex mutex;
        MediaData mediaData;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Mutex mutex2 = this.this$0.mediaMutex;
            mediaRepositoryImpl = this.this$0;
            MediaData mediaData2 = this.$data;
            this.L$0 = mutex2;
            this.L$1 = mediaRepositoryImpl;
            this.L$2 = mediaData2;
            this.I$0 = 0;
            this.label = 1;
            if (mutex2.lock(null, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutex = mutex2;
            mediaData = mediaData2;
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mediaData = (MediaData) this.L$2;
            mediaRepositoryImpl = (MediaRepositoryImpl) this.L$1;
            mutex = (Mutex) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        try {
            MediaRepositoryImpl.access$removeFromSortedMediaLocked(mediaRepositoryImpl, mediaData);
            mutex.unlock(null);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            mutex.unlock(null);
            throw th;
        }
    }
}
