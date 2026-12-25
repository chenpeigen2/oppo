package com.oplus.systemui.notification.mediapanel;

import com.android.systemui.media.controls.domain.pipeline.MediaDataLoader;
import com.android.systemui.media.controls.domain.pipeline.MediaDataManager;
import com.android.systemui.media.controls.util.MediaUiEventLogger;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class AodMediaPromptController$spotifyPluginCallBack$1$onPlaybackStateChanged$1$curMediaData$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ AodMediaPromptController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AodMediaPromptController$spotifyPluginCallBack$1$onPlaybackStateChanged$1$curMediaData$1(AodMediaPromptController aodMediaPromptController, Continuation continuation) {
        super(2, continuation);
        this.this$0 = aodMediaPromptController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AodMediaPromptController$spotifyPluginCallBack$1$onPlaybackStateChanged$1$curMediaData$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AodMediaPromptController$spotifyPluginCallBack$1$onPlaybackStateChanged$1$curMediaData$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
        SpotifyMediaBrowserHelper companion = SpotifyMediaBrowserHelper.Companion.getInstance();
        MediaDataManager mediaDataManager = (MediaDataManager) this.this$0.mediaDataManager.get();
        MediaDataLoader mediaDataLoader = (MediaDataLoader) this.this$0.mediaDataLoader.get();
        MediaUiEventLogger mediaUiEventLogger = (MediaUiEventLogger) this.this$0.mediaUiEventLogger.get();
        this.label = 1;
        Object curMediaData = companion.getCurMediaData(mediaDataManager, mediaDataLoader, mediaUiEventLogger, this);
        return curMediaData == coroutine_suspended ? coroutine_suspended : curMediaData;
    }
}
