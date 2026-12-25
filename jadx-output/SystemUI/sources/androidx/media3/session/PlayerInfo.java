package androidx.media3.session;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.media3.common.AdPlaybackState;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.BundleListRetriever;
import androidx.media3.common.DeviceInfo;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Player;
import androidx.media3.common.Timeline;
import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.common.Tracks;
import androidx.media3.common.Tracks$$ExternalSyntheticLambda0;
import androidx.media3.common.VideoSize;
import androidx.media3.common.text.CueGroup;
import androidx.media3.common.text.CueGroup$$ExternalSyntheticLambda0;
import androidx.media3.common.util.BundleCollectionUtil;
import androidx.media3.common.util.Util;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class PlayerInfo {
    public static final PlayerInfo DEFAULT;
    public static final String FIELD_AUDIO_ATTRIBUTES;
    public static final String FIELD_AUDIO_SESSION_ID;
    public static final String FIELD_CUE_GROUP;
    public static final String FIELD_CURRENT_TRACKS;
    public static final String FIELD_DEVICE_INFO;
    public static final String FIELD_DEVICE_MUTED;
    public static final String FIELD_DEVICE_VOLUME;
    public static final String FIELD_DISCONTINUITY_REASON;
    public static final String FIELD_IN_PROCESS_BINDER;
    public static final String FIELD_IS_LOADING;
    public static final String FIELD_IS_PLAYING;
    public static final String FIELD_MAX_SEEK_TO_PREVIOUS_POSITION_MS;
    public static final String FIELD_MEDIA_ITEM_TRANSITION_REASON;
    public static final String FIELD_MEDIA_METADATA;
    public static final String FIELD_NEW_POSITION_INFO;
    public static final String FIELD_OLD_POSITION_INFO;
    public static final String FIELD_PLAYBACK_ERROR;
    public static final String FIELD_PLAYBACK_PARAMETERS;
    public static final String FIELD_PLAYBACK_STATE;
    public static final String FIELD_PLAYBACK_SUPPRESSION_REASON;
    public static final String FIELD_PLAYLIST_METADATA;
    public static final String FIELD_PLAY_WHEN_READY;
    public static final String FIELD_PLAY_WHEN_READY_CHANGE_REASON;
    public static final String FIELD_REPEAT_MODE;
    public static final String FIELD_SEEK_BACK_INCREMENT_MS;
    public static final String FIELD_SEEK_FORWARD_INCREMENT_MS;
    public static final String FIELD_SESSION_POSITION_INFO;
    public static final String FIELD_SHUFFLE_MODE_ENABLED;
    public static final String FIELD_TIMELINE;
    public static final String FIELD_TIMELINE_CHANGE_REASON;
    public static final String FIELD_TRACK_SELECTION_PARAMETERS;
    public static final String FIELD_UNMUTE_VOLUME;
    public static final String FIELD_VIDEO_SIZE;
    public static final String FIELD_VOLUME;
    public final AudioAttributes audioAttributes;
    public final int audioSessionId;
    public final CueGroup cueGroup;
    public final Tracks currentTracks;
    public final DeviceInfo deviceInfo;
    public final boolean deviceMuted;
    public final int deviceVolume;
    public final int discontinuityReason;
    public final boolean isLoading;
    public final boolean isPlaying;
    public final long maxSeekToPreviousPositionMs;
    public final int mediaItemTransitionReason;
    public final MediaMetadata mediaMetadata;
    public final Player.PositionInfo newPositionInfo;
    public final Player.PositionInfo oldPositionInfo;
    public final boolean playWhenReady;
    public final int playWhenReadyChangeReason;
    public final PlaybackParameters playbackParameters;
    public final int playbackState;
    public final int playbackSuppressionReason;
    public final PlaybackException playerError;
    public final MediaMetadata playlistMetadata;
    public final int repeatMode;
    public final long seekBackIncrementMs;
    public final long seekForwardIncrementMs;
    public final SessionPositionInfo sessionPositionInfo;
    public final boolean shuffleModeEnabled;
    public final Timeline timeline;
    public final int timelineChangeReason;
    public final TrackSelectionParameters trackSelectionParameters;
    public final float unmuteVolume;
    public final VideoSize videoSize;
    public final float volume;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder {
        public AudioAttributes audioAttributes;
        public int audioSessionId;
        public CueGroup cueGroup;
        public Tracks currentTracks;
        public DeviceInfo deviceInfo;
        public boolean deviceMuted;
        public int deviceVolume;
        public int discontinuityReason;
        public boolean isLoading;
        public boolean isPlaying;
        public long maxSeekToPreviousPositionMs;
        public int mediaItemTransitionReason;
        public MediaMetadata mediaMetadata;
        public Player.PositionInfo newPositionInfo;
        public Player.PositionInfo oldPositionInfo;
        public boolean playWhenReady;
        public int playWhenReadyChangeReason;
        public PlaybackParameters playbackParameters;
        public int playbackState;
        public int playbackSuppressionReason;
        public PlaybackException playerError;
        public MediaMetadata playlistMetadata;
        public int repeatMode;
        public long seekBackIncrementMs;
        public long seekForwardIncrementMs;
        public SessionPositionInfo sessionPositionInfo;
        public boolean shuffleModeEnabled;
        public Timeline timeline;
        public int timelineChangeReason;
        public TrackSelectionParameters trackSelectionParameters;
        public float unmuteVolume;
        public VideoSize videoSize;
        public float volume;

        public Builder(PlayerInfo playerInfo) {
            this.playerError = playerInfo.playerError;
            this.mediaItemTransitionReason = playerInfo.mediaItemTransitionReason;
            this.sessionPositionInfo = playerInfo.sessionPositionInfo;
            this.oldPositionInfo = playerInfo.oldPositionInfo;
            this.newPositionInfo = playerInfo.newPositionInfo;
            this.discontinuityReason = playerInfo.discontinuityReason;
            this.playbackParameters = playerInfo.playbackParameters;
            this.repeatMode = playerInfo.repeatMode;
            this.shuffleModeEnabled = playerInfo.shuffleModeEnabled;
            this.timeline = playerInfo.timeline;
            this.timelineChangeReason = playerInfo.timelineChangeReason;
            this.videoSize = playerInfo.videoSize;
            this.playlistMetadata = playerInfo.playlistMetadata;
            this.volume = playerInfo.volume;
            this.unmuteVolume = playerInfo.unmuteVolume;
            this.audioSessionId = playerInfo.audioSessionId;
            this.audioAttributes = playerInfo.audioAttributes;
            this.cueGroup = playerInfo.cueGroup;
            this.deviceInfo = playerInfo.deviceInfo;
            this.deviceVolume = playerInfo.deviceVolume;
            this.deviceMuted = playerInfo.deviceMuted;
            this.playWhenReady = playerInfo.playWhenReady;
            this.playWhenReadyChangeReason = playerInfo.playWhenReadyChangeReason;
            this.isPlaying = playerInfo.isPlaying;
            this.isLoading = playerInfo.isLoading;
            this.playbackSuppressionReason = playerInfo.playbackSuppressionReason;
            this.playbackState = playerInfo.playbackState;
            this.mediaMetadata = playerInfo.mediaMetadata;
            this.seekBackIncrementMs = playerInfo.seekBackIncrementMs;
            this.seekForwardIncrementMs = playerInfo.seekForwardIncrementMs;
            this.maxSeekToPreviousPositionMs = playerInfo.maxSeekToPreviousPositionMs;
            this.currentTracks = playerInfo.currentTracks;
            this.trackSelectionParameters = playerInfo.trackSelectionParameters;
        }

        public final PlayerInfo build() {
            Preconditions.checkState(this.timeline.isEmpty() || this.sessionPositionInfo.positionInfo.mediaItemIndex < this.timeline.getWindowCount());
            return new PlayerInfo(this.playerError, this.mediaItemTransitionReason, this.sessionPositionInfo, this.oldPositionInfo, this.newPositionInfo, this.discontinuityReason, this.playbackParameters, this.repeatMode, this.shuffleModeEnabled, this.videoSize, this.timeline, this.timelineChangeReason, this.playlistMetadata, this.volume, this.unmuteVolume, this.audioAttributes, this.audioSessionId, this.cueGroup, this.deviceInfo, this.deviceVolume, this.deviceMuted, this.playWhenReady, this.playWhenReadyChangeReason, this.playbackSuppressionReason, this.playbackState, this.isPlaying, this.isLoading, this.mediaMetadata, this.seekBackIncrementMs, this.seekForwardIncrementMs, this.maxSeekToPreviousPositionMs, this.currentTracks, this.trackSelectionParameters);
        }

        public Builder setAudioAttributes(AudioAttributes audioAttributes) {
            this.audioAttributes = audioAttributes;
            return this;
        }

        public Builder setAudioSessionId(int i) {
            this.audioSessionId = i;
            return this;
        }

        public Builder setCues(CueGroup cueGroup) {
            this.cueGroup = cueGroup;
            return this;
        }

        public Builder setCurrentTracks(Tracks tracks) {
            this.currentTracks = tracks;
            return this;
        }

        public Builder setDeviceInfo(DeviceInfo deviceInfo) {
            this.deviceInfo = deviceInfo;
            return this;
        }

        public Builder setDeviceMuted(boolean z) {
            this.deviceMuted = z;
            return this;
        }

        public Builder setDeviceVolume(int i) {
            this.deviceVolume = i;
            return this;
        }

        public Builder setDiscontinuityReason(int i) {
            this.discontinuityReason = i;
            return this;
        }

        public Builder setIsLoading(boolean z) {
            this.isLoading = z;
            return this;
        }

        public Builder setIsPlaying(boolean z) {
            this.isPlaying = z;
            return this;
        }

        public Builder setMaxSeekToPreviousPositionMs(long j) {
            this.maxSeekToPreviousPositionMs = j;
            return this;
        }

        public Builder setMediaItemTransitionReason(int i) {
            this.mediaItemTransitionReason = i;
            return this;
        }

        public Builder setMediaMetadata(MediaMetadata mediaMetadata) {
            this.mediaMetadata = mediaMetadata;
            return this;
        }

        public Builder setNewPositionInfo(Player.PositionInfo positionInfo) {
            this.newPositionInfo = positionInfo;
            return this;
        }

        public Builder setOldPositionInfo(Player.PositionInfo positionInfo) {
            this.oldPositionInfo = positionInfo;
            return this;
        }

        public Builder setPlayWhenReady(boolean z) {
            this.playWhenReady = z;
            return this;
        }

        public Builder setPlayWhenReadyChangeReason(int i) {
            this.playWhenReadyChangeReason = i;
            return this;
        }

        public Builder setPlaybackParameters(PlaybackParameters playbackParameters) {
            this.playbackParameters = playbackParameters;
            return this;
        }

        public Builder setPlaybackState(int i) {
            this.playbackState = i;
            return this;
        }

        public Builder setPlaybackSuppressionReason(int i) {
            this.playbackSuppressionReason = i;
            return this;
        }

        public Builder setPlayerError(PlaybackException playbackException) {
            this.playerError = playbackException;
            return this;
        }

        public Builder setPlaylistMetadata(MediaMetadata mediaMetadata) {
            this.playlistMetadata = mediaMetadata;
            return this;
        }

        public Builder setRepeatMode(int i) {
            this.repeatMode = i;
            return this;
        }

        public Builder setSeekBackIncrement(long j) {
            this.seekBackIncrementMs = j;
            return this;
        }

        public Builder setSeekForwardIncrement(long j) {
            this.seekForwardIncrementMs = j;
            return this;
        }

        public Builder setSessionPositionInfo(SessionPositionInfo sessionPositionInfo) {
            this.sessionPositionInfo = sessionPositionInfo;
            return this;
        }

        public Builder setShuffleModeEnabled(boolean z) {
            this.shuffleModeEnabled = z;
            return this;
        }

        public Builder setTimeline(Timeline timeline) {
            this.timeline = timeline;
            return this;
        }

        public Builder setTimelineChangeReason(int i) {
            this.timelineChangeReason = i;
            return this;
        }

        public Builder setTrackSelectionParameters(TrackSelectionParameters trackSelectionParameters) {
            this.trackSelectionParameters = trackSelectionParameters;
            return this;
        }

        public Builder setUnmuteVolume(float f) {
            this.unmuteVolume = f;
            return this;
        }

        public Builder setVideoSize(VideoSize videoSize) {
            this.videoSize = videoSize;
            return this;
        }

        public Builder setVolume(float f) {
            this.unmuteVolume = f != 0.0f ? f : this.volume;
            this.volume = f;
            return this;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class BundlingExclusions {
        public static final String FIELD_ARE_CURRENT_TRACKS_EXCLUDED;
        public static final String FIELD_IS_TIMELINE_EXCLUDED;
        public static final BundlingExclusions NONE = new BundlingExclusions(false, false);
        public final boolean areCurrentTracksExcluded;
        public final boolean isTimelineExcluded;

        static {
            String str = Util.DEVICE_DEBUG_INFO;
            FIELD_IS_TIMELINE_EXCLUDED = Integer.toString(0, 36);
            FIELD_ARE_CURRENT_TRACKS_EXCLUDED = Integer.toString(1, 36);
        }

        public BundlingExclusions(boolean z, boolean z2) {
            this.isTimelineExcluded = z;
            this.areCurrentTracksExcluded = z2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof BundlingExclusions)) {
                return false;
            }
            BundlingExclusions bundlingExclusions = (BundlingExclusions) obj;
            return this.isTimelineExcluded == bundlingExclusions.isTimelineExcluded && this.areCurrentTracksExcluded == bundlingExclusions.areCurrentTracksExcluded;
        }

        public final int hashCode() {
            return Objects.hash(Boolean.valueOf(this.isTimelineExcluded), Boolean.valueOf(this.areCurrentTracksExcluded));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class InProcessBinder extends Binder {
        private InProcessBinder() {
        }

        public PlayerInfo getPlayerInfo() {
            return PlayerInfo.this;
        }
    }

    static {
        SessionPositionInfo sessionPositionInfo = SessionPositionInfo.DEFAULT;
        Player.PositionInfo positionInfo = SessionPositionInfo.DEFAULT_POSITION_INFO;
        PlaybackParameters playbackParameters = PlaybackParameters.DEFAULT;
        VideoSize videoSize = VideoSize.UNKNOWN;
        Timeline.AnonymousClass1 anonymousClass1 = Timeline.EMPTY;
        MediaMetadata mediaMetadata = MediaMetadata.EMPTY;
        DEFAULT = new PlayerInfo(null, 0, sessionPositionInfo, positionInfo, positionInfo, 0, playbackParameters, 0, false, videoSize, anonymousClass1, 0, mediaMetadata, 1.0f, 1.0f, AudioAttributes.DEFAULT, 0, CueGroup.EMPTY_TIME_ZERO, DeviceInfo.UNKNOWN, 0, false, false, 1, 0, 1, false, false, mediaMetadata, 5000L, 15000L, 3000L, Tracks.EMPTY, TrackSelectionParameters.DEFAULT);
        String str = Util.DEVICE_DEBUG_INFO;
        FIELD_PLAYBACK_PARAMETERS = Integer.toString(1, 36);
        FIELD_REPEAT_MODE = Integer.toString(2, 36);
        FIELD_SHUFFLE_MODE_ENABLED = Integer.toString(3, 36);
        FIELD_TIMELINE = Integer.toString(4, 36);
        FIELD_VIDEO_SIZE = Integer.toString(5, 36);
        FIELD_PLAYLIST_METADATA = Integer.toString(6, 36);
        FIELD_VOLUME = Integer.toString(7, 36);
        FIELD_UNMUTE_VOLUME = Integer.toString(33, 36);
        FIELD_AUDIO_ATTRIBUTES = Integer.toString(8, 36);
        FIELD_DEVICE_INFO = Integer.toString(9, 36);
        FIELD_DEVICE_VOLUME = Integer.toString(10, 36);
        FIELD_DEVICE_MUTED = Integer.toString(11, 36);
        FIELD_PLAY_WHEN_READY = Integer.toString(12, 36);
        FIELD_PLAY_WHEN_READY_CHANGE_REASON = Integer.toString(13, 36);
        FIELD_PLAYBACK_SUPPRESSION_REASON = Integer.toString(14, 36);
        FIELD_PLAYBACK_STATE = Integer.toString(15, 36);
        FIELD_IS_PLAYING = Integer.toString(16, 36);
        FIELD_IS_LOADING = Integer.toString(17, 36);
        FIELD_PLAYBACK_ERROR = Integer.toString(18, 36);
        FIELD_SESSION_POSITION_INFO = Integer.toString(19, 36);
        FIELD_MEDIA_ITEM_TRANSITION_REASON = Integer.toString(20, 36);
        FIELD_OLD_POSITION_INFO = Integer.toString(21, 36);
        FIELD_NEW_POSITION_INFO = Integer.toString(22, 36);
        FIELD_DISCONTINUITY_REASON = Integer.toString(23, 36);
        FIELD_CUE_GROUP = Integer.toString(24, 36);
        FIELD_MEDIA_METADATA = Integer.toString(25, 36);
        FIELD_SEEK_BACK_INCREMENT_MS = Integer.toString(26, 36);
        FIELD_SEEK_FORWARD_INCREMENT_MS = Integer.toString(27, 36);
        FIELD_MAX_SEEK_TO_PREVIOUS_POSITION_MS = Integer.toString(28, 36);
        FIELD_TRACK_SELECTION_PARAMETERS = Integer.toString(29, 36);
        FIELD_CURRENT_TRACKS = Integer.toString(30, 36);
        FIELD_TIMELINE_CHANGE_REASON = Integer.toString(31, 36);
        FIELD_IN_PROCESS_BINDER = Integer.toString(32, 36);
        FIELD_AUDIO_SESSION_ID = Integer.toString(34, 36);
    }

    public PlayerInfo(PlaybackException playbackException, int i, SessionPositionInfo sessionPositionInfo, Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i2, PlaybackParameters playbackParameters, int i3, boolean z, VideoSize videoSize, Timeline timeline, int i4, MediaMetadata mediaMetadata, float f, float f2, AudioAttributes audioAttributes, int i5, CueGroup cueGroup, DeviceInfo deviceInfo, int i6, boolean z2, boolean z3, int i7, int i8, int i9, boolean z4, boolean z5, MediaMetadata mediaMetadata2, long j, long j2, long j3, Tracks tracks, TrackSelectionParameters trackSelectionParameters) {
        this.playerError = playbackException;
        this.mediaItemTransitionReason = i;
        this.sessionPositionInfo = sessionPositionInfo;
        this.oldPositionInfo = positionInfo;
        this.newPositionInfo = positionInfo2;
        this.discontinuityReason = i2;
        this.playbackParameters = playbackParameters;
        this.repeatMode = i3;
        this.shuffleModeEnabled = z;
        this.videoSize = videoSize;
        this.timeline = timeline;
        this.timelineChangeReason = i4;
        this.playlistMetadata = mediaMetadata;
        this.volume = f;
        this.unmuteVolume = f2;
        this.audioSessionId = i5;
        this.audioAttributes = audioAttributes;
        this.cueGroup = cueGroup;
        this.deviceInfo = deviceInfo;
        this.deviceVolume = i6;
        this.deviceMuted = z2;
        this.playWhenReady = z3;
        this.playWhenReadyChangeReason = i7;
        this.playbackSuppressionReason = i8;
        this.playbackState = i9;
        this.isPlaying = z4;
        this.isLoading = z5;
        this.mediaMetadata = mediaMetadata2;
        this.seekBackIncrementMs = j;
        this.seekForwardIncrementMs = j2;
        this.maxSeekToPreviousPositionMs = j3;
        this.currentTracks = tracks;
        this.trackSelectionParameters = trackSelectionParameters;
    }

    public static PlayerInfo fromBundle(int i, Bundle bundle) {
        PlaybackException playbackException;
        Timeline remotableTimeline;
        Timeline timeline;
        VideoSize videoSize;
        MediaMetadata mediaMetadata;
        ImmutableList immutableListFromBundleList;
        int i2;
        CueGroup cueGroup;
        VideoSize videoSize2;
        DeviceInfo deviceInfoBuild;
        Tracks tracks;
        IBinder binder = bundle.getBinder(FIELD_IN_PROCESS_BINDER);
        if (binder instanceof InProcessBinder) {
            return ((InProcessBinder) binder).getPlayerInfo();
        }
        Bundle bundle2 = bundle.getBundle(FIELD_PLAYBACK_ERROR);
        final int i3 = 1;
        final int i4 = 0;
        if (bundle2 == null) {
            playbackException = null;
        } else {
            String string = bundle2.getString(PlaybackException.FIELD_STRING_MESSAGE);
            String string2 = bundle2.getString(PlaybackException.FIELD_STRING_CAUSE_CLASS_NAME);
            String string3 = bundle2.getString(PlaybackException.FIELD_STRING_CAUSE_MESSAGE);
            if (!TextUtils.isEmpty(string2)) {
                try {
                    Class<?> cls = Class.forName(string2, true, PlaybackException.class.getClassLoader());
                    remoteException = Throwable.class.isAssignableFrom(cls) ? (Throwable) cls.getConstructor(String.class).newInstance(string3) : null;
                    if (remoteException == null) {
                        remoteException = new RemoteException(string3);
                    }
                } catch (Throwable unused) {
                    remoteException = new RemoteException(string3);
                }
            }
            Throwable th = remoteException;
            int i5 = bundle2.getInt(PlaybackException.FIELD_INT_ERROR_CODE, 1000);
            Bundle bundleConvertToNullIfInvalid = Util.convertToNullIfInvalid(bundle2.getBundle(PlaybackException.FIELD_BUNDLE_EXTRAS));
            if (bundleConvertToNullIfInvalid == null) {
                bundleConvertToNullIfInvalid = Bundle.EMPTY;
            }
            playbackException = new PlaybackException(string, th, i5, bundleConvertToNullIfInvalid, bundle2.getLong(PlaybackException.FIELD_LONG_TIMESTAMP_MS, SystemClock.elapsedRealtime()));
        }
        int i6 = bundle.getInt(FIELD_MEDIA_ITEM_TRANSITION_REASON, 0);
        Bundle bundle3 = bundle.getBundle(FIELD_SESSION_POSITION_INFO);
        SessionPositionInfo sessionPositionInfoFromBundle = bundle3 == null ? SessionPositionInfo.DEFAULT : SessionPositionInfo.fromBundle(bundle3);
        Bundle bundle4 = bundle.getBundle(FIELD_OLD_POSITION_INFO);
        Player.PositionInfo positionInfoFromBundle = bundle4 == null ? SessionPositionInfo.DEFAULT_POSITION_INFO : Player.PositionInfo.fromBundle(bundle4);
        Bundle bundle5 = bundle.getBundle(FIELD_NEW_POSITION_INFO);
        Player.PositionInfo positionInfoFromBundle2 = bundle5 == null ? SessionPositionInfo.DEFAULT_POSITION_INFO : Player.PositionInfo.fromBundle(bundle5);
        int i7 = bundle.getInt(FIELD_DISCONTINUITY_REASON, 0);
        Bundle bundle6 = bundle.getBundle(FIELD_PLAYBACK_PARAMETERS);
        PlaybackParameters playbackParameters = bundle6 == null ? PlaybackParameters.DEFAULT : new PlaybackParameters(bundle6.getFloat(PlaybackParameters.FIELD_SPEED, 1.0f), bundle6.getFloat(PlaybackParameters.FIELD_PITCH, 1.0f));
        int i8 = bundle.getInt(FIELD_REPEAT_MODE, 0);
        boolean z = bundle.getBoolean(FIELD_SHUFFLE_MODE_ENABLED, false);
        Bundle bundle7 = bundle.getBundle(FIELD_TIMELINE);
        if (bundle7 == null) {
            remotableTimeline = Timeline.EMPTY;
        } else {
            Function function = new Function() { // from class: androidx.media3.common.Timeline$$ExternalSyntheticLambda1
                @Override // com.google.common.base.Function
                public final Object apply(Object obj) {
                    AdPlaybackState adPlaybackState;
                    AdPlaybackState.AdGroup[] adGroupArr;
                    switch (i4) {
                        case 0:
                            Bundle bundle8 = (Bundle) obj;
                            Bundle bundle9 = bundle8.getBundle(Timeline.Window.FIELD_MEDIA_ITEM);
                            MediaItem mediaItemFromBundle = bundle9 != null ? MediaItem.fromBundle(bundle9) : MediaItem.EMPTY;
                            long j = bundle8.getLong(Timeline.Window.FIELD_PRESENTATION_START_TIME_MS, -9223372036854775807L);
                            long j2 = bundle8.getLong(Timeline.Window.FIELD_WINDOW_START_TIME_MS, -9223372036854775807L);
                            long j3 = bundle8.getLong(Timeline.Window.FIELD_ELAPSED_REALTIME_EPOCH_OFFSET_MS, -9223372036854775807L);
                            boolean z2 = bundle8.getBoolean(Timeline.Window.FIELD_IS_SEEKABLE, false);
                            boolean z3 = bundle8.getBoolean(Timeline.Window.FIELD_IS_DYNAMIC, false);
                            Bundle bundle10 = bundle8.getBundle(Timeline.Window.FIELD_LIVE_CONFIGURATION);
                            MediaItem.LiveConfiguration liveConfigurationFromBundle = bundle10 != null ? MediaItem.LiveConfiguration.fromBundle(bundle10) : null;
                            boolean z4 = bundle8.getBoolean(Timeline.Window.FIELD_IS_PLACEHOLDER, false);
                            long j4 = bundle8.getLong(Timeline.Window.FIELD_DEFAULT_POSITION_US, 0L);
                            long j5 = bundle8.getLong(Timeline.Window.FIELD_DURATION_US, -9223372036854775807L);
                            int i9 = bundle8.getInt(Timeline.Window.FIELD_FIRST_PERIOD_INDEX, 0);
                            int i10 = bundle8.getInt(Timeline.Window.FIELD_LAST_PERIOD_INDEX, 0);
                            long j6 = bundle8.getLong(Timeline.Window.FIELD_POSITION_IN_FIRST_PERIOD_US, 0L);
                            Timeline.Window window = new Timeline.Window();
                            window.set(Timeline.Window.FAKE_WINDOW_UID, mediaItemFromBundle, j, j2, j3, z2, z3, liveConfigurationFromBundle, j4, j5, i9, i10, j6);
                            window.isPlaceholder = z4;
                            return window;
                        default:
                            Bundle bundle11 = (Bundle) obj;
                            int i11 = bundle11.getInt(Timeline.Period.FIELD_WINDOW_INDEX, 0);
                            long j7 = bundle11.getLong(Timeline.Period.FIELD_DURATION_US, -9223372036854775807L);
                            long j8 = bundle11.getLong(Timeline.Period.FIELD_POSITION_IN_WINDOW_US, 0L);
                            boolean z5 = bundle11.getBoolean(Timeline.Period.FIELD_PLACEHOLDER, false);
                            Bundle bundle12 = bundle11.getBundle(Timeline.Period.FIELD_AD_PLAYBACK_STATE);
                            if (bundle12 != null) {
                                ArrayList parcelableArrayList = bundle12.getParcelableArrayList(AdPlaybackState.FIELD_AD_GROUPS);
                                if (parcelableArrayList == null) {
                                    adGroupArr = new AdPlaybackState.AdGroup[0];
                                } else {
                                    AdPlaybackState.AdGroup[] adGroupArr2 = new AdPlaybackState.AdGroup[parcelableArrayList.size()];
                                    for (int i12 = 0; i12 < parcelableArrayList.size(); i12++) {
                                        adGroupArr2[i12] = AdPlaybackState.AdGroup.fromBundle((Bundle) parcelableArrayList.get(i12));
                                    }
                                    adGroupArr = adGroupArr2;
                                }
                                adPlaybackState = new AdPlaybackState(adGroupArr, bundle12.getLong(AdPlaybackState.FIELD_AD_RESUME_POSITION_US, 0L), bundle12.getLong(AdPlaybackState.FIELD_CONTENT_DURATION_US, -9223372036854775807L), bundle12.getInt(AdPlaybackState.FIELD_REMOVED_AD_GROUP_COUNT, 0));
                            } else {
                                adPlaybackState = AdPlaybackState.NONE;
                            }
                            AdPlaybackState adPlaybackState2 = adPlaybackState;
                            Timeline.Period period = new Timeline.Period();
                            period.set(null, i11, j7, j8, adPlaybackState2, z5);
                            return period;
                    }
                }
            };
            IBinder binder2 = bundle7.getBinder(Timeline.FIELD_WINDOWS);
            ImmutableList immutableListOf = binder2 == null ? ImmutableList.of() : BundleCollectionUtil.fromBundleList(function, BundleListRetriever.getList(binder2));
            Function function2 = new Function() { // from class: androidx.media3.common.Timeline$$ExternalSyntheticLambda1
                @Override // com.google.common.base.Function
                public final Object apply(Object obj) {
                    AdPlaybackState adPlaybackState;
                    AdPlaybackState.AdGroup[] adGroupArr;
                    switch (i3) {
                        case 0:
                            Bundle bundle8 = (Bundle) obj;
                            Bundle bundle9 = bundle8.getBundle(Timeline.Window.FIELD_MEDIA_ITEM);
                            MediaItem mediaItemFromBundle = bundle9 != null ? MediaItem.fromBundle(bundle9) : MediaItem.EMPTY;
                            long j = bundle8.getLong(Timeline.Window.FIELD_PRESENTATION_START_TIME_MS, -9223372036854775807L);
                            long j2 = bundle8.getLong(Timeline.Window.FIELD_WINDOW_START_TIME_MS, -9223372036854775807L);
                            long j3 = bundle8.getLong(Timeline.Window.FIELD_ELAPSED_REALTIME_EPOCH_OFFSET_MS, -9223372036854775807L);
                            boolean z2 = bundle8.getBoolean(Timeline.Window.FIELD_IS_SEEKABLE, false);
                            boolean z3 = bundle8.getBoolean(Timeline.Window.FIELD_IS_DYNAMIC, false);
                            Bundle bundle10 = bundle8.getBundle(Timeline.Window.FIELD_LIVE_CONFIGURATION);
                            MediaItem.LiveConfiguration liveConfigurationFromBundle = bundle10 != null ? MediaItem.LiveConfiguration.fromBundle(bundle10) : null;
                            boolean z4 = bundle8.getBoolean(Timeline.Window.FIELD_IS_PLACEHOLDER, false);
                            long j4 = bundle8.getLong(Timeline.Window.FIELD_DEFAULT_POSITION_US, 0L);
                            long j5 = bundle8.getLong(Timeline.Window.FIELD_DURATION_US, -9223372036854775807L);
                            int i9 = bundle8.getInt(Timeline.Window.FIELD_FIRST_PERIOD_INDEX, 0);
                            int i10 = bundle8.getInt(Timeline.Window.FIELD_LAST_PERIOD_INDEX, 0);
                            long j6 = bundle8.getLong(Timeline.Window.FIELD_POSITION_IN_FIRST_PERIOD_US, 0L);
                            Timeline.Window window = new Timeline.Window();
                            window.set(Timeline.Window.FAKE_WINDOW_UID, mediaItemFromBundle, j, j2, j3, z2, z3, liveConfigurationFromBundle, j4, j5, i9, i10, j6);
                            window.isPlaceholder = z4;
                            return window;
                        default:
                            Bundle bundle11 = (Bundle) obj;
                            int i11 = bundle11.getInt(Timeline.Period.FIELD_WINDOW_INDEX, 0);
                            long j7 = bundle11.getLong(Timeline.Period.FIELD_DURATION_US, -9223372036854775807L);
                            long j8 = bundle11.getLong(Timeline.Period.FIELD_POSITION_IN_WINDOW_US, 0L);
                            boolean z5 = bundle11.getBoolean(Timeline.Period.FIELD_PLACEHOLDER, false);
                            Bundle bundle12 = bundle11.getBundle(Timeline.Period.FIELD_AD_PLAYBACK_STATE);
                            if (bundle12 != null) {
                                ArrayList parcelableArrayList = bundle12.getParcelableArrayList(AdPlaybackState.FIELD_AD_GROUPS);
                                if (parcelableArrayList == null) {
                                    adGroupArr = new AdPlaybackState.AdGroup[0];
                                } else {
                                    AdPlaybackState.AdGroup[] adGroupArr2 = new AdPlaybackState.AdGroup[parcelableArrayList.size()];
                                    for (int i12 = 0; i12 < parcelableArrayList.size(); i12++) {
                                        adGroupArr2[i12] = AdPlaybackState.AdGroup.fromBundle((Bundle) parcelableArrayList.get(i12));
                                    }
                                    adGroupArr = adGroupArr2;
                                }
                                adPlaybackState = new AdPlaybackState(adGroupArr, bundle12.getLong(AdPlaybackState.FIELD_AD_RESUME_POSITION_US, 0L), bundle12.getLong(AdPlaybackState.FIELD_CONTENT_DURATION_US, -9223372036854775807L), bundle12.getInt(AdPlaybackState.FIELD_REMOVED_AD_GROUP_COUNT, 0));
                            } else {
                                adPlaybackState = AdPlaybackState.NONE;
                            }
                            AdPlaybackState adPlaybackState2 = adPlaybackState;
                            Timeline.Period period = new Timeline.Period();
                            period.set(null, i11, j7, j8, adPlaybackState2, z5);
                            return period;
                    }
                }
            };
            IBinder binder3 = bundle7.getBinder(Timeline.FIELD_PERIODS);
            ImmutableList immutableListOf2 = binder3 == null ? ImmutableList.of() : BundleCollectionUtil.fromBundleList(function2, BundleListRetriever.getList(binder3));
            int[] intArray = bundle7.getIntArray(Timeline.FIELD_SHUFFLED_WINDOW_INDICES);
            if (intArray == null) {
                int size = immutableListOf.size();
                int[] iArr = new int[size];
                while (i4 < size) {
                    iArr[i4] = i4;
                    i4++;
                }
                intArray = iArr;
            }
            remotableTimeline = new Timeline.RemotableTimeline(immutableListOf, immutableListOf2, intArray);
        }
        int i9 = bundle.getInt(FIELD_TIMELINE_CHANGE_REASON, 0);
        Bundle bundle8 = bundle.getBundle(FIELD_VIDEO_SIZE);
        if (bundle8 == null) {
            videoSize = VideoSize.UNKNOWN;
            timeline = remotableTimeline;
        } else {
            timeline = remotableTimeline;
            videoSize = new VideoSize(bundle8.getInt(VideoSize.FIELD_WIDTH, 0), bundle8.getInt(VideoSize.FIELD_HEIGHT, 0), bundle8.getFloat(VideoSize.FIELD_PIXEL_WIDTH_HEIGHT_RATIO, 1.0f));
        }
        Bundle bundle9 = bundle.getBundle(FIELD_PLAYLIST_METADATA);
        MediaMetadata mediaMetadataFromBundle = bundle9 == null ? MediaMetadata.EMPTY : MediaMetadata.fromBundle(bundle9);
        float f = bundle.getFloat(FIELD_VOLUME, 1.0f);
        float f2 = bundle.getFloat(FIELD_UNMUTE_VOLUME, 1.0f);
        int i10 = bundle.getInt(FIELD_AUDIO_SESSION_ID, 0);
        Bundle bundle10 = bundle.getBundle(FIELD_AUDIO_ATTRIBUTES);
        AudioAttributes audioAttributesFromBundle = bundle10 == null ? AudioAttributes.DEFAULT : AudioAttributes.fromBundle(bundle10);
        Bundle bundle11 = bundle.getBundle(FIELD_CUE_GROUP);
        if (bundle11 == null) {
            cueGroup = CueGroup.EMPTY_TIME_ZERO;
            mediaMetadata = mediaMetadataFromBundle;
            i2 = i9;
        } else {
            ArrayList parcelableArrayList = bundle11.getParcelableArrayList(CueGroup.FIELD_CUES);
            if (parcelableArrayList == null) {
                immutableListFromBundleList = ImmutableList.of();
                mediaMetadata = mediaMetadataFromBundle;
            } else {
                mediaMetadata = mediaMetadataFromBundle;
                immutableListFromBundleList = BundleCollectionUtil.fromBundleList(new CueGroup$$ExternalSyntheticLambda0(1), parcelableArrayList);
            }
            i2 = i9;
            cueGroup = new CueGroup(bundle11.getLong(CueGroup.FIELD_PRESENTATION_TIME_US), immutableListFromBundleList);
        }
        CueGroup cueGroup2 = cueGroup;
        Bundle bundle12 = bundle.getBundle(FIELD_DEVICE_INFO);
        if (bundle12 == null) {
            deviceInfoBuild = DeviceInfo.UNKNOWN;
            videoSize2 = videoSize;
        } else {
            videoSize2 = videoSize;
            deviceInfoBuild = new DeviceInfo.Builder(bundle12.getInt(DeviceInfo.FIELD_PLAYBACK_TYPE, 0)).setMinVolume(bundle12.getInt(DeviceInfo.FIELD_MIN_VOLUME, 0)).setMaxVolume(bundle12.getInt(DeviceInfo.FIELD_MAX_VOLUME, 0)).setRoutingControllerId(bundle12.getString(DeviceInfo.FIELD_ROUTING_CONTROLLER_ID)).build();
        }
        int i11 = bundle.getInt(FIELD_DEVICE_VOLUME, 0);
        boolean z2 = bundle.getBoolean(FIELD_DEVICE_MUTED, false);
        boolean z3 = bundle.getBoolean(FIELD_PLAY_WHEN_READY, false);
        int i12 = bundle.getInt(FIELD_PLAY_WHEN_READY_CHANGE_REASON, 1);
        int i13 = bundle.getInt(FIELD_PLAYBACK_SUPPRESSION_REASON, 0);
        int i14 = bundle.getInt(FIELD_PLAYBACK_STATE, 1);
        boolean z4 = bundle.getBoolean(FIELD_IS_PLAYING, false);
        boolean z5 = bundle.getBoolean(FIELD_IS_LOADING, false);
        Bundle bundle13 = bundle.getBundle(FIELD_MEDIA_METADATA);
        MediaMetadata mediaMetadataFromBundle2 = bundle13 == null ? MediaMetadata.EMPTY : MediaMetadata.fromBundle(bundle13);
        long j = bundle.getLong(FIELD_SEEK_BACK_INCREMENT_MS, i < 4 ? 0L : 5000L);
        long j2 = bundle.getLong(FIELD_SEEK_FORWARD_INCREMENT_MS, i < 4 ? 0L : 15000L);
        long j3 = bundle.getLong(FIELD_MAX_SEEK_TO_PREVIOUS_POSITION_MS, i < 4 ? 0L : 3000L);
        Bundle bundle14 = bundle.getBundle(FIELD_CURRENT_TRACKS);
        if (bundle14 == null) {
            tracks = Tracks.EMPTY;
        } else {
            ArrayList parcelableArrayList2 = bundle14.getParcelableArrayList(Tracks.FIELD_TRACK_GROUPS);
            tracks = new Tracks(parcelableArrayList2 == null ? ImmutableList.of() : BundleCollectionUtil.fromBundleList(new Tracks$$ExternalSyntheticLambda0(), parcelableArrayList2));
        }
        Bundle bundle15 = bundle.getBundle(FIELD_TRACK_SELECTION_PARAMETERS);
        return new PlayerInfo(playbackException, i6, sessionPositionInfoFromBundle, positionInfoFromBundle, positionInfoFromBundle2, i7, playbackParameters, i8, z, videoSize2, timeline, i2, mediaMetadata, f, f2, audioAttributesFromBundle, i10, cueGroup2, deviceInfoBuild, i11, z2, z3, i12, i13, i14, z4, z5, mediaMetadataFromBundle2, j, j2, j3, tracks, bundle15 == null ? TrackSelectionParameters.DEFAULT : TrackSelectionParameters.fromBundle(bundle15));
    }

    public final PlayerInfo copyWithDeviceVolume(int i, boolean z) {
        return new Builder(this).setDeviceVolume(i).setDeviceMuted(z).build();
    }

    public final PlayerInfo copyWithPlaybackState(int i, PlaybackException playbackException) {
        return new Builder(this).setPlayerError(playbackException).setPlaybackState(i).setIsPlaying(i == 3 && this.playWhenReady && this.playbackSuppressionReason == 0).build();
    }

    public final PlayerInfo copyWithSessionPositionInfo(SessionPositionInfo sessionPositionInfo) {
        return new Builder(this).setSessionPositionInfo(sessionPositionInfo).build();
    }

    public MediaItem getCurrentMediaItem() {
        Timeline timeline = this.timeline;
        if (timeline.isEmpty()) {
            return null;
        }
        return timeline.getWindow(this.sessionPositionInfo.positionInfo.mediaItemIndex, new Timeline.Window()).mediaItem;
    }
}
