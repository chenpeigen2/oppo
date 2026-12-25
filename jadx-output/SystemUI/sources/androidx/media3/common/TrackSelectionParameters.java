package androidx.media3.common;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.media3.common.util.BundleCollectionUtil;
import androidx.media3.common.util.Util;
import com.google.common.base.MoreObjects;
import com.google.common.collect.CollectPreconditions;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.primitives.Ints;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.MissingResourceException;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TrackSelectionParameters {
    public static final TrackSelectionParameters DEFAULT = new Builder().build();
    public static final String FIELD_AUDIO_OFFLOAD_MODE_PREFERENCE;
    public static final String FIELD_AUDIO_OFFLOAD_PREFERENCES;
    public static final String FIELD_DISABLED_TRACK_TYPE;
    public static final String FIELD_FORCE_HIGHEST_SUPPORTED_BITRATE;
    public static final String FIELD_FORCE_LOWEST_BITRATE;
    public static final String FIELD_IGNORED_TEXT_SELECTION_FLAGS;
    public static final String FIELD_IS_GAPLESS_SUPPORT_REQUIRED;
    public static final String FIELD_IS_PREFER_IMAGE_OVER_VIDEO_ENABLED;
    public static final String FIELD_IS_SPEED_CHANGE_SUPPORT_REQUIRED;
    public static final String FIELD_IS_VIEWPORT_SIZE_LIMITED_BY_PHYSICAL_DISPLAY_SIZE;
    public static final String FIELD_MAX_AUDIO_BITRATE;
    public static final String FIELD_MAX_AUDIO_CHANNEL_COUNT;
    public static final String FIELD_MAX_VIDEO_BITRATE;
    public static final String FIELD_MAX_VIDEO_FRAMERATE;
    public static final String FIELD_MAX_VIDEO_HEIGHT;
    public static final String FIELD_MAX_VIDEO_WIDTH;
    public static final String FIELD_MIN_VIDEO_BITRATE;
    public static final String FIELD_MIN_VIDEO_FRAMERATE;
    public static final String FIELD_MIN_VIDEO_HEIGHT;
    public static final String FIELD_MIN_VIDEO_WIDTH;
    public static final String FIELD_PREFERRED_AUDIO_LABELS;
    public static final String FIELD_PREFERRED_AUDIO_LANGUAGES;
    public static final String FIELD_PREFERRED_AUDIO_MIME_TYPES;
    public static final String FIELD_PREFERRED_AUDIO_ROLE_FLAGS;
    public static final String FIELD_PREFERRED_TEXT_LABELS;
    public static final String FIELD_PREFERRED_TEXT_LANGUAGES;
    public static final String FIELD_PREFERRED_TEXT_ROLE_FLAGS;
    public static final String FIELD_PREFERRED_VIDEO_LABELS;
    public static final String FIELD_PREFERRED_VIDEO_LANGUAGES;
    public static final String FIELD_PREFERRED_VIDEO_MIMETYPES;
    public static final String FIELD_PREFERRED_VIDEO_ROLE_FLAGS;
    public static final String FIELD_SELECTION_OVERRIDES;
    public static final String FIELD_SELECT_TEXT_BY_DEFAULT;
    public static final String FIELD_SELECT_UNDETERMINED_TEXT_LANGUAGE;
    public static final String FIELD_USE_PREFERRED_TEXT_LANGUAGES_AND_ROLE_FLAGS_FROM_CAPTIONING_MANAGER;
    public static final String FIELD_VIEWPORT_HEIGHT;
    public static final String FIELD_VIEWPORT_ORIENTATION_MAY_CHANGE;
    public static final String FIELD_VIEWPORT_WIDTH;
    public AudioOffloadPreferences audioOffloadPreferences;
    public ImmutableSet disabledTrackTypes;
    public boolean forceHighestSupportedBitrate;
    public boolean forceLowestBitrate;
    public int ignoredTextSelectionFlags;
    public boolean isPrioritizeImageOverVideoEnabled;
    public boolean isViewportSizeLimitedByPhysicalDisplaySize;
    public int maxAudioBitrate;
    public int maxAudioChannelCount;
    public int maxVideoBitrate;
    public int maxVideoFrameRate;
    public int maxVideoHeight;
    public int maxVideoWidth;
    public int minVideoBitrate;
    public int minVideoFrameRate;
    public int minVideoHeight;
    public int minVideoWidth;
    public ImmutableMap overrides;
    public ImmutableList preferredAudioLabels;
    public ImmutableList preferredAudioLanguages;
    public ImmutableList preferredAudioMimeTypes;
    public int preferredAudioRoleFlags;
    public ImmutableList preferredTextLabels;
    public ImmutableList preferredTextLanguages;
    public int preferredTextRoleFlags;
    public ImmutableList preferredVideoLabels;
    public ImmutableList preferredVideoLanguages;
    public ImmutableList preferredVideoMimeTypes;
    public int preferredVideoRoleFlags;
    public boolean selectTextByDefault;
    public boolean selectUndeterminedTextLanguage;
    public boolean usePreferredTextLanguagesAndRoleFlagsFromCaptioningManager;
    public int viewportHeight;
    public boolean viewportOrientationMayChange;
    public int viewportWidth;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AudioOffloadPreferences {
        public static final AudioOffloadPreferences DEFAULT;
        public static final String FIELD_AUDIO_OFFLOAD_MODE_PREFERENCE;
        public static final String FIELD_IS_GAPLESS_SUPPORT_REQUIRED;
        public static final String FIELD_IS_SPEED_CHANGE_SUPPORT_REQUIRED;
        public int audioOffloadMode;
        public boolean isGaplessSupportRequired;
        public boolean isSpeedChangeSupportRequired;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Builder {
            public int audioOffloadMode = 0;
            public boolean isGaplessSupportRequired = false;
            public boolean isSpeedChangeSupportRequired = false;

            public Builder setAudioOffloadMode(int i) {
                this.audioOffloadMode = i;
                return this;
            }

            public Builder setIsGaplessSupportRequired(boolean z) {
                this.isGaplessSupportRequired = z;
                return this;
            }

            public Builder setIsSpeedChangeSupportRequired(boolean z) {
                this.isSpeedChangeSupportRequired = z;
                return this;
            }
        }

        static {
            AudioOffloadPreferences audioOffloadPreferences = new AudioOffloadPreferences();
            audioOffloadPreferences.audioOffloadMode = 0;
            audioOffloadPreferences.isGaplessSupportRequired = false;
            audioOffloadPreferences.isSpeedChangeSupportRequired = false;
            VarHandle.storeStoreFence();
            DEFAULT = audioOffloadPreferences;
            String str = Util.DEVICE_DEBUG_INFO;
            FIELD_AUDIO_OFFLOAD_MODE_PREFERENCE = Integer.toString(1, 36);
            FIELD_IS_GAPLESS_SUPPORT_REQUIRED = Integer.toString(2, 36);
            FIELD_IS_SPEED_CHANGE_SUPPORT_REQUIRED = Integer.toString(3, 36);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && AudioOffloadPreferences.class == obj.getClass()) {
                AudioOffloadPreferences audioOffloadPreferences = (AudioOffloadPreferences) obj;
                if (this.audioOffloadMode == audioOffloadPreferences.audioOffloadMode && this.isGaplessSupportRequired == audioOffloadPreferences.isGaplessSupportRequired && this.isSpeedChangeSupportRequired == audioOffloadPreferences.isSpeedChangeSupportRequired) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return ((((this.audioOffloadMode + 31) * 31) + (this.isGaplessSupportRequired ? 1 : 0)) * 31) + (this.isSpeedChangeSupportRequired ? 1 : 0);
        }
    }

    static {
        String str = Util.DEVICE_DEBUG_INFO;
        FIELD_PREFERRED_AUDIO_LANGUAGES = Integer.toString(1, 36);
        FIELD_PREFERRED_AUDIO_ROLE_FLAGS = Integer.toString(2, 36);
        FIELD_PREFERRED_TEXT_LANGUAGES = Integer.toString(3, 36);
        FIELD_PREFERRED_TEXT_ROLE_FLAGS = Integer.toString(4, 36);
        FIELD_SELECT_UNDETERMINED_TEXT_LANGUAGE = Integer.toString(5, 36);
        FIELD_MAX_VIDEO_WIDTH = Integer.toString(6, 36);
        FIELD_MAX_VIDEO_HEIGHT = Integer.toString(7, 36);
        FIELD_MAX_VIDEO_FRAMERATE = Integer.toString(8, 36);
        FIELD_MAX_VIDEO_BITRATE = Integer.toString(9, 36);
        FIELD_MIN_VIDEO_WIDTH = Integer.toString(10, 36);
        FIELD_MIN_VIDEO_HEIGHT = Integer.toString(11, 36);
        FIELD_MIN_VIDEO_FRAMERATE = Integer.toString(12, 36);
        FIELD_MIN_VIDEO_BITRATE = Integer.toString(13, 36);
        FIELD_VIEWPORT_WIDTH = Integer.toString(14, 36);
        FIELD_VIEWPORT_HEIGHT = Integer.toString(15, 36);
        FIELD_VIEWPORT_ORIENTATION_MAY_CHANGE = Integer.toString(16, 36);
        FIELD_PREFERRED_VIDEO_MIMETYPES = Integer.toString(17, 36);
        FIELD_MAX_AUDIO_CHANNEL_COUNT = Integer.toString(18, 36);
        FIELD_MAX_AUDIO_BITRATE = Integer.toString(19, 36);
        FIELD_PREFERRED_AUDIO_MIME_TYPES = Integer.toString(20, 36);
        FIELD_FORCE_LOWEST_BITRATE = Integer.toString(21, 36);
        FIELD_FORCE_HIGHEST_SUPPORTED_BITRATE = Integer.toString(22, 36);
        FIELD_SELECTION_OVERRIDES = Integer.toString(23, 36);
        FIELD_DISABLED_TRACK_TYPE = Integer.toString(24, 36);
        FIELD_PREFERRED_VIDEO_ROLE_FLAGS = Integer.toString(25, 36);
        FIELD_IGNORED_TEXT_SELECTION_FLAGS = Integer.toString(26, 36);
        FIELD_AUDIO_OFFLOAD_MODE_PREFERENCE = Integer.toString(27, 36);
        FIELD_IS_GAPLESS_SUPPORT_REQUIRED = Integer.toString(28, 36);
        FIELD_IS_SPEED_CHANGE_SUPPORT_REQUIRED = Integer.toString(29, 36);
        FIELD_AUDIO_OFFLOAD_PREFERENCES = Integer.toString(30, 36);
        FIELD_IS_PREFER_IMAGE_OVER_VIDEO_ENABLED = Integer.toString(31, 36);
        FIELD_PREFERRED_VIDEO_LANGUAGES = Integer.toString(32, 36);
        FIELD_IS_VIEWPORT_SIZE_LIMITED_BY_PHYSICAL_DISPLAY_SIZE = Integer.toString(33, 36);
        FIELD_USE_PREFERRED_TEXT_LANGUAGES_AND_ROLE_FLAGS_FROM_CAPTIONING_MANAGER = Integer.toString(34, 36);
        FIELD_SELECT_TEXT_BY_DEFAULT = Integer.toString(35, 36);
        FIELD_PREFERRED_VIDEO_LABELS = Integer.toString(36, 36);
        FIELD_PREFERRED_AUDIO_LABELS = Integer.toString(37, 36);
        FIELD_PREFERRED_TEXT_LABELS = Integer.toString(38, 36);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static TrackSelectionParameters fromBundle(Bundle bundle) {
        AudioOffloadPreferences audioOffloadPreferences;
        Builder builder = new Builder();
        TrackSelectionParameters trackSelectionParameters = DEFAULT;
        builder.maxVideoWidth = bundle.getInt(FIELD_MAX_VIDEO_WIDTH, trackSelectionParameters.maxVideoWidth);
        builder.maxVideoHeight = bundle.getInt(FIELD_MAX_VIDEO_HEIGHT, trackSelectionParameters.maxVideoHeight);
        builder.maxVideoFrameRate = bundle.getInt(FIELD_MAX_VIDEO_FRAMERATE, trackSelectionParameters.maxVideoFrameRate);
        builder.maxVideoBitrate = bundle.getInt(FIELD_MAX_VIDEO_BITRATE, trackSelectionParameters.maxVideoBitrate);
        builder.minVideoWidth = bundle.getInt(FIELD_MIN_VIDEO_WIDTH, trackSelectionParameters.minVideoWidth);
        builder.minVideoHeight = bundle.getInt(FIELD_MIN_VIDEO_HEIGHT, trackSelectionParameters.minVideoHeight);
        builder.minVideoFrameRate = bundle.getInt(FIELD_MIN_VIDEO_FRAMERATE, trackSelectionParameters.minVideoFrameRate);
        builder.minVideoBitrate = bundle.getInt(FIELD_MIN_VIDEO_BITRATE, trackSelectionParameters.minVideoBitrate);
        builder.viewportWidth = bundle.getInt(FIELD_VIEWPORT_WIDTH, trackSelectionParameters.viewportWidth);
        int i = bundle.getInt(FIELD_VIEWPORT_HEIGHT, trackSelectionParameters.viewportHeight);
        builder.viewportHeight = i;
        builder.isViewportSizeLimitedByPhysicalDisplaySize = builder.viewportWidth == Integer.MAX_VALUE && i == Integer.MAX_VALUE && bundle.getBoolean(FIELD_IS_VIEWPORT_SIZE_LIMITED_BY_PHYSICAL_DISPLAY_SIZE, trackSelectionParameters.isViewportSizeLimitedByPhysicalDisplaySize);
        builder.viewportOrientationMayChange = bundle.getBoolean(FIELD_VIEWPORT_ORIENTATION_MAY_CHANGE, trackSelectionParameters.viewportOrientationMayChange);
        builder.preferredVideoMimeTypes = ImmutableList.copyOf((String[]) MoreObjects.firstNonNull(bundle.getStringArray(FIELD_PREFERRED_VIDEO_MIMETYPES), new String[0]));
        builder.preferredVideoLabels = ImmutableList.copyOf((String[]) MoreObjects.firstNonNull(bundle.getStringArray(FIELD_PREFERRED_VIDEO_LABELS), new String[0]));
        builder.preferredVideoLanguages = ImmutableList.copyOf((String[]) MoreObjects.firstNonNull(bundle.getStringArray(FIELD_PREFERRED_VIDEO_LANGUAGES), new String[0]));
        builder.preferredVideoRoleFlags = bundle.getInt(FIELD_PREFERRED_VIDEO_ROLE_FLAGS, trackSelectionParameters.preferredVideoRoleFlags);
        builder.preferredAudioLanguages = Builder.normalizeLanguageCodes((String[]) MoreObjects.firstNonNull(bundle.getStringArray(FIELD_PREFERRED_AUDIO_LANGUAGES), new String[0]));
        builder.preferredAudioLabels = ImmutableList.copyOf((String[]) MoreObjects.firstNonNull(bundle.getStringArray(FIELD_PREFERRED_AUDIO_LABELS), new String[0]));
        builder.preferredAudioRoleFlags = bundle.getInt(FIELD_PREFERRED_AUDIO_ROLE_FLAGS, trackSelectionParameters.preferredAudioRoleFlags);
        builder.maxAudioChannelCount = bundle.getInt(FIELD_MAX_AUDIO_CHANNEL_COUNT, trackSelectionParameters.maxAudioChannelCount);
        builder.maxAudioBitrate = bundle.getInt(FIELD_MAX_AUDIO_BITRATE, trackSelectionParameters.maxAudioBitrate);
        builder.preferredAudioMimeTypes = ImmutableList.copyOf((String[]) MoreObjects.firstNonNull(bundle.getStringArray(FIELD_PREFERRED_AUDIO_MIME_TYPES), new String[0]));
        Bundle bundle2 = bundle.getBundle(FIELD_AUDIO_OFFLOAD_PREFERENCES);
        if (bundle2 != null) {
            AudioOffloadPreferences.Builder builder2 = new AudioOffloadPreferences.Builder();
            String str = AudioOffloadPreferences.FIELD_AUDIO_OFFLOAD_MODE_PREFERENCE;
            AudioOffloadPreferences audioOffloadPreferences2 = AudioOffloadPreferences.DEFAULT;
            AudioOffloadPreferences.Builder isSpeedChangeSupportRequired = builder2.setAudioOffloadMode(bundle2.getInt(str, audioOffloadPreferences2.audioOffloadMode)).setIsGaplessSupportRequired(bundle2.getBoolean(AudioOffloadPreferences.FIELD_IS_GAPLESS_SUPPORT_REQUIRED, audioOffloadPreferences2.isGaplessSupportRequired)).setIsSpeedChangeSupportRequired(bundle2.getBoolean(AudioOffloadPreferences.FIELD_IS_SPEED_CHANGE_SUPPORT_REQUIRED, audioOffloadPreferences2.isSpeedChangeSupportRequired));
            isSpeedChangeSupportRequired.getClass();
            audioOffloadPreferences = new AudioOffloadPreferences();
            audioOffloadPreferences.audioOffloadMode = isSpeedChangeSupportRequired.audioOffloadMode;
            audioOffloadPreferences.isGaplessSupportRequired = isSpeedChangeSupportRequired.isGaplessSupportRequired;
            audioOffloadPreferences.isSpeedChangeSupportRequired = isSpeedChangeSupportRequired.isSpeedChangeSupportRequired;
            VarHandle.storeStoreFence();
        } else {
            AudioOffloadPreferences.Builder builder3 = new AudioOffloadPreferences.Builder();
            AudioOffloadPreferences audioOffloadPreferences3 = AudioOffloadPreferences.DEFAULT;
            AudioOffloadPreferences.Builder isSpeedChangeSupportRequired2 = builder3.setAudioOffloadMode(bundle.getInt(FIELD_AUDIO_OFFLOAD_MODE_PREFERENCE, audioOffloadPreferences3.audioOffloadMode)).setIsGaplessSupportRequired(bundle.getBoolean(FIELD_IS_GAPLESS_SUPPORT_REQUIRED, audioOffloadPreferences3.isGaplessSupportRequired)).setIsSpeedChangeSupportRequired(bundle.getBoolean(FIELD_IS_SPEED_CHANGE_SUPPORT_REQUIRED, audioOffloadPreferences3.isSpeedChangeSupportRequired));
            isSpeedChangeSupportRequired2.getClass();
            audioOffloadPreferences = new AudioOffloadPreferences();
            audioOffloadPreferences.audioOffloadMode = isSpeedChangeSupportRequired2.audioOffloadMode;
            audioOffloadPreferences.isGaplessSupportRequired = isSpeedChangeSupportRequired2.isGaplessSupportRequired;
            audioOffloadPreferences.isSpeedChangeSupportRequired = isSpeedChangeSupportRequired2.isSpeedChangeSupportRequired;
            VarHandle.storeStoreFence();
        }
        builder.audioOffloadPreferences = audioOffloadPreferences;
        builder.selectTextByDefault = bundle.getBoolean(FIELD_SELECT_TEXT_BY_DEFAULT, trackSelectionParameters.selectTextByDefault);
        builder.preferredTextLanguages = Builder.normalizeLanguageCodes((String[]) MoreObjects.firstNonNull(bundle.getStringArray(FIELD_PREFERRED_TEXT_LANGUAGES), new String[0]));
        builder.preferredTextRoleFlags = bundle.getInt(FIELD_PREFERRED_TEXT_ROLE_FLAGS, trackSelectionParameters.preferredTextRoleFlags);
        builder.usePreferredTextLanguagesAndRoleFlagsFromCaptioningManager = builder.preferredTextLanguages.isEmpty() && builder.preferredTextRoleFlags == 0 && bundle.getBoolean(FIELD_USE_PREFERRED_TEXT_LANGUAGES_AND_ROLE_FLAGS_FROM_CAPTIONING_MANAGER, trackSelectionParameters.usePreferredTextLanguagesAndRoleFlagsFromCaptioningManager);
        builder.ignoredTextSelectionFlags = bundle.getInt(FIELD_IGNORED_TEXT_SELECTION_FLAGS, trackSelectionParameters.ignoredTextSelectionFlags);
        builder.preferredTextLabels = ImmutableList.copyOf((String[]) MoreObjects.firstNonNull(bundle.getStringArray(FIELD_PREFERRED_TEXT_LABELS), new String[0]));
        builder.selectUndeterminedTextLanguage = bundle.getBoolean(FIELD_SELECT_UNDETERMINED_TEXT_LANGUAGE, trackSelectionParameters.selectUndeterminedTextLanguage);
        builder.isPrioritizeImageOverVideoEnabled = bundle.getBoolean(FIELD_IS_PREFER_IMAGE_OVER_VIDEO_ENABLED, trackSelectionParameters.isPrioritizeImageOverVideoEnabled);
        builder.forceLowestBitrate = bundle.getBoolean(FIELD_FORCE_LOWEST_BITRATE, trackSelectionParameters.forceLowestBitrate);
        builder.forceHighestSupportedBitrate = bundle.getBoolean(FIELD_FORCE_HIGHEST_SUPPORTED_BITRATE, trackSelectionParameters.forceHighestSupportedBitrate);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(FIELD_SELECTION_OVERRIDES);
        ImmutableList immutableListOf = parcelableArrayList == null ? ImmutableList.of() : BundleCollectionUtil.fromBundleList(new TrackSelectionParameters$Builder$$ExternalSyntheticLambda0(), parcelableArrayList);
        builder.overrides = new HashMap();
        for (int i2 = 0; i2 < immutableListOf.size(); i2++) {
            TrackSelectionOverride trackSelectionOverride = (TrackSelectionOverride) immutableListOf.get(i2);
            builder.overrides.put(trackSelectionOverride.mediaTrackGroup, trackSelectionOverride);
        }
        int[] iArr = (int[]) MoreObjects.firstNonNull(bundle.getIntArray(FIELD_DISABLED_TRACK_TYPE), new int[0]);
        builder.disabledTrackTypes = new HashSet();
        for (int i3 : iArr) {
            builder.disabledTrackTypes.add(Integer.valueOf(i3));
        }
        return builder.build();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && TrackSelectionParameters.class == obj.getClass()) {
            TrackSelectionParameters trackSelectionParameters = (TrackSelectionParameters) obj;
            if (this.maxVideoWidth == trackSelectionParameters.maxVideoWidth && this.maxVideoHeight == trackSelectionParameters.maxVideoHeight && this.maxVideoFrameRate == trackSelectionParameters.maxVideoFrameRate && this.maxVideoBitrate == trackSelectionParameters.maxVideoBitrate && this.minVideoWidth == trackSelectionParameters.minVideoWidth && this.minVideoHeight == trackSelectionParameters.minVideoHeight && this.minVideoFrameRate == trackSelectionParameters.minVideoFrameRate && this.minVideoBitrate == trackSelectionParameters.minVideoBitrate && this.viewportOrientationMayChange == trackSelectionParameters.viewportOrientationMayChange && this.viewportWidth == trackSelectionParameters.viewportWidth && this.viewportHeight == trackSelectionParameters.viewportHeight && this.isViewportSizeLimitedByPhysicalDisplaySize == trackSelectionParameters.isViewportSizeLimitedByPhysicalDisplaySize && this.preferredVideoMimeTypes.equals(trackSelectionParameters.preferredVideoMimeTypes) && this.preferredVideoLabels.equals(trackSelectionParameters.preferredVideoLabels) && this.preferredVideoLanguages.equals(trackSelectionParameters.preferredVideoLanguages) && this.preferredVideoRoleFlags == trackSelectionParameters.preferredVideoRoleFlags && this.preferredAudioLanguages.equals(trackSelectionParameters.preferredAudioLanguages) && this.preferredAudioRoleFlags == trackSelectionParameters.preferredAudioRoleFlags && this.maxAudioChannelCount == trackSelectionParameters.maxAudioChannelCount && this.preferredAudioLabels.equals(trackSelectionParameters.preferredAudioLabels) && this.maxAudioBitrate == trackSelectionParameters.maxAudioBitrate && this.preferredAudioMimeTypes.equals(trackSelectionParameters.preferredAudioMimeTypes) && this.audioOffloadPreferences.equals(trackSelectionParameters.audioOffloadPreferences) && this.selectTextByDefault == trackSelectionParameters.selectTextByDefault && this.preferredTextLabels.equals(trackSelectionParameters.preferredTextLabels) && this.preferredTextLanguages.equals(trackSelectionParameters.preferredTextLanguages) && this.preferredTextRoleFlags == trackSelectionParameters.preferredTextRoleFlags && this.usePreferredTextLanguagesAndRoleFlagsFromCaptioningManager == trackSelectionParameters.usePreferredTextLanguagesAndRoleFlagsFromCaptioningManager && this.ignoredTextSelectionFlags == trackSelectionParameters.ignoredTextSelectionFlags && this.selectUndeterminedTextLanguage == trackSelectionParameters.selectUndeterminedTextLanguage && this.isPrioritizeImageOverVideoEnabled == trackSelectionParameters.isPrioritizeImageOverVideoEnabled && this.forceLowestBitrate == trackSelectionParameters.forceLowestBitrate && this.forceHighestSupportedBitrate == trackSelectionParameters.forceHighestSupportedBitrate && this.overrides.equals(trackSelectionParameters.overrides) && this.disabledTrackTypes.equals(trackSelectionParameters.disabledTrackTypes)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.disabledTrackTypes.hashCode() + ((this.overrides.hashCode() + ((((((((((((this.preferredTextLabels.hashCode() + ((((((this.preferredTextLanguages.hashCode() + ((((this.audioOffloadPreferences.hashCode() + ((this.preferredAudioMimeTypes.hashCode() + ((((this.preferredAudioLabels.hashCode() + ((((((this.preferredAudioLanguages.hashCode() + ((((this.preferredVideoLanguages.hashCode() + ((this.preferredVideoLabels.hashCode() + ((this.preferredVideoMimeTypes.hashCode() + ((((((((((((((((((((((((this.maxVideoWidth + 31) * 31) + this.maxVideoHeight) * 31) + this.maxVideoFrameRate) * 31) + this.maxVideoBitrate) * 31) + this.minVideoWidth) * 31) + this.minVideoHeight) * 31) + this.minVideoFrameRate) * 31) + this.minVideoBitrate) * 31) + (this.viewportOrientationMayChange ? 1 : 0)) * 31) + this.viewportWidth) * 31) + this.viewportHeight) * 31) + (this.isViewportSizeLimitedByPhysicalDisplaySize ? 1 : 0)) * 31)) * 31)) * 31)) * 31) + this.preferredVideoRoleFlags) * 31)) * 31) + this.preferredAudioRoleFlags) * 31) + this.maxAudioChannelCount) * 31)) * 31) + this.maxAudioBitrate) * 31)) * 31)) * 31) + (this.selectTextByDefault ? 1 : 0)) * 31)) * 31) + this.preferredTextRoleFlags) * 31) + (this.usePreferredTextLanguagesAndRoleFlagsFromCaptioningManager ? 1 : 0)) * 31)) * 31) + this.ignoredTextSelectionFlags) * 31) + (this.selectUndeterminedTextLanguage ? 1 : 0)) * 31) + (this.isPrioritizeImageOverVideoEnabled ? 1 : 0)) * 31) + (this.forceLowestBitrate ? 1 : 0)) * 31) + (this.forceHighestSupportedBitrate ? 1 : 0)) * 31)) * 31);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(FIELD_MAX_VIDEO_WIDTH, this.maxVideoWidth);
        bundle.putInt(FIELD_MAX_VIDEO_HEIGHT, this.maxVideoHeight);
        bundle.putInt(FIELD_MAX_VIDEO_FRAMERATE, this.maxVideoFrameRate);
        bundle.putInt(FIELD_MAX_VIDEO_BITRATE, this.maxVideoBitrate);
        bundle.putInt(FIELD_MIN_VIDEO_WIDTH, this.minVideoWidth);
        bundle.putInt(FIELD_MIN_VIDEO_HEIGHT, this.minVideoHeight);
        bundle.putInt(FIELD_MIN_VIDEO_FRAMERATE, this.minVideoFrameRate);
        bundle.putInt(FIELD_MIN_VIDEO_BITRATE, this.minVideoBitrate);
        bundle.putInt(FIELD_VIEWPORT_WIDTH, this.viewportWidth);
        bundle.putInt(FIELD_VIEWPORT_HEIGHT, this.viewportHeight);
        bundle.putBoolean(FIELD_IS_VIEWPORT_SIZE_LIMITED_BY_PHYSICAL_DISPLAY_SIZE, this.isViewportSizeLimitedByPhysicalDisplaySize);
        bundle.putBoolean(FIELD_VIEWPORT_ORIENTATION_MAY_CHANGE, this.viewportOrientationMayChange);
        int i = 0;
        bundle.putStringArray(FIELD_PREFERRED_VIDEO_MIMETYPES, (String[]) this.preferredVideoMimeTypes.toArray(new String[0]));
        bundle.putStringArray(FIELD_PREFERRED_VIDEO_LANGUAGES, (String[]) this.preferredVideoLanguages.toArray(new String[0]));
        bundle.putStringArray(FIELD_PREFERRED_VIDEO_LABELS, (String[]) this.preferredVideoLabels.toArray(new String[0]));
        bundle.putInt(FIELD_PREFERRED_VIDEO_ROLE_FLAGS, this.preferredVideoRoleFlags);
        bundle.putStringArray(FIELD_PREFERRED_AUDIO_LANGUAGES, (String[]) this.preferredAudioLanguages.toArray(new String[0]));
        bundle.putInt(FIELD_PREFERRED_AUDIO_ROLE_FLAGS, this.preferredAudioRoleFlags);
        bundle.putInt(FIELD_MAX_AUDIO_CHANNEL_COUNT, this.maxAudioChannelCount);
        bundle.putInt(FIELD_MAX_AUDIO_BITRATE, this.maxAudioBitrate);
        bundle.putStringArray(FIELD_PREFERRED_AUDIO_LABELS, (String[]) this.preferredAudioLabels.toArray(new String[0]));
        bundle.putStringArray(FIELD_PREFERRED_AUDIO_MIME_TYPES, (String[]) this.preferredAudioMimeTypes.toArray(new String[0]));
        bundle.putBoolean(FIELD_SELECT_TEXT_BY_DEFAULT, this.selectTextByDefault);
        bundle.putStringArray(FIELD_PREFERRED_TEXT_LANGUAGES, (String[]) this.preferredTextLanguages.toArray(new String[0]));
        bundle.putInt(FIELD_PREFERRED_TEXT_ROLE_FLAGS, this.preferredTextRoleFlags);
        bundle.putBoolean(FIELD_USE_PREFERRED_TEXT_LANGUAGES_AND_ROLE_FLAGS_FROM_CAPTIONING_MANAGER, this.usePreferredTextLanguagesAndRoleFlagsFromCaptioningManager);
        bundle.putStringArray(FIELD_PREFERRED_TEXT_LABELS, (String[]) this.preferredTextLabels.toArray(new String[0]));
        bundle.putInt(FIELD_IGNORED_TEXT_SELECTION_FLAGS, this.ignoredTextSelectionFlags);
        bundle.putBoolean(FIELD_SELECT_UNDETERMINED_TEXT_LANGUAGE, this.selectUndeterminedTextLanguage);
        AudioOffloadPreferences audioOffloadPreferences = this.audioOffloadPreferences;
        bundle.putInt(FIELD_AUDIO_OFFLOAD_MODE_PREFERENCE, audioOffloadPreferences.audioOffloadMode);
        boolean z = audioOffloadPreferences.isGaplessSupportRequired;
        bundle.putBoolean(FIELD_IS_GAPLESS_SUPPORT_REQUIRED, z);
        boolean z2 = audioOffloadPreferences.isSpeedChangeSupportRequired;
        bundle.putBoolean(FIELD_IS_SPEED_CHANGE_SUPPORT_REQUIRED, z2);
        Bundle bundle2 = new Bundle();
        bundle2.putInt(AudioOffloadPreferences.FIELD_AUDIO_OFFLOAD_MODE_PREFERENCE, audioOffloadPreferences.audioOffloadMode);
        bundle2.putBoolean(AudioOffloadPreferences.FIELD_IS_GAPLESS_SUPPORT_REQUIRED, z);
        bundle2.putBoolean(AudioOffloadPreferences.FIELD_IS_SPEED_CHANGE_SUPPORT_REQUIRED, z2);
        bundle.putBundle(FIELD_AUDIO_OFFLOAD_PREFERENCES, bundle2);
        bundle.putBoolean(FIELD_IS_PREFER_IMAGE_OVER_VIDEO_ENABLED, this.isPrioritizeImageOverVideoEnabled);
        bundle.putBoolean(FIELD_FORCE_LOWEST_BITRATE, this.forceLowestBitrate);
        bundle.putBoolean(FIELD_FORCE_HIGHEST_SUPPORTED_BITRATE, this.forceHighestSupportedBitrate);
        ImmutableCollection immutableCollectionValues = this.overrides.values();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(immutableCollectionValues.size());
        Iterator it = immutableCollectionValues.iterator();
        while (it.hasNext()) {
            TrackSelectionOverride trackSelectionOverride = (TrackSelectionOverride) it.next();
            trackSelectionOverride.getClass();
            Bundle bundle3 = new Bundle();
            String str = TrackSelectionOverride.FIELD_TRACK_GROUP;
            TrackGroup trackGroup = trackSelectionOverride.mediaTrackGroup;
            trackGroup.getClass();
            Bundle bundle4 = new Bundle();
            Format[] formatArr = trackGroup.formats;
            ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(formatArr.length);
            int length = formatArr.length;
            int i2 = i;
            while (i2 < length) {
                Format format = formatArr[i2];
                format.getClass();
                Bundle bundle5 = new Bundle();
                Iterator it2 = it;
                bundle5.putString(Format.FIELD_ID, format.id);
                bundle5.putString(Format.FIELD_LABEL, format.label);
                String str2 = Format.FIELD_LABELS;
                ImmutableList immutableList = format.labels;
                Format[] formatArr2 = formatArr;
                int i3 = length;
                ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>(immutableList.size());
                int size = immutableList.size();
                int i4 = i2;
                int i5 = 0;
                while (i5 < size) {
                    E e = immutableList.get(i5);
                    int i6 = i5 + 1;
                    ImmutableList immutableList2 = immutableList;
                    Label label = (Label) e;
                    label.getClass();
                    int i7 = size;
                    Bundle bundle6 = new Bundle();
                    String str3 = label.language;
                    if (str3 != null) {
                        bundle6.putString(Label.FIELD_LANGUAGE_INDEX, str3);
                    }
                    bundle6.putString(Label.FIELD_VALUE_INDEX, label.value);
                    arrayList3.add(bundle6);
                    size = i7;
                    immutableList = immutableList2;
                    i5 = i6;
                }
                bundle5.putParcelableArrayList(str2, arrayList3);
                bundle5.putString(Format.FIELD_LANGUAGE, format.language);
                bundle5.putInt(Format.FIELD_SELECTION_FLAGS, format.selectionFlags);
                bundle5.putInt(Format.FIELD_ROLE_FLAGS, format.roleFlags);
                int i8 = format.auxiliaryTrackType;
                if (i8 != Format.DEFAULT.auxiliaryTrackType) {
                    bundle5.putInt(Format.FIELD_AUXILIARY_TRACK_TYPE, i8);
                }
                bundle5.putInt(Format.FIELD_AVERAGE_BITRATE, format.averageBitrate);
                bundle5.putInt(Format.FIELD_PEAK_BITRATE, format.peakBitrate);
                bundle5.putString(Format.FIELD_CODECS, format.codecs);
                bundle5.putString(Format.FIELD_CONTAINER_MIME_TYPE, format.containerMimeType);
                bundle5.putString(Format.FIELD_SAMPLE_MIME_TYPE, format.sampleMimeType);
                bundle5.putInt(Format.FIELD_MAX_INPUT_SIZE, format.maxInputSize);
                for (int i9 = 0; i9 < format.initializationData.size(); i9++) {
                    bundle5.putByteArray(Format.FIELD_INITIALIZATION_DATA + "_" + Integer.toString(i9, 36), (byte[]) format.initializationData.get(i9));
                }
                bundle5.putParcelable(Format.FIELD_DRM_INIT_DATA, format.drmInitData);
                bundle5.putLong(Format.FIELD_SUBSAMPLE_OFFSET_US, format.subsampleOffsetUs);
                bundle5.putInt(Format.FIELD_WIDTH, format.width);
                bundle5.putInt(Format.FIELD_HEIGHT, format.height);
                bundle5.putInt(Format.FIELD_DECODED_WIDTH, format.decodedWidth);
                bundle5.putInt(Format.FIELD_DECODED_HEIGHT, format.decodedHeight);
                bundle5.putFloat(Format.FIELD_FRAME_RATE, format.frameRate);
                bundle5.putInt(Format.FIELD_ROTATION_DEGREES, format.rotationDegrees);
                bundle5.putFloat(Format.FIELD_PIXEL_WIDTH_HEIGHT_RATIO, format.pixelWidthHeightRatio);
                bundle5.putByteArray(Format.FIELD_PROJECTION_DATA, format.projectionData);
                bundle5.putInt(Format.FIELD_STEREO_MODE, format.stereoMode);
                ColorInfo colorInfo = format.colorInfo;
                if (colorInfo != null) {
                    String str4 = Format.FIELD_COLOR_INFO;
                    Bundle bundle7 = new Bundle();
                    bundle7.putInt(ColorInfo.FIELD_COLOR_SPACE, colorInfo.colorSpace);
                    bundle7.putInt(ColorInfo.FIELD_COLOR_RANGE, colorInfo.colorRange);
                    bundle7.putInt(ColorInfo.FIELD_COLOR_TRANSFER, colorInfo.colorTransfer);
                    bundle7.putByteArray(ColorInfo.FIELD_HDR_STATIC_INFO, colorInfo.hdrStaticInfo);
                    bundle7.putInt(ColorInfo.FIELD_LUMA_BITDEPTH, colorInfo.lumaBitdepth);
                    bundle7.putInt(ColorInfo.FIELD_CHROMA_BITDEPTH, colorInfo.chromaBitdepth);
                    bundle5.putBundle(str4, bundle7);
                }
                bundle5.putInt(Format.FIELD_MAX_SUB_LAYERS, format.maxSubLayers);
                bundle5.putInt(Format.FIELD_CHANNEL_COUNT, format.channelCount);
                bundle5.putInt(Format.FIELD_SAMPLE_RATE, format.sampleRate);
                bundle5.putInt(Format.FIELD_PCM_ENCODING, format.pcmEncoding);
                bundle5.putInt(Format.FIELD_ENCODER_DELAY, format.encoderDelay);
                bundle5.putInt(Format.FIELD_ENCODER_PADDING, format.encoderPadding);
                bundle5.putInt(Format.FIELD_ACCESSIBILITY_CHANNEL, format.accessibilityChannel);
                bundle5.putInt(Format.FIELD_TILE_COUNT_HORIZONTAL, format.tileCountHorizontal);
                bundle5.putInt(Format.FIELD_TILE_COUNT_VERTICAL, format.tileCountVertical);
                bundle5.putInt(Format.FIELD_CRYPTO_TYPE, format.cryptoType);
                arrayList2.add(bundle5);
                i2 = i4 + 1;
                it = it2;
                formatArr = formatArr2;
                length = i3;
            }
            bundle4.putParcelableArrayList(TrackGroup.FIELD_FORMATS, arrayList2);
            bundle4.putString(TrackGroup.FIELD_ID, trackGroup.id);
            bundle3.putBundle(str, bundle4);
            bundle3.putIntArray(TrackSelectionOverride.FIELD_TRACKS, Ints.toArray(trackSelectionOverride.trackIndices));
            arrayList.add(bundle3);
            i = 0;
            it = it;
        }
        bundle.putParcelableArrayList(FIELD_SELECTION_OVERRIDES, arrayList);
        bundle.putIntArray(FIELD_DISABLED_TRACK_TYPE, Ints.toArray(this.disabledTrackTypes));
        return bundle;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Builder {
        public AudioOffloadPreferences audioOffloadPreferences;
        public HashSet disabledTrackTypes;
        public boolean forceHighestSupportedBitrate;
        public boolean forceLowestBitrate;
        public int ignoredTextSelectionFlags;
        public boolean isPrioritizeImageOverVideoEnabled;
        public boolean isViewportSizeLimitedByPhysicalDisplaySize;
        public int maxAudioBitrate;
        public int maxAudioChannelCount;
        public int maxVideoBitrate;
        public int maxVideoFrameRate;
        public int maxVideoHeight;
        public int maxVideoWidth;
        public int minVideoBitrate;
        public int minVideoFrameRate;
        public int minVideoHeight;
        public int minVideoWidth;
        public HashMap overrides;
        public ImmutableList preferredAudioLabels;
        public ImmutableList preferredAudioLanguages;
        public ImmutableList preferredAudioMimeTypes;
        public int preferredAudioRoleFlags;
        public ImmutableList preferredTextLabels;
        public ImmutableList preferredTextLanguages;
        public int preferredTextRoleFlags;
        public ImmutableList preferredVideoLabels;
        public ImmutableList preferredVideoLanguages;
        public ImmutableList preferredVideoMimeTypes;
        public int preferredVideoRoleFlags;
        public boolean selectTextByDefault;
        public boolean selectUndeterminedTextLanguage;
        public boolean usePreferredTextLanguagesAndRoleFlagsFromCaptioningManager;
        public int viewportHeight;
        public boolean viewportOrientationMayChange;
        public int viewportWidth;

        public Builder() {
            this.maxVideoWidth = Integer.MAX_VALUE;
            this.maxVideoHeight = Integer.MAX_VALUE;
            this.maxVideoFrameRate = Integer.MAX_VALUE;
            this.maxVideoBitrate = Integer.MAX_VALUE;
            this.viewportWidth = Integer.MAX_VALUE;
            this.viewportHeight = Integer.MAX_VALUE;
            this.isViewportSizeLimitedByPhysicalDisplaySize = true;
            this.viewportOrientationMayChange = true;
            this.preferredVideoMimeTypes = ImmutableList.of();
            this.preferredVideoLabels = ImmutableList.of();
            this.preferredVideoLanguages = ImmutableList.of();
            this.preferredVideoRoleFlags = 0;
            this.preferredAudioLanguages = ImmutableList.of();
            this.preferredAudioLabels = ImmutableList.of();
            this.preferredAudioRoleFlags = 0;
            this.maxAudioChannelCount = Integer.MAX_VALUE;
            this.maxAudioBitrate = Integer.MAX_VALUE;
            this.preferredAudioMimeTypes = ImmutableList.of();
            this.audioOffloadPreferences = AudioOffloadPreferences.DEFAULT;
            this.selectTextByDefault = false;
            this.preferredTextLanguages = ImmutableList.of();
            this.preferredTextRoleFlags = 0;
            this.usePreferredTextLanguagesAndRoleFlagsFromCaptioningManager = true;
            this.preferredTextLabels = ImmutableList.of();
            this.ignoredTextSelectionFlags = 0;
            this.selectUndeterminedTextLanguage = false;
            this.isPrioritizeImageOverVideoEnabled = false;
            this.forceLowestBitrate = false;
            this.forceHighestSupportedBitrate = false;
            this.overrides = new HashMap();
            this.disabledTrackTypes = new HashSet();
        }

        public static ImmutableList normalizeLanguageCodes(String[] strArr) throws MissingResourceException {
            ImmutableList.Itr itr = ImmutableList.EMPTY_ITR;
            CollectPreconditions.checkNonnegative(4, "initialCapacity");
            Object[] objArrCopyOf = new Object[4];
            strArr.getClass();
            int length = strArr.length;
            int i = 0;
            int i2 = 0;
            while (i < length) {
                String str = strArr[i];
                str.getClass();
                String strNormalizeLanguageCode = Util.normalizeLanguageCode(str);
                strNormalizeLanguageCode.getClass();
                int i3 = i2 + 1;
                int iExpandedCapacity = ImmutableList.Builder.expandedCapacity(objArrCopyOf.length, i3);
                if (iExpandedCapacity > objArrCopyOf.length) {
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, iExpandedCapacity);
                }
                objArrCopyOf[i2] = strNormalizeLanguageCode;
                i++;
                i2 = i3;
            }
            return ImmutableList.asImmutableList(i2, objArrCopyOf);
        }

        public final TrackSelectionParameters build() {
            TrackSelectionParameters trackSelectionParameters = new TrackSelectionParameters();
            trackSelectionParameters.maxVideoWidth = this.maxVideoWidth;
            trackSelectionParameters.maxVideoHeight = this.maxVideoHeight;
            trackSelectionParameters.maxVideoFrameRate = this.maxVideoFrameRate;
            trackSelectionParameters.maxVideoBitrate = this.maxVideoBitrate;
            trackSelectionParameters.minVideoWidth = this.minVideoWidth;
            trackSelectionParameters.minVideoHeight = this.minVideoHeight;
            trackSelectionParameters.minVideoFrameRate = this.minVideoFrameRate;
            trackSelectionParameters.minVideoBitrate = this.minVideoBitrate;
            trackSelectionParameters.viewportWidth = this.viewportWidth;
            trackSelectionParameters.viewportHeight = this.viewportHeight;
            trackSelectionParameters.isViewportSizeLimitedByPhysicalDisplaySize = this.isViewportSizeLimitedByPhysicalDisplaySize;
            trackSelectionParameters.viewportOrientationMayChange = this.viewportOrientationMayChange;
            trackSelectionParameters.preferredVideoMimeTypes = this.preferredVideoMimeTypes;
            trackSelectionParameters.preferredVideoLabels = this.preferredVideoLabels;
            trackSelectionParameters.preferredVideoLanguages = this.preferredVideoLanguages;
            trackSelectionParameters.preferredVideoRoleFlags = this.preferredVideoRoleFlags;
            trackSelectionParameters.preferredAudioLanguages = this.preferredAudioLanguages;
            trackSelectionParameters.preferredAudioRoleFlags = this.preferredAudioRoleFlags;
            trackSelectionParameters.maxAudioChannelCount = this.maxAudioChannelCount;
            trackSelectionParameters.preferredAudioLabels = this.preferredAudioLabels;
            trackSelectionParameters.maxAudioBitrate = this.maxAudioBitrate;
            trackSelectionParameters.preferredAudioMimeTypes = this.preferredAudioMimeTypes;
            trackSelectionParameters.audioOffloadPreferences = this.audioOffloadPreferences;
            trackSelectionParameters.selectTextByDefault = this.selectTextByDefault;
            trackSelectionParameters.preferredTextLanguages = this.preferredTextLanguages;
            trackSelectionParameters.preferredTextRoleFlags = this.preferredTextRoleFlags;
            trackSelectionParameters.usePreferredTextLanguagesAndRoleFlagsFromCaptioningManager = this.usePreferredTextLanguagesAndRoleFlagsFromCaptioningManager;
            trackSelectionParameters.preferredTextLabels = this.preferredTextLabels;
            trackSelectionParameters.ignoredTextSelectionFlags = this.ignoredTextSelectionFlags;
            trackSelectionParameters.selectUndeterminedTextLanguage = this.selectUndeterminedTextLanguage;
            trackSelectionParameters.isPrioritizeImageOverVideoEnabled = this.isPrioritizeImageOverVideoEnabled;
            trackSelectionParameters.forceLowestBitrate = this.forceLowestBitrate;
            trackSelectionParameters.forceHighestSupportedBitrate = this.forceHighestSupportedBitrate;
            trackSelectionParameters.overrides = ImmutableMap.copyOf((Map) this.overrides);
            trackSelectionParameters.disabledTrackTypes = ImmutableSet.copyOf((Collection) this.disabledTrackTypes);
            VarHandle.storeStoreFence();
            return trackSelectionParameters;
        }

        public final void init(TrackSelectionParameters trackSelectionParameters) {
            this.maxVideoWidth = trackSelectionParameters.maxVideoWidth;
            this.maxVideoHeight = trackSelectionParameters.maxVideoHeight;
            this.maxVideoFrameRate = trackSelectionParameters.maxVideoFrameRate;
            this.maxVideoBitrate = trackSelectionParameters.maxVideoBitrate;
            this.minVideoWidth = trackSelectionParameters.minVideoWidth;
            this.minVideoHeight = trackSelectionParameters.minVideoHeight;
            this.minVideoFrameRate = trackSelectionParameters.minVideoFrameRate;
            this.minVideoBitrate = trackSelectionParameters.minVideoBitrate;
            this.viewportWidth = trackSelectionParameters.viewportWidth;
            this.viewportHeight = trackSelectionParameters.viewportHeight;
            this.isViewportSizeLimitedByPhysicalDisplaySize = trackSelectionParameters.isViewportSizeLimitedByPhysicalDisplaySize;
            this.viewportOrientationMayChange = trackSelectionParameters.viewportOrientationMayChange;
            this.preferredVideoLabels = trackSelectionParameters.preferredVideoLabels;
            this.preferredVideoMimeTypes = trackSelectionParameters.preferredVideoMimeTypes;
            this.preferredVideoLanguages = trackSelectionParameters.preferredVideoLanguages;
            this.preferredVideoRoleFlags = trackSelectionParameters.preferredVideoRoleFlags;
            this.preferredAudioLanguages = trackSelectionParameters.preferredAudioLanguages;
            this.preferredAudioRoleFlags = trackSelectionParameters.preferredAudioRoleFlags;
            this.preferredAudioLabels = trackSelectionParameters.preferredAudioLabels;
            this.maxAudioChannelCount = trackSelectionParameters.maxAudioChannelCount;
            this.maxAudioBitrate = trackSelectionParameters.maxAudioBitrate;
            this.preferredAudioMimeTypes = trackSelectionParameters.preferredAudioMimeTypes;
            this.audioOffloadPreferences = trackSelectionParameters.audioOffloadPreferences;
            this.selectTextByDefault = trackSelectionParameters.selectTextByDefault;
            this.preferredTextLanguages = trackSelectionParameters.preferredTextLanguages;
            this.preferredTextRoleFlags = trackSelectionParameters.preferredTextRoleFlags;
            this.usePreferredTextLanguagesAndRoleFlagsFromCaptioningManager = trackSelectionParameters.usePreferredTextLanguagesAndRoleFlagsFromCaptioningManager;
            this.preferredTextLabels = trackSelectionParameters.preferredTextLabels;
            this.ignoredTextSelectionFlags = trackSelectionParameters.ignoredTextSelectionFlags;
            this.selectUndeterminedTextLanguage = trackSelectionParameters.selectUndeterminedTextLanguage;
            this.isPrioritizeImageOverVideoEnabled = trackSelectionParameters.isPrioritizeImageOverVideoEnabled;
            this.forceLowestBitrate = trackSelectionParameters.forceLowestBitrate;
            this.forceHighestSupportedBitrate = trackSelectionParameters.forceHighestSupportedBitrate;
            this.disabledTrackTypes = new HashSet(trackSelectionParameters.disabledTrackTypes);
            this.overrides = new HashMap(trackSelectionParameters.overrides);
        }

        public Builder set(TrackSelectionParameters trackSelectionParameters) {
            init(trackSelectionParameters);
            return this;
        }

        public Builder setAudioOffloadPreferences(AudioOffloadPreferences audioOffloadPreferences) {
            this.audioOffloadPreferences = audioOffloadPreferences;
            return this;
        }

        public Builder setDisabledTrackTypes(Set<Integer> set) {
            this.disabledTrackTypes.clear();
            this.disabledTrackTypes.addAll(set);
            return this;
        }

        public Builder setForceHighestSupportedBitrate(boolean z) {
            this.forceHighestSupportedBitrate = z;
            return this;
        }

        public Builder setForceLowestBitrate(boolean z) {
            this.forceLowestBitrate = z;
            return this;
        }

        public Builder setIgnoredTextSelectionFlags(int i) {
            this.ignoredTextSelectionFlags = i;
            return this;
        }

        public Builder setMaxAudioBitrate(int i) {
            this.maxAudioBitrate = i;
            return this;
        }

        public Builder setMaxAudioChannelCount(int i) {
            this.maxAudioChannelCount = i;
            return this;
        }

        public Builder setMaxVideoBitrate(int i) {
            this.maxVideoBitrate = i;
            return this;
        }

        public Builder setMaxVideoFrameRate(int i) {
            this.maxVideoFrameRate = i;
            return this;
        }

        public Builder setMinVideoBitrate(int i) {
            this.minVideoBitrate = i;
            return this;
        }

        public Builder setMinVideoFrameRate(int i) {
            this.minVideoFrameRate = i;
            return this;
        }

        public Builder setOverrideForType(TrackSelectionOverride trackSelectionOverride) {
            int type = trackSelectionOverride.getType();
            Iterator it = this.overrides.values().iterator();
            while (it.hasNext()) {
                if (((TrackSelectionOverride) it.next()).getType() == type) {
                    it.remove();
                }
            }
            this.overrides.put(trackSelectionOverride.mediaTrackGroup, trackSelectionOverride);
            return this;
        }

        public Builder setPreferredAudioLabels(String... strArr) {
            this.preferredAudioLabels = ImmutableList.copyOf(strArr);
            return this;
        }

        public Builder setPreferredAudioLanguage(String str) {
            return str == null ? setPreferredAudioLanguages(new String[0]) : setPreferredAudioLanguages(str);
        }

        public Builder setPreferredAudioLanguages(String... strArr) {
            this.preferredAudioLanguages = normalizeLanguageCodes(strArr);
            return this;
        }

        public Builder setPreferredAudioMimeType(String str) {
            return str == null ? setPreferredAudioMimeTypes(new String[0]) : setPreferredAudioMimeTypes(str);
        }

        public Builder setPreferredAudioMimeTypes(String... strArr) {
            this.preferredAudioMimeTypes = ImmutableList.copyOf(strArr);
            return this;
        }

        public Builder setPreferredAudioRoleFlags(int i) {
            this.preferredAudioRoleFlags = i;
            return this;
        }

        public Builder setPreferredTextLabels(String... strArr) {
            this.preferredTextLabels = ImmutableList.copyOf(strArr);
            return this;
        }

        public Builder setPreferredTextLanguage(String str) {
            return str == null ? setPreferredTextLanguages(new String[0]) : setPreferredTextLanguages(str);
        }

        @Deprecated
        public Builder setPreferredTextLanguageAndRoleFlagsToCaptioningManagerSettings(Context context) {
            this.usePreferredTextLanguagesAndRoleFlagsFromCaptioningManager = true;
            this.preferredTextLanguages = ImmutableList.of();
            this.preferredTextRoleFlags = 0;
            return this;
        }

        public Builder setPreferredTextLanguages(String... strArr) {
            this.preferredTextLanguages = normalizeLanguageCodes(strArr);
            this.usePreferredTextLanguagesAndRoleFlagsFromCaptioningManager = false;
            return this;
        }

        public Builder setPreferredTextRoleFlags(int i) {
            this.preferredTextRoleFlags = i;
            this.usePreferredTextLanguagesAndRoleFlagsFromCaptioningManager = false;
            return this;
        }

        public Builder setPreferredVideoLabels(String... strArr) {
            this.preferredVideoLabels = ImmutableList.copyOf(strArr);
            return this;
        }

        public Builder setPreferredVideoLanguage(String str) {
            return str == null ? setPreferredVideoLanguages(new String[0]) : setPreferredVideoLanguages(str);
        }

        public Builder setPreferredVideoLanguages(String... strArr) {
            this.preferredVideoLanguages = normalizeLanguageCodes(strArr);
            return this;
        }

        public Builder setPreferredVideoMimeType(String str) {
            return str == null ? setPreferredVideoMimeTypes(new String[0]) : setPreferredVideoMimeTypes(str);
        }

        public Builder setPreferredVideoMimeTypes(String... strArr) {
            this.preferredVideoMimeTypes = ImmutableList.copyOf(strArr);
            return this;
        }

        public Builder setPreferredVideoRoleFlags(int i) {
            this.preferredVideoRoleFlags = i;
            return this;
        }

        public Builder setPrioritizeImageOverVideoEnabled(boolean z) {
            this.isPrioritizeImageOverVideoEnabled = z;
            return this;
        }

        public Builder setSelectTextByDefault(boolean z) {
            this.selectTextByDefault = z;
            return this;
        }

        public Builder setSelectUndeterminedTextLanguage(boolean z) {
            this.selectUndeterminedTextLanguage = z;
            return this;
        }

        public Builder setViewportSizeToPhysicalDisplaySize(boolean z) {
            this.isViewportSizeLimitedByPhysicalDisplaySize = true;
            this.viewportOrientationMayChange = z;
            this.viewportHeight = Integer.MAX_VALUE;
            this.viewportWidth = Integer.MAX_VALUE;
            return this;
        }

        @Deprecated
        public Builder(Context context) {
            this();
        }
    }
}
