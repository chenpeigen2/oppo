package com.android.systemui.media.controls.domain.pipeline;

import android.service.notification.StatusBarNotification;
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
final class MediaDataProcessor$loadMediaData$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ boolean $isConvertingToActive;
    final /* synthetic */ boolean $isNewlyActiveEntry;
    final /* synthetic */ String $key;
    final /* synthetic */ String $oldKey;
    final /* synthetic */ StatusBarNotification $sbn;
    int label;
    final /* synthetic */ MediaDataProcessor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaDataProcessor$loadMediaData$1(StatusBarNotification statusBarNotification, MediaDataProcessor mediaDataProcessor, String str, String str2, Continuation continuation, boolean z, boolean z2) {
        super(2, continuation);
        this.this$0 = mediaDataProcessor;
        this.$key = str;
        this.$sbn = statusBarNotification;
        this.$oldKey = str2;
        this.$isNewlyActiveEntry = z;
        this.$isConvertingToActive = z2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MediaDataProcessor$loadMediaData$1(this.$sbn, this.this$0, this.$key, this.$oldKey, continuation, this.$isNewlyActiveEntry, this.$isConvertingToActive);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MediaDataProcessor$loadMediaData$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MediaDataProcessor mediaDataProcessor = this.this$0;
            String str = this.$key;
            StatusBarNotification statusBarNotification = this.$sbn;
            String str2 = this.$oldKey;
            boolean z = this.$isNewlyActiveEntry;
            boolean z2 = this.$isConvertingToActive;
            this.label = 1;
            if (MediaDataProcessor.access$loadMediaDataWithLoader(statusBarNotification, mediaDataProcessor, str, str2, this, z, z2) == coroutine_suspended) {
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
