package androidx.media3.common;

import android.os.Bundle;
import android.os.Looper;
import android.util.SparseBooleanArray;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.media3.common.text.CueGroup;
import androidx.media3.common.util.Size;
import androidx.media3.common.util.Util;
import com.google.common.base.Preconditions;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface Player {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Commands {
        public static final Commands EMPTY;
        public static final String FIELD_COMMANDS;
        public FlagSet flags;

        static {
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            Preconditions.checkState(!false);
            FlagSet flagSet = new FlagSet();
            flagSet.flags = sparseBooleanArray;
            VarHandle.storeStoreFence();
            Commands commands = new Commands();
            commands.flags = flagSet;
            VarHandle.storeStoreFence();
            EMPTY = commands;
            String str = Util.DEVICE_DEBUG_INFO;
            FIELD_COMMANDS = Integer.toString(0, 36);
        }

        public static Commands fromBundle(Bundle bundle) {
            ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList(FIELD_COMMANDS);
            if (integerArrayList == null) {
                return EMPTY;
            }
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            for (int i = 0; i < integerArrayList.size(); i++) {
                int iIntValue = integerArrayList.get(i).intValue();
                Preconditions.checkState(!false);
                sparseBooleanArray.append(iIntValue, true);
            }
            Preconditions.checkState(!false);
            FlagSet flagSet = new FlagSet();
            flagSet.flags = sparseBooleanArray;
            VarHandle.storeStoreFence();
            Commands commands = new Commands();
            commands.flags = flagSet;
            VarHandle.storeStoreFence();
            return commands;
        }

        public final boolean contains(int i) {
            return this.flags.flags.get(i);
        }

        public final boolean containsAny(int... iArr) {
            FlagSet flagSet = this.flags;
            flagSet.getClass();
            for (int i : iArr) {
                if (flagSet.flags.get(i)) {
                    return true;
                }
            }
            return false;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Commands) {
                return this.flags.equals(((Commands) obj).flags);
            }
            return false;
        }

        public final int hashCode() {
            return this.flags.flags.hashCode();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PositionInfo {
        public static final String FIELD_AD_GROUP_INDEX;
        public static final String FIELD_AD_INDEX_IN_AD_GROUP;
        public static final String FIELD_CONTENT_POSITION_MS;
        public static final String FIELD_MEDIA_ITEM;
        public static final String FIELD_MEDIA_ITEM_INDEX;
        public static final String FIELD_PERIOD_INDEX;
        public static final String FIELD_POSITION_MS;
        public final int adGroupIndex;
        public final int adIndexInAdGroup;
        public final long contentPositionMs;
        public final MediaItem mediaItem;
        public final int mediaItemIndex;
        public final int periodIndex;
        public final long positionMs;

        static {
            String str = Util.DEVICE_DEBUG_INFO;
            FIELD_MEDIA_ITEM_INDEX = Integer.toString(0, 36);
            FIELD_MEDIA_ITEM = Integer.toString(1, 36);
            FIELD_PERIOD_INDEX = Integer.toString(2, 36);
            FIELD_POSITION_MS = Integer.toString(3, 36);
            FIELD_CONTENT_POSITION_MS = Integer.toString(4, 36);
            FIELD_AD_GROUP_INDEX = Integer.toString(5, 36);
            FIELD_AD_INDEX_IN_AD_GROUP = Integer.toString(6, 36);
        }

        public PositionInfo(int i, MediaItem mediaItem, int i2, long j, long j2, int i3, int i4) {
            Preconditions.checkArgument(i >= 0);
            Preconditions.checkArgument(i2 >= 0);
            this.mediaItemIndex = i;
            this.mediaItem = mediaItem;
            this.periodIndex = i2;
            this.positionMs = j;
            this.contentPositionMs = j2;
            this.adGroupIndex = i3;
            this.adIndexInAdGroup = i4;
        }

        public static PositionInfo fromBundle(Bundle bundle) {
            int iMax = Math.max(0, bundle.getInt(FIELD_MEDIA_ITEM_INDEX, 0));
            Bundle bundle2 = bundle.getBundle(FIELD_MEDIA_ITEM);
            return new PositionInfo(iMax, bundle2 == null ? null : MediaItem.fromBundle(bundle2), Math.max(0, bundle.getInt(FIELD_PERIOD_INDEX, 0)), bundle.getLong(FIELD_POSITION_MS, 0L), bundle.getLong(FIELD_CONTENT_POSITION_MS, 0L), bundle.getInt(FIELD_AD_GROUP_INDEX, -1), bundle.getInt(FIELD_AD_INDEX_IN_AD_GROUP, -1));
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && PositionInfo.class == obj.getClass()) {
                PositionInfo positionInfo = (PositionInfo) obj;
                if (this.mediaItemIndex == positionInfo.mediaItemIndex && this.periodIndex == positionInfo.periodIndex && this.positionMs == positionInfo.positionMs && this.contentPositionMs == positionInfo.contentPositionMs && this.adGroupIndex == positionInfo.adGroupIndex && this.adIndexInAdGroup == positionInfo.adIndexInAdGroup && Objects.equals(this.mediaItem, positionInfo.mediaItem)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(null, Integer.valueOf(this.mediaItemIndex), this.mediaItem, null, Integer.valueOf(this.periodIndex), Long.valueOf(this.positionMs), Long.valueOf(this.contentPositionMs), Integer.valueOf(this.adGroupIndex), Integer.valueOf(this.adIndexInAdGroup));
        }

        public final String toString() {
            String str = "mediaItem=" + this.mediaItemIndex + ", period=" + this.periodIndex + ", pos=" + this.positionMs;
            int i = this.adGroupIndex;
            if (i == -1) {
                return str;
            }
            StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str, ", contentPos=");
            sbM16m.append(this.contentPositionMs);
            sbM16m.append(", adGroup=");
            sbM16m.append(i);
            sbM16m.append(", ad=");
            sbM16m.append(this.adIndexInAdGroup);
            return sbM16m.toString();
        }
    }

    Looper getApplicationLooper();

    AudioAttributes getAudioAttributes();

    default int getAudioSessionId() {
        return 0;
    }

    Commands getAvailableCommands();

    int getBufferedPercentage();

    long getBufferedPosition();

    long getContentBufferedPosition();

    long getContentDuration();

    long getContentPosition();

    int getCurrentAdGroupIndex();

    int getCurrentAdIndexInAdGroup();

    CueGroup getCurrentCues();

    long getCurrentLiveOffset();

    Object getCurrentManifest();

    MediaItem getCurrentMediaItem();

    int getCurrentMediaItemIndex();

    int getCurrentPeriodIndex();

    long getCurrentPosition();

    Timeline getCurrentTimeline();

    Tracks getCurrentTracks();

    @Deprecated
    int getCurrentWindowIndex();

    DeviceInfo getDeviceInfo();

    int getDeviceVolume();

    long getDuration();

    long getMaxSeekToPreviousPosition();

    int getMediaItemCount();

    MediaMetadata getMediaMetadata();

    int getNextMediaItemIndex();

    @Deprecated
    int getNextWindowIndex();

    boolean getPlayWhenReady();

    PlaybackParameters getPlaybackParameters();

    int getPlaybackState();

    int getPlaybackSuppressionReason();

    PlaybackException getPlayerError();

    MediaMetadata getPlaylistMetadata();

    int getPreviousMediaItemIndex();

    @Deprecated
    int getPreviousWindowIndex();

    int getRepeatMode();

    long getSeekBackIncrement();

    long getSeekForwardIncrement();

    boolean getShuffleModeEnabled();

    Size getSurfaceSize();

    long getTotalBufferedDuration();

    TrackSelectionParameters getTrackSelectionParameters();

    VideoSize getVideoSize();

    float getVolume();

    @Deprecated
    void setDeviceMuted(boolean z);

    @Deprecated
    void setDeviceVolume(int i);

    void setMediaItem(MediaItem mediaItem);

    void setMediaItems(List<MediaItem> list);

    void setPlayWhenReady(boolean z);

    void setPlaybackParameters(PlaybackParameters playbackParameters);

    void setPlaybackSpeed(float f);

    void setPlaylistMetadata(MediaMetadata mediaMetadata);

    void setRepeatMode(int i);

    void setShuffleModeEnabled(boolean z);

    void setTrackSelectionParameters(TrackSelectionParameters trackSelectionParameters);

    void setVideoSurface(Surface surface);

    void setVideoSurfaceHolder(SurfaceHolder surfaceHolder);

    void setVideoSurfaceView(SurfaceView surfaceView);

    void setVideoTextureView(TextureView textureView);

    void setVolume(float f);
}
