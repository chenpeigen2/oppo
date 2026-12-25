package com.android.systemui.screencapture.common.data.repository;

import android.media.projection.IAppContentProjectionCallback;
import android.os.RemoteCallback;
import android.os.RemoteException;
import android.util.Log;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class ScreenCaptureAppContentRepositoryImpl$makeServiceConnection$1$onServiceConnected$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ int $iconSizePx;
    final /* synthetic */ RemoteCallback $listener;
    final /* synthetic */ ProducerScope $producerScope;
    final /* synthetic */ IAppContentProjectionCallback $projectionCallback;
    final /* synthetic */ int $thumbnailHeightPx;
    final /* synthetic */ int $thumbnailWidthPx;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenCaptureAppContentRepositoryImpl$makeServiceConnection$1$onServiceConnected$1(IAppContentProjectionCallback iAppContentProjectionCallback, RemoteCallback remoteCallback, int i, int i2, int i3, ProducerScope producerScope, Continuation continuation) {
        super(2, continuation);
        this.$projectionCallback = iAppContentProjectionCallback;
        this.$listener = remoteCallback;
        this.$thumbnailWidthPx = i;
        this.$thumbnailHeightPx = i2;
        this.$iconSizePx = i3;
        this.$producerScope = producerScope;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ScreenCaptureAppContentRepositoryImpl$makeServiceConnection$1$onServiceConnected$1(this.$projectionCallback, this.$listener, this.$thumbnailWidthPx, this.$thumbnailHeightPx, this.$iconSizePx, this.$producerScope, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScreenCaptureAppContentRepositoryImpl$makeServiceConnection$1$onServiceConnected$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        try {
            IAppContentProjectionCallback iAppContentProjectionCallback = this.$projectionCallback;
            RemoteCallback remoteCallback = this.$listener;
            int i = this.$thumbnailWidthPx;
            int i2 = this.$thumbnailHeightPx;
            int i3 = this.$iconSizePx;
            iAppContentProjectionCallback.onContentRequest(remoteCallback, i, i2, i3, i3);
        } catch (RemoteException e) {
            Log.e("AppContentRepository", "App content request failed", e);
            this.$producerScope.mo11133trySendJP2dKIU(new Result(Result.m10817constructorimpl(ResultKt.createFailure(e))));
        }
        return Unit.INSTANCE;
    }
}
