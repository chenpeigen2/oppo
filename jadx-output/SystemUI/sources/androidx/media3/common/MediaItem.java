package androidx.media3.common;

import android.net.Uri;
import android.os.Bundle;
import androidx.media3.common.util.BundleCollectionUtil;
import androidx.media3.common.util.Util;
import com.google.common.base.Preconditions;
import com.google.common.collect.CollectPreconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ObjectArrays;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MediaItem {
    public static final MediaItem EMPTY;
    public static final String FIELD_CLIPPING_PROPERTIES;
    public static final String FIELD_LIVE_CONFIGURATION;
    public static final String FIELD_LOCAL_CONFIGURATION;
    public static final String FIELD_MEDIA_ID;
    public static final String FIELD_MEDIA_METADATA;
    public static final String FIELD_REQUEST_METADATA;
    public final ClippingProperties clippingConfiguration;
    public final LiveConfiguration liveConfiguration;
    public final LocalConfiguration localConfiguration;
    public final String mediaId;
    public final MediaMetadata mediaMetadata;
    public final RequestMetadata requestMetadata;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AdsConfiguration {
        public static final String FIELD_AD_TAG_URI;
        public Uri adTagUri;
        public Object adsId;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Builder {
            public Uri adTagUri;
            public Object adsId;

            public Builder setAdTagUri(Uri uri) {
                this.adTagUri = uri;
                return this;
            }

            public Builder setAdsId(Object obj) {
                this.adsId = obj;
                return this;
            }
        }

        static {
            String str = Util.DEVICE_DEBUG_INFO;
            FIELD_AD_TAG_URI = Integer.toString(0, 36);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AdsConfiguration)) {
                return false;
            }
            AdsConfiguration adsConfiguration = (AdsConfiguration) obj;
            return this.adTagUri.equals(adsConfiguration.adTagUri) && Objects.equals(this.adsId, adsConfiguration.adsId);
        }

        public final int hashCode() {
            int iHashCode = this.adTagUri.hashCode() * 31;
            Object obj = this.adsId;
            return iHashCode + (obj != null ? obj.hashCode() : 0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class ClippingConfiguration {
        public final boolean allowUnseekableMedia;
        public final long endPositionMs;
        public final long endPositionUs;
        public final boolean relativeToDefaultPosition;
        public final boolean relativeToLiveWindow;
        public final long startPositionMs;
        public final long startPositionUs;
        public final boolean startsAtKeyFrame;
        public static final ClippingConfiguration UNSET = new ClippingConfiguration(new Builder());
        public static final String FIELD_START_POSITION_MS = Integer.toString(0, 36);
        public static final String FIELD_END_POSITION_MS = Integer.toString(1, 36);
        public static final String FIELD_RELATIVE_TO_LIVE_WINDOW = Integer.toString(2, 36);
        public static final String FIELD_RELATIVE_TO_DEFAULT_POSITION = Integer.toString(3, 36);
        public static final String FIELD_STARTS_AT_KEY_FRAME = Integer.toString(4, 36);
        public static final String FIELD_START_POSITION_US = Integer.toString(5, 36);
        public static final String FIELD_END_POSITION_US = Integer.toString(6, 36);
        public static final String FIELD_ALLOW_UNSEEKABLE_MEDIA = Integer.toString(7, 36);

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Builder {
            public boolean allowUnseekableMedia;
            public long endPositionUs = Long.MIN_VALUE;
            public boolean relativeToDefaultPosition;
            public boolean relativeToLiveWindow;
            public long startPositionUs;
            public boolean startsAtKeyFrame;

            public Builder setAllowUnseekableMedia(boolean z) {
                this.allowUnseekableMedia = z;
                return this;
            }

            public Builder setEndPositionMs(long j) {
                return setEndPositionUs(Util.msToUs(j));
            }

            public Builder setEndPositionUs(long j) {
                Preconditions.checkArgument(j == Long.MIN_VALUE || j >= 0);
                this.endPositionUs = j;
                return this;
            }

            public Builder setRelativeToDefaultPosition(boolean z) {
                this.relativeToDefaultPosition = z;
                return this;
            }

            public Builder setRelativeToLiveWindow(boolean z) {
                this.relativeToLiveWindow = z;
                return this;
            }

            public Builder setStartPositionMs(long j) {
                return setStartPositionUs(Util.msToUs(j));
            }

            public Builder setStartPositionUs(long j) {
                Preconditions.checkArgument(j >= 0);
                this.startPositionUs = j;
                return this;
            }

            public Builder setStartsAtKeyFrame(boolean z) {
                this.startsAtKeyFrame = z;
                return this;
            }
        }

        public ClippingConfiguration(Builder builder) {
            this.startPositionMs = Util.usToMs(builder.startPositionUs);
            this.endPositionMs = Util.usToMs(builder.endPositionUs);
            this.startPositionUs = builder.startPositionUs;
            this.endPositionUs = builder.endPositionUs;
            this.relativeToLiveWindow = builder.relativeToLiveWindow;
            this.relativeToDefaultPosition = builder.relativeToDefaultPosition;
            this.startsAtKeyFrame = builder.startsAtKeyFrame;
            this.allowUnseekableMedia = builder.allowUnseekableMedia;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ClippingConfiguration)) {
                return false;
            }
            ClippingConfiguration clippingConfiguration = (ClippingConfiguration) obj;
            return this.startPositionUs == clippingConfiguration.startPositionUs && this.endPositionUs == clippingConfiguration.endPositionUs && this.relativeToLiveWindow == clippingConfiguration.relativeToLiveWindow && this.relativeToDefaultPosition == clippingConfiguration.relativeToDefaultPosition && this.startsAtKeyFrame == clippingConfiguration.startsAtKeyFrame && this.allowUnseekableMedia == clippingConfiguration.allowUnseekableMedia;
        }

        public final int hashCode() {
            long j = this.startPositionUs;
            int i = ((int) (j ^ (j >>> 32))) * 31;
            long j2 = this.endPositionUs;
            return ((((((((i + ((int) ((j2 >>> 32) ^ j2))) * 31) + (this.relativeToLiveWindow ? 1 : 0)) * 31) + (this.relativeToDefaultPosition ? 1 : 0)) * 31) + (this.startsAtKeyFrame ? 1 : 0)) * 31) + (this.allowUnseekableMedia ? 1 : 0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ClippingProperties extends ClippingConfiguration {
        public static final ClippingProperties UNSET = new ClippingProperties(new ClippingConfiguration.Builder());
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class LiveConfiguration {
        public static final String FIELD_MAX_OFFSET_MS;
        public static final String FIELD_MAX_PLAYBACK_SPEED;
        public static final String FIELD_MIN_OFFSET_MS;
        public static final String FIELD_MIN_PLAYBACK_SPEED;
        public static final String FIELD_TARGET_OFFSET_MS;
        public static final LiveConfiguration UNSET;
        public long maxOffsetMs;
        public float maxPlaybackSpeed;
        public long minOffsetMs;
        public float minPlaybackSpeed;
        public long targetOffsetMs;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Builder {
            public long targetOffsetMs = -9223372036854775807L;
            public long minOffsetMs = -9223372036854775807L;
            public long maxOffsetMs = -9223372036854775807L;
            public float minPlaybackSpeed = -3.4028235E38f;
            public float maxPlaybackSpeed = -3.4028235E38f;

            public final LiveConfiguration build() {
                long j = this.targetOffsetMs;
                long j2 = this.minOffsetMs;
                long j3 = this.maxOffsetMs;
                float f = this.minPlaybackSpeed;
                float f2 = this.maxPlaybackSpeed;
                LiveConfiguration liveConfiguration = new LiveConfiguration();
                liveConfiguration.targetOffsetMs = j;
                liveConfiguration.minOffsetMs = j2;
                liveConfiguration.maxOffsetMs = j3;
                liveConfiguration.minPlaybackSpeed = f;
                liveConfiguration.maxPlaybackSpeed = f2;
                VarHandle.storeStoreFence();
                return liveConfiguration;
            }

            public Builder setMaxOffsetMs(long j) {
                this.maxOffsetMs = j;
                return this;
            }

            public Builder setMaxPlaybackSpeed(float f) {
                this.maxPlaybackSpeed = f;
                return this;
            }

            public Builder setMinOffsetMs(long j) {
                this.minOffsetMs = j;
                return this;
            }

            public Builder setMinPlaybackSpeed(float f) {
                this.minPlaybackSpeed = f;
                return this;
            }

            public Builder setTargetOffsetMs(long j) {
                this.targetOffsetMs = j;
                return this;
            }
        }

        static {
            LiveConfiguration liveConfiguration = new LiveConfiguration();
            liveConfiguration.targetOffsetMs = -9223372036854775807L;
            liveConfiguration.minOffsetMs = -9223372036854775807L;
            liveConfiguration.maxOffsetMs = -9223372036854775807L;
            liveConfiguration.minPlaybackSpeed = -3.4028235E38f;
            liveConfiguration.maxPlaybackSpeed = -3.4028235E38f;
            VarHandle.storeStoreFence();
            UNSET = liveConfiguration;
            String str = Util.DEVICE_DEBUG_INFO;
            FIELD_TARGET_OFFSET_MS = Integer.toString(0, 36);
            FIELD_MIN_OFFSET_MS = Integer.toString(1, 36);
            FIELD_MAX_OFFSET_MS = Integer.toString(2, 36);
            FIELD_MIN_PLAYBACK_SPEED = Integer.toString(3, 36);
            FIELD_MAX_PLAYBACK_SPEED = Integer.toString(4, 36);
        }

        public static LiveConfiguration fromBundle(Bundle bundle) {
            Builder builder = new Builder();
            LiveConfiguration liveConfiguration = UNSET;
            return builder.setTargetOffsetMs(bundle.getLong(FIELD_TARGET_OFFSET_MS, liveConfiguration.targetOffsetMs)).setMinOffsetMs(bundle.getLong(FIELD_MIN_OFFSET_MS, liveConfiguration.minOffsetMs)).setMaxOffsetMs(bundle.getLong(FIELD_MAX_OFFSET_MS, liveConfiguration.maxOffsetMs)).setMinPlaybackSpeed(bundle.getFloat(FIELD_MIN_PLAYBACK_SPEED, liveConfiguration.minPlaybackSpeed)).setMaxPlaybackSpeed(bundle.getFloat(FIELD_MAX_PLAYBACK_SPEED, liveConfiguration.maxPlaybackSpeed)).build();
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LiveConfiguration)) {
                return false;
            }
            LiveConfiguration liveConfiguration = (LiveConfiguration) obj;
            return this.targetOffsetMs == liveConfiguration.targetOffsetMs && this.minOffsetMs == liveConfiguration.minOffsetMs && this.maxOffsetMs == liveConfiguration.maxOffsetMs && this.minPlaybackSpeed == liveConfiguration.minPlaybackSpeed && this.maxPlaybackSpeed == liveConfiguration.maxPlaybackSpeed;
        }

        public final int hashCode() {
            long j = this.targetOffsetMs;
            long j2 = this.minOffsetMs;
            int i = ((((int) (j ^ (j >>> 32))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
            long j3 = this.maxOffsetMs;
            int i2 = (i + ((int) ((j3 >>> 32) ^ j3))) * 31;
            float f = this.minPlaybackSpeed;
            int iFloatToIntBits = (i2 + (f != 0.0f ? Float.floatToIntBits(f) : 0)) * 31;
            float f2 = this.maxPlaybackSpeed;
            return iFloatToIntBits + (f2 != 0.0f ? Float.floatToIntBits(f2) : 0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class LocalConfiguration {
        public static final String FIELD_ADS_CONFIGURATION;
        public static final String FIELD_CUSTOM_CACHE_KEY;
        public static final String FIELD_DRM_CONFIGURATION;
        public static final String FIELD_IMAGE_DURATION_MS;
        public static final String FIELD_MIME_TYPE;
        public static final String FIELD_STREAM_KEYS;
        public static final String FIELD_SUBTITLE_CONFIGURATION;
        public static final String FIELD_URI;
        public final AdsConfiguration adsConfiguration;
        public final String customCacheKey;
        public final DrmConfiguration drmConfiguration;
        public final long imageDurationMs;
        public final String mimeType;
        public final List streamKeys;
        public final ImmutableList subtitleConfigurations;
        public final Object tag;
        public final Uri uri;

        static {
            String str = Util.DEVICE_DEBUG_INFO;
            FIELD_URI = Integer.toString(0, 36);
            FIELD_MIME_TYPE = Integer.toString(1, 36);
            FIELD_DRM_CONFIGURATION = Integer.toString(2, 36);
            FIELD_ADS_CONFIGURATION = Integer.toString(3, 36);
            FIELD_STREAM_KEYS = Integer.toString(4, 36);
            FIELD_CUSTOM_CACHE_KEY = Integer.toString(5, 36);
            FIELD_SUBTITLE_CONFIGURATION = Integer.toString(6, 36);
            FIELD_IMAGE_DURATION_MS = Integer.toString(7, 36);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public LocalConfiguration(Uri uri, String str, DrmConfiguration drmConfiguration, AdsConfiguration adsConfiguration, List list, String str2, ImmutableList immutableList, Object obj, long j) {
            this.uri = uri;
            this.mimeType = MimeTypes.normalizeMimeType(str);
            this.drmConfiguration = drmConfiguration;
            this.adsConfiguration = adsConfiguration;
            this.streamKeys = list;
            this.customCacheKey = str2;
            this.subtitleConfigurations = immutableList;
            ImmutableList.Itr itr = ImmutableList.EMPTY_ITR;
            CollectPreconditions.checkNonnegative(4, "initialCapacity");
            Object[] objArrCopyOf = new Object[4];
            int i = 0;
            int i2 = 0;
            while (i < immutableList.size()) {
                SubtitleConfiguration subtitleConfiguration = (SubtitleConfiguration) immutableList.get(i);
                SubtitleConfiguration.Builder builder = new SubtitleConfiguration.Builder();
                builder.uri = subtitleConfiguration.uri;
                builder.mimeType = subtitleConfiguration.mimeType;
                builder.language = subtitleConfiguration.language;
                builder.selectionFlags = subtitleConfiguration.selectionFlags;
                builder.roleFlags = subtitleConfiguration.roleFlags;
                builder.label = subtitleConfiguration.label;
                builder.id = subtitleConfiguration.id;
                Subtitle subtitle = new Subtitle(builder);
                int i3 = i2 + 1;
                int iExpandedCapacity = ImmutableList.Builder.expandedCapacity(objArrCopyOf.length, i3);
                if (iExpandedCapacity > objArrCopyOf.length) {
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, iExpandedCapacity);
                }
                objArrCopyOf[i2] = subtitle;
                i++;
                i2 = i3;
            }
            ImmutableList.asImmutableList(i2, objArrCopyOf);
            this.tag = obj;
            this.imageDurationMs = j;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LocalConfiguration)) {
                return false;
            }
            LocalConfiguration localConfiguration = (LocalConfiguration) obj;
            return this.uri.equals(localConfiguration.uri) && Objects.equals(this.mimeType, localConfiguration.mimeType) && Objects.equals(this.drmConfiguration, localConfiguration.drmConfiguration) && Objects.equals(this.adsConfiguration, localConfiguration.adsConfiguration) && this.streamKeys.equals(localConfiguration.streamKeys) && Objects.equals(this.customCacheKey, localConfiguration.customCacheKey) && this.subtitleConfigurations.equals(localConfiguration.subtitleConfigurations) && Objects.equals(this.tag, localConfiguration.tag) && this.imageDurationMs == localConfiguration.imageDurationMs;
        }

        public final int hashCode() {
            int iHashCode = this.uri.hashCode() * 31;
            String str = this.mimeType;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            DrmConfiguration drmConfiguration = this.drmConfiguration;
            int iHashCode3 = (iHashCode2 + (drmConfiguration == null ? 0 : drmConfiguration.hashCode())) * 31;
            AdsConfiguration adsConfiguration = this.adsConfiguration;
            int iHashCode4 = (this.streamKeys.hashCode() + ((iHashCode3 + (adsConfiguration == null ? 0 : adsConfiguration.hashCode())) * 31)) * 31;
            String str2 = this.customCacheKey;
            int iHashCode5 = (this.subtitleConfigurations.hashCode() + ((iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
            return (int) (((iHashCode5 + (this.tag != null ? r2.hashCode() : 0)) * 31) + this.imageDurationMs);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class RequestMetadata {
        public static final RequestMetadata EMPTY;
        public static final String FIELD_EXTRAS;
        public static final String FIELD_MEDIA_URI;
        public static final String FIELD_SEARCH_QUERY;
        public Bundle extras;
        public Uri mediaUri;
        public String searchQuery;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Builder {
            public Bundle extras;
            public Uri mediaUri;
            public String searchQuery;

            public final RequestMetadata build() {
                RequestMetadata requestMetadata = new RequestMetadata();
                requestMetadata.mediaUri = this.mediaUri;
                requestMetadata.searchQuery = this.searchQuery;
                requestMetadata.extras = this.extras;
                VarHandle.storeStoreFence();
                return requestMetadata;
            }

            public Builder setExtras(Bundle bundle) {
                this.extras = bundle;
                return this;
            }

            public Builder setMediaUri(Uri uri) {
                this.mediaUri = uri;
                return this;
            }

            public Builder setSearchQuery(String str) {
                this.searchQuery = str;
                return this;
            }
        }

        static {
            RequestMetadata requestMetadata = new RequestMetadata();
            requestMetadata.mediaUri = null;
            requestMetadata.searchQuery = null;
            requestMetadata.extras = null;
            VarHandle.storeStoreFence();
            EMPTY = requestMetadata;
            String str = Util.DEVICE_DEBUG_INFO;
            FIELD_MEDIA_URI = Integer.toString(0, 36);
            FIELD_SEARCH_QUERY = Integer.toString(1, 36);
            FIELD_EXTRAS = Integer.toString(2, 36);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RequestMetadata)) {
                return false;
            }
            RequestMetadata requestMetadata = (RequestMetadata) obj;
            if (Objects.equals(this.mediaUri, requestMetadata.mediaUri) && Objects.equals(this.searchQuery, requestMetadata.searchQuery)) {
                if ((this.extras == null) == (requestMetadata.extras == null)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            Uri uri = this.mediaUri;
            int iHashCode = (uri == null ? 0 : uri.hashCode()) * 31;
            String str = this.searchQuery;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.extras != null ? 1 : 0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Subtitle extends SubtitleConfiguration {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class SubtitleConfiguration {
        public static final String FIELD_ID;
        public static final String FIELD_LABEL;
        public static final String FIELD_LANGUAGE;
        public static final String FIELD_MIME_TYPE;
        public static final String FIELD_ROLE_FLAGS;
        public static final String FIELD_SELECTION_FLAGS;
        public static final String FIELD_URI;
        public final String id;
        public final String label;
        public final String language;
        public final String mimeType;
        public final int roleFlags;
        public final int selectionFlags;
        public final Uri uri;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Builder {
            public String id;
            public String label;
            public String language;
            public String mimeType;
            public int roleFlags;
            public int selectionFlags;
            public Uri uri;

            public Builder setId(String str) {
                this.id = str;
                return this;
            }

            public Builder setLabel(String str) {
                this.label = str;
                return this;
            }

            public Builder setLanguage(String str) {
                this.language = str;
                return this;
            }

            public Builder setMimeType(String str) {
                this.mimeType = MimeTypes.normalizeMimeType(str);
                return this;
            }

            public Builder setRoleFlags(int i) {
                this.roleFlags = i;
                return this;
            }

            public Builder setSelectionFlags(int i) {
                this.selectionFlags = i;
                return this;
            }

            public Builder setUri(Uri uri) {
                this.uri = uri;
                return this;
            }
        }

        static {
            String str = Util.DEVICE_DEBUG_INFO;
            FIELD_URI = Integer.toString(0, 36);
            FIELD_MIME_TYPE = Integer.toString(1, 36);
            FIELD_LANGUAGE = Integer.toString(2, 36);
            FIELD_SELECTION_FLAGS = Integer.toString(3, 36);
            FIELD_ROLE_FLAGS = Integer.toString(4, 36);
            FIELD_LABEL = Integer.toString(5, 36);
            FIELD_ID = Integer.toString(6, 36);
        }

        public SubtitleConfiguration(Builder builder) {
            this.uri = builder.uri;
            this.mimeType = builder.mimeType;
            this.language = builder.language;
            this.selectionFlags = builder.selectionFlags;
            this.roleFlags = builder.roleFlags;
            this.label = builder.label;
            this.id = builder.id;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SubtitleConfiguration)) {
                return false;
            }
            SubtitleConfiguration subtitleConfiguration = (SubtitleConfiguration) obj;
            return this.uri.equals(subtitleConfiguration.uri) && Objects.equals(this.mimeType, subtitleConfiguration.mimeType) && Objects.equals(this.language, subtitleConfiguration.language) && this.selectionFlags == subtitleConfiguration.selectionFlags && this.roleFlags == subtitleConfiguration.roleFlags && Objects.equals(this.label, subtitleConfiguration.label) && Objects.equals(this.id, subtitleConfiguration.id);
        }

        public final int hashCode() {
            int iHashCode = this.uri.hashCode() * 31;
            String str = this.mimeType;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.language;
            int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.selectionFlags) * 31) + this.roleFlags) * 31;
            String str3 = this.label;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.id;
            return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
        }
    }

    static {
        ClippingConfiguration.Builder builder = new ClippingConfiguration.Builder();
        ImmutableMap.of();
        ImmutableList.of();
        List list = Collections.EMPTY_LIST;
        ImmutableList.of();
        RequestMetadata requestMetadata = RequestMetadata.EMPTY;
        ClippingProperties clippingProperties = new ClippingProperties(builder);
        LiveConfiguration liveConfiguration = new LiveConfiguration();
        liveConfiguration.targetOffsetMs = -9223372036854775807L;
        liveConfiguration.minOffsetMs = -9223372036854775807L;
        liveConfiguration.maxOffsetMs = -9223372036854775807L;
        liveConfiguration.minPlaybackSpeed = -3.4028235E38f;
        liveConfiguration.maxPlaybackSpeed = -3.4028235E38f;
        VarHandle.storeStoreFence();
        EMPTY = new MediaItem("", clippingProperties, null, liveConfiguration, MediaMetadata.EMPTY, requestMetadata);
        FIELD_MEDIA_ID = Integer.toString(0, 36);
        FIELD_LIVE_CONFIGURATION = Integer.toString(1, 36);
        FIELD_MEDIA_METADATA = Integer.toString(2, 36);
        FIELD_CLIPPING_PROPERTIES = Integer.toString(3, 36);
        FIELD_REQUEST_METADATA = Integer.toString(4, 36);
        FIELD_LOCAL_CONFIGURATION = Integer.toString(5, 36);
    }

    public MediaItem(String str, ClippingProperties clippingProperties, LocalConfiguration localConfiguration, LiveConfiguration liveConfiguration, MediaMetadata mediaMetadata, RequestMetadata requestMetadata) {
        this.mediaId = str;
        this.localConfiguration = localConfiguration;
        this.liveConfiguration = liveConfiguration;
        this.mediaMetadata = mediaMetadata;
        this.clippingConfiguration = clippingProperties;
        this.requestMetadata = requestMetadata;
    }

    public static MediaItem fromBundle(Bundle bundle) {
        ClippingProperties clippingProperties;
        ImmutableMap immutableMapCopyOf;
        DrmConfiguration drmConfigurationBuild;
        AdsConfiguration adsConfiguration;
        LocalConfiguration localConfiguration;
        String string = bundle.getString(FIELD_MEDIA_ID, "");
        string.getClass();
        Bundle bundle2 = bundle.getBundle(FIELD_LIVE_CONFIGURATION);
        LiveConfiguration liveConfigurationFromBundle = bundle2 == null ? LiveConfiguration.UNSET : LiveConfiguration.fromBundle(bundle2);
        Bundle bundle3 = bundle.getBundle(FIELD_MEDIA_METADATA);
        MediaMetadata mediaMetadataFromBundle = bundle3 == null ? MediaMetadata.EMPTY : MediaMetadata.fromBundle(bundle3);
        Bundle bundle4 = bundle.getBundle(FIELD_CLIPPING_PROPERTIES);
        if (bundle4 == null) {
            clippingProperties = ClippingProperties.UNSET;
        } else {
            ClippingConfiguration.Builder builder = new ClippingConfiguration.Builder();
            String str = ClippingConfiguration.FIELD_START_POSITION_MS;
            ClippingConfiguration clippingConfiguration = ClippingConfiguration.UNSET;
            long j = clippingConfiguration.startPositionMs;
            long j2 = clippingConfiguration.endPositionUs;
            long j3 = clippingConfiguration.startPositionUs;
            ClippingConfiguration.Builder allowUnseekableMedia = builder.setStartPositionMs(bundle4.getLong(str, j)).setEndPositionMs(bundle4.getLong(ClippingConfiguration.FIELD_END_POSITION_MS, clippingConfiguration.endPositionMs)).setRelativeToLiveWindow(bundle4.getBoolean(ClippingConfiguration.FIELD_RELATIVE_TO_LIVE_WINDOW, clippingConfiguration.relativeToLiveWindow)).setRelativeToDefaultPosition(bundle4.getBoolean(ClippingConfiguration.FIELD_RELATIVE_TO_DEFAULT_POSITION, clippingConfiguration.relativeToDefaultPosition)).setStartsAtKeyFrame(bundle4.getBoolean(ClippingConfiguration.FIELD_STARTS_AT_KEY_FRAME, clippingConfiguration.startsAtKeyFrame)).setAllowUnseekableMedia(bundle4.getBoolean(ClippingConfiguration.FIELD_ALLOW_UNSEEKABLE_MEDIA, clippingConfiguration.allowUnseekableMedia));
            long j4 = bundle4.getLong(ClippingConfiguration.FIELD_START_POSITION_US, j3);
            if (j4 != j3) {
                allowUnseekableMedia.setStartPositionUs(j4);
            }
            long j5 = bundle4.getLong(ClippingConfiguration.FIELD_END_POSITION_US, j2);
            if (j5 != j2) {
                allowUnseekableMedia.setEndPositionUs(j5);
            }
            allowUnseekableMedia.getClass();
            clippingProperties = new ClippingProperties(allowUnseekableMedia);
        }
        ClippingProperties clippingProperties2 = clippingProperties;
        Bundle bundle5 = bundle.getBundle(FIELD_REQUEST_METADATA);
        RequestMetadata requestMetadataBuild = bundle5 == null ? RequestMetadata.EMPTY : new RequestMetadata.Builder().setMediaUri((Uri) bundle5.getParcelable(RequestMetadata.FIELD_MEDIA_URI)).setSearchQuery(bundle5.getString(RequestMetadata.FIELD_SEARCH_QUERY)).setExtras(Util.convertToNullIfInvalid(bundle5.getBundle(RequestMetadata.FIELD_EXTRAS))).build();
        Bundle bundle6 = bundle.getBundle(FIELD_LOCAL_CONFIGURATION);
        if (bundle6 == null) {
            localConfiguration = null;
        } else {
            Bundle bundle7 = bundle6.getBundle(LocalConfiguration.FIELD_DRM_CONFIGURATION);
            if (bundle7 == null) {
                drmConfigurationBuild = null;
            } else {
                String string2 = bundle7.getString(DrmConfiguration.FIELD_SCHEME);
                string2.getClass();
                UUID uuidFromString = UUID.fromString(string2);
                Uri uri = (Uri) bundle7.getParcelable(DrmConfiguration.FIELD_LICENSE_URI);
                String str2 = DrmConfiguration.FIELD_LICENSE_REQUEST_HEADERS;
                Bundle bundle8 = Bundle.EMPTY;
                Bundle bundle9 = bundle7.getBundle(str2);
                if (bundle9 == null) {
                    bundle9 = bundle8;
                }
                if (bundle9 == bundle8) {
                    immutableMapCopyOf = ImmutableMap.of();
                } else {
                    HashMap map = new HashMap();
                    if (bundle9 != bundle8) {
                        for (String str3 : bundle9.keySet()) {
                            String string3 = bundle9.getString(str3);
                            if (string3 != null) {
                                map.put(str3, string3);
                            }
                        }
                    }
                    immutableMapCopyOf = ImmutableMap.copyOf((Map) map);
                }
                boolean z = bundle7.getBoolean(DrmConfiguration.FIELD_MULTI_SESSION, false);
                boolean z2 = bundle7.getBoolean(DrmConfiguration.FIELD_PLAY_CLEAR_CONTENT_WITHOUT_KEY, false);
                boolean z3 = bundle7.getBoolean(DrmConfiguration.FIELD_FORCE_DEFAULT_LICENSE_URI, false);
                String str4 = DrmConfiguration.FIELD_FORCED_SESSION_TRACK_TYPES;
                ArrayList<Integer> arrayList = new ArrayList<>();
                ArrayList<Integer> integerArrayList = bundle7.getIntegerArrayList(str4);
                if (integerArrayList != null) {
                    arrayList = integerArrayList;
                }
                ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) arrayList);
                byte[] byteArray = bundle7.getByteArray(DrmConfiguration.FIELD_KEY_SET_ID);
                DrmConfiguration.Builder builder2 = new DrmConfiguration.Builder();
                builder2.scheme = uuidFromString;
                drmConfigurationBuild = builder2.setLicenseUri(uri).setLicenseRequestHeaders(immutableMapCopyOf).setMultiSession(z).setForceDefaultLicenseUri(z3).setPlayClearContentWithoutKey(z2).setForcedSessionTrackTypes(immutableListCopyOf).setKeySetId(byteArray).build();
            }
            Bundle bundle10 = bundle6.getBundle(LocalConfiguration.FIELD_ADS_CONFIGURATION);
            if (bundle10 == null) {
                adsConfiguration = null;
            } else {
                Uri uri2 = (Uri) bundle10.getParcelable(AdsConfiguration.FIELD_AD_TAG_URI);
                uri2.getClass();
                AdsConfiguration adsConfiguration2 = new AdsConfiguration();
                adsConfiguration2.adTagUri = uri2;
                adsConfiguration2.adsId = null;
                VarHandle.storeStoreFence();
                adsConfiguration = adsConfiguration2;
            }
            ArrayList parcelableArrayList = bundle6.getParcelableArrayList(LocalConfiguration.FIELD_STREAM_KEYS);
            ImmutableList immutableListOf = parcelableArrayList == null ? ImmutableList.of() : BundleCollectionUtil.fromBundleList(new MediaItem$LocalConfiguration$$ExternalSyntheticLambda0(0), parcelableArrayList);
            ArrayList parcelableArrayList2 = bundle6.getParcelableArrayList(LocalConfiguration.FIELD_SUBTITLE_CONFIGURATION);
            ImmutableList immutableListOf2 = parcelableArrayList2 == null ? ImmutableList.of() : BundleCollectionUtil.fromBundleList(new MediaItem$LocalConfiguration$$ExternalSyntheticLambda0(1), parcelableArrayList2);
            long j6 = bundle6.getLong(LocalConfiguration.FIELD_IMAGE_DURATION_MS, -9223372036854775807L);
            Uri uri3 = (Uri) bundle6.getParcelable(LocalConfiguration.FIELD_URI);
            uri3.getClass();
            localConfiguration = new LocalConfiguration(uri3, bundle6.getString(LocalConfiguration.FIELD_MIME_TYPE), drmConfigurationBuild, adsConfiguration, immutableListOf, bundle6.getString(LocalConfiguration.FIELD_CUSTOM_CACHE_KEY), immutableListOf2, null, j6);
        }
        return new MediaItem(string, clippingProperties2, localConfiguration, liveConfigurationFromBundle, mediaMetadataFromBundle, requestMetadataBuild);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaItem)) {
            return false;
        }
        MediaItem mediaItem = (MediaItem) obj;
        return Objects.equals(this.mediaId, mediaItem.mediaId) && this.clippingConfiguration.equals(mediaItem.clippingConfiguration) && Objects.equals(this.localConfiguration, mediaItem.localConfiguration) && this.liveConfiguration.equals(mediaItem.liveConfiguration) && Objects.equals(this.mediaMetadata, mediaItem.mediaMetadata) && Objects.equals(this.requestMetadata, mediaItem.requestMetadata);
    }

    public final int hashCode() {
        int iHashCode = this.mediaId.hashCode() * 31;
        LocalConfiguration localConfiguration = this.localConfiguration;
        return this.requestMetadata.hashCode() + ((this.mediaMetadata.hashCode() + ((this.clippingConfiguration.hashCode() + ((this.liveConfiguration.hashCode() + ((iHashCode + (localConfiguration != null ? localConfiguration.hashCode() : 0)) * 31)) * 31)) * 31)) * 31);
    }

    public final Bundle toBundle(boolean z) {
        LocalConfiguration localConfiguration;
        Bundle bundle = new Bundle();
        String str = this.mediaId;
        if (!str.equals("")) {
            bundle.putString(FIELD_MEDIA_ID, str);
        }
        LiveConfiguration liveConfiguration = LiveConfiguration.UNSET;
        LiveConfiguration liveConfiguration2 = this.liveConfiguration;
        if (!liveConfiguration2.equals(liveConfiguration)) {
            Bundle bundle2 = new Bundle();
            long j = liveConfiguration2.targetOffsetMs;
            if (j != liveConfiguration.targetOffsetMs) {
                bundle2.putLong(LiveConfiguration.FIELD_TARGET_OFFSET_MS, j);
            }
            long j2 = liveConfiguration2.minOffsetMs;
            if (j2 != liveConfiguration.minOffsetMs) {
                bundle2.putLong(LiveConfiguration.FIELD_MIN_OFFSET_MS, j2);
            }
            long j3 = liveConfiguration2.maxOffsetMs;
            if (j3 != liveConfiguration.maxOffsetMs) {
                bundle2.putLong(LiveConfiguration.FIELD_MAX_OFFSET_MS, j3);
            }
            float f = liveConfiguration2.minPlaybackSpeed;
            if (f != liveConfiguration.minPlaybackSpeed) {
                bundle2.putFloat(LiveConfiguration.FIELD_MIN_PLAYBACK_SPEED, f);
            }
            float f2 = liveConfiguration2.maxPlaybackSpeed;
            if (f2 != liveConfiguration.maxPlaybackSpeed) {
                bundle2.putFloat(LiveConfiguration.FIELD_MAX_PLAYBACK_SPEED, f2);
            }
            bundle.putBundle(FIELD_LIVE_CONFIGURATION, bundle2);
        }
        MediaMetadata mediaMetadata = MediaMetadata.EMPTY;
        MediaMetadata mediaMetadata2 = this.mediaMetadata;
        if (!mediaMetadata2.equals(mediaMetadata)) {
            bundle.putBundle(FIELD_MEDIA_METADATA, mediaMetadata2.toBundle());
        }
        ClippingConfiguration clippingConfiguration = ClippingConfiguration.UNSET;
        ClippingProperties clippingProperties = this.clippingConfiguration;
        if (!clippingProperties.equals(clippingConfiguration)) {
            Bundle bundle3 = new Bundle();
            long j4 = clippingProperties.startPositionMs;
            if (j4 != clippingConfiguration.startPositionMs) {
                bundle3.putLong(ClippingConfiguration.FIELD_START_POSITION_MS, j4);
            }
            long j5 = clippingProperties.endPositionMs;
            if (j5 != clippingConfiguration.endPositionMs) {
                bundle3.putLong(ClippingConfiguration.FIELD_END_POSITION_MS, j5);
            }
            long j6 = clippingProperties.startPositionUs;
            if (j6 != clippingConfiguration.startPositionUs) {
                bundle3.putLong(ClippingConfiguration.FIELD_START_POSITION_US, j6);
            }
            long j7 = clippingProperties.endPositionUs;
            if (j7 != clippingConfiguration.endPositionUs) {
                bundle3.putLong(ClippingConfiguration.FIELD_END_POSITION_US, j7);
            }
            boolean z2 = clippingProperties.relativeToLiveWindow;
            if (z2 != clippingConfiguration.relativeToLiveWindow) {
                bundle3.putBoolean(ClippingConfiguration.FIELD_RELATIVE_TO_LIVE_WINDOW, z2);
            }
            boolean z3 = clippingProperties.relativeToDefaultPosition;
            if (z3 != clippingConfiguration.relativeToDefaultPosition) {
                bundle3.putBoolean(ClippingConfiguration.FIELD_RELATIVE_TO_DEFAULT_POSITION, z3);
            }
            boolean z4 = clippingProperties.startsAtKeyFrame;
            if (z4 != clippingConfiguration.startsAtKeyFrame) {
                bundle3.putBoolean(ClippingConfiguration.FIELD_STARTS_AT_KEY_FRAME, z4);
            }
            boolean z5 = clippingProperties.allowUnseekableMedia;
            if (z5 != clippingConfiguration.allowUnseekableMedia) {
                bundle3.putBoolean(ClippingConfiguration.FIELD_ALLOW_UNSEEKABLE_MEDIA, z5);
            }
            bundle.putBundle(FIELD_CLIPPING_PROPERTIES, bundle3);
        }
        RequestMetadata requestMetadata = RequestMetadata.EMPTY;
        RequestMetadata requestMetadata2 = this.requestMetadata;
        if (!requestMetadata2.equals(requestMetadata)) {
            Bundle bundle4 = new Bundle();
            Uri uri = requestMetadata2.mediaUri;
            if (uri != null) {
                bundle4.putParcelable(RequestMetadata.FIELD_MEDIA_URI, uri);
            }
            String str2 = requestMetadata2.searchQuery;
            if (str2 != null) {
                bundle4.putString(RequestMetadata.FIELD_SEARCH_QUERY, str2);
            }
            Bundle bundle5 = requestMetadata2.extras;
            if (bundle5 != null) {
                bundle4.putBundle(RequestMetadata.FIELD_EXTRAS, bundle5);
            }
            bundle.putBundle(FIELD_REQUEST_METADATA, bundle4);
        }
        if (z && (localConfiguration = this.localConfiguration) != null) {
            ImmutableList immutableList = localConfiguration.subtitleConfigurations;
            Bundle bundle6 = new Bundle();
            bundle6.putParcelable(LocalConfiguration.FIELD_URI, localConfiguration.uri);
            String str3 = localConfiguration.mimeType;
            if (str3 != null) {
                bundle6.putString(LocalConfiguration.FIELD_MIME_TYPE, str3);
            }
            DrmConfiguration drmConfiguration = localConfiguration.drmConfiguration;
            if (drmConfiguration != null) {
                String str4 = LocalConfiguration.FIELD_DRM_CONFIGURATION;
                ImmutableList immutableList2 = drmConfiguration.forcedSessionTrackTypes;
                ImmutableMap immutableMap = drmConfiguration.licenseRequestHeaders;
                Bundle bundle7 = new Bundle();
                bundle7.putString(DrmConfiguration.FIELD_SCHEME, drmConfiguration.scheme.toString());
                Uri uri2 = drmConfiguration.licenseUri;
                if (uri2 != null) {
                    bundle7.putParcelable(DrmConfiguration.FIELD_LICENSE_URI, uri2);
                }
                if (!immutableMap.isEmpty()) {
                    String str5 = DrmConfiguration.FIELD_LICENSE_REQUEST_HEADERS;
                    Bundle bundle8 = new Bundle();
                    Iterator it = immutableMap.entrySet().iterator();
                    while (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        bundle8.putString((String) entry.getKey(), (String) entry.getValue());
                    }
                    bundle7.putBundle(str5, bundle8);
                }
                boolean z6 = drmConfiguration.multiSession;
                if (z6) {
                    bundle7.putBoolean(DrmConfiguration.FIELD_MULTI_SESSION, z6);
                }
                boolean z7 = drmConfiguration.playClearContentWithoutKey;
                if (z7) {
                    bundle7.putBoolean(DrmConfiguration.FIELD_PLAY_CLEAR_CONTENT_WITHOUT_KEY, z7);
                }
                boolean z8 = drmConfiguration.forceDefaultLicenseUri;
                if (z8) {
                    bundle7.putBoolean(DrmConfiguration.FIELD_FORCE_DEFAULT_LICENSE_URI, z8);
                }
                if (!immutableList2.isEmpty()) {
                    bundle7.putIntegerArrayList(DrmConfiguration.FIELD_FORCED_SESSION_TRACK_TYPES, new ArrayList<>(immutableList2));
                }
                byte[] bArr = drmConfiguration.keySetId;
                if (bArr != null) {
                    bundle7.putByteArray(DrmConfiguration.FIELD_KEY_SET_ID, bArr);
                }
                bundle6.putBundle(str4, bundle7);
            }
            AdsConfiguration adsConfiguration = localConfiguration.adsConfiguration;
            if (adsConfiguration != null) {
                String str6 = LocalConfiguration.FIELD_ADS_CONFIGURATION;
                Bundle bundle9 = new Bundle();
                bundle9.putParcelable(AdsConfiguration.FIELD_AD_TAG_URI, adsConfiguration.adTagUri);
                bundle6.putBundle(str6, bundle9);
            }
            if (!localConfiguration.streamKeys.isEmpty()) {
                bundle6.putParcelableArrayList(LocalConfiguration.FIELD_STREAM_KEYS, BundleCollectionUtil.toBundleArrayList(localConfiguration.streamKeys, new MediaItem$LocalConfiguration$$ExternalSyntheticLambda0(2)));
            }
            String str7 = localConfiguration.customCacheKey;
            if (str7 != null) {
                bundle6.putString(LocalConfiguration.FIELD_CUSTOM_CACHE_KEY, str7);
            }
            if (!immutableList.isEmpty()) {
                bundle6.putParcelableArrayList(LocalConfiguration.FIELD_SUBTITLE_CONFIGURATION, BundleCollectionUtil.toBundleArrayList(immutableList, new MediaItem$LocalConfiguration$$ExternalSyntheticLambda0(3)));
            }
            long j8 = localConfiguration.imageDurationMs;
            if (j8 != -9223372036854775807L) {
                bundle6.putLong(LocalConfiguration.FIELD_IMAGE_DURATION_MS, j8);
            }
            bundle.putBundle(FIELD_LOCAL_CONFIGURATION, bundle6);
        }
        return bundle;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder {
        public AdsConfiguration adsConfiguration;
        public String customCacheKey;
        public String mediaId;
        public MediaMetadata mediaMetadata;
        public String mimeType;
        public Object tag;
        public Uri uri;
        public ClippingConfiguration.Builder clippingConfiguration = new ClippingConfiguration.Builder();
        public DrmConfiguration.Builder drmConfiguration = new DrmConfiguration.Builder();
        public List streamKeys = Collections.EMPTY_LIST;
        public ImmutableList subtitleConfigurations = ImmutableList.of();
        public LiveConfiguration.Builder liveConfiguration = new LiveConfiguration.Builder();
        public RequestMetadata requestMetadata = RequestMetadata.EMPTY;
        public long imageDurationMs = -9223372036854775807L;

        public final MediaItem build() {
            LocalConfiguration localConfiguration;
            DrmConfiguration.Builder builder = this.drmConfiguration;
            Preconditions.checkState(builder.licenseUri == null || builder.scheme != null);
            Uri uri = this.uri;
            if (uri != null) {
                String str = this.mimeType;
                DrmConfiguration.Builder builder2 = this.drmConfiguration;
                localConfiguration = new LocalConfiguration(uri, str, builder2.scheme != null ? builder2.build() : null, this.adsConfiguration, this.streamKeys, this.customCacheKey, this.subtitleConfigurations, this.tag, this.imageDurationMs);
            } else {
                localConfiguration = null;
            }
            String str2 = this.mediaId;
            if (str2 == null) {
                str2 = "";
            }
            String str3 = str2;
            ClippingProperties clippingProperties = new ClippingProperties(this.clippingConfiguration);
            LiveConfiguration liveConfigurationBuild = this.liveConfiguration.build();
            MediaMetadata mediaMetadata = this.mediaMetadata;
            if (mediaMetadata == null) {
                mediaMetadata = MediaMetadata.EMPTY;
            }
            return new MediaItem(str3, clippingProperties, localConfiguration, liveConfigurationBuild, mediaMetadata, this.requestMetadata);
        }

        @Deprecated
        public Builder setAdTagUri(Uri uri) {
            AdsConfiguration adsConfiguration = null;
            if (uri != null) {
                AdsConfiguration.Builder builder = new AdsConfiguration.Builder();
                builder.adTagUri = uri;
                AdsConfiguration.Builder adsId = builder.setAdsId(null);
                adsId.getClass();
                adsConfiguration = new AdsConfiguration();
                adsConfiguration.adTagUri = adsId.adTagUri;
                adsConfiguration.adsId = adsId.adsId;
                VarHandle.storeStoreFence();
            }
            this.adsConfiguration = adsConfiguration;
            return this;
        }

        public Builder setAdsConfiguration(AdsConfiguration adsConfiguration) {
            this.adsConfiguration = adsConfiguration;
            return this;
        }

        @Deprecated
        public Builder setClipEndPositionMs(long j) {
            this.clippingConfiguration.setEndPositionMs(j);
            return this;
        }

        @Deprecated
        public Builder setClipRelativeToDefaultPosition(boolean z) {
            this.clippingConfiguration.setRelativeToDefaultPosition(z);
            return this;
        }

        @Deprecated
        public Builder setClipRelativeToLiveWindow(boolean z) {
            this.clippingConfiguration.setRelativeToLiveWindow(z);
            return this;
        }

        @Deprecated
        public Builder setClipStartPositionMs(long j) {
            this.clippingConfiguration.setStartPositionMs(j);
            return this;
        }

        @Deprecated
        public Builder setClipStartsAtKeyFrame(boolean z) {
            this.clippingConfiguration.setStartsAtKeyFrame(z);
            return this;
        }

        public Builder setClippingConfiguration(ClippingConfiguration clippingConfiguration) {
            ClippingConfiguration.Builder builder = new ClippingConfiguration.Builder();
            builder.startPositionUs = clippingConfiguration.startPositionUs;
            builder.endPositionUs = clippingConfiguration.endPositionUs;
            builder.relativeToLiveWindow = clippingConfiguration.relativeToLiveWindow;
            builder.relativeToDefaultPosition = clippingConfiguration.relativeToDefaultPosition;
            builder.startsAtKeyFrame = clippingConfiguration.startsAtKeyFrame;
            builder.allowUnseekableMedia = clippingConfiguration.allowUnseekableMedia;
            this.clippingConfiguration = builder;
            return this;
        }

        public Builder setCustomCacheKey(String str) {
            this.customCacheKey = str;
            return this;
        }

        public Builder setDrmConfiguration(DrmConfiguration drmConfiguration) {
            DrmConfiguration.Builder builder;
            if (drmConfiguration != null) {
                builder = new DrmConfiguration.Builder();
                builder.scheme = drmConfiguration.scheme;
                builder.licenseUri = drmConfiguration.licenseUri;
                builder.licenseRequestHeaders = drmConfiguration.licenseRequestHeaders;
                builder.multiSession = drmConfiguration.multiSession;
                builder.playClearContentWithoutKey = drmConfiguration.playClearContentWithoutKey;
                builder.forceDefaultLicenseUri = drmConfiguration.forceDefaultLicenseUri;
                builder.forcedSessionTrackTypes = drmConfiguration.forcedSessionTrackTypes;
                builder.keySetId = drmConfiguration.keySetId;
            } else {
                builder = new DrmConfiguration.Builder();
            }
            this.drmConfiguration = builder;
            return this;
        }

        @Deprecated
        public Builder setDrmForceDefaultLicenseUri(boolean z) {
            this.drmConfiguration.setForceDefaultLicenseUri(z);
            return this;
        }

        @Deprecated
        public Builder setDrmKeySetId(byte[] bArr) {
            this.drmConfiguration.setKeySetId(bArr);
            return this;
        }

        @Deprecated
        public Builder setDrmLicenseRequestHeaders(Map<String, String> map) {
            DrmConfiguration.Builder builder = this.drmConfiguration;
            if (map == null) {
                map = ImmutableMap.of();
            }
            builder.setLicenseRequestHeaders(map);
            return this;
        }

        @Deprecated
        public Builder setDrmLicenseUri(Uri uri) {
            this.drmConfiguration.setLicenseUri(uri);
            return this;
        }

        @Deprecated
        public Builder setDrmMultiSession(boolean z) {
            this.drmConfiguration.setMultiSession(z);
            return this;
        }

        @Deprecated
        public Builder setDrmPlayClearContentWithoutKey(boolean z) {
            this.drmConfiguration.setPlayClearContentWithoutKey(z);
            return this;
        }

        @Deprecated
        public Builder setDrmSessionForClearPeriods(boolean z) {
            this.drmConfiguration.setForceSessionsForAudioAndVideoTracks(z);
            return this;
        }

        @Deprecated
        public Builder setDrmSessionForClearTypes(List<Integer> list) {
            DrmConfiguration.Builder builder = this.drmConfiguration;
            if (list == null) {
                list = ImmutableList.of();
            }
            builder.setForcedSessionTrackTypes(list);
            return this;
        }

        @Deprecated
        public Builder setDrmUuid(UUID uuid) {
            this.drmConfiguration.setNullableScheme(uuid);
            return this;
        }

        public Builder setImageDurationMs(long j) {
            Preconditions.checkArgument(j > 0 || j == -9223372036854775807L);
            this.imageDurationMs = j;
            return this;
        }

        public Builder setLiveConfiguration(LiveConfiguration liveConfiguration) {
            LiveConfiguration.Builder builder = new LiveConfiguration.Builder();
            builder.targetOffsetMs = liveConfiguration.targetOffsetMs;
            builder.minOffsetMs = liveConfiguration.minOffsetMs;
            builder.maxOffsetMs = liveConfiguration.maxOffsetMs;
            builder.minPlaybackSpeed = liveConfiguration.minPlaybackSpeed;
            builder.maxPlaybackSpeed = liveConfiguration.maxPlaybackSpeed;
            this.liveConfiguration = builder;
            return this;
        }

        @Deprecated
        public Builder setLiveMaxOffsetMs(long j) {
            this.liveConfiguration.setMaxOffsetMs(j);
            return this;
        }

        @Deprecated
        public Builder setLiveMaxPlaybackSpeed(float f) {
            this.liveConfiguration.setMaxPlaybackSpeed(f);
            return this;
        }

        @Deprecated
        public Builder setLiveMinOffsetMs(long j) {
            this.liveConfiguration.setMinOffsetMs(j);
            return this;
        }

        @Deprecated
        public Builder setLiveMinPlaybackSpeed(float f) {
            this.liveConfiguration.setMinPlaybackSpeed(f);
            return this;
        }

        @Deprecated
        public Builder setLiveTargetOffsetMs(long j) {
            this.liveConfiguration.setTargetOffsetMs(j);
            return this;
        }

        public Builder setMediaId(String str) {
            str.getClass();
            this.mediaId = str;
            return this;
        }

        public Builder setMediaMetadata(MediaMetadata mediaMetadata) {
            this.mediaMetadata = mediaMetadata;
            return this;
        }

        public Builder setMimeType(String str) {
            this.mimeType = str;
            return this;
        }

        public Builder setRequestMetadata(RequestMetadata requestMetadata) {
            this.requestMetadata = requestMetadata;
            return this;
        }

        public Builder setStreamKeys(List<StreamKey> list) {
            this.streamKeys = (list == null || list.isEmpty()) ? Collections.EMPTY_LIST : Collections.unmodifiableList(new ArrayList(list));
            return this;
        }

        public Builder setSubtitleConfigurations(List<SubtitleConfiguration> list) {
            this.subtitleConfigurations = ImmutableList.copyOf((Collection) list);
            return this;
        }

        @Deprecated
        public Builder setSubtitles(List<Subtitle> list) {
            this.subtitleConfigurations = list != null ? ImmutableList.copyOf((Collection) list) : ImmutableList.of();
            return this;
        }

        public Builder setTag(Object obj) {
            this.tag = obj;
            return this;
        }

        public Builder setUri(String str) {
            return setUri(str == null ? null : Uri.parse(str));
        }

        @Deprecated
        public Builder setDrmLicenseUri(String str) {
            this.drmConfiguration.setLicenseUri(str);
            return this;
        }

        public Builder setUri(Uri uri) {
            this.uri = uri;
            return this;
        }

        @Deprecated
        public Builder setAdTagUri(String str) {
            return setAdTagUri(str != null ? Uri.parse(str) : null);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DrmConfiguration {
        public static final String FIELD_FORCED_SESSION_TRACK_TYPES;
        public static final String FIELD_FORCE_DEFAULT_LICENSE_URI;
        public static final String FIELD_KEY_SET_ID;
        public static final String FIELD_LICENSE_REQUEST_HEADERS;
        public static final String FIELD_LICENSE_URI;
        public static final String FIELD_MULTI_SESSION;
        public static final String FIELD_PLAY_CLEAR_CONTENT_WITHOUT_KEY;
        public static final String FIELD_SCHEME;
        public boolean forceDefaultLicenseUri;
        public ImmutableList forcedSessionTrackTypes;
        public byte[] keySetId;
        public ImmutableMap licenseRequestHeaders;
        public Uri licenseUri;
        public boolean multiSession;
        public boolean playClearContentWithoutKey;
        public UUID scheme;

        static {
            String str = Util.DEVICE_DEBUG_INFO;
            FIELD_SCHEME = Integer.toString(0, 36);
            FIELD_LICENSE_URI = Integer.toString(1, 36);
            FIELD_LICENSE_REQUEST_HEADERS = Integer.toString(2, 36);
            FIELD_MULTI_SESSION = Integer.toString(3, 36);
            FIELD_PLAY_CLEAR_CONTENT_WITHOUT_KEY = Integer.toString(4, 36);
            FIELD_FORCE_DEFAULT_LICENSE_URI = Integer.toString(5, 36);
            FIELD_FORCED_SESSION_TRACK_TYPES = Integer.toString(6, 36);
            FIELD_KEY_SET_ID = Integer.toString(7, 36);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DrmConfiguration)) {
                return false;
            }
            DrmConfiguration drmConfiguration = (DrmConfiguration) obj;
            return this.scheme.equals(drmConfiguration.scheme) && Objects.equals(this.licenseUri, drmConfiguration.licenseUri) && Objects.equals(this.licenseRequestHeaders, drmConfiguration.licenseRequestHeaders) && this.multiSession == drmConfiguration.multiSession && this.forceDefaultLicenseUri == drmConfiguration.forceDefaultLicenseUri && this.playClearContentWithoutKey == drmConfiguration.playClearContentWithoutKey && this.forcedSessionTrackTypes.equals(drmConfiguration.forcedSessionTrackTypes) && Arrays.equals(this.keySetId, drmConfiguration.keySetId);
        }

        public byte[] getKeySetId() {
            byte[] bArr = this.keySetId;
            if (bArr != null) {
                return Arrays.copyOf(bArr, bArr.length);
            }
            return null;
        }

        public final int hashCode() {
            int iHashCode = this.scheme.hashCode() * 31;
            Uri uri = this.licenseUri;
            return Arrays.hashCode(this.keySetId) + ((this.forcedSessionTrackTypes.hashCode() + ((((((((this.licenseRequestHeaders.hashCode() + ((iHashCode + (uri != null ? uri.hashCode() : 0)) * 31)) * 31) + (this.multiSession ? 1 : 0)) * 31) + (this.forceDefaultLicenseUri ? 1 : 0)) * 31) + (this.playClearContentWithoutKey ? 1 : 0)) * 31)) * 31);
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Builder {
            public boolean forceDefaultLicenseUri;
            public byte[] keySetId;
            public Uri licenseUri;
            public boolean multiSession;
            public UUID scheme;
            public ImmutableMap licenseRequestHeaders = ImmutableMap.of();
            public boolean playClearContentWithoutKey = true;
            public ImmutableList forcedSessionTrackTypes = ImmutableList.of();

            /* JADX INFO: Access modifiers changed from: private */
            @Deprecated
            public Builder setNullableScheme(UUID uuid) {
                this.scheme = uuid;
                return this;
            }

            public final DrmConfiguration build() {
                DrmConfiguration drmConfiguration = new DrmConfiguration();
                Preconditions.checkState((this.forceDefaultLicenseUri && this.licenseUri == null) ? false : true);
                UUID uuid = this.scheme;
                uuid.getClass();
                drmConfiguration.scheme = uuid;
                drmConfiguration.licenseUri = this.licenseUri;
                drmConfiguration.licenseRequestHeaders = this.licenseRequestHeaders;
                drmConfiguration.multiSession = this.multiSession;
                drmConfiguration.forceDefaultLicenseUri = this.forceDefaultLicenseUri;
                drmConfiguration.playClearContentWithoutKey = this.playClearContentWithoutKey;
                drmConfiguration.forcedSessionTrackTypes = this.forcedSessionTrackTypes;
                byte[] bArr = this.keySetId;
                drmConfiguration.keySetId = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
                VarHandle.storeStoreFence();
                return drmConfiguration;
            }

            public Builder setForceDefaultLicenseUri(boolean z) {
                this.forceDefaultLicenseUri = z;
                return this;
            }

            public Builder setForceSessionsForAudioAndVideoTracks(boolean z) {
                ImmutableList immutableListOf;
                if (z) {
                    ImmutableList.Itr itr = ImmutableList.EMPTY_ITR;
                    Object[] objArr = {2, 1};
                    ObjectArrays.checkElementsNotNull(objArr);
                    immutableListOf = ImmutableList.asImmutableList(2, objArr);
                } else {
                    immutableListOf = ImmutableList.of();
                }
                setForcedSessionTrackTypes(immutableListOf);
                return this;
            }

            public Builder setForcedSessionTrackTypes(List<Integer> list) {
                this.forcedSessionTrackTypes = ImmutableList.copyOf((Collection) list);
                return this;
            }

            public Builder setKeySetId(byte[] bArr) {
                this.keySetId = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
                return this;
            }

            public Builder setLicenseRequestHeaders(Map<String, String> map) {
                this.licenseRequestHeaders = ImmutableMap.copyOf((Map) map);
                return this;
            }

            public Builder setLicenseUri(String str) {
                this.licenseUri = str == null ? null : Uri.parse(str);
                return this;
            }

            public Builder setMultiSession(boolean z) {
                this.multiSession = z;
                return this;
            }

            public Builder setPlayClearContentWithoutKey(boolean z) {
                this.playClearContentWithoutKey = z;
                return this;
            }

            public Builder setScheme(UUID uuid) {
                this.scheme = uuid;
                return this;
            }

            public Builder setLicenseUri(Uri uri) {
                this.licenseUri = uri;
                return this;
            }
        }
    }
}
