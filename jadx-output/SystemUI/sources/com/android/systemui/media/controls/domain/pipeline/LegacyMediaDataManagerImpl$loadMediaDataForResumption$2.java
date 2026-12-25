package com.android.systemui.media.controls.domain.pipeline;

import android.app.PendingIntent;
import android.graphics.drawable.Icon;
import android.media.MediaDescription;
import android.media.session.MediaSession;
import com.android.internal.logging.InstanceId;
import com.android.systemui.media.controls.domain.pipeline.MediaDataLoader;
import com.android.systemui.media.controls.shared.model.MediaButton;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.media.controls.shared.model.MediaDeviceData;
import com.android.systemui.media.controls.shared.model.MediaNotificationAction;
import java.util.List;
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
final class LegacyMediaDataManagerImpl$loadMediaDataForResumption$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ PendingIntent $appIntent;
    final /* synthetic */ String $appName;
    final /* synthetic */ MediaDescription $desc;
    final /* synthetic */ String $packageName;
    final /* synthetic */ Runnable $resumeAction;
    final /* synthetic */ MediaSession.Token $token;
    final /* synthetic */ int $userId;
    long J$0;
    long J$1;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ LegacyMediaDataManagerImpl this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.controls.domain.pipeline.LegacyMediaDataManagerImpl$loadMediaDataForResumption$2$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ long $createdTimestampMillis;
        final /* synthetic */ InstanceId $instanceId;
        final /* synthetic */ long $lastActive;
        final /* synthetic */ String $packageName;
        final /* synthetic */ MediaDataLoader.MediaDataLoaderResult $result;
        final /* synthetic */ Runnable $resumeAction;
        final /* synthetic */ int $userId;
        int label;
        final /* synthetic */ LegacyMediaDataManagerImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(LegacyMediaDataManagerImpl legacyMediaDataManagerImpl, String str, int i, MediaDataLoader.MediaDataLoaderResult mediaDataLoaderResult, Runnable runnable, long j, long j2, InstanceId instanceId, Continuation continuation) {
            super(2, continuation);
            this.this$0 = legacyMediaDataManagerImpl;
            this.$packageName = str;
            this.$userId = i;
            this.$result = mediaDataLoaderResult;
            this.$resumeAction = runnable;
            this.$lastActive = j;
            this.$createdTimestampMillis = j2;
            this.$instanceId = instanceId;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.this$0, this.$packageName, this.$userId, this.$result, this.$resumeAction, this.$lastActive, this.$createdTimestampMillis, this.$instanceId, continuation);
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
            LegacyMediaDataManagerImpl legacyMediaDataManagerImpl = this.this$0;
            String str = this.$packageName;
            int i = this.$userId;
            String appName = this.$result.getAppName();
            CharSequence artist = this.$result.getArtist();
            CharSequence song = this.$result.getSong();
            Icon artworkIcon = this.$result.getArtworkIcon();
            List<MediaNotificationAction> actionIcons = this.$result.getActionIcons();
            List<Integer> actionsToShowInCompact = this.$result.getActionsToShowInCompact();
            MediaButton semanticActions = this.$result.getSemanticActions();
            String str2 = this.$packageName;
            MediaSession.Token token = this.$result.getToken();
            PendingIntent clickIntent = this.$result.getClickIntent();
            MediaDeviceData device = this.$result.getDevice();
            Runnable runnable = this.$resumeAction;
            String str3 = this.$packageName;
            long j = this.$lastActive;
            long j2 = this.$createdTimestampMillis;
            InstanceId instanceId = this.$instanceId;
            int appUid = this.$result.getAppUid();
            MediaDataLoader.MediaDataLoaderResult mediaDataLoaderResult = this.$result;
            legacyMediaDataManagerImpl.onMediaDataLoaded(str, null, new MediaData(i, true, appName, null, artist, song, artworkIcon, actionIcons, actionsToShowInCompact, semanticActions, str2, token, clickIntent, device, false, runnable, 0, str3, true, null, false, j, j2, instanceId, appUid, mediaDataLoaderResult.isExplicit, mediaDataLoaderResult.getResumeProgress(), null, 1113735168), "loadMediaDataForResumption");
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LegacyMediaDataManagerImpl$loadMediaDataForResumption$2(int i, PendingIntent pendingIntent, MediaDescription mediaDescription, MediaSession.Token token, LegacyMediaDataManagerImpl legacyMediaDataManagerImpl, Runnable runnable, String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.this$0 = legacyMediaDataManagerImpl;
        this.$packageName = str;
        this.$userId = i;
        this.$desc = mediaDescription;
        this.$resumeAction = runnable;
        this.$token = token;
        this.$appName = str2;
        this.$appIntent = pendingIntent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        LegacyMediaDataManagerImpl legacyMediaDataManagerImpl = this.this$0;
        String str = this.$packageName;
        int i = this.$userId;
        MediaDescription mediaDescription = this.$desc;
        Runnable runnable = this.$resumeAction;
        return new LegacyMediaDataManagerImpl$loadMediaDataForResumption$2(i, this.$appIntent, mediaDescription, this.$token, legacyMediaDataManagerImpl, runnable, str, this.$appName, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LegacyMediaDataManagerImpl$loadMediaDataForResumption$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00fb, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r0, r12, r24) == r10) goto L34;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r25) {
        /*
            Method dump skipped, instructions count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.controls.domain.pipeline.LegacyMediaDataManagerImpl$loadMediaDataForResumption$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
