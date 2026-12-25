package com.android.systemui.media.remedia.data.repository;

import android.media.MediaMetadata;
import android.media.session.MediaController;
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
final class MediaRepositoryImpl$setupControllerLocked$callback$1$onMetadataChanged$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ MediaController $controller;
    final /* synthetic */ InstanceId $instanceId;
    final /* synthetic */ MediaMetadata $metadata;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ MediaRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaRepositoryImpl$setupControllerLocked$callback$1$onMetadataChanged$1(MediaRepositoryImpl mediaRepositoryImpl, MediaMetadata mediaMetadata, InstanceId instanceId, MediaController mediaController, Continuation continuation) {
        super(2, continuation);
        this.this$0 = mediaRepositoryImpl;
        this.$metadata = mediaMetadata;
        this.$instanceId = instanceId;
        this.$controller = mediaController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MediaRepositoryImpl$setupControllerLocked$callback$1$onMetadataChanged$1(this.this$0, this.$metadata, this.$instanceId, this.$controller, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MediaRepositoryImpl$setupControllerLocked$callback$1$onMetadataChanged$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MediaMetadata mediaMetadata;
        Mutex mutex;
        MediaRepositoryImpl mediaRepositoryImpl;
        InstanceId instanceId;
        MediaController mediaController;
        long j;
        Object next;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Mutex mutex2 = this.this$0.mediaMutex;
            mediaMetadata = this.$metadata;
            MediaRepositoryImpl mediaRepositoryImpl2 = this.this$0;
            InstanceId instanceId2 = this.$instanceId;
            MediaController mediaController2 = this.$controller;
            this.L$0 = mutex2;
            this.L$1 = mediaMetadata;
            this.L$2 = mediaRepositoryImpl2;
            this.L$3 = instanceId2;
            this.L$4 = mediaController2;
            this.I$0 = 0;
            this.label = 1;
            if (mutex2.lock(null, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutex = mutex2;
            mediaRepositoryImpl = mediaRepositoryImpl2;
            instanceId = instanceId2;
            mediaController = mediaController2;
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mediaController = (MediaController) this.L$4;
            instanceId = (InstanceId) this.L$3;
            mediaRepositoryImpl = (MediaRepositoryImpl) this.L$2;
            mediaMetadata = (MediaMetadata) this.L$1;
            mutex = (Mutex) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        if (mediaMetadata != null) {
            try {
                j = mediaMetadata.getLong("android.media.metadata.DURATION");
            } catch (Throwable th) {
                mutex.unlock(null);
                throw th;
            }
        } else {
            j = 0;
        }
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
            MediaRepositoryImpl$setupControllerLocked$callback$1$onMetadataChanged$1$$ExternalSyntheticLambda0 mediaRepositoryImpl$setupControllerLocked$callback$1$onMetadataChanged$1$$ExternalSyntheticLambda0 = new MediaRepositoryImpl$setupControllerLocked$callback$1$onMetadataChanged$1$$ExternalSyntheticLambda0();
            mediaRepositoryImpl$setupControllerLocked$callback$1$onMetadataChanged$1$$ExternalSyntheticLambda0.f$0 = mediaController;
            mediaRepositoryImpl$setupControllerLocked$callback$1$onMetadataChanged$1$$ExternalSyntheticLambda0.f$1 = mediaRepositoryImpl;
            mediaRepositoryImpl$setupControllerLocked$callback$1$onMetadataChanged$1$$ExternalSyntheticLambda0.f$2 = mediaMetadata;
            mediaRepositoryImpl$setupControllerLocked$callback$1$onMetadataChanged$1$$ExternalSyntheticLambda0.f$3 = j;
            VarHandle.storeStoreFence();
            mediaRepositoryImpl.updateMediaModelInStateLocked(mediaDataModel, mediaRepositoryImpl$setupControllerLocked$callback$1$onMetadataChanged$1$$ExternalSyntheticLambda0);
        }
        mutex.unlock(null);
        return Unit.INSTANCE;
    }
}
