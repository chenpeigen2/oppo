package androidx.media3.session;

import android.app.PendingIntent;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.os.SystemClock;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.emoji2.text.ConcurrencyHelpers$$ExternalSyntheticLambda0;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.DeviceInfo;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Player;
import androidx.media3.common.Timeline;
import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.common.Tracks;
import androidx.media3.common.VideoSize;
import androidx.media3.common.text.CueGroup;
import androidx.media3.common.util.BitmapLoader;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Size;
import androidx.media3.common.util.Util;
import androidx.media3.session.LegacyConversions;
import androidx.media3.session.MediaController;
import androidx.media3.session.PlayerInfo;
import androidx.media3.session.QueueTimeline;
import androidx.media3.session.legacy.LegacyParcelableUtil;
import androidx.media3.session.legacy.MediaBrowserCompat;
import androidx.media3.session.legacy.MediaControllerCompat;
import androidx.media3.session.legacy.MediaDescriptionCompat;
import androidx.media3.session.legacy.MediaMetadataCompat;
import androidx.media3.session.legacy.MediaSessionCompat;
import androidx.media3.session.legacy.PlaybackStateCompat;
import com.coe.expr.Expressions$28$$ExternalSyntheticBUOutline0;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MediaControllerImplLegacy implements MediaController.MediaControllerImpl {
    public BitmapLoader bitmapLoader;
    public MediaBrowserCompat browserCompat;
    public boolean connected;
    public Bundle connectionHints;
    public Context context;
    public MediaControllerCompat controllerCompat;
    public ControllerCompatCallback controllerCompatCallback;
    public ControllerInfo controllerInfo;
    public long currentPositionMs;
    public boolean hasPendingExtrasChange;
    public MediaController instance;
    public long lastSetPlayWhenReadyCalledTimeMs;
    public LegacyPlayerInfo legacyPlayerInfo;
    public ListenerSet listeners;
    public LegacyPlayerInfo pendingLegacyPlayerInfo;
    public long platformSessionCallbackAggregationTimeoutMs;
    public boolean released;
    public SessionToken token;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ConnectionCallback extends MediaBrowserCompat.ConnectionCallback {
        public /* synthetic */ MediaControllerImplLegacy this$0;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ControllerCompatCallback extends MediaControllerCompat.Callback {
        public Handler pendingChangesHandler;
        public /* synthetic */ MediaControllerImplLegacy this$0;

        @Override // androidx.media3.session.legacy.MediaControllerCompat.Callback
        public final void onCaptioningEnabledChanged(boolean z) {
            MediaController mediaControllerImplLegacy = this.this$0.getInstance();
            mediaControllerImplLegacy.getClass();
            Preconditions.checkState(Looper.myLooper() == mediaControllerImplLegacy.getApplicationLooper());
            MediaController.Listener listener = mediaControllerImplLegacy.listener;
            new Bundle().putBoolean("androidx.media3.session.ARGUMENT_CAPTIONING_ENABLED", z);
            this.this$0.getInstance();
            new SessionCommand("androidx.media3.session.SESSION_COMMAND_ON_CAPTIONING_ENABLED_CHANGED", Bundle.EMPTY);
            listener.getClass();
            MediaController.Listener.onCustomCommand();
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.Callback
        public final void onPlaybackStateChanged(PlaybackStateCompat playbackStateCompat) {
            MediaControllerImplLegacy mediaControllerImplLegacy = this.this$0;
            LegacyPlayerInfo legacyPlayerInfo = mediaControllerImplLegacy.pendingLegacyPlayerInfo;
            mediaControllerImplLegacy.pendingLegacyPlayerInfo = new LegacyPlayerInfo(legacyPlayerInfo.playbackInfoCompat, MediaControllerImplLegacy.convertToSafePlaybackStateCompat(playbackStateCompat), legacyPlayerInfo.mediaMetadataCompat, legacyPlayerInfo.queue, legacyPlayerInfo.queueTitle, legacyPlayerInfo.repeatMode, legacyPlayerInfo.shuffleMode, legacyPlayerInfo.sessionExtras);
            startWaitingForPendingChanges();
        }

        public final void startWaitingForPendingChanges() {
            if (this.pendingChangesHandler.hasMessages(1)) {
                return;
            }
            this.pendingChangesHandler.sendEmptyMessageDelayed(1, this.this$0.platformSessionCallbackAggregationTimeoutMs);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ControllerInfo {
        public Player.Commands availablePlayerCommands;
        public SessionCommands availableSessionCommands;
        public ImmutableList mediaButtonPreferences;
        public PlayerInfo playerInfo;
        public SessionError sessionError;
        public Bundle sessionExtras;

        public ControllerInfo(PlayerInfo playerInfo, SessionCommands sessionCommands, Player.Commands commands, ImmutableList immutableList, Bundle bundle, SessionError sessionError) {
            this.playerInfo = playerInfo;
            this.availableSessionCommands = sessionCommands;
            this.availablePlayerCommands = commands;
            this.mediaButtonPreferences = immutableList;
            this.sessionExtras = bundle == null ? Bundle.EMPTY : bundle;
            this.sessionError = sessionError;
        }
    }

    public static PlaybackStateCompat convertToSafePlaybackStateCompat(PlaybackStateCompat playbackStateCompat) {
        if (playbackStateCompat == null) {
            return null;
        }
        if (playbackStateCompat.getPlaybackSpeed() > 0.0f) {
            return playbackStateCompat;
        }
        Log.w("MCImplLegacy", "Adjusting playback speed to 1.0f because negative playback speed isn't supported.");
        ArrayList arrayList = new ArrayList();
        long j = playbackStateCompat.bufferedPosition;
        long j2 = playbackStateCompat.actions;
        int i = playbackStateCompat.errorCode;
        CharSequence charSequence = playbackStateCompat.errorMessage;
        List list = playbackStateCompat.customActions;
        if (list != null) {
            arrayList.addAll(list);
        }
        return new PlaybackStateCompat(playbackStateCompat.getState(), playbackStateCompat.getPosition(), j, 1.0f, j2, i, charSequence, playbackStateCompat.getLastPositionUpdateTime(), arrayList, playbackStateCompat.activeItemId, playbackStateCompat.extras);
    }

    public static Player.PositionInfo createPositionInfo(int i, MediaItem mediaItem, long j, boolean z) {
        return new Player.PositionInfo(i, mediaItem, i, j, j, z ? 0 : -1, z ? 0 : -1);
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void connect() {
        SessionToken sessionToken = this.token;
        if (sessionToken.getType() == 0) {
            Object binder = sessionToken.getBinder();
            binder.getClass();
            connectToSession((MediaSessionCompat.Token) binder);
        } else {
            MediaController mediaControllerImplLegacy = getInstance();
            MediaControllerImplLegacy$$ExternalSyntheticLambda2 mediaControllerImplLegacy$$ExternalSyntheticLambda2 = new MediaControllerImplLegacy$$ExternalSyntheticLambda2(1);
            mediaControllerImplLegacy$$ExternalSyntheticLambda2.f$0 = this;
            VarHandle.storeStoreFence();
            mediaControllerImplLegacy.runOnApplicationLooper(mediaControllerImplLegacy$$ExternalSyntheticLambda2);
        }
    }

    public final void connectToSession(MediaSessionCompat.Token token) {
        MediaController mediaControllerImplLegacy = getInstance();
        int i = 0;
        MediaControllerImplLegacy$$ExternalSyntheticLambda1 mediaControllerImplLegacy$$ExternalSyntheticLambda1 = new MediaControllerImplLegacy$$ExternalSyntheticLambda1(i);
        mediaControllerImplLegacy$$ExternalSyntheticLambda1.f$0 = this;
        mediaControllerImplLegacy$$ExternalSyntheticLambda1.f$1 = token;
        VarHandle.storeStoreFence();
        mediaControllerImplLegacy.runOnApplicationLooper(mediaControllerImplLegacy$$ExternalSyntheticLambda1);
        Handler handler = getInstance().applicationHandler;
        MediaControllerImplLegacy$$ExternalSyntheticLambda2 mediaControllerImplLegacy$$ExternalSyntheticLambda2 = new MediaControllerImplLegacy$$ExternalSyntheticLambda2(i);
        mediaControllerImplLegacy$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        handler.postDelayed(mediaControllerImplLegacy$$ExternalSyntheticLambda2, 500L);
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public AudioAttributes getAudioAttributes() {
        return this.controllerInfo.playerInfo.audioAttributes;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public int getAudioSessionId() {
        return this.controllerInfo.playerInfo.audioSessionId;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public Player.Commands getAvailableCommands() {
        return this.controllerInfo.availablePlayerCommands;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public SessionCommands getAvailableSessionCommands() {
        return this.controllerInfo.availableSessionCommands;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public IMediaController getBinder() {
        return null;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public MediaBrowserCompat getBrowserCompat() {
        return this.browserCompat;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public int getBufferedPercentage() {
        return this.controllerInfo.playerInfo.sessionPositionInfo.bufferedPercentage;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public long getBufferedPosition() {
        return this.controllerInfo.playerInfo.sessionPositionInfo.bufferedPositionMs;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public SessionToken getConnectedToken() {
        if (this.connected) {
            return this.token;
        }
        return null;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public Bundle getConnectionHints() {
        return this.connectionHints;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public long getContentBufferedPosition() {
        return getBufferedPosition();
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public long getContentDuration() {
        return getDuration();
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public long getContentPosition() {
        return getCurrentPosition();
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public Context getContext() {
        return this.context;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public int getCurrentAdGroupIndex() {
        return -1;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public int getCurrentAdIndexInAdGroup() {
        return -1;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public CueGroup getCurrentCues() {
        Log.w("MCImplLegacy", "Session doesn't support getting Cue");
        return CueGroup.EMPTY_TIME_ZERO;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public long getCurrentLiveOffset() {
        return -9223372036854775807L;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public int getCurrentMediaItemIndex() {
        return this.controllerInfo.playerInfo.sessionPositionInfo.positionInfo.mediaItemIndex;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public int getCurrentPeriodIndex() {
        return getCurrentMediaItemIndex();
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public long getCurrentPosition() {
        long updatedCurrentPositionMs = MediaUtils.getUpdatedCurrentPositionMs(this.controllerInfo.playerInfo, this.currentPositionMs, this.lastSetPlayWhenReadyCalledTimeMs, getInstance().getTimeDiffMs());
        this.currentPositionMs = updatedCurrentPositionMs;
        return updatedCurrentPositionMs;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public Timeline getCurrentTimeline() {
        return this.controllerInfo.playerInfo.timeline;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public Tracks getCurrentTracks() {
        return Tracks.EMPTY;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public ImmutableList<CommandButton> getCustomLayout() {
        return this.controllerInfo.mediaButtonPreferences;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public DeviceInfo getDeviceInfo() {
        return this.controllerInfo.playerInfo.deviceInfo;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public int getDeviceVolume() {
        PlayerInfo playerInfo = this.controllerInfo.playerInfo;
        if (playerInfo.deviceInfo.playbackType == 1) {
            return playerInfo.deviceVolume;
        }
        MediaControllerCompat mediaControllerCompat = this.controllerCompat;
        if (mediaControllerCompat == null) {
            return 0;
        }
        MediaControllerCompat.PlaybackInfo playbackInfo = mediaControllerCompat.getPlaybackInfo();
        ImmutableSet immutableSet = LegacyConversions.KNOWN_METADATA_COMPAT_KEYS;
        if (playbackInfo == null) {
            return 0;
        }
        return playbackInfo.getCurrentVolume();
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public long getDuration() {
        return this.controllerInfo.playerInfo.sessionPositionInfo.durationMs;
    }

    public MediaController getInstance() {
        return this.instance;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public long getMaxSeekToPreviousPosition() {
        return this.controllerInfo.playerInfo.maxSeekToPreviousPositionMs;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public ImmutableList<CommandButton> getMediaButtonPreferences() {
        return this.controllerInfo.mediaButtonPreferences;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public MediaMetadata getMediaMetadata() {
        MediaItem currentMediaItem = this.controllerInfo.playerInfo.getCurrentMediaItem();
        return currentMediaItem == null ? MediaMetadata.EMPTY : currentMediaItem.mediaMetadata;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public int getNextMediaItemIndex() {
        return -1;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public boolean getPlayWhenReady() {
        return this.controllerInfo.playerInfo.playWhenReady;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public PlaybackParameters getPlaybackParameters() {
        return this.controllerInfo.playerInfo.playbackParameters;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public int getPlaybackState() {
        return this.controllerInfo.playerInfo.playbackState;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public int getPlaybackSuppressionReason() {
        return 0;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public PlaybackException getPlayerError() {
        return this.controllerInfo.playerInfo.playerError;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public MediaMetadata getPlaylistMetadata() {
        return this.controllerInfo.playerInfo.playlistMetadata;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public int getPreviousMediaItemIndex() {
        return -1;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public int getRepeatMode() {
        return this.controllerInfo.playerInfo.repeatMode;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public long getSeekBackIncrement() {
        return this.controllerInfo.playerInfo.seekBackIncrementMs;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public long getSeekForwardIncrement() {
        return this.controllerInfo.playerInfo.seekForwardIncrementMs;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public PendingIntent getSessionActivity() {
        return this.controllerCompat.getSessionActivity();
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public Bundle getSessionExtras() {
        return this.controllerInfo.sessionExtras;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public boolean getShuffleModeEnabled() {
        return this.controllerInfo.playerInfo.shuffleModeEnabled;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public Size getSurfaceSize() {
        Log.w("MCImplLegacy", "Session doesn't support getting VideoSurfaceSize");
        return Size.UNKNOWN;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public long getTotalBufferedDuration() {
        return this.controllerInfo.playerInfo.sessionPositionInfo.totalBufferedDurationMs;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public TrackSelectionParameters getTrackSelectionParameters() {
        return TrackSelectionParameters.DEFAULT;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public VideoSize getVideoSize() {
        Log.w("MCImplLegacy", "Session doesn't support getting VideoSize");
        return VideoSize.UNKNOWN;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public float getVolume() {
        return 1.0f;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:360:0x072b. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0292 A[PHI: r0
  0x0292: PHI (r0v9 int) = (r0v8 int), (r0v27 int) binds: [B:118:0x024c, B:128:0x0291] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0409  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x043a  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0458  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x046c  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x04ad  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x04b4  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x04ef  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0510  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0521  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x052f A[LOOP:4: B:266:0x0529->B:268:0x052f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0546  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0562  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x059d  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x05ac  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0678  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x067c  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x06d5  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x06e4  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x06e7  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x06f2  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x06f7  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x06fe  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x0701  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x070d A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:366:0x074d  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x0773  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x0781  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x0786  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x07ac  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x07af  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x07b7  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x07d6  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x07d8  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x0870  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x0876  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x088c  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x0895  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x08ad  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x08de  */
    /* JADX WARN: Removed duplicated region for block: B:433:0x090e  */
    /* JADX WARN: Removed duplicated region for block: B:439:0x070f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:452:0x08ec A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:467:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleNewLegacyParameters(boolean r79, androidx.media3.session.MediaControllerImplLegacy.LegacyPlayerInfo r80) throws androidx.media3.session.LegacyConversions.ConversionException {
        /*
            Method dump skipped, instructions count: 2442
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.session.MediaControllerImplLegacy.handleNewLegacyParameters(boolean, androidx.media3.session.MediaControllerImplLegacy$LegacyPlayerInfo):void");
    }

    public final void initializeLegacyPlaylist() {
        Timeline.Window window = new Timeline.Window();
        PlayerInfo playerInfo = this.controllerInfo.playerInfo;
        Preconditions.checkState((playerInfo.playbackState == 1 || playerInfo.timeline.isEmpty()) ? false : true);
        PlayerInfo playerInfo2 = this.controllerInfo.playerInfo;
        QueueTimeline queueTimeline = (QueueTimeline) playerInfo2.timeline;
        int i = playerInfo2.sessionPositionInfo.positionInfo.mediaItemIndex;
        queueTimeline.getWindow(i, window);
        MediaItem mediaItem = window.mediaItem;
        if (queueTimeline.getQueueId(i) != -1) {
            boolean z = this.controllerInfo.playerInfo.playWhenReady;
            MediaControllerCompat mediaControllerCompat = this.controllerCompat;
            if (z) {
                ((MediaControllerCompat.TransportControlsApi23) mediaControllerCompat.getTransportControls()).controlsFwk.play();
            } else {
                ((MediaControllerCompat.TransportControlsApi29) mediaControllerCompat.getTransportControls()).controlsFwk.prepare();
            }
        } else {
            MediaItem.RequestMetadata requestMetadata = mediaItem.requestMetadata;
            String str = mediaItem.mediaId;
            if (requestMetadata.mediaUri != null) {
                boolean z2 = this.controllerInfo.playerInfo.playWhenReady;
                MediaControllerCompat mediaControllerCompat2 = this.controllerCompat;
                if (z2) {
                    MediaControllerCompat.TransportControls transportControls = mediaControllerCompat2.getTransportControls();
                    Uri uri = requestMetadata.mediaUri;
                    Bundle bundle = requestMetadata.extras;
                    if (bundle == null) {
                        bundle = Bundle.EMPTY;
                    }
                    ((MediaControllerCompat.TransportControlsApi23) transportControls).controlsFwk.playFromUri(uri, bundle);
                } else {
                    MediaControllerCompat.TransportControls transportControls2 = mediaControllerCompat2.getTransportControls();
                    Uri uri2 = requestMetadata.mediaUri;
                    Bundle bundle2 = requestMetadata.extras;
                    if (bundle2 == null) {
                        bundle2 = Bundle.EMPTY;
                    }
                    ((MediaControllerCompat.TransportControlsApi29) transportControls2).controlsFwk.prepareFromUri(uri2, bundle2);
                }
            } else {
                String str2 = requestMetadata.searchQuery;
                ControllerInfo controllerInfo = this.controllerInfo;
                if (str2 != null) {
                    boolean z3 = controllerInfo.playerInfo.playWhenReady;
                    MediaControllerCompat mediaControllerCompat3 = this.controllerCompat;
                    if (z3) {
                        MediaControllerCompat.TransportControls transportControls3 = mediaControllerCompat3.getTransportControls();
                        String str3 = requestMetadata.searchQuery;
                        Bundle bundle3 = requestMetadata.extras;
                        if (bundle3 == null) {
                            bundle3 = Bundle.EMPTY;
                        }
                        ((MediaControllerCompat.TransportControlsApi23) transportControls3).controlsFwk.playFromSearch(str3, bundle3);
                    } else {
                        MediaControllerCompat.TransportControls transportControls4 = mediaControllerCompat3.getTransportControls();
                        String str4 = requestMetadata.searchQuery;
                        Bundle bundle4 = requestMetadata.extras;
                        if (bundle4 == null) {
                            bundle4 = Bundle.EMPTY;
                        }
                        ((MediaControllerCompat.TransportControlsApi29) transportControls4).controlsFwk.prepareFromSearch(str4, bundle4);
                    }
                } else {
                    boolean z4 = controllerInfo.playerInfo.playWhenReady;
                    MediaControllerCompat mediaControllerCompat4 = this.controllerCompat;
                    if (z4) {
                        MediaControllerCompat.TransportControls transportControls5 = mediaControllerCompat4.getTransportControls();
                        Bundle bundle5 = requestMetadata.extras;
                        if (bundle5 == null) {
                            bundle5 = Bundle.EMPTY;
                        }
                        ((MediaControllerCompat.TransportControlsApi23) transportControls5).controlsFwk.playFromMediaId(str, bundle5);
                    } else {
                        MediaControllerCompat.TransportControls transportControls6 = mediaControllerCompat4.getTransportControls();
                        Bundle bundle6 = requestMetadata.extras;
                        if (bundle6 == null) {
                            bundle6 = Bundle.EMPTY;
                        }
                        ((MediaControllerCompat.TransportControlsApi29) transportControls6).controlsFwk.prepareFromMediaId(str, bundle6);
                    }
                }
            }
        }
        if (this.controllerInfo.playerInfo.sessionPositionInfo.positionInfo.positionMs != 0) {
            ((MediaControllerCompat.TransportControlsApi23) this.controllerCompat.getTransportControls()).controlsFwk.seekTo(this.controllerInfo.playerInfo.sessionPositionInfo.positionInfo.positionMs);
        }
        if (getAvailableCommands().contains(20)) {
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < queueTimeline.getWindowCount(); i2++) {
                if (i2 != i && queueTimeline.getQueueId(i2) == -1) {
                    queueTimeline.getWindow(i2, window);
                    arrayList.add(window.mediaItem);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            AtomicInteger atomicInteger = new AtomicInteger(0);
            MediaControllerImplLegacy$$ExternalSyntheticLambda3 mediaControllerImplLegacy$$ExternalSyntheticLambda3 = new MediaControllerImplLegacy$$ExternalSyntheticLambda3();
            mediaControllerImplLegacy$$ExternalSyntheticLambda3.f$0 = this;
            mediaControllerImplLegacy$$ExternalSyntheticLambda3.f$1 = atomicInteger;
            mediaControllerImplLegacy$$ExternalSyntheticLambda3.f$2 = arrayList;
            mediaControllerImplLegacy$$ExternalSyntheticLambda3.f$3 = arrayList2;
            VarHandle.storeStoreFence();
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                byte[] bArr = ((MediaItem) arrayList.get(i3)).mediaMetadata.artworkData;
                if (bArr == null) {
                    arrayList2.add(null);
                    mediaControllerImplLegacy$$ExternalSyntheticLambda3.run();
                } else {
                    ListenableFuture listenableFutureDecodeBitmap = this.bitmapLoader.decodeBitmap(bArr);
                    arrayList2.add(listenableFutureDecodeBitmap);
                    Handler handler = getInstance().applicationHandler;
                    Objects.requireNonNull(handler);
                    ConcurrencyHelpers$$ExternalSyntheticLambda0 concurrencyHelpers$$ExternalSyntheticLambda0 = new ConcurrencyHelpers$$ExternalSyntheticLambda0();
                    concurrencyHelpers$$ExternalSyntheticLambda0.f$0 = handler;
                    VarHandle.storeStoreFence();
                    listenableFutureDecodeBitmap.addListener(concurrencyHelpers$$ExternalSyntheticLambda0, mediaControllerImplLegacy$$ExternalSyntheticLambda3);
                }
            }
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final boolean isConnected() {
        return this.connected;
    }

    public final boolean isDeviceMuted() {
        PlayerInfo playerInfo = this.controllerInfo.playerInfo;
        if (playerInfo.deviceInfo.playbackType == 1) {
            return playerInfo.deviceMuted;
        }
        MediaControllerCompat mediaControllerCompat = this.controllerCompat;
        if (mediaControllerCompat == null) {
            return false;
        }
        MediaControllerCompat.PlaybackInfo playbackInfo = mediaControllerCompat.getPlaybackInfo();
        ImmutableSet immutableSet = LegacyConversions.KNOWN_METADATA_COMPAT_KEYS;
        return playbackInfo != null && playbackInfo.getCurrentVolume() == 0;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final boolean isPlaying() {
        return this.controllerInfo.playerInfo.isPlaying;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void mute() {
        Log.w("MCImplLegacy", "Session doesn't support muting the player");
    }

    public final void onConnected$1() throws LegacyConversions.ConversionException {
        List list;
        if (this.released || this.connected) {
            return;
        }
        this.connected = true;
        MediaControllerCompat.PlaybackInfo playbackInfo = this.controllerCompat.getPlaybackInfo();
        PlaybackStateCompat playbackStateCompatConvertToSafePlaybackStateCompat = convertToSafePlaybackStateCompat(this.controllerCompat.getPlaybackState());
        MediaMetadataCompat metadata = this.controllerCompat.getMetadata();
        List<MediaSessionCompat.QueueItem> queue = this.controllerCompat.getQueue();
        if (queue == null) {
            list = Collections.EMPTY_LIST;
        } else {
            ArrayList arrayList = new ArrayList();
            for (MediaSessionCompat.QueueItem queueItem : queue) {
                if (queueItem != null) {
                    arrayList.add(queueItem);
                }
            }
            list = arrayList;
        }
        handleNewLegacyParameters(true, new LegacyPlayerInfo(playbackInfo, playbackStateCompatConvertToSafePlaybackStateCompat, metadata, list, this.controllerCompat.getQueueTitle(), this.controllerCompat.getRepeatMode(), this.controllerCompat.getShuffleMode(), this.controllerCompat.getExtras()));
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void pause() {
        setPlayWhenReady(false);
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void play() {
        setPlayWhenReady(true);
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void prepare() {
        PlayerInfo playerInfo = this.controllerInfo.playerInfo;
        if (playerInfo.playbackState != 1) {
            return;
        }
        PlayerInfo playerInfoCopyWithPlaybackState = playerInfo.copyWithPlaybackState(playerInfo.timeline.isEmpty() ? 4 : 2, null);
        ControllerInfo controllerInfo = this.controllerInfo;
        updateStateMaskedControllerInfo(new ControllerInfo(playerInfoCopyWithPlaybackState, controllerInfo.availableSessionCommands, controllerInfo.availablePlayerCommands, controllerInfo.mediaButtonPreferences, controllerInfo.sessionExtras, null), null, null);
        if (this.controllerInfo.playerInfo.timeline.isEmpty()) {
            return;
        }
        initializeLegacyPlaylist();
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void release() throws RemoteException {
        Messenger messenger;
        ControllerCompatCallback controllerCompatCallback = this.controllerCompatCallback;
        if (this.released) {
            return;
        }
        this.released = true;
        MediaBrowserCompat mediaBrowserCompat = this.browserCompat;
        if (mediaBrowserCompat != null) {
            MediaBrowserCompat.MediaBrowserImplApi26 mediaBrowserImplApi26 = mediaBrowserCompat.impl;
            MediaBrowserCompat.ServiceBinderWrapper serviceBinderWrapper = mediaBrowserImplApi26.serviceBinderWrapper;
            if (serviceBinderWrapper != null && (messenger = mediaBrowserImplApi26.callbacksMessenger) != null) {
                try {
                    Message messageObtain = Message.obtain();
                    messageObtain.what = 7;
                    messageObtain.arg1 = 1;
                    messageObtain.replyTo = messenger;
                    serviceBinderWrapper.messenger.send(messageObtain);
                } catch (RemoteException unused) {
                    Log.i("MediaBrowserCompat", "Remote error unregistering client messenger.");
                }
            }
            mediaBrowserImplApi26.browserFwk.disconnect();
            this.browserCompat = null;
        }
        MediaControllerCompat mediaControllerCompat = this.controllerCompat;
        if (mediaControllerCompat != null) {
            if (mediaControllerCompat.registeredCallbacks.remove(controllerCompatCallback)) {
                try {
                    mediaControllerCompat.impl.unregisterCallback(controllerCompatCallback);
                } finally {
                    controllerCompatCallback.setHandler(null);
                }
            } else {
                Log.w("MediaControllerCompat", "the callback has never been registered");
            }
            controllerCompatCallback.pendingChangesHandler.removeCallbacksAndMessages(null);
            this.controllerCompat = null;
        }
        this.connected = false;
        this.listeners.release();
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void seekBack() {
        ((MediaControllerCompat.TransportControlsApi23) this.controllerCompat.getTransportControls()).controlsFwk.rewind();
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void seekForward() {
        ((MediaControllerCompat.TransportControlsApi23) this.controllerCompat.getTransportControls()).controlsFwk.fastForward();
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void seekTo(long j) {
        seekToInternal$1(getCurrentMediaItemIndex(), j);
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void seekToDefaultPosition() {
        seekToInternal$1(getCurrentMediaItemIndex(), 0L);
    }

    public final void seekToInternal$1(int i, long j) {
        Integer num;
        Integer num2;
        int i2;
        long j2;
        long j3;
        long j4;
        int i3 = i;
        long j5 = j;
        Preconditions.checkArgument(i3 >= 0);
        int currentMediaItemIndex = getCurrentMediaItemIndex();
        Timeline timeline = this.controllerInfo.playerInfo.timeline;
        if (timeline.isEmpty() || i3 < timeline.getWindowCount()) {
            PlayerInfo playerInfo = this.controllerInfo.playerInfo;
            if (playerInfo.sessionPositionInfo.isPlayingAd) {
                return;
            }
            if (i3 != currentMediaItemIndex) {
                long queueId = ((QueueTimeline) playerInfo.timeline).getQueueId(i3);
                if (queueId != -1) {
                    ((MediaControllerCompat.TransportControlsApi23) this.controllerCompat.getTransportControls()).controlsFwk.skipToQueueItem(queueId);
                    num = 2;
                } else {
                    Log.w("MCImplLegacy", "Cannot seek to new media item due to the missing queue Id at media item, mediaItemIndex=" + i3);
                    i3 = currentMediaItemIndex;
                    num = null;
                }
            } else {
                i3 = currentMediaItemIndex;
                num = null;
            }
            long currentPosition = getCurrentPosition();
            if (j5 == -9223372036854775807L) {
                num2 = null;
                j5 = currentPosition;
            } else {
                ((MediaControllerCompat.TransportControlsApi23) this.controllerCompat.getTransportControls()).controlsFwk.seekTo(j5);
                num2 = 1;
            }
            if (num == null) {
                long bufferedPosition = getBufferedPosition();
                long duration = getDuration();
                long jMax = j5 < currentPosition ? j5 : Math.max(j5, bufferedPosition);
                j2 = jMax;
                i2 = duration == -9223372036854775807L ? 0 : (int) ((100 * jMax) / duration);
                j3 = jMax - j5;
                j4 = duration;
            } else {
                i2 = 0;
                j2 = 0;
                j3 = 0;
                j4 = -9223372036854775807L;
            }
            PlayerInfo playerInfoCopyWithSessionPositionInfo = this.controllerInfo.playerInfo.copyWithSessionPositionInfo(new SessionPositionInfo(createPositionInfo(i3, !timeline.isEmpty() ? timeline.getWindow(i3, new Timeline.Window()).mediaItem : null, j5, false), false, SystemClock.elapsedRealtime(), j4, j2, i2, j3, -9223372036854775807L, j4, j2));
            if (playerInfoCopyWithSessionPositionInfo.playbackState != 1) {
                playerInfoCopyWithSessionPositionInfo = playerInfoCopyWithSessionPositionInfo.copyWithPlaybackState(2, null);
            }
            PlayerInfo playerInfo2 = playerInfoCopyWithSessionPositionInfo;
            ControllerInfo controllerInfo = this.controllerInfo;
            updateStateMaskedControllerInfo(new ControllerInfo(playerInfo2, controllerInfo.availableSessionCommands, controllerInfo.availablePlayerCommands, controllerInfo.mediaButtonPreferences, controllerInfo.sessionExtras, null), num2, num);
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void seekToNext() {
        ((MediaControllerCompat.TransportControlsApi23) this.controllerCompat.getTransportControls()).controlsFwk.skipToNext();
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void seekToNextMediaItem() {
        ((MediaControllerCompat.TransportControlsApi23) this.controllerCompat.getTransportControls()).controlsFwk.skipToNext();
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void seekToPrevious() {
        ((MediaControllerCompat.TransportControlsApi23) this.controllerCompat.getTransportControls()).controlsFwk.skipToPrevious();
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void seekToPreviousMediaItem() {
        ((MediaControllerCompat.TransportControlsApi23) this.controllerCompat.getTransportControls()).controlsFwk.skipToPrevious();
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final ListenableFuture sendCustomCommand(SessionCommand sessionCommand, Bundle bundle) {
        if (this.controllerCompat == null) {
            return Futures.immediateFuture(new SessionResult(-100));
        }
        if (bundle.isEmpty()) {
            bundle = sessionCommand.customExtras;
        } else if (!sessionCommand.customExtras.isEmpty()) {
            Bundle bundle2 = new Bundle(sessionCommand.customExtras);
            bundle2.putAll(bundle);
            bundle = bundle2;
        }
        this.controllerCompat.getTransportControls().sendCustomAction(sessionCommand.customAction, bundle);
        return Futures.immediateFuture(new SessionResult(0));
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    @Deprecated
    public void setDeviceMuted(boolean z) {
        if (z != isDeviceMuted()) {
            PlayerInfo playerInfoCopyWithDeviceVolume = this.controllerInfo.playerInfo.copyWithDeviceVolume(getDeviceVolume(), z);
            ControllerInfo controllerInfo = this.controllerInfo;
            updateStateMaskedControllerInfo(new ControllerInfo(playerInfoCopyWithDeviceVolume, controllerInfo.availableSessionCommands, controllerInfo.availablePlayerCommands, controllerInfo.mediaButtonPreferences, controllerInfo.sessionExtras, null), null, null);
        }
        this.controllerCompat.impl.controllerFwk.adjustVolume(z ? -100 : 100, 1);
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    @Deprecated
    public void setDeviceVolume(int i) {
        DeviceInfo deviceInfo = getDeviceInfo();
        int i2 = deviceInfo.minVolume;
        int i3 = deviceInfo.maxVolume;
        if (i2 <= i && (i3 == 0 || i <= i3)) {
            PlayerInfo playerInfoCopyWithDeviceVolume = this.controllerInfo.playerInfo.copyWithDeviceVolume(i, isDeviceMuted());
            ControllerInfo controllerInfo = this.controllerInfo;
            updateStateMaskedControllerInfo(new ControllerInfo(playerInfoCopyWithDeviceVolume, controllerInfo.availableSessionCommands, controllerInfo.availablePlayerCommands, controllerInfo.mediaButtonPreferences, controllerInfo.sessionExtras, null), null, null);
        }
        this.controllerCompat.impl.controllerFwk.setVolumeTo(i, 1);
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void setMediaItem(MediaItem mediaItem) {
        setMediaItems$1(ImmutableList.of((Object) mediaItem));
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void setMediaItems(List<MediaItem> list) {
        setMediaItems$1(list);
    }

    public final void setMediaItems$1(List list) {
        if (!list.isEmpty()) {
            QueueTimeline queueTimeline = QueueTimeline.DEFAULT;
            queueTimeline.getClass();
            ImmutableList.Builder builder = new ImmutableList.Builder();
            ImmutableList immutableList = queueTimeline.queuedMediaItems;
            builder.addAll$com$google$common$collect$ImmutableCollection$ArrayBasedBuilder(immutableList.subList(0, 0));
            for (int i = 0; i < list.size(); i++) {
                builder.add$com$google$common$collect$ImmutableCollection$ArrayBasedBuilder(new QueueTimeline.QueuedMediaItem((MediaItem) list.get(i), -1L, -9223372036854775807L));
            }
            builder.addAll$com$google$common$collect$ImmutableCollection$ArrayBasedBuilder(immutableList.subList(0, immutableList.size()));
            QueueTimeline queueTimeline2 = new QueueTimeline(builder.build(), queueTimeline.fakeQueuedMediaItem);
            PlayerInfo playerInfo = this.controllerInfo.playerInfo;
            SessionPositionInfo sessionPositionInfo = new SessionPositionInfo(createPositionInfo(0, (MediaItem) list.get(0), 0L, false), false, SystemClock.elapsedRealtime(), -9223372036854775807L, 0L, 0, 0L, -9223372036854775807L, -9223372036854775807L, 0L);
            playerInfo.getClass();
            PlayerInfo playerInfoBuild = new PlayerInfo.Builder(playerInfo).setTimeline(queueTimeline2).setSessionPositionInfo(sessionPositionInfo).setTimelineChangeReason(0).build();
            ControllerInfo controllerInfo = this.controllerInfo;
            updateStateMaskedControllerInfo(new ControllerInfo(playerInfoBuild, controllerInfo.availableSessionCommands, controllerInfo.availablePlayerCommands, controllerInfo.mediaButtonPreferences, controllerInfo.sessionExtras, null), null, null);
            if (this.controllerInfo.playerInfo.playbackState != 1) {
                initializeLegacyPlaylist();
                return;
            }
            return;
        }
        int windowCount = getCurrentTimeline().getWindowCount();
        int iMin = Math.min(Integer.MAX_VALUE, windowCount);
        if (windowCount <= 0 || iMin == 0) {
            return;
        }
        QueueTimeline queueTimeline3 = (QueueTimeline) this.controllerInfo.playerInfo.timeline;
        queueTimeline3.getClass();
        ImmutableList.Builder builder2 = new ImmutableList.Builder();
        ImmutableList immutableList2 = queueTimeline3.queuedMediaItems;
        builder2.addAll$com$google$common$collect$ImmutableCollection$ArrayBasedBuilder(immutableList2.subList(0, 0));
        builder2.addAll$com$google$common$collect$ImmutableCollection$ArrayBasedBuilder(immutableList2.subList(iMin, immutableList2.size()));
        QueueTimeline queueTimeline4 = new QueueTimeline(builder2.build(), queueTimeline3.fakeQueuedMediaItem);
        int currentMediaItemIndex = getCurrentMediaItemIndex();
        if (currentMediaItemIndex >= 0) {
            currentMediaItemIndex = currentMediaItemIndex < iMin ? -1 : currentMediaItemIndex - iMin;
        }
        if (currentMediaItemIndex == -1) {
            int windowCount2 = queueTimeline4.getWindowCount() - 1;
            String str = Util.DEVICE_DEBUG_INFO;
            currentMediaItemIndex = Math.max(0, Math.min(0, windowCount2));
            Log.w("MCImplLegacy", "Currently playing item is removed. Assumes item at " + currentMediaItemIndex + " is the new current item");
        }
        int i2 = currentMediaItemIndex;
        PlayerInfo playerInfo2 = this.controllerInfo.playerInfo;
        playerInfo2.getClass();
        PlayerInfo.Builder timelineChangeReason = new PlayerInfo.Builder(playerInfo2).setTimeline(queueTimeline4).setTimelineChangeReason(0);
        SessionPositionInfo sessionPositionInfo2 = playerInfo2.sessionPositionInfo;
        Player.PositionInfo positionInfo = sessionPositionInfo2.positionInfo;
        positionInfo.getClass();
        PlayerInfo playerInfoBuild2 = timelineChangeReason.setSessionPositionInfo(new SessionPositionInfo(new Player.PositionInfo(i2, positionInfo.mediaItem, positionInfo.periodIndex, positionInfo.positionMs, positionInfo.contentPositionMs, positionInfo.adGroupIndex, positionInfo.adIndexInAdGroup), sessionPositionInfo2.isPlayingAd, sessionPositionInfo2.eventTimeMs, sessionPositionInfo2.durationMs, sessionPositionInfo2.bufferedPositionMs, sessionPositionInfo2.bufferedPercentage, sessionPositionInfo2.totalBufferedDurationMs, sessionPositionInfo2.currentLiveOffsetMs, sessionPositionInfo2.contentDurationMs, sessionPositionInfo2.contentBufferedPositionMs)).build();
        ControllerInfo controllerInfo2 = this.controllerInfo;
        updateStateMaskedControllerInfo(new ControllerInfo(playerInfoBuild2, controllerInfo2.availableSessionCommands, controllerInfo2.availablePlayerCommands, controllerInfo2.mediaButtonPreferences, controllerInfo2.sessionExtras, null), null, null);
        if (this.controllerInfo.playerInfo.playbackState != 1) {
            for (int i3 = 0; i3 < iMin && i3 < this.legacyPlayerInfo.queue.size(); i3++) {
                MediaControllerCompat mediaControllerCompat = this.controllerCompat;
                MediaDescriptionCompat description = ((MediaSessionCompat.QueueItem) this.legacyPlayerInfo.queue.get(i3)).getDescription();
                MediaControllerCompat.MediaControllerImplApi29 mediaControllerImplApi29 = mediaControllerCompat.impl;
                if ((mediaControllerImplApi29.getFlags() & 4) == 0) {
                    Expressions$28$$ExternalSyntheticBUOutline0.m("This session doesn't support queue management operations");
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION", LegacyParcelableUtil.convert(description, android.support.v4.media.MediaDescriptionCompat.CREATOR));
                mediaControllerImplApi29.controllerFwk.sendCommand("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM", bundle, null);
            }
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void setPlayWhenReady(boolean z) {
        PlayerInfo playerInfo = this.controllerInfo.playerInfo;
        if (playerInfo.playWhenReady == z) {
            return;
        }
        this.currentPositionMs = MediaUtils.getUpdatedCurrentPositionMs(playerInfo, this.currentPositionMs, this.lastSetPlayWhenReadyCalledTimeMs, getInstance().getTimeDiffMs());
        this.lastSetPlayWhenReadyCalledTimeMs = SystemClock.elapsedRealtime();
        PlayerInfo playerInfo2 = this.controllerInfo.playerInfo;
        playerInfo2.getClass();
        boolean z2 = false;
        PlayerInfo.Builder playbackSuppressionReason = new PlayerInfo.Builder(playerInfo2).setPlayWhenReady(z).setPlayWhenReadyChangeReason(1).setPlaybackSuppressionReason(0);
        if (playerInfo2.playbackState == 3 && z) {
            z2 = true;
        }
        PlayerInfo playerInfoBuild = playbackSuppressionReason.setIsPlaying(z2).build();
        ControllerInfo controllerInfo = this.controllerInfo;
        updateStateMaskedControllerInfo(new ControllerInfo(playerInfoBuild, controllerInfo.availableSessionCommands, controllerInfo.availablePlayerCommands, controllerInfo.mediaButtonPreferences, controllerInfo.sessionExtras, null), null, null);
        PlayerInfo playerInfo3 = this.controllerInfo.playerInfo;
        if (playerInfo3.playbackState == 1 || playerInfo3.timeline.isEmpty()) {
            return;
        }
        MediaControllerCompat mediaControllerCompat = this.controllerCompat;
        if (z) {
            ((MediaControllerCompat.TransportControlsApi23) mediaControllerCompat.getTransportControls()).controlsFwk.play();
        } else {
            ((MediaControllerCompat.TransportControlsApi23) mediaControllerCompat.getTransportControls()).controlsFwk.pause();
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void setPlaybackParameters(PlaybackParameters playbackParameters) {
        if (!playbackParameters.equals(getPlaybackParameters())) {
            PlayerInfo playerInfo = this.controllerInfo.playerInfo;
            playerInfo.getClass();
            PlayerInfo playerInfoBuild = new PlayerInfo.Builder(playerInfo).setPlaybackParameters(playbackParameters).build();
            ControllerInfo controllerInfo = this.controllerInfo;
            updateStateMaskedControllerInfo(new ControllerInfo(playerInfoBuild, controllerInfo.availableSessionCommands, controllerInfo.availablePlayerCommands, controllerInfo.mediaButtonPreferences, controllerInfo.sessionExtras, null), null, null);
        }
        this.controllerCompat.getTransportControls().setPlaybackSpeed(playbackParameters.speed);
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void setPlaybackSpeed(float f) {
        if (f != getPlaybackParameters().speed) {
            PlayerInfo playerInfo = this.controllerInfo.playerInfo;
            PlaybackParameters playbackParameters = new PlaybackParameters(f);
            playerInfo.getClass();
            PlayerInfo playerInfoBuild = new PlayerInfo.Builder(playerInfo).setPlaybackParameters(playbackParameters).build();
            ControllerInfo controllerInfo = this.controllerInfo;
            updateStateMaskedControllerInfo(new ControllerInfo(playerInfoBuild, controllerInfo.availableSessionCommands, controllerInfo.availablePlayerCommands, controllerInfo.mediaButtonPreferences, controllerInfo.sessionExtras, null), null, null);
        }
        this.controllerCompat.getTransportControls().setPlaybackSpeed(f);
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void setPlaylistMetadata(MediaMetadata mediaMetadata) {
        Log.w("MCImplLegacy", "Session doesn't support setting playlist metadata");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0037  */
    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.google.common.util.concurrent.ListenableFuture setRating(androidx.media3.common.Rating r8) {
        /*
            r7 = this;
            androidx.media3.session.legacy.MediaControllerCompat r7 = r7.controllerCompat
            androidx.media3.session.legacy.MediaControllerCompat$TransportControls r7 = r7.getTransportControls()
            com.google.common.collect.ImmutableSet r0 = androidx.media3.session.LegacyConversions.KNOWN_METADATA_COMPAT_KEYS
            r0 = 0
            r1 = 0
            if (r8 != 0) goto Le
            goto L82
        Le:
            boolean r2 = r8 instanceof androidx.media3.common.HeartRating
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L16
            r5 = r4
            goto L38
        L16:
            boolean r2 = r8 instanceof androidx.media3.common.ThumbRating
            if (r2 == 0) goto L1c
            r5 = r3
            goto L38
        L1c:
            boolean r2 = r8 instanceof androidx.media3.common.StarRating
            if (r2 == 0) goto L31
            r2 = r8
            androidx.media3.common.StarRating r2 = (androidx.media3.common.StarRating) r2
            int r2 = r2.getMaxStars()
            r5 = 3
            if (r2 == r5) goto L38
            r5 = 4
            if (r2 == r5) goto L38
            r5 = 5
            if (r2 == r5) goto L38
            goto L37
        L31:
            boolean r2 = r8 instanceof androidx.media3.common.PercentageRating
            if (r2 == 0) goto L37
            r5 = 6
            goto L38
        L37:
            r5 = r0
        L38:
            boolean r2 = r8.isRated()
            if (r2 != 0) goto L4c
            switch(r5) {
                case 1: goto L44;
                case 2: goto L44;
                case 3: goto L44;
                case 4: goto L44;
                case 5: goto L44;
                case 6: goto L44;
                default: goto L41;
            }
        L41:
            android.os.Parcelable$Creator<androidx.media3.session.legacy.RatingCompat> r8 = androidx.media3.session.legacy.RatingCompat.CREATOR
            goto L82
        L44:
            androidx.media3.session.legacy.RatingCompat r1 = new androidx.media3.session.legacy.RatingCompat
            r8 = -1082130432(0xffffffffbf800000, float:-1.0)
            r1.<init>(r8, r5)
            goto L82
        L4c:
            r2 = 0
            r6 = 1065353216(0x3f800000, float:1.0)
            switch(r5) {
                case 1: goto L76;
                case 2: goto L69;
                case 3: goto L5e;
                case 4: goto L5e;
                case 5: goto L5e;
                case 6: goto L53;
                default: goto L52;
            }
        L52:
            goto L82
        L53:
            androidx.media3.common.PercentageRating r8 = (androidx.media3.common.PercentageRating) r8
            float r8 = r8.getPercent()
            androidx.media3.session.legacy.RatingCompat r1 = androidx.media3.session.legacy.RatingCompat.newPercentageRating(r8)
            goto L82
        L5e:
            androidx.media3.common.StarRating r8 = (androidx.media3.common.StarRating) r8
            float r8 = r8.getStarRating()
            androidx.media3.session.legacy.RatingCompat r1 = androidx.media3.session.legacy.RatingCompat.newStarRating(r8, r5)
            goto L82
        L69:
            androidx.media3.common.ThumbRating r8 = (androidx.media3.common.ThumbRating) r8
            boolean r8 = r8.isThumbsUp
            androidx.media3.session.legacy.RatingCompat r1 = new androidx.media3.session.legacy.RatingCompat
            if (r8 == 0) goto L72
            r2 = r6
        L72:
            r1.<init>(r2, r3)
            goto L82
        L76:
            androidx.media3.common.HeartRating r8 = (androidx.media3.common.HeartRating) r8
            boolean r8 = r8.isHeart
            androidx.media3.session.legacy.RatingCompat r1 = new androidx.media3.session.legacy.RatingCompat
            if (r8 == 0) goto L7f
            r2 = r6
        L7f:
            r1.<init>(r2, r4)
        L82:
            r7.setRating(r1)
            androidx.media3.session.SessionResult r7 = new androidx.media3.session.SessionResult
            r7.<init>(r0)
            com.google.common.util.concurrent.ImmediateFuture r7 = com.google.common.util.concurrent.Futures.immediateFuture(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.session.MediaControllerImplLegacy.setRating(androidx.media3.common.Rating):com.google.common.util.concurrent.ListenableFuture");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0058 A[PHI: r1
  0x0058: PHI (r1v1 int) = (r1v0 int), (r1v2 int) binds: [B:8:0x003a, B:10:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setRepeatMode(int r9) {
        /*
            r8 = this;
            int r0 = r8.getRepeatMode()
            if (r9 == r0) goto L2e
            androidx.media3.session.MediaControllerImplLegacy$ControllerInfo r1 = new androidx.media3.session.MediaControllerImplLegacy$ControllerInfo
            androidx.media3.session.MediaControllerImplLegacy$ControllerInfo r0 = r8.controllerInfo
            androidx.media3.session.PlayerInfo r0 = r0.playerInfo
            r0.getClass()
            androidx.media3.session.PlayerInfo$Builder r2 = new androidx.media3.session.PlayerInfo$Builder
            r2.<init>(r0)
            androidx.media3.session.PlayerInfo$Builder r0 = r2.setRepeatMode(r9)
            androidx.media3.session.PlayerInfo r2 = r0.build()
            androidx.media3.session.MediaControllerImplLegacy$ControllerInfo r0 = r8.controllerInfo
            androidx.media3.session.SessionCommands r3 = r0.availableSessionCommands
            androidx.media3.common.Player$Commands r4 = r0.availablePlayerCommands
            com.google.common.collect.ImmutableList r5 = r0.mediaButtonPreferences
            android.os.Bundle r6 = r0.sessionExtras
            r7 = 0
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r0 = 0
            r8.updateStateMaskedControllerInfo(r1, r0, r0)
        L2e:
            androidx.media3.session.legacy.MediaControllerCompat r8 = r8.controllerCompat
            androidx.media3.session.legacy.MediaControllerCompat$TransportControls r8 = r8.getTransportControls()
            com.google.common.collect.ImmutableSet r0 = androidx.media3.session.LegacyConversions.KNOWN_METADATA_COMPAT_KEYS
            r0 = 0
            if (r9 == 0) goto L59
            r1 = 1
            if (r9 == r1) goto L58
            r1 = 2
            if (r9 == r1) goto L58
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unrecognized RepeatMode: "
            r1.<init>(r2)
            r1.append(r9)
            java.lang.String r9 = " was converted to `PlaybackStateCompat.REPEAT_MODE_NONE`"
            r1.append(r9)
            java.lang.String r9 = r1.toString()
            java.lang.String r1 = "LegacyConversions"
            androidx.media3.common.util.Log.w(r1, r9)
            goto L59
        L58:
            r0 = r1
        L59:
            r8.setRepeatMode(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.session.MediaControllerImplLegacy.setRepeatMode(int):void");
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void setShuffleModeEnabled(boolean z) {
        if (z != getShuffleModeEnabled()) {
            PlayerInfo playerInfo = this.controllerInfo.playerInfo;
            playerInfo.getClass();
            PlayerInfo playerInfoBuild = new PlayerInfo.Builder(playerInfo).setShuffleModeEnabled(z).build();
            ControllerInfo controllerInfo = this.controllerInfo;
            updateStateMaskedControllerInfo(new ControllerInfo(playerInfoBuild, controllerInfo.availableSessionCommands, controllerInfo.availablePlayerCommands, controllerInfo.mediaButtonPreferences, controllerInfo.sessionExtras, null), null, null);
        }
        MediaControllerCompat.TransportControls transportControls = this.controllerCompat.getTransportControls();
        ImmutableSet immutableSet = LegacyConversions.KNOWN_METADATA_COMPAT_KEYS;
        transportControls.setShuffleMode(z ? 1 : 0);
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void setTrackSelectionParameters(TrackSelectionParameters trackSelectionParameters) {
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void setVideoSurface(Surface surface) {
        Log.w("MCImplLegacy", "Session doesn't support setting Surface");
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void setVideoSurfaceHolder(SurfaceHolder surfaceHolder) {
        Log.w("MCImplLegacy", "Session doesn't support setting SurfaceHolder");
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void setVideoSurfaceView(SurfaceView surfaceView) {
        Log.w("MCImplLegacy", "Session doesn't support setting SurfaceView");
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void setVideoTextureView(TextureView textureView) {
        Log.w("MCImplLegacy", "Session doesn't support setting TextureView");
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void setVolume(float f) {
        Log.w("MCImplLegacy", "Session doesn't support setting player volume");
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void stop() {
        PlayerInfo playerInfo = this.controllerInfo.playerInfo;
        if (playerInfo.playbackState == 1) {
            return;
        }
        SessionPositionInfo sessionPositionInfo = playerInfo.sessionPositionInfo;
        Player.PositionInfo positionInfo = sessionPositionInfo.positionInfo;
        boolean z = sessionPositionInfo.isPlayingAd;
        long j = sessionPositionInfo.durationMs;
        long j2 = positionInfo.positionMs;
        PlayerInfo playerInfoCopyWithSessionPositionInfo = playerInfo.copyWithSessionPositionInfo(new SessionPositionInfo(positionInfo, z, SystemClock.elapsedRealtime(), j, j2, MediaUtils.calculateBufferedPercentage(j2, j), 0L, -9223372036854775807L, j, j2));
        PlayerInfo playerInfo2 = this.controllerInfo.playerInfo;
        if (playerInfo2.playbackState != 1) {
            playerInfoCopyWithSessionPositionInfo = playerInfoCopyWithSessionPositionInfo.copyWithPlaybackState(1, playerInfo2.playerError);
        }
        PlayerInfo playerInfo3 = playerInfoCopyWithSessionPositionInfo;
        ControllerInfo controllerInfo = this.controllerInfo;
        updateStateMaskedControllerInfo(new ControllerInfo(playerInfo3, controllerInfo.availableSessionCommands, controllerInfo.availablePlayerCommands, controllerInfo.mediaButtonPreferences, controllerInfo.sessionExtras, null), null, null);
        ((MediaControllerCompat.TransportControlsApi23) this.controllerCompat.getTransportControls()).controlsFwk.stop();
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void unmute() {
        Log.w("MCImplLegacy", "Session doesn't support unmuting the player");
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x012b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateControllerInfo(boolean r17, androidx.media3.session.MediaControllerImplLegacy.LegacyPlayerInfo r18, boolean r19, androidx.media3.session.MediaControllerImplLegacy.ControllerInfo r20, java.lang.Integer r21, java.lang.Integer r22) {
        /*
            Method dump skipped, instructions count: 875
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.session.MediaControllerImplLegacy.updateControllerInfo(boolean, androidx.media3.session.MediaControllerImplLegacy$LegacyPlayerInfo, boolean, androidx.media3.session.MediaControllerImplLegacy$ControllerInfo, java.lang.Integer, java.lang.Integer):void");
    }

    public final void updateStateMaskedControllerInfo(ControllerInfo controllerInfo, Integer num, Integer num2) {
        updateControllerInfo(false, this.legacyPlayerInfo, false, controllerInfo, num, num2);
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void seekToDefaultPosition(int i) {
        seekToInternal$1(i, 0L);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class LegacyPlayerInfo {
        public MediaMetadataCompat mediaMetadataCompat;
        public MediaControllerCompat.PlaybackInfo playbackInfoCompat;
        public PlaybackStateCompat playbackStateCompat;
        public List queue;
        public CharSequence queueTitle;
        public int repeatMode;
        public Bundle sessionExtras;
        public int shuffleMode;

        public LegacyPlayerInfo(MediaControllerCompat.PlaybackInfo playbackInfo, PlaybackStateCompat playbackStateCompat, MediaMetadataCompat mediaMetadataCompat, List list, CharSequence charSequence, int i, int i2, Bundle bundle) {
            this.playbackInfoCompat = playbackInfo;
            this.playbackStateCompat = playbackStateCompat;
            this.mediaMetadataCompat = mediaMetadataCompat;
            list.getClass();
            this.queue = list;
            this.queueTitle = charSequence;
            this.repeatMode = i;
            this.shuffleMode = i2;
            this.sessionExtras = bundle == null ? Bundle.EMPTY : bundle;
        }

        public LegacyPlayerInfo() {
            this.playbackInfoCompat = null;
            this.playbackStateCompat = null;
            this.mediaMetadataCompat = null;
            this.queue = Collections.EMPTY_LIST;
            this.queueTitle = null;
            this.repeatMode = 0;
            this.shuffleMode = 0;
            this.sessionExtras = Bundle.EMPTY;
        }
    }
}
