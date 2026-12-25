package com.oplus.systemui.media.controls.pipeline;

import android.media.MediaMetadata;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class OplusMediaDataManagerExImpl$updateMediaDataFromMetaData$job$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $key;
    final /* synthetic */ MediaMetadata $metaData;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ OplusMediaDataManagerExImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusMediaDataManagerExImpl$updateMediaDataFromMetaData$job$1(OplusMediaDataManagerExImpl oplusMediaDataManagerExImpl, String str, MediaMetadata mediaMetadata, Continuation continuation) {
        super(2, continuation);
        this.this$0 = oplusMediaDataManagerExImpl;
        this.$key = str;
        this.$metaData = mediaMetadata;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        OplusMediaDataManagerExImpl$updateMediaDataFromMetaData$job$1 oplusMediaDataManagerExImpl$updateMediaDataFromMetaData$job$1 = new OplusMediaDataManagerExImpl$updateMediaDataFromMetaData$job$1(this.this$0, this.$key, this.$metaData, continuation);
        oplusMediaDataManagerExImpl$updateMediaDataFromMetaData$job$1.L$0 = obj;
        return oplusMediaDataManagerExImpl$updateMediaDataFromMetaData$job$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OplusMediaDataManagerExImpl$updateMediaDataFromMetaData$job$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlinx.coroutines.CoroutineScope] */
    /* JADX WARN: Type inference failed for: r0v2, types: [kotlinx.coroutines.CoroutineScope] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Object, kotlin.coroutines.CoroutineContext$Element] */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.oplus.systemui.media.controls.pipeline.OplusMediaDataManagerExImpl$updateMediaDataFromMetaData$job$1, kotlin.coroutines.jvm.internal.ContinuationImpl] */
    /* JADX WARN: Type inference failed for: r5v1, types: [com.oplus.systemui.media.controls.pipeline.OplusMediaDataManagerExImpl$updateMediaDataFromMetaData$job$1] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.Object, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.util.Map] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ?? r0 = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OplusMediaDataManagerExImpl oplusMediaDataManagerExImpl = this.this$0;
                String str = this.$key;
                MediaMetadata mediaMetadata = this.$metaData;
                this.L$0 = r0;
                this.label = 1;
                if (OplusMediaDataManagerExImpl.access$onMetaDataChanged(oplusMediaDataManagerExImpl, str, mediaMetadata, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            ConcurrentHashMap concurrentHashMap = this.this$0.metadataUpdateJobs;
            String str2 = this.$key;
            r0 = r0.getCoroutineContext().get(Job.Key);
            TypeIntrinsics.asMutableMap(concurrentHashMap).remove(str2, r0);
            this = Unit.INSTANCE;
            return this;
        } catch (Throwable th) {
            ConcurrentHashMap concurrentHashMap2 = this.this$0.metadataUpdateJobs;
            TypeIntrinsics.asMutableMap(concurrentHashMap2).remove(this.$key, r0.getCoroutineContext().get(Job.Key));
            throw th;
        }
    }
}
