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
/* loaded from: classes.dex */
final class MediaDataLoader$loadMediaData$loadMediaJob$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ boolean $isConvertingToActive;
    final /* synthetic */ boolean $isNewlyActiveEntry;
    final /* synthetic */ String $key;
    final /* synthetic */ StatusBarNotification $sbn;
    int label;
    final /* synthetic */ MediaDataLoader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaDataLoader$loadMediaData$loadMediaJob$1(MediaDataLoader mediaDataLoader, String str, StatusBarNotification statusBarNotification, boolean z, boolean z2, Continuation continuation) {
        super(2, continuation);
        this.this$0 = mediaDataLoader;
        this.$key = str;
        this.$sbn = statusBarNotification;
        this.$isConvertingToActive = z;
        this.$isNewlyActiveEntry = z2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MediaDataLoader$loadMediaData$loadMediaJob$1(this.this$0, this.$key, this.$sbn, this.$isConvertingToActive, this.$isNewlyActiveEntry, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MediaDataLoader$loadMediaData$loadMediaJob$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        MediaDataLoader mediaDataLoader = this.this$0;
        String str = this.$key;
        StatusBarNotification statusBarNotification = this.$sbn;
        boolean z = this.$isConvertingToActive;
        boolean z2 = this.$isNewlyActiveEntry;
        this.label = 1;
        Object objAccess$loadMediaDataInBackground = MediaDataLoader.access$loadMediaDataInBackground(mediaDataLoader, str, statusBarNotification, z, z2, this);
        return objAccess$loadMediaDataInBackground == coroutine_suspended ? coroutine_suspended : objAccess$loadMediaDataInBackground;
    }
}
