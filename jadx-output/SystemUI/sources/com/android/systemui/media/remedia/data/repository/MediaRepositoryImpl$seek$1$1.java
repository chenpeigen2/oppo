package com.android.systemui.media.remedia.data.repository;

import com.android.internal.logging.InstanceId;
import com.android.systemui.media.remedia.data.model.MediaDataModel;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class MediaRepositoryImpl$seek$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ InstanceId $sessionKey;
    final /* synthetic */ long $to;
    int I$0;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ MediaRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaRepositoryImpl$seek$1$1(MediaRepositoryImpl mediaRepositoryImpl, InstanceId instanceId, long j, Continuation continuation) {
        super(2, continuation);
        this.this$0 = mediaRepositoryImpl;
        this.$sessionKey = instanceId;
        this.$to = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MediaRepositoryImpl$seek$1$1(this.this$0, this.$sessionKey, this.$to, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MediaRepositoryImpl$seek$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MediaRepositoryImpl mediaRepositoryImpl;
        Mutex mutex;
        InstanceId instanceId;
        long j;
        Object next;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Mutex mutex2 = this.this$0.mediaMutex;
            mediaRepositoryImpl = this.this$0;
            InstanceId instanceId2 = this.$sessionKey;
            long j2 = this.$to;
            this.L$0 = mutex2;
            this.L$1 = mediaRepositoryImpl;
            this.L$2 = instanceId2;
            this.J$0 = j2;
            this.I$0 = 0;
            this.label = 1;
            if (mutex2.lock(null, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutex = mutex2;
            instanceId = instanceId2;
            j = j2;
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = this.J$0;
            instanceId = (InstanceId) this.L$2;
            mediaRepositoryImpl = (MediaRepositoryImpl) this.L$1;
            mutex = (Mutex) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        try {
            Iterator<E> it = mediaRepositoryImpl.getCurrentMedia().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.areEqual(((MediaDataModel) next).getInstanceId(), instanceId)) {
                    break;
                }
            }
            MediaDataModel mediaDataModel = (MediaDataModel) next;
            if (mediaDataModel != null) {
                MediaRepositoryImpl$seek$1$1$$ExternalSyntheticLambda0 mediaRepositoryImpl$seek$1$1$$ExternalSyntheticLambda0 = new MediaRepositoryImpl$seek$1$1$$ExternalSyntheticLambda0();
                mediaRepositoryImpl$seek$1$1$$ExternalSyntheticLambda0.f$0 = j;
                VarHandle.storeStoreFence();
                mediaRepositoryImpl.updateMediaModelInStateLocked(mediaDataModel, mediaRepositoryImpl$seek$1$1$$ExternalSyntheticLambda0);
            }
            mutex.unlock(null);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            mutex.unlock(null);
            throw th;
        }
    }
}
