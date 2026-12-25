package com.android.systemui.media.controls.domain.pipeline;

import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.os.UserHandle;
import android.util.Log;
import com.android.systemui.media.NotificationMediaManager;
import com.android.systemui.media.controls.shared.MediaProcessingHelperKt;
import com.android.systemui.media.controls.shared.model.MediaButton;
import com.android.systemui.media.controls.shared.model.MediaData;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class MediaDataProcessor$updateState$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ MediaData $it;
    final /* synthetic */ String $key;
    final /* synthetic */ PlaybackState $state;
    int label;
    final /* synthetic */ MediaDataProcessor this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor$updateState$1$1$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ MediaData $it;
        final /* synthetic */ String $key;
        final /* synthetic */ PlaybackState $state;
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ MediaDataProcessor this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor$updateState$1$1$1$1, reason: invalid class name and collision with other inner class name */
        final class C03181 extends SuspendLambda implements Function2 {
            final /* synthetic */ MediaButton $actions;
            final /* synthetic */ String $key;
            final /* synthetic */ PlaybackState $state;
            int label;
            final /* synthetic */ MediaDataProcessor this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03181(MediaDataProcessor mediaDataProcessor, String str, MediaButton mediaButton, PlaybackState playbackState, Continuation continuation) {
                super(2, continuation);
                this.this$0 = mediaDataProcessor;
                this.$key = str;
                this.$actions = mediaButton;
                this.$state = playbackState;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C03181(this.this$0, this.$key, this.$actions, this.$state, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C03181) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                MediaDataProcessor mediaDataProcessor;
                MediaData mediaDataCopy$default;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                MediaData mediaData = (MediaData) ((Map) this.this$0.mediaDataRepository.getMediaEntries().getValue()).get(this.$key);
                if (mediaData != null) {
                    MediaButton mediaButton = this.$actions;
                    PlaybackState playbackState = this.$state;
                    MediaDataProcessor mediaDataProcessor2 = this.this$0;
                    String str = this.$key;
                    if (mediaButton != null) {
                        mediaDataProcessor = mediaDataProcessor2;
                        mediaDataCopy$default = MediaData.copy$default(mediaData, 0, null, null, null, null, null, mediaButton, null, null, null, null, null, null, Boxing.boxBoolean(NotificationMediaManager.isPlayingState(playbackState.getState())), MediaProcessingHelperKt.getActiveTimestamp(mediaDataProcessor2.systemClock), 0L, null, 0, null, 2136997375);
                    } else {
                        mediaDataProcessor = mediaDataProcessor2;
                        mediaDataCopy$default = MediaData.copy$default(mediaData, 0, null, null, null, null, null, null, null, null, null, null, null, null, Boxing.boxBoolean(NotificationMediaManager.isPlayingState(playbackState.getState())), MediaProcessingHelperKt.getActiveTimestamp(mediaDataProcessor2.systemClock), 0L, null, 0, null, 2136997887);
                    }
                    mediaDataProcessor.onMediaDataLoaded(str, str, mediaDataCopy$default);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(PlaybackState playbackState, MediaDataProcessor mediaDataProcessor, MediaData mediaData, String str, Continuation continuation) {
            super(2, continuation);
            this.$it = mediaData;
            this.this$0 = mediaDataProcessor;
            this.$key = str;
            this.$state = playbackState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            MediaData mediaData = this.$it;
            return new AnonymousClass1(this.$state, this.this$0, mediaData, this.$key, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MediaSession.Token token = this.$it.getToken();
                if (token == null) {
                    Log.d("MediaDataProcessor", "State updated, but token was null");
                    return Unit.INSTANCE;
                }
                MediaButton mediaButtonAccess$createActionsFromState = MediaDataProcessor.access$createActionsFromState(this.this$0, this.$it.getPackageName(), this.this$0.mediaControllerFactory.create(this.$it.getToken()), new UserHandle(this.$it.getUserId()));
                Log.d("MediaDataProcessor", "State updated outside of notification");
                CoroutineDispatcher coroutineDispatcher = this.this$0.mainDispatcher;
                C03181 c03181 = new C03181(this.this$0, this.$key, mediaButtonAccess$createActionsFromState, this.$state, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(token);
                this.L$1 = SpillingKt.nullOutSpilledVariable(mediaButtonAccess$createActionsFromState);
                this.label = 1;
                if (BuildersKt.withContext(coroutineDispatcher, c03181, this) == coroutine_suspended) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaDataProcessor$updateState$1$1(PlaybackState playbackState, MediaDataProcessor mediaDataProcessor, MediaData mediaData, String str, Continuation continuation) {
        super(2, continuation);
        this.this$0 = mediaDataProcessor;
        this.$it = mediaData;
        this.$key = str;
        this.$state = playbackState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MediaDataProcessor$updateState$1$1(this.$state, this.this$0, this.$it, this.$key, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MediaDataProcessor$updateState$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineDispatcher coroutineDispatcher = this.this$0.backgroundDispatcher;
            MediaData mediaData = this.$it;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$state, this.this$0, mediaData, this.$key, null);
            this.label = 1;
            if (BuildersKt.withContext(coroutineDispatcher, anonymousClass1, this) == coroutine_suspended) {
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
