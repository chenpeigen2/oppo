package com.android.systemui.media.controls.domain.pipeline;

import android.graphics.drawable.Icon;
import android.media.MediaMetadata;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.util.Log;
import com.android.internal.logging.InstanceId;
import com.android.systemui.media.controls.models.player.OplusMediaDataEx;
import com.android.systemui.media.controls.shared.model.MediaButton;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.media.controls.shared.model.MediaNotificationAction;
import com.android.systemui.media.controls.util.MediaMetadataUtils;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class LegacyMediaDataManagerImpl$loadPlayerMediaDataInBg$2$3 extends SuspendLambda implements Function2 {
    final /* synthetic */ List<MediaNotificationAction> $actionIcons;
    final /* synthetic */ List<Integer> $actionsToShowCollapsed;
    final /* synthetic */ String $app;
    final /* synthetic */ Icon $artWorkIcon;
    final /* synthetic */ CharSequence $artist;
    final /* synthetic */ String $artworkColor;
    final /* synthetic */ int $currentUserId;
    final /* synthetic */ Long $duration;
    final /* synthetic */ boolean $isPlaying;
    final /* synthetic */ String $key;
    final /* synthetic */ long $lastActive;
    final /* synthetic */ MediaMetadata $metadata;
    final /* synthetic */ String $oldKey;
    final /* synthetic */ String $packageName;
    final /* synthetic */ int $playbackLocation;
    final /* synthetic */ PlaybackState $playbackState;
    final /* synthetic */ MediaButton $semanticActions;
    final /* synthetic */ CharSequence $song;
    final /* synthetic */ MediaSession.Token $token;
    int label;
    final /* synthetic */ LegacyMediaDataManagerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LegacyMediaDataManagerImpl$loadPlayerMediaDataInBg$2$3(LegacyMediaDataManagerImpl legacyMediaDataManagerImpl, String str, String str2, int i, String str3, CharSequence charSequence, CharSequence charSequence2, Icon icon, List list, List list2, MediaButton mediaButton, MediaSession.Token token, int i2, boolean z, long j, String str4, PlaybackState playbackState, MediaMetadata mediaMetadata, Long l, String str5, Continuation continuation) {
        super(2, continuation);
        this.this$0 = legacyMediaDataManagerImpl;
        this.$key = str;
        this.$packageName = str2;
        this.$currentUserId = i;
        this.$app = str3;
        this.$artist = charSequence;
        this.$song = charSequence2;
        this.$artWorkIcon = icon;
        this.$actionIcons = list;
        this.$actionsToShowCollapsed = list2;
        this.$semanticActions = mediaButton;
        this.$token = token;
        this.$playbackLocation = i2;
        this.$isPlaying = z;
        this.$lastActive = j;
        this.$oldKey = str4;
        this.$playbackState = playbackState;
        this.$metadata = mediaMetadata;
        this.$duration = l;
        this.$artworkColor = str5;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new LegacyMediaDataManagerImpl$loadPlayerMediaDataInBg$2$3(this.this$0, this.$key, this.$packageName, this.$currentUserId, this.$app, this.$artist, this.$song, this.$artWorkIcon, this.$actionIcons, this.$actionsToShowCollapsed, this.$semanticActions, this.$token, this.$playbackLocation, this.$isPlaying, this.$lastActive, this.$oldKey, this.$playbackState, this.$metadata, this.$duration, this.$artworkColor, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LegacyMediaDataManagerImpl$loadPlayerMediaDataInBg$2$3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InstanceId instanceIdFakeInstanceId;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        MediaData mediaData = (MediaData) this.this$0.mediaEntries.get(this.$key);
        Runnable resumeAction = mediaData != null ? mediaData.getResumeAction() : null;
        MediaData mediaData2 = (MediaData) this.this$0.mediaEntries.get(this.$key);
        boolean z = mediaData2 != null && mediaData2.getHasCheckedForResume();
        MediaData mediaData3 = (MediaData) this.this$0.mediaEntries.get(this.$key);
        boolean active = mediaData3 != null ? mediaData3.getActive() : true;
        String str = this.$packageName;
        str.getClass();
        MediaData mediaData4 = (MediaData) this.this$0.mediaEntries.get(this.$key);
        int appUid = mediaData4 != null ? mediaData4.getAppUid() : -1;
        MediaData mediaData5 = (MediaData) this.this$0.mediaEntries.get(this.$key);
        if (mediaData5 == null || (instanceIdFakeInstanceId = mediaData5.getInstanceId()) == null) {
            instanceIdFakeInstanceId = InstanceId.fakeInstanceId(-1);
        }
        InstanceId instanceId = instanceIdFakeInstanceId;
        instanceId.getClass();
        OplusMediaDataEx oplusMediaDataEx = new OplusMediaDataEx();
        PlaybackState playbackState = this.$playbackState;
        LegacyMediaDataManagerImpl legacyMediaDataManagerImpl = this.this$0;
        String str2 = this.$key;
        MediaMetadata mediaMetadata = this.$metadata;
        Long l = this.$duration;
        String str3 = this.$artworkColor;
        oplusMediaDataEx.setState(playbackState);
        oplusMediaDataEx.setPreState(legacyMediaDataManagerImpl.getMediaDataManagerEx().getPreState((MediaData) legacyMediaDataManagerImpl.mediaEntries.get(str2)));
        oplusMediaDataEx.setMetadata(MediaMetadataUtils.copyWithoutArtworkBitmaps(mediaMetadata));
        if (l != null) {
            oplusMediaDataEx.setDuration(l.longValue());
        }
        if (str3 != null) {
            oplusMediaDataEx.setArtworkColor(str3);
        }
        MediaData mediaData6 = new MediaData(this.$currentUserId, true, this.$app, null, this.$artist, this.$song, this.$artWorkIcon, this.$actionIcons, this.$actionsToShowCollapsed, this.$semanticActions, str, this.$token, null, null, active, resumeAction, this.$playbackLocation, this.$key, z, Boxing.boxBoolean(this.$isPlaying), false, this.$lastActive, 0L, instanceId, appUid, false, null, oplusMediaDataEx, 860094464);
        if (this.this$0.getMediaDataManagerEx().getMediaPlayerIndex(this.$key) != -1 || this.$isPlaying) {
            this.this$0.onMediaDataLoaded(this.$key, this.$oldKey, mediaData6, "loadPlayerMediaDataInBg");
        } else if (this.this$0.mediaEntries.containsKey(this.$key)) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "MediaDataManager-->The music app is loaded but not displayed");
            }
            this.this$0.mediaEntries.put(this.$key, mediaData6);
        }
        return Unit.INSTANCE;
    }
}
