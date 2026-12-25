package com.oplus.systemui.notification.mediapanel;

import android.content.res.Resources;
import android.media.session.PlaybackState;
import android.os.SystemClock;
import com.android.systemui.R;
import com.android.systemui.media.controls.models.player.OplusMediaDataEx;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.oplus.systemui.aod.controller.BaseAodClockLayoutController;
import com.oplusos.systemui.aod.mediapanel.AodMediaController;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class AodMediaPromptController$spotifyPluginCallBack$1$onPlaybackStateChanged$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ CoroutineDispatcher $backgroundDispatcher;
    final /* synthetic */ PlaybackState $playbackState;
    Object L$0;
    int label;
    final /* synthetic */ AodMediaPromptController this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.mediapanel.AodMediaPromptController$spotifyPluginCallBack$1$onPlaybackStateChanged$1$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ MediaData $curMediaData;
        final /* synthetic */ PlaybackState $playbackState;
        int label;
        final /* synthetic */ AodMediaPromptController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AodMediaPromptController aodMediaPromptController, PlaybackState playbackState, MediaData mediaData, Continuation continuation) {
            super(2, continuation);
            this.this$0 = aodMediaPromptController;
            this.$playbackState = playbackState;
            this.$curMediaData = mediaData;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.this$0, this.$playbackState, this.$curMediaData, continuation);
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
            if (AodMediaPromptController.access$canShowSpotifyMediaPrompt(this.this$0, this.$playbackState)) {
                String key = SpotifyMediaBrowserHelper.Companion.getInstance().getKey();
                OplusMediaDataEx mediaDataEx = this.$curMediaData.getMediaDataEx();
                Resources resources = this.this$0.context.getResources();
                mediaDataEx.setArtist2(resources != null ? resources.getText(R.string.double_click_play) : null);
                AodMediaController aodMediaController = this.this$0.aodMediaController;
                if (aodMediaController != null) {
                    aodMediaController.setRehearsing(true, false);
                }
                AodMediaController aodMediaController2 = this.this$0.aodMediaController;
                if (aodMediaController2 != null) {
                    BaseAodClockLayoutController baseAodClockLayoutController = this.this$0.aodController;
                    if (aodMediaController2.bindMediaDataForView(baseAodClockLayoutController != null ? baseAodClockLayoutController.getMediaContainerView() : null, this.$curMediaData, key)) {
                        this.this$0.scheduleMediaPromptTimeout(AodMediaPromptControllerKt.getPROMPT_MEDIA_TIMEOUT(), SystemClock.elapsedRealtime());
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AodMediaPromptController$spotifyPluginCallBack$1$onPlaybackStateChanged$1(CoroutineDispatcher coroutineDispatcher, AodMediaPromptController aodMediaPromptController, PlaybackState playbackState, Continuation continuation) {
        super(2, continuation);
        this.$backgroundDispatcher = coroutineDispatcher;
        this.this$0 = aodMediaPromptController;
        this.$playbackState = playbackState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AodMediaPromptController$spotifyPluginCallBack$1$onPlaybackStateChanged$1(this.$backgroundDispatcher, this.this$0, this.$playbackState, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AodMediaPromptController$spotifyPluginCallBack$1$onPlaybackStateChanged$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x005e, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r1, r4, r7) != r0) goto L18;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L22
            if (r1 == r4) goto L1e
            if (r1 != r3) goto L17
            java.lang.Object r7 = r7.L$0
            com.android.systemui.media.controls.shared.model.MediaData r7 = (com.android.systemui.media.controls.shared.model.MediaData) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L61
        L17:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            r7 = 0
            return r7
        L1e:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L43
        L22:
            kotlin.ResultKt.throwOnFailure(r8)
            com.oplus.systemui.notification.mediapanel.SpotifyMediaBrowserHelper$Companion r8 = com.oplus.systemui.notification.mediapanel.SpotifyMediaBrowserHelper.Companion
            com.oplus.systemui.notification.mediapanel.SpotifyMediaBrowserHelper r8 = r8.getInstance()
            boolean r8 = r8.isConnected()
            if (r8 == 0) goto L61
            kotlinx.coroutines.CoroutineDispatcher r8 = r7.$backgroundDispatcher
            com.oplus.systemui.notification.mediapanel.AodMediaPromptController$spotifyPluginCallBack$1$onPlaybackStateChanged$1$curMediaData$1 r1 = new com.oplus.systemui.notification.mediapanel.AodMediaPromptController$spotifyPluginCallBack$1$onPlaybackStateChanged$1$curMediaData$1
            com.oplus.systemui.notification.mediapanel.AodMediaPromptController r5 = r7.this$0
            r1.<init>(r5, r2)
            r7.label = r4
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r8, r1, r7)
            if (r8 != r0) goto L43
            goto L60
        L43:
            com.android.systemui.media.controls.shared.model.MediaData r8 = (com.android.systemui.media.controls.shared.model.MediaData) r8
            kotlinx.coroutines.MainCoroutineDispatcher r1 = kotlinx.coroutines.Dispatchers.getMain()
            com.oplus.systemui.notification.mediapanel.AodMediaPromptController$spotifyPluginCallBack$1$onPlaybackStateChanged$1$1 r4 = new com.oplus.systemui.notification.mediapanel.AodMediaPromptController$spotifyPluginCallBack$1$onPlaybackStateChanged$1$1
            com.oplus.systemui.notification.mediapanel.AodMediaPromptController r5 = r7.this$0
            android.media.session.PlaybackState r6 = r7.$playbackState
            r4.<init>(r5, r6, r8, r2)
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r7.L$0 = r8
            r7.label = r3
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r1, r4, r7)
            if (r7 != r0) goto L61
        L60:
            return r0
        L61:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.mediapanel.AodMediaPromptController$spotifyPluginCallBack$1$onPlaybackStateChanged$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
