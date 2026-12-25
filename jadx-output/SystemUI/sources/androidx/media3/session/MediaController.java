package androidx.media3.session;

import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.collection.ArrayMap;
import androidx.collection.ArraySet;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.DeviceInfo;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaLibraryInfo;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Player;
import androidx.media3.common.Rating;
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
import androidx.media3.datasource.DataSourceBitmapLoader;
import androidx.media3.session.MediaControllerImplBase;
import androidx.media3.session.MediaControllerImplLegacy;
import androidx.media3.session.PlayerInfo;
import androidx.media3.session.legacy.MediaBrowserCompat;
import androidx.media3.session.legacy.MediaControllerCompat;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ImmediateFuture;
import com.google.common.util.concurrent.ListenableFuture;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MediaController implements Player {
    public Handler applicationHandler;
    public MediaControllerHolder connectionCallback;
    public boolean connectionNotified;
    public MediaControllerImpl impl;
    public Listener listener;
    public int maxCommandsForMediaItems;
    public boolean released;
    public long timeDiffMs;
    public Timeline.Window window;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder {
        public Looper applicationLooper;
        public BitmapLoader bitmapLoader;
        public Bundle connectionHints;
        public Context context;
        public Listener listener;
        public int maxCommandsForMediaItems;
        public long platformSessionCallbackAggregationTimeoutMs;
        public SessionToken token;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: androidx.media3.session.MediaController$Builder$1, reason: invalid class name */
        public final class AnonymousClass1 implements Listener {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final MediaControllerHolder buildAsync() {
            MediaControllerImplBase mediaControllerImplBase;
            Looper looper = this.applicationLooper;
            MediaControllerHolder mediaControllerHolder = new MediaControllerHolder();
            mediaControllerHolder.handler = new Handler(looper);
            VarHandle.storeStoreFence();
            SessionToken sessionToken = this.token;
            if (sessionToken.impl.isLegacySession() && this.bitmapLoader == null) {
                DataSourceBitmapLoader dataSourceBitmapLoader = new DataSourceBitmapLoader(new DataSourceBitmapLoader.Builder(this.context));
                CacheBitmapLoader cacheBitmapLoader = new CacheBitmapLoader();
                cacheBitmapLoader.bitmapLoader = dataSourceBitmapLoader;
                VarHandle.storeStoreFence();
                this.bitmapLoader = cacheBitmapLoader;
            }
            Context context = this.context;
            Bundle bundle = this.connectionHints;
            Listener listener = this.listener;
            Looper looper2 = this.applicationLooper;
            BitmapLoader bitmapLoader = this.bitmapLoader;
            int i = this.maxCommandsForMediaItems;
            long j = this.platformSessionCallbackAggregationTimeoutMs;
            MediaController mediaController = new MediaController();
            context.getClass();
            Log.i("MediaController", "Init " + Integer.toHexString(System.identityHashCode(mediaController)) + " [AndroidXMedia3/1.9.3] [" + Util.DEVICE_DEBUG_INFO + "]");
            mediaController.window = new Timeline.Window();
            mediaController.timeDiffMs = -9223372036854775807L;
            mediaController.listener = listener;
            mediaController.applicationHandler = new Handler(looper2);
            mediaController.connectionCallback = mediaControllerHolder;
            mediaController.maxCommandsForMediaItems = i;
            if (sessionToken.impl.isLegacySession()) {
                bitmapLoader.getClass();
                MediaControllerImplLegacy mediaControllerImplLegacy = new MediaControllerImplLegacy();
                mediaControllerImplLegacy.legacyPlayerInfo = new MediaControllerImplLegacy.LegacyPlayerInfo();
                mediaControllerImplLegacy.pendingLegacyPlayerInfo = new MediaControllerImplLegacy.LegacyPlayerInfo();
                MediaControllerImplLegacy.ControllerInfo controllerInfo = new MediaControllerImplLegacy.ControllerInfo();
                PlayerInfo playerInfo = PlayerInfo.DEFAULT;
                QueueTimeline queueTimeline = QueueTimeline.DEFAULT;
                playerInfo.getClass();
                controllerInfo.playerInfo = new PlayerInfo.Builder(playerInfo).setTimeline(queueTimeline).build();
                controllerInfo.availableSessionCommands = SessionCommands.EMPTY;
                controllerInfo.availablePlayerCommands = Player.Commands.EMPTY;
                controllerInfo.mediaButtonPreferences = ImmutableList.of();
                controllerInfo.sessionExtras = Bundle.EMPTY;
                controllerInfo.sessionError = null;
                VarHandle.storeStoreFence();
                mediaControllerImplLegacy.controllerInfo = controllerInfo;
                MediaControllerImplBase$$ExternalSyntheticLambda11 mediaControllerImplBase$$ExternalSyntheticLambda11 = new MediaControllerImplBase$$ExternalSyntheticLambda11();
                VarHandle.storeStoreFence();
                mediaControllerImplLegacy.listeners = new ListenerSet(looper2, mediaControllerImplBase$$ExternalSyntheticLambda11);
                mediaControllerImplLegacy.context = context;
                mediaControllerImplLegacy.instance = mediaController;
                MediaControllerImplLegacy.ControllerCompatCallback controllerCompatCallback = new MediaControllerImplLegacy.ControllerCompatCallback();
                controllerCompatCallback.this$0 = mediaControllerImplLegacy;
                MediaControllerCompat.Callback.MediaControllerCallback mediaControllerCallback = new MediaControllerCompat.Callback.MediaControllerCallback();
                mediaControllerCallback.callback = new WeakReference(controllerCompatCallback);
                VarHandle.storeStoreFence();
                controllerCompatCallback.callbackFwk = mediaControllerCallback;
                MediaControllerImplLegacy$ControllerCompatCallback$$ExternalSyntheticLambda0 mediaControllerImplLegacy$ControllerCompatCallback$$ExternalSyntheticLambda0 = new MediaControllerImplLegacy$ControllerCompatCallback$$ExternalSyntheticLambda0();
                mediaControllerImplLegacy$ControllerCompatCallback$$ExternalSyntheticLambda0.f$0 = controllerCompatCallback;
                VarHandle.storeStoreFence();
                controllerCompatCallback.pendingChangesHandler = new Handler(looper2, mediaControllerImplLegacy$ControllerCompatCallback$$ExternalSyntheticLambda0);
                VarHandle.storeStoreFence();
                mediaControllerImplLegacy.controllerCompatCallback = controllerCompatCallback;
                mediaControllerImplLegacy.token = sessionToken;
                mediaControllerImplLegacy.connectionHints = bundle;
                mediaControllerImplLegacy.bitmapLoader = bitmapLoader;
                mediaControllerImplLegacy.platformSessionCallbackAggregationTimeoutMs = j;
                mediaControllerImplLegacy.currentPositionMs = -9223372036854775807L;
                mediaControllerImplLegacy.lastSetPlayWhenReadyCalledTimeMs = -9223372036854775807L;
                ImmutableList.of();
                VarHandle.storeStoreFence();
                mediaControllerImplBase = mediaControllerImplLegacy;
            } else {
                MediaControllerImplBase mediaControllerImplBase2 = new MediaControllerImplBase();
                mediaControllerImplBase2.playerInfo = PlayerInfo.DEFAULT;
                mediaControllerImplBase2.surfaceSize = Size.UNKNOWN;
                mediaControllerImplBase2.sessionCommands = SessionCommands.EMPTY;
                mediaControllerImplBase2.customLayoutOriginal = ImmutableList.of();
                mediaControllerImplBase2.mediaButtonPreferencesOriginal = ImmutableList.of();
                mediaControllerImplBase2.resolvedMediaButtonPreferences = ImmutableList.of();
                mediaControllerImplBase2.resolvedCustomLayout = ImmutableList.of();
                ImmutableMap.of();
                Player.Commands commands = Player.Commands.EMPTY;
                mediaControllerImplBase2.playerCommandsFromSession = commands;
                mediaControllerImplBase2.playerCommandsFromPlayer = commands;
                mediaControllerImplBase2.intersectedPlayerCommands = MediaControllerImplBase.createIntersectedCommandsEnsuringCommandReleaseAvailable(commands, commands);
                MediaControllerImplBase$$ExternalSyntheticLambda11 mediaControllerImplBase$$ExternalSyntheticLambda112 = new MediaControllerImplBase$$ExternalSyntheticLambda11();
                VarHandle.storeStoreFence();
                mediaControllerImplBase2.listeners = new ListenerSet(looper2, mediaControllerImplBase$$ExternalSyntheticLambda112);
                mediaControllerImplBase2.fallbackPlaybackInfoUpdateHandler = new Handler(looper2);
                mediaControllerImplBase2.instance = mediaController;
                mediaControllerImplBase2.context = context;
                SequencedFutureManager sequencedFutureManager = new SequencedFutureManager();
                sequencedFutureManager.lock = new Object();
                sequencedFutureManager.seqToFutureMap = new ArrayMap(0);
                VarHandle.storeStoreFence();
                mediaControllerImplBase2.sequencedFutureManager = sequencedFutureManager;
                mediaControllerImplBase2.controllerStub = new MediaControllerStub(mediaControllerImplBase2);
                mediaControllerImplBase2.pendingMaskingSequencedFutureNumbers = new ArraySet(0);
                mediaControllerImplBase2.token = sessionToken;
                mediaControllerImplBase2.connectionHints = bundle;
                MediaControllerImplBase$$ExternalSyntheticLambda19 mediaControllerImplBase$$ExternalSyntheticLambda19 = new MediaControllerImplBase$$ExternalSyntheticLambda19();
                mediaControllerImplBase$$ExternalSyntheticLambda19.f$0 = mediaControllerImplBase2;
                VarHandle.storeStoreFence();
                mediaControllerImplBase2.deathRecipient = mediaControllerImplBase$$ExternalSyntheticLambda19;
                MediaControllerImplBase.SurfaceCallback surfaceCallback = new MediaControllerImplBase.SurfaceCallback();
                surfaceCallback.this$0 = mediaControllerImplBase2;
                VarHandle.storeStoreFence();
                mediaControllerImplBase2.surfaceCallback = surfaceCallback;
                mediaControllerImplBase2.sessionExtras = Bundle.EMPTY;
                mediaControllerImplBase2.serviceConnection = sessionToken.getType() != 0 ? new MediaControllerImplBase.SessionServiceConnection(bundle, mediaControllerImplBase2) : null;
                MediaControllerImplBase.FlushCommandQueueHandler flushCommandQueueHandler = new MediaControllerImplBase.FlushCommandQueueHandler();
                flushCommandQueueHandler.this$0 = mediaControllerImplBase2;
                MediaControllerImplBase$FlushCommandQueueHandler$$ExternalSyntheticLambda0 mediaControllerImplBase$FlushCommandQueueHandler$$ExternalSyntheticLambda0 = new MediaControllerImplBase$FlushCommandQueueHandler$$ExternalSyntheticLambda0();
                mediaControllerImplBase$FlushCommandQueueHandler$$ExternalSyntheticLambda0.f$0 = flushCommandQueueHandler;
                VarHandle.storeStoreFence();
                flushCommandQueueHandler.handler = new Handler(looper2, mediaControllerImplBase$FlushCommandQueueHandler$$ExternalSyntheticLambda0);
                VarHandle.storeStoreFence();
                mediaControllerImplBase2.flushCommandQueueHandler = flushCommandQueueHandler;
                mediaControllerImplBase2.currentPositionMs = -9223372036854775807L;
                mediaControllerImplBase2.lastSetPlayWhenReadyCalledTimeMs = -9223372036854775807L;
                mediaControllerImplBase2.pendingCustomActionProgressListeners = new SparseArray();
                VarHandle.storeStoreFence();
                mediaControllerImplBase = mediaControllerImplBase2;
            }
            mediaController.impl = mediaControllerImplBase;
            mediaControllerImplBase.connect();
            VarHandle.storeStoreFence();
            Handler handler = new Handler(this.applicationLooper);
            MediaController$Builder$$ExternalSyntheticLambda0 mediaController$Builder$$ExternalSyntheticLambda0 = new MediaController$Builder$$ExternalSyntheticLambda0();
            mediaController$Builder$$ExternalSyntheticLambda0.f$0 = mediaControllerHolder;
            mediaController$Builder$$ExternalSyntheticLambda0.f$1 = mediaController;
            VarHandle.storeStoreFence();
            Util.postOrRun(handler, mediaController$Builder$$ExternalSyntheticLambda0);
            return mediaControllerHolder;
        }

        public Builder setApplicationLooper(Looper looper) {
            looper.getClass();
            this.applicationLooper = looper;
            return this;
        }

        public Builder setBitmapLoader(BitmapLoader bitmapLoader) {
            bitmapLoader.getClass();
            this.bitmapLoader = bitmapLoader;
            return this;
        }

        public Builder setConnectionHints(Bundle bundle) {
            bundle.getClass();
            this.connectionHints = new Bundle(bundle);
            return this;
        }

        public Builder setListener(Listener listener) {
            listener.getClass();
            this.listener = listener;
            return this;
        }

        public Builder setMaxCommandsForMediaItems(int i) {
            Preconditions.checkArgument(i >= 0);
            this.maxCommandsForMediaItems = i;
            return this;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Listener {
        static ImmediateFuture onCustomCommand() {
            return Futures.immediateFuture(new SessionResult(-6));
        }

        static ImmediateFuture onSetCustomLayout() {
            return Futures.immediateFuture(new SessionResult(-6));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface MediaControllerImpl {
        void connect();

        AudioAttributes getAudioAttributes();

        int getAudioSessionId();

        Player.Commands getAvailableCommands();

        SessionCommands getAvailableSessionCommands();

        IMediaController getBinder();

        MediaBrowserCompat getBrowserCompat();

        int getBufferedPercentage();

        long getBufferedPosition();

        SessionToken getConnectedToken();

        Bundle getConnectionHints();

        long getContentBufferedPosition();

        long getContentDuration();

        long getContentPosition();

        Context getContext();

        int getCurrentAdGroupIndex();

        int getCurrentAdIndexInAdGroup();

        CueGroup getCurrentCues();

        long getCurrentLiveOffset();

        int getCurrentMediaItemIndex();

        int getCurrentPeriodIndex();

        long getCurrentPosition();

        Timeline getCurrentTimeline();

        Tracks getCurrentTracks();

        ImmutableList<CommandButton> getCustomLayout();

        DeviceInfo getDeviceInfo();

        int getDeviceVolume();

        long getDuration();

        long getMaxSeekToPreviousPosition();

        ImmutableList<CommandButton> getMediaButtonPreferences();

        MediaMetadata getMediaMetadata();

        int getNextMediaItemIndex();

        boolean getPlayWhenReady();

        PlaybackParameters getPlaybackParameters();

        int getPlaybackState();

        int getPlaybackSuppressionReason();

        PlaybackException getPlayerError();

        MediaMetadata getPlaylistMetadata();

        int getPreviousMediaItemIndex();

        int getRepeatMode();

        long getSeekBackIncrement();

        long getSeekForwardIncrement();

        PendingIntent getSessionActivity();

        Bundle getSessionExtras();

        boolean getShuffleModeEnabled();

        Size getSurfaceSize();

        long getTotalBufferedDuration();

        TrackSelectionParameters getTrackSelectionParameters();

        VideoSize getVideoSize();

        float getVolume();

        boolean isConnected();

        boolean isPlaying();

        void mute();

        void pause();

        void play();

        void prepare();

        void release();

        void seekBack();

        void seekForward();

        void seekTo(long j);

        void seekToDefaultPosition();

        void seekToDefaultPosition(int i);

        void seekToNext();

        void seekToNextMediaItem();

        void seekToPrevious();

        void seekToPreviousMediaItem();

        ListenableFuture sendCustomCommand(SessionCommand sessionCommand, Bundle bundle);

        void setDeviceMuted(boolean z);

        void setDeviceVolume(int i);

        void setMediaItem(MediaItem mediaItem);

        void setMediaItems(List<MediaItem> list);

        void setPlayWhenReady(boolean z);

        void setPlaybackParameters(PlaybackParameters playbackParameters);

        void setPlaybackSpeed(float f);

        void setPlaylistMetadata(MediaMetadata mediaMetadata);

        ListenableFuture setRating(Rating rating);

        void setRepeatMode(int i);

        void setShuffleModeEnabled(boolean z);

        void setTrackSelectionParameters(TrackSelectionParameters trackSelectionParameters);

        void setVideoSurface(Surface surface);

        void setVideoSurfaceHolder(SurfaceHolder surfaceHolder);

        void setVideoSurfaceView(SurfaceView surfaceView);

        void setVideoTextureView(TextureView textureView);

        void setVolume(float f);

        void stop();

        void unmute();
    }

    @Override // androidx.media3.common.Player
    public final Looper getApplicationLooper() {
        return this.applicationHandler.getLooper();
    }

    @Override // androidx.media3.common.Player
    public final AudioAttributes getAudioAttributes() {
        verifyApplicationThread();
        MediaControllerImpl mediaControllerImpl = this.impl;
        return !mediaControllerImpl.isConnected() ? AudioAttributes.DEFAULT : mediaControllerImpl.getAudioAttributes();
    }

    @Override // androidx.media3.common.Player
    public final int getAudioSessionId() {
        verifyApplicationThread();
        MediaControllerImpl mediaControllerImpl = this.impl;
        if (mediaControllerImpl.isConnected()) {
            return mediaControllerImpl.getAudioSessionId();
        }
        return 0;
    }

    @Override // androidx.media3.common.Player
    public final Player.Commands getAvailableCommands() {
        verifyApplicationThread();
        MediaControllerImpl mediaControllerImpl = this.impl;
        return !mediaControllerImpl.isConnected() ? Player.Commands.EMPTY : mediaControllerImpl.getAvailableCommands();
    }

    public final SessionCommands getAvailableSessionCommands() {
        verifyApplicationThread();
        MediaControllerImpl mediaControllerImpl = this.impl;
        return !mediaControllerImpl.isConnected() ? SessionCommands.EMPTY : mediaControllerImpl.getAvailableSessionCommands();
    }

    public final IMediaController getBinder() {
        return this.impl.getBinder();
    }

    @Override // androidx.media3.common.Player
    public final int getBufferedPercentage() {
        verifyApplicationThread();
        MediaControllerImpl mediaControllerImpl = this.impl;
        if (mediaControllerImpl.isConnected()) {
            return mediaControllerImpl.getBufferedPercentage();
        }
        return 0;
    }

    @Override // androidx.media3.common.Player
    public final long getBufferedPosition() {
        verifyApplicationThread();
        MediaControllerImpl mediaControllerImpl = this.impl;
        if (mediaControllerImpl.isConnected()) {
            return mediaControllerImpl.getBufferedPosition();
        }
        return 0L;
    }

    public final SessionToken getConnectedToken() {
        MediaControllerImpl mediaControllerImpl = this.impl;
        if (mediaControllerImpl.isConnected()) {
            return mediaControllerImpl.getConnectedToken();
        }
        return null;
    }

    public Bundle getConnectionHints() {
        return this.impl.getConnectionHints();
    }

    @Override // androidx.media3.common.Player
    public final long getContentBufferedPosition() {
        verifyApplicationThread();
        MediaControllerImpl mediaControllerImpl = this.impl;
        if (mediaControllerImpl.isConnected()) {
            return mediaControllerImpl.getContentBufferedPosition();
        }
        return 0L;
    }

    @Override // androidx.media3.common.Player
    public final long getContentDuration() {
        verifyApplicationThread();
        MediaControllerImpl mediaControllerImpl = this.impl;
        if (mediaControllerImpl.isConnected()) {
            return mediaControllerImpl.getContentDuration();
        }
        return -9223372036854775807L;
    }

    @Override // androidx.media3.common.Player
    public final long getContentPosition() {
        verifyApplicationThread();
        MediaControllerImpl mediaControllerImpl = this.impl;
        if (mediaControllerImpl.isConnected()) {
            return mediaControllerImpl.getContentPosition();
        }
        return 0L;
    }

    @Override // androidx.media3.common.Player
    public final int getCurrentAdGroupIndex() {
        verifyApplicationThread();
        MediaControllerImpl mediaControllerImpl = this.impl;
        if (mediaControllerImpl.isConnected()) {
            return mediaControllerImpl.getCurrentAdGroupIndex();
        }
        return -1;
    }

    @Override // androidx.media3.common.Player
    public final int getCurrentAdIndexInAdGroup() {
        verifyApplicationThread();
        MediaControllerImpl mediaControllerImpl = this.impl;
        if (mediaControllerImpl.isConnected()) {
            return mediaControllerImpl.getCurrentAdIndexInAdGroup();
        }
        return -1;
    }

    @Override // androidx.media3.common.Player
    public final CueGroup getCurrentCues() {
        verifyApplicationThread();
        MediaControllerImpl mediaControllerImpl = this.impl;
        return mediaControllerImpl.isConnected() ? mediaControllerImpl.getCurrentCues() : CueGroup.EMPTY_TIME_ZERO;
    }

    @Override // androidx.media3.common.Player
    public final long getCurrentLiveOffset() {
        verifyApplicationThread();
        MediaControllerImpl mediaControllerImpl = this.impl;
        if (mediaControllerImpl.isConnected()) {
            return mediaControllerImpl.getCurrentLiveOffset();
        }
        return -9223372036854775807L;
    }

    @Override // androidx.media3.common.Player
    public final Object getCurrentManifest() {
        return null;
    }

    @Override // androidx.media3.common.Player
    public final MediaItem getCurrentMediaItem() {
        Timeline currentTimeline = getCurrentTimeline();
        if (currentTimeline.isEmpty()) {
            return null;
        }
        return currentTimeline.getWindow(getCurrentMediaItemIndex(), this.window).mediaItem;
    }

    @Override // androidx.media3.common.Player
    public final int getCurrentMediaItemIndex() {
        verifyApplicationThread();
        MediaControllerImpl mediaControllerImpl = this.impl;
        if (mediaControllerImpl.isConnected()) {
            return mediaControllerImpl.getCurrentMediaItemIndex();
        }
        return -1;
    }

    @Override // androidx.media3.common.Player
    public final int getCurrentPeriodIndex() {
        verifyApplicationThread();
        MediaControllerImpl mediaControllerImpl = this.impl;
        if (mediaControllerImpl.isConnected()) {
            return mediaControllerImpl.getCurrentPeriodIndex();
        }
        return -1;
    }

    @Override // androidx.media3.common.Player
    public final long getCurrentPosition() {
        verifyApplicationThread();
        MediaControllerImpl mediaControllerImpl = this.impl;
        if (mediaControllerImpl.isConnected()) {
            return mediaControllerImpl.getCurrentPosition();
        }
        return 0L;
    }

    @Override // androidx.media3.common.Player
    public final Timeline getCurrentTimeline() {
        verifyApplicationThread();
        MediaControllerImpl mediaControllerImpl = this.impl;
        return mediaControllerImpl.isConnected() ? mediaControllerImpl.getCurrentTimeline() : Timeline.EMPTY;
    }

    @Override // androidx.media3.common.Player
    public final Tracks getCurrentTracks() {
        verifyApplicationThread();
        MediaControllerImpl mediaControllerImpl = this.impl;
        return mediaControllerImpl.isConnected() ? mediaControllerImpl.getCurrentTracks() : Tracks.EMPTY;
    }

    @Override // androidx.media3.common.Player
    @Deprecated
    public final int getCurrentWindowIndex() {
        return getCurrentMediaItemIndex();
    }

    public final ImmutableList<CommandButton> getCustomLayout() {
        verifyApplicationThread();
        MediaControllerImpl mediaControllerImpl = this.impl;
        return mediaControllerImpl.isConnected() ? mediaControllerImpl.getCustomLayout() : ImmutableList.of();
    }

    @Override // androidx.media3.common.Player
    public final DeviceInfo getDeviceInfo() {
        verifyApplicationThread();
        MediaControllerImpl mediaControllerImpl = this.impl;
        return !mediaControllerImpl.isConnected() ? DeviceInfo.UNKNOWN : mediaControllerImpl.getDeviceInfo();
    }

    @Override // androidx.media3.common.Player
    public final int getDeviceVolume() {
        verifyApplicationThread();
        MediaControllerImpl mediaControllerImpl = this.impl;
        if (mediaControllerImpl.isConnected()) {
            return mediaControllerImpl.getDeviceVolume();
        }
        return 0;
    }

    @Override // androidx.media3.common.Player
    public final long getDuration() {
        verifyApplicationThread();
        MediaControllerImpl mediaControllerImpl = this.impl;
        if (mediaControllerImpl.isConnected()) {
            return mediaControllerImpl.getDuration();
        }
        return -9223372036854775807L;
    }

    public int getMaxCommandsForMediaItems() {
        return this.maxCommandsForMediaItems;
    }

    @Override // androidx.media3.common.Player
    public final long getMaxSeekToPreviousPosition() {
        verifyApplicationThread();
        MediaControllerImpl mediaControllerImpl = this.impl;
        if (mediaControllerImpl.isConnected()) {
            return mediaControllerImpl.getMaxSeekToPreviousPosition();
        }
        return 0L;
    }

    public final ImmutableList<CommandButton> getMediaButtonPreferences() {
        verifyApplicationThread();
        MediaControllerImpl mediaControllerImpl = this.impl;
        return mediaControllerImpl.isConnected() ? mediaControllerImpl.getMediaButtonPreferences() : ImmutableList.of();
    }

    @Override // androidx.media3.common.Player
    public final int getMediaItemCount() {
        return getCurrentTimeline().getWindowCount();
    }

    @Override // androidx.media3.common.Player
    public final MediaMetadata getMediaMetadata() {
        verifyApplicationThread();
        MediaControllerImpl mediaControllerImpl = this.impl;
        return mediaControllerImpl.isConnected() ? mediaControllerImpl.getMediaMetadata() : MediaMetadata.EMPTY;
    }

    @Override // androidx.media3.common.Player
    public final int getNextMediaItemIndex() {
        verifyApplicationThread();
        MediaControllerImpl mediaControllerImpl = this.impl;
        if (mediaControllerImpl.isConnected()) {
            return mediaControllerImpl.getNextMediaItemIndex();
        }
        return -1;
    }

    @Override // androidx.media3.common.Player
    @Deprecated
    public final int getNextWindowIndex() {
        return getNextMediaItemIndex();
    }

    @Override // androidx.media3.common.Player
    public final boolean getPlayWhenReady() {
        verifyApplicationThread();
        MediaControllerImpl mediaControllerImpl = this.impl;
        return mediaControllerImpl.isConnected() && mediaControllerImpl.getPlayWhenReady();
    }

    @Override // androidx.media3.common.Player
    public final PlaybackParameters getPlaybackParameters() {
        verifyApplicationThread();
        MediaControllerImpl mediaControllerImpl = this.impl;
        return mediaControllerImpl.isConnected() ? mediaControllerImpl.getPlaybackParameters() : PlaybackParameters.DEFAULT;
    }

    @Override // androidx.media3.common.Player
    public final int getPlaybackState() {
        verifyApplicationThread();
        MediaControllerImpl mediaControllerImpl = this.impl;
        if (mediaControllerImpl.isConnected()) {
            return mediaControllerImpl.getPlaybackState();
        }
        return 1;
    }

    @Override // androidx.media3.common.Player
    public final int getPlaybackSuppressionReason() {
        verifyApplicationThread();
        MediaControllerImpl mediaControllerImpl = this.impl;
        if (mediaControllerImpl.isConnected()) {
            return mediaControllerImpl.getPlaybackSuppressionReason();
        }
        return 0;
    }

    @Override // androidx.media3.common.Player
    public final PlaybackException getPlayerError() {
        verifyApplicationThread();
        MediaControllerImpl mediaControllerImpl = this.impl;
        if (mediaControllerImpl.isConnected()) {
            return mediaControllerImpl.getPlayerError();
        }
        return null;
    }

    @Override // androidx.media3.common.Player
    public final MediaMetadata getPlaylistMetadata() {
        verifyApplicationThread();
        MediaControllerImpl mediaControllerImpl = this.impl;
        return mediaControllerImpl.isConnected() ? mediaControllerImpl.getPlaylistMetadata() : MediaMetadata.EMPTY;
    }

    @Override // androidx.media3.common.Player
    public final int getPreviousMediaItemIndex() {
        verifyApplicationThread();
        MediaControllerImpl mediaControllerImpl = this.impl;
        if (mediaControllerImpl.isConnected()) {
            return mediaControllerImpl.getPreviousMediaItemIndex();
        }
        return -1;
    }

    @Override // androidx.media3.common.Player
    @Deprecated
    public final int getPreviousWindowIndex() {
        return getPreviousMediaItemIndex();
    }

    @Override // androidx.media3.common.Player
    public final int getRepeatMode() {
        verifyApplicationThread();
        MediaControllerImpl mediaControllerImpl = this.impl;
        if (mediaControllerImpl.isConnected()) {
            return mediaControllerImpl.getRepeatMode();
        }
        return 0;
    }

    @Override // androidx.media3.common.Player
    public final long getSeekBackIncrement() {
        verifyApplicationThread();
        MediaControllerImpl mediaControllerImpl = this.impl;
        if (mediaControllerImpl.isConnected()) {
            return mediaControllerImpl.getSeekBackIncrement();
        }
        return 0L;
    }

    @Override // androidx.media3.common.Player
    public final long getSeekForwardIncrement() {
        verifyApplicationThread();
        MediaControllerImpl mediaControllerImpl = this.impl;
        if (mediaControllerImpl.isConnected()) {
            return mediaControllerImpl.getSeekForwardIncrement();
        }
        return 0L;
    }

    public final PendingIntent getSessionActivity() {
        MediaControllerImpl mediaControllerImpl = this.impl;
        if (mediaControllerImpl.isConnected()) {
            return mediaControllerImpl.getSessionActivity();
        }
        return null;
    }

    public final Bundle getSessionExtras() {
        verifyApplicationThread();
        MediaControllerImpl mediaControllerImpl = this.impl;
        return mediaControllerImpl.isConnected() ? mediaControllerImpl.getSessionExtras() : Bundle.EMPTY;
    }

    @Override // androidx.media3.common.Player
    public final boolean getShuffleModeEnabled() {
        verifyApplicationThread();
        MediaControllerImpl mediaControllerImpl = this.impl;
        return mediaControllerImpl.isConnected() && mediaControllerImpl.getShuffleModeEnabled();
    }

    @Override // androidx.media3.common.Player
    public final Size getSurfaceSize() {
        verifyApplicationThread();
        MediaControllerImpl mediaControllerImpl = this.impl;
        return mediaControllerImpl.isConnected() ? mediaControllerImpl.getSurfaceSize() : Size.UNKNOWN;
    }

    public final long getTimeDiffMs() {
        return this.timeDiffMs;
    }

    @Override // androidx.media3.common.Player
    public final long getTotalBufferedDuration() {
        verifyApplicationThread();
        MediaControllerImpl mediaControllerImpl = this.impl;
        if (mediaControllerImpl.isConnected()) {
            return mediaControllerImpl.getTotalBufferedDuration();
        }
        return 0L;
    }

    @Override // androidx.media3.common.Player
    public final TrackSelectionParameters getTrackSelectionParameters() {
        verifyApplicationThread();
        MediaControllerImpl mediaControllerImpl = this.impl;
        return !mediaControllerImpl.isConnected() ? TrackSelectionParameters.DEFAULT : mediaControllerImpl.getTrackSelectionParameters();
    }

    @Override // androidx.media3.common.Player
    public final VideoSize getVideoSize() {
        verifyApplicationThread();
        MediaControllerImpl mediaControllerImpl = this.impl;
        return mediaControllerImpl.isConnected() ? mediaControllerImpl.getVideoSize() : VideoSize.UNKNOWN;
    }

    @Override // androidx.media3.common.Player
    public final float getVolume() {
        verifyApplicationThread();
        MediaControllerImpl mediaControllerImpl = this.impl;
        if (mediaControllerImpl.isConnected()) {
            return mediaControllerImpl.getVolume();
        }
        return 1.0f;
    }

    public final void notifyAccepted() {
        Preconditions.checkState(Looper.myLooper() == getApplicationLooper());
        Preconditions.checkState(!this.connectionNotified);
        this.connectionNotified = true;
        MediaControllerHolder mediaControllerHolder = this.connectionCallback;
        mediaControllerHolder.accepted = true;
        MediaController mediaController = mediaControllerHolder.controller;
        if (mediaController != null) {
            mediaControllerHolder.set(mediaController);
        }
    }

    public final void release() {
        String str;
        verifyApplicationThread();
        if (this.released) {
            return;
        }
        StringBuilder sb = new StringBuilder("Release ");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" [AndroidXMedia3/1.9.3] [");
        sb.append(Util.DEVICE_DEBUG_INFO);
        sb.append("] [");
        HashSet hashSet = MediaLibraryInfo.registeredModules;
        synchronized (MediaLibraryInfo.class) {
            str = MediaLibraryInfo.registeredModulesString;
        }
        sb.append(str);
        sb.append("]");
        Log.i("MediaController", sb.toString());
        this.released = true;
        this.applicationHandler.removeCallbacksAndMessages(null);
        try {
            this.impl.release();
        } catch (Exception e) {
            Log.d("MediaController", "Exception while releasing impl", e);
        }
        if (this.connectionNotified) {
            Preconditions.checkState(Looper.myLooper() == getApplicationLooper());
            this.listener.getClass();
        } else {
            this.connectionNotified = true;
            MediaControllerHolder mediaControllerHolder = this.connectionCallback;
            mediaControllerHolder.getClass();
            mediaControllerHolder.setException(new SecurityException("Session rejected the connection request."));
        }
    }

    public final void runOnApplicationLooper(Runnable runnable) {
        Util.postOrRun(this.applicationHandler, runnable);
    }

    @Override // androidx.media3.common.Player
    @Deprecated
    public final void setDeviceMuted(boolean z) {
        verifyApplicationThread();
        MediaControllerImpl mediaControllerImpl = this.impl;
        if (mediaControllerImpl.isConnected()) {
            mediaControllerImpl.setDeviceMuted(z);
        } else {
            Log.w("MediaController", "The controller is not connected. Ignoring setDeviceMuted().");
        }
    }

    @Override // androidx.media3.common.Player
    @Deprecated
    public final void setDeviceVolume(int i) {
        verifyApplicationThread();
        MediaControllerImpl mediaControllerImpl = this.impl;
        if (mediaControllerImpl.isConnected()) {
            mediaControllerImpl.setDeviceVolume(i);
        } else {
            Log.w("MediaController", "The controller is not connected. Ignoring setDeviceVolume().");
        }
    }

    @Override // androidx.media3.common.Player
    public final void setMediaItem(MediaItem mediaItem) {
        verifyApplicationThread();
        mediaItem.getClass();
        MediaControllerImpl mediaControllerImpl = this.impl;
        if (mediaControllerImpl.isConnected()) {
            mediaControllerImpl.setMediaItem(mediaItem);
        } else {
            Log.w("MediaController", "The controller is not connected. Ignoring setMediaItem().");
        }
    }

    @Override // androidx.media3.common.Player
    public final void setMediaItems(List<MediaItem> list) {
        MediaControllerImpl mediaControllerImpl = this.impl;
        verifyApplicationThread();
        list.getClass();
        for (int i = 0; i < list.size(); i++) {
            Preconditions.checkArgument(i, "items must not contain null, index=%s", list.get(i) != null);
        }
        if (mediaControllerImpl.isConnected()) {
            mediaControllerImpl.setMediaItems(list);
        } else {
            Log.w("MediaController", "The controller is not connected. Ignoring setMediaItems().");
        }
    }

    @Override // androidx.media3.common.Player
    public final void setPlayWhenReady(boolean z) {
        verifyApplicationThread();
        MediaControllerImpl mediaControllerImpl = this.impl;
        if (mediaControllerImpl.isConnected()) {
            mediaControllerImpl.setPlayWhenReady(z);
        }
    }

    @Override // androidx.media3.common.Player
    public final void setPlaybackParameters(PlaybackParameters playbackParameters) {
        verifyApplicationThread();
        playbackParameters.getClass();
        MediaControllerImpl mediaControllerImpl = this.impl;
        if (mediaControllerImpl.isConnected()) {
            mediaControllerImpl.setPlaybackParameters(playbackParameters);
        } else {
            Log.w("MediaController", "The controller is not connected. Ignoring setPlaybackParameters().");
        }
    }

    @Override // androidx.media3.common.Player
    public final void setPlaybackSpeed(float f) {
        verifyApplicationThread();
        MediaControllerImpl mediaControllerImpl = this.impl;
        if (mediaControllerImpl.isConnected()) {
            mediaControllerImpl.setPlaybackSpeed(f);
        } else {
            Log.w("MediaController", "The controller is not connected. Ignoring setPlaybackSpeed().");
        }
    }

    @Override // androidx.media3.common.Player
    public final void setPlaylistMetadata(MediaMetadata mediaMetadata) {
        verifyApplicationThread();
        mediaMetadata.getClass();
        MediaControllerImpl mediaControllerImpl = this.impl;
        if (mediaControllerImpl.isConnected()) {
            mediaControllerImpl.setPlaylistMetadata(mediaMetadata);
        } else {
            Log.w("MediaController", "The controller is not connected. Ignoring setPlaylistMetadata().");
        }
    }

    public final ListenableFuture setRating(Rating rating) {
        verifyApplicationThread();
        rating.getClass();
        MediaControllerImpl mediaControllerImpl = this.impl;
        return mediaControllerImpl.isConnected() ? mediaControllerImpl.setRating(rating) : Futures.immediateFuture(new SessionResult(-100));
    }

    @Override // androidx.media3.common.Player
    public final void setRepeatMode(int i) {
        verifyApplicationThread();
        MediaControllerImpl mediaControllerImpl = this.impl;
        if (mediaControllerImpl.isConnected()) {
            mediaControllerImpl.setRepeatMode(i);
        } else {
            Log.w("MediaController", "The controller is not connected. Ignoring setRepeatMode().");
        }
    }

    @Override // androidx.media3.common.Player
    public final void setShuffleModeEnabled(boolean z) {
        verifyApplicationThread();
        MediaControllerImpl mediaControllerImpl = this.impl;
        if (mediaControllerImpl.isConnected()) {
            mediaControllerImpl.setShuffleModeEnabled(z);
        } else {
            Log.w("MediaController", "The controller is not connected. Ignoring setShuffleMode().");
        }
    }

    public final void setTimeDiffMs(long j) {
        verifyApplicationThread();
        this.timeDiffMs = j;
    }

    @Override // androidx.media3.common.Player
    public final void setTrackSelectionParameters(TrackSelectionParameters trackSelectionParameters) {
        verifyApplicationThread();
        MediaControllerImpl mediaControllerImpl = this.impl;
        if (!mediaControllerImpl.isConnected()) {
            Log.w("MediaController", "The controller is not connected. Ignoring setTrackSelectionParameters().");
        }
        mediaControllerImpl.setTrackSelectionParameters(trackSelectionParameters);
    }

    @Override // androidx.media3.common.Player
    public final void setVideoSurface(Surface surface) {
        verifyApplicationThread();
        MediaControllerImpl mediaControllerImpl = this.impl;
        if (mediaControllerImpl.isConnected()) {
            mediaControllerImpl.setVideoSurface(surface);
        } else {
            Log.w("MediaController", "The controller is not connected. Ignoring setVideoSurface().");
        }
    }

    @Override // androidx.media3.common.Player
    public final void setVideoSurfaceHolder(SurfaceHolder surfaceHolder) {
        verifyApplicationThread();
        MediaControllerImpl mediaControllerImpl = this.impl;
        if (mediaControllerImpl.isConnected()) {
            mediaControllerImpl.setVideoSurfaceHolder(surfaceHolder);
        } else {
            Log.w("MediaController", "The controller is not connected. Ignoring setVideoSurfaceHolder().");
        }
    }

    @Override // androidx.media3.common.Player
    public final void setVideoSurfaceView(SurfaceView surfaceView) {
        verifyApplicationThread();
        MediaControllerImpl mediaControllerImpl = this.impl;
        if (mediaControllerImpl.isConnected()) {
            mediaControllerImpl.setVideoSurfaceView(surfaceView);
        } else {
            Log.w("MediaController", "The controller is not connected. Ignoring setVideoSurfaceView().");
        }
    }

    @Override // androidx.media3.common.Player
    public final void setVideoTextureView(TextureView textureView) {
        verifyApplicationThread();
        MediaControllerImpl mediaControllerImpl = this.impl;
        if (mediaControllerImpl.isConnected()) {
            mediaControllerImpl.setVideoTextureView(textureView);
        } else {
            Log.w("MediaController", "The controller is not connected. Ignoring setVideoTextureView().");
        }
    }

    @Override // androidx.media3.common.Player
    public final void setVolume(float f) {
        MediaControllerImpl mediaControllerImpl = this.impl;
        verifyApplicationThread();
        Preconditions.checkArgument(f >= 0.0f && f <= 1.0f, "volume must be between 0 and 1");
        if (mediaControllerImpl.isConnected()) {
            mediaControllerImpl.setVolume(f);
        } else {
            Log.w("MediaController", "The controller is not connected. Ignoring setVolume().");
        }
    }

    public final void verifyApplicationThread() {
        Preconditions.checkState(Looper.myLooper() == getApplicationLooper(), "MediaController method is called from a wrong thread. See javadoc of MediaController for details.");
    }
}
