package com.android.systemui.media.controls.domain.pipeline;

import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.os.UserHandle;
import android.util.Log;
import com.android.systemui.media.NotificationMediaManager;
import com.android.systemui.media.controls.models.player.OplusMediaDataEx;
import com.android.systemui.media.controls.shared.model.MediaButton;
import com.android.systemui.media.controls.shared.model.MediaData;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class LegacyMediaDataManagerImpl$updateState$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $key;
    final /* synthetic */ MediaData $mediaData;
    final /* synthetic */ PlaybackState $state;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ LegacyMediaDataManagerImpl this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.controls.domain.pipeline.LegacyMediaDataManagerImpl$updateState$2$1$1, reason: invalid class name */
    /* loaded from: classes.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ MediaButton $actions;
        final /* synthetic */ String $key;
        final /* synthetic */ MediaData $mediaData;
        final /* synthetic */ PlaybackState $state;
        int label;
        final /* synthetic */ LegacyMediaDataManagerImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(LegacyMediaDataManagerImpl legacyMediaDataManagerImpl, String str, MediaButton mediaButton, PlaybackState playbackState, MediaData mediaData, Continuation continuation) {
            super(2, continuation);
            this.this$0 = legacyMediaDataManagerImpl;
            this.$key = str;
            this.$actions = mediaButton;
            this.$state = playbackState;
            this.$mediaData = mediaData;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.this$0, this.$key, this.$actions, this.$state, this.$mediaData, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            MediaData mediaData = (MediaData) this.this$0.mediaEntries.get(this.$key);
            if (mediaData == null) {
                return null;
            }
            MediaButton mediaButton = this.$actions;
            PlaybackState playbackState = this.$state;
            LegacyMediaDataManagerImpl legacyMediaDataManagerImpl = this.this$0;
            MediaData mediaData2 = this.$mediaData;
            String str = this.$key;
            MediaData mediaDataCopy$default = mediaButton != null ? MediaData.copy$default(mediaData, 0, null, null, null, null, null, mediaButton, null, null, null, null, null, null, Boxing.boxBoolean(NotificationMediaManager.isPlayingState(playbackState.getState())), 0L, 0L, null, 0, OplusMediaDataEx.copy$default(mediaData.getMediaDataEx(), null, playbackState, legacyMediaDataManagerImpl.getMediaDataManagerEx().getPreState(mediaData), 0L, false, 0, 4071), 1071644159) : MediaData.copy$default(mediaData, 0, null, null, null, null, null, null, null, null, null, null, null, null, Boxing.boxBoolean(NotificationMediaManager.isPlayingState(playbackState.getState())), 0L, 0L, null, 0, OplusMediaDataEx.copy$default(mediaData.getMediaDataEx(), null, playbackState, legacyMediaDataManagerImpl.getMediaDataManagerEx().getPreState(mediaData), 0L, false, 0, 4071), 1071644671);
            Log.d("MediaDataManager", "updateState: isPlaying = " + mediaDataCopy$default.isPlaying() + ", song change = " + (!Intrinsics.areEqual(mediaData.getSong(), mediaData2.getSong())));
            legacyMediaDataManagerImpl.onMediaDataLoaded(str, str, mediaDataCopy$default, "updateState");
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LegacyMediaDataManagerImpl$updateState$2$1(MediaData mediaData, LegacyMediaDataManagerImpl legacyMediaDataManagerImpl, String str, PlaybackState playbackState, Continuation continuation) {
        super(2, continuation);
        this.$mediaData = mediaData;
        this.this$0 = legacyMediaDataManagerImpl;
        this.$key = str;
        this.$state = playbackState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new LegacyMediaDataManagerImpl$updateState$2$1(this.$mediaData, this.this$0, this.$key, this.$state, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LegacyMediaDataManagerImpl$updateState$2$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MediaSession.Token token = this.$mediaData.getToken();
            if (token == null) {
                Log.d("MediaDataManager", "State updated, but token was null");
                return Unit.INSTANCE;
            }
            MediaButton mediaButtonCreateOplusActionsFromState$default = MediaDataManager.createOplusActionsFromState$default(this.this$0, this.$mediaData.getPackageName(), this.this$0.mediaControllerFactory.create(token), new UserHandle(this.$mediaData.getUserId()), this.$mediaData, 16);
            Log.d("MediaDataManager", "State updated outside of notification");
            CoroutineDispatcher coroutineDispatcher = this.this$0.mainDispatcher;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$key, mediaButtonCreateOplusActionsFromState$default, this.$state, this.$mediaData, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(token);
            this.L$1 = SpillingKt.nullOutSpilledVariable(mediaButtonCreateOplusActionsFromState$default);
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
