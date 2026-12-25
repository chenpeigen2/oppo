package androidx.media3.common;

import android.text.TextUtils;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.media3.common.util.Util;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.MissingResourceException;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class Format {
    public static final String FIELD_ACCESSIBILITY_CHANNEL;
    public static final String FIELD_AUXILIARY_TRACK_TYPE;
    public static final String FIELD_CHANNEL_COUNT;
    public static final String FIELD_COLOR_INFO;
    public static final String FIELD_CONTAINER_MIME_TYPE;
    public static final String FIELD_CRYPTO_TYPE;
    public static final String FIELD_DECODED_HEIGHT;
    public static final String FIELD_DECODED_WIDTH;
    public static final String FIELD_DRM_INIT_DATA;
    public static final String FIELD_ENCODER_DELAY;
    public static final String FIELD_ENCODER_PADDING;
    public static final String FIELD_FRAME_RATE;
    public static final String FIELD_HEIGHT;
    public static final String FIELD_INITIALIZATION_DATA;
    public static final String FIELD_LABELS;
    public static final String FIELD_MAX_INPUT_SIZE;
    public static final String FIELD_MAX_SUB_LAYERS;
    public static final String FIELD_PCM_ENCODING;
    public static final String FIELD_PIXEL_WIDTH_HEIGHT_RATIO;
    public static final String FIELD_PROJECTION_DATA;
    public static final String FIELD_ROTATION_DEGREES;
    public static final String FIELD_SAMPLE_MIME_TYPE;
    public static final String FIELD_SAMPLE_RATE;
    public static final String FIELD_STEREO_MODE;
    public static final String FIELD_SUBSAMPLE_OFFSET_US;
    public static final String FIELD_TILE_COUNT_HORIZONTAL;
    public static final String FIELD_TILE_COUNT_VERTICAL;
    public static final String FIELD_WIDTH;
    public int accessibilityChannel;
    public int auxiliaryTrackType;
    public int averageBitrate;
    public int bitrate;
    public int channelCount;
    public String codecs;
    public ColorInfo colorInfo;
    public String containerMimeType;
    public int cryptoType;
    public Object customData;
    public int decodedHeight;
    public int decodedWidth;
    public DrmInitData drmInitData;
    public int encoderDelay;
    public int encoderPadding;
    public float frameRate;
    public int hashCode;
    public int height;
    public String id;
    public List initializationData;
    public String label;
    public ImmutableList labels;
    public String language;
    public int maxInputSize;
    public int maxSubLayers;
    public int pcmEncoding;
    public int peakBitrate;
    public float pixelWidthHeightRatio;
    public byte[] projectionData;
    public int roleFlags;
    public int rotationDegrees;
    public String sampleMimeType;
    public int sampleRate;
    public int selectionFlags;
    public int stereoMode;
    public long subsampleOffsetUs;
    public int tileCountHorizontal;
    public int tileCountVertical;
    public int width;
    public static final Format DEFAULT = new Builder().build();
    public static final String FIELD_ID = Integer.toString(0, 36);
    public static final String FIELD_LABEL = Integer.toString(1, 36);
    public static final String FIELD_LANGUAGE = Integer.toString(2, 36);
    public static final String FIELD_SELECTION_FLAGS = Integer.toString(3, 36);
    public static final String FIELD_ROLE_FLAGS = Integer.toString(4, 36);
    public static final String FIELD_AVERAGE_BITRATE = Integer.toString(5, 36);
    public static final String FIELD_PEAK_BITRATE = Integer.toString(6, 36);
    public static final String FIELD_CODECS = Integer.toString(7, 36);

    static {
        Integer.toString(8, 36);
        FIELD_CONTAINER_MIME_TYPE = Integer.toString(9, 36);
        FIELD_SAMPLE_MIME_TYPE = Integer.toString(10, 36);
        FIELD_MAX_INPUT_SIZE = Integer.toString(11, 36);
        FIELD_INITIALIZATION_DATA = Integer.toString(12, 36);
        FIELD_DRM_INIT_DATA = Integer.toString(13, 36);
        FIELD_SUBSAMPLE_OFFSET_US = Integer.toString(14, 36);
        FIELD_WIDTH = Integer.toString(15, 36);
        FIELD_HEIGHT = Integer.toString(16, 36);
        FIELD_FRAME_RATE = Integer.toString(17, 36);
        FIELD_ROTATION_DEGREES = Integer.toString(18, 36);
        FIELD_PIXEL_WIDTH_HEIGHT_RATIO = Integer.toString(19, 36);
        FIELD_PROJECTION_DATA = Integer.toString(20, 36);
        FIELD_STEREO_MODE = Integer.toString(21, 36);
        FIELD_COLOR_INFO = Integer.toString(22, 36);
        FIELD_CHANNEL_COUNT = Integer.toString(23, 36);
        FIELD_SAMPLE_RATE = Integer.toString(24, 36);
        FIELD_PCM_ENCODING = Integer.toString(25, 36);
        FIELD_ENCODER_DELAY = Integer.toString(26, 36);
        FIELD_ENCODER_PADDING = Integer.toString(27, 36);
        FIELD_ACCESSIBILITY_CHANNEL = Integer.toString(28, 36);
        FIELD_CRYPTO_TYPE = Integer.toString(29, 36);
        FIELD_TILE_COUNT_HORIZONTAL = Integer.toString(30, 36);
        FIELD_TILE_COUNT_VERTICAL = Integer.toString(31, 36);
        FIELD_LABELS = Integer.toString(32, 36);
        FIELD_AUXILIARY_TRACK_TYPE = Integer.toString(33, 36);
        FIELD_MAX_SUB_LAYERS = Integer.toString(34, 36);
        FIELD_DECODED_WIDTH = Integer.toString(35, 36);
        FIELD_DECODED_HEIGHT = Integer.toString(36, 36);
    }

    public final boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj != null && Format.class == obj.getClass()) {
            Format format = (Format) obj;
            int i2 = this.hashCode;
            if ((i2 == 0 || (i = format.hashCode) == 0 || i2 == i) && this.selectionFlags == format.selectionFlags && this.roleFlags == format.roleFlags && this.auxiliaryTrackType == format.auxiliaryTrackType && this.averageBitrate == format.averageBitrate && this.peakBitrate == format.peakBitrate && this.maxInputSize == format.maxInputSize && this.subsampleOffsetUs == format.subsampleOffsetUs && this.width == format.width && this.height == format.height && this.decodedWidth == format.decodedWidth && this.decodedHeight == format.decodedHeight && this.rotationDegrees == format.rotationDegrees && this.stereoMode == format.stereoMode && this.maxSubLayers == format.maxSubLayers && this.channelCount == format.channelCount && this.sampleRate == format.sampleRate && this.pcmEncoding == format.pcmEncoding && this.encoderDelay == format.encoderDelay && this.encoderPadding == format.encoderPadding && this.accessibilityChannel == format.accessibilityChannel && this.tileCountHorizontal == format.tileCountHorizontal && this.tileCountVertical == format.tileCountVertical && this.cryptoType == format.cryptoType && Float.compare(this.frameRate, format.frameRate) == 0 && Float.compare(this.pixelWidthHeightRatio, format.pixelWidthHeightRatio) == 0 && Objects.equals(this.id, format.id) && Objects.equals(this.label, format.label) && this.labels.equals(format.labels) && Objects.equals(this.codecs, format.codecs) && Objects.equals(this.containerMimeType, format.containerMimeType) && Objects.equals(this.sampleMimeType, format.sampleMimeType) && Objects.equals(this.language, format.language) && Arrays.equals(this.projectionData, format.projectionData) && Objects.equals(this.colorInfo, format.colorInfo) && Objects.equals(this.drmInitData, format.drmInitData) && this.initializationData.size() == format.initializationData.size()) {
                int i3 = 0;
                while (true) {
                    if (i3 < this.initializationData.size()) {
                        if (!Arrays.equals((byte[]) this.initializationData.get(i3), (byte[]) format.initializationData.get(i3))) {
                            break;
                        }
                        i3++;
                    } else if (Objects.equals(this.customData, format.customData)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public int getPixelCount() {
        int i;
        int i2 = this.width;
        if (i2 == -1 || (i = this.height) == -1) {
            return -1;
        }
        return i2 * i;
    }

    public final int hashCode() {
        if (this.hashCode == 0) {
            String str = this.id;
            int iHashCode = (527 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.label;
            int iHashCode2 = (this.labels.hashCode() + ((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
            String str3 = this.language;
            int iHashCode3 = (((((((((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.selectionFlags) * 31) + this.roleFlags) * 31) + this.auxiliaryTrackType) * 31) + this.averageBitrate) * 31) + this.peakBitrate) * 31;
            String str4 = this.codecs;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 961;
            Object obj = this.customData;
            int iHashCode5 = (iHashCode4 + (obj == null ? 0 : obj.hashCode())) * 31;
            String str5 = this.containerMimeType;
            int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.sampleMimeType;
            this.hashCode = ((((((((((((((((((((((Float.floatToIntBits(this.pixelWidthHeightRatio) + ((((Float.floatToIntBits(this.frameRate) + ((((((((((((((iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.maxInputSize) * 31) + ((int) this.subsampleOffsetUs)) * 31) + this.width) * 31) + this.height) * 31) + this.decodedWidth) * 31) + this.decodedHeight) * 31)) * 31) + this.rotationDegrees) * 31)) * 31) + this.stereoMode) * 31) + this.maxSubLayers) * 31) + this.channelCount) * 31) + this.sampleRate) * 31) + this.pcmEncoding) * 31) + this.encoderDelay) * 31) + this.encoderPadding) * 31) + this.accessibilityChannel) * 31) + this.tileCountHorizontal) * 31) + this.tileCountVertical) * 31) + this.cryptoType;
        }
        return this.hashCode;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Format(");
        sb.append(this.id);
        sb.append(", ");
        sb.append(this.label);
        sb.append(", ");
        sb.append(this.containerMimeType);
        sb.append(", ");
        sb.append(this.sampleMimeType);
        sb.append(", ");
        sb.append(this.codecs);
        sb.append(", ");
        sb.append(this.bitrate);
        sb.append(", ");
        sb.append(this.language);
        sb.append(", [");
        sb.append(this.width);
        sb.append(", ");
        sb.append(this.height);
        sb.append(", ");
        sb.append(this.frameRate);
        sb.append(", ");
        sb.append(this.colorInfo);
        sb.append("], [");
        sb.append(this.channelCount);
        sb.append(", ");
        return SurfaceContainer$$ExternalSyntheticOutline0.m(this.sampleRate, "])", sb);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder {
        public String codecs;
        public ColorInfo colorInfo;
        public String containerMimeType;
        public Object customData;
        public DrmInitData drmInitData;
        public int encoderDelay;
        public int encoderPadding;
        public String id;
        public List initializationData;
        public String label;
        public String language;
        public byte[] projectionData;
        public int roleFlags;
        public int rotationDegrees;
        public String sampleMimeType;
        public int selectionFlags;
        public ImmutableList labels = ImmutableList.of();
        public int averageBitrate = -1;
        public int peakBitrate = -1;
        public int maxInputSize = -1;
        public long subsampleOffsetUs = Long.MAX_VALUE;
        public int width = -1;
        public int height = -1;
        public int decodedWidth = -1;
        public int decodedHeight = -1;
        public float frameRate = -1.0f;
        public float pixelWidthHeightRatio = 1.0f;
        public int stereoMode = -1;
        public int maxSubLayers = -1;
        public int channelCount = -1;
        public int sampleRate = -1;
        public int pcmEncoding = -1;
        public int accessibilityChannel = -1;
        public int tileCountHorizontal = -1;
        public int tileCountVertical = -1;
        public int cryptoType = 0;
        public int auxiliaryTrackType = 0;

        /* JADX WARN: Multi-variable type inference failed */
        public final Format build() throws MissingResourceException {
            boolean z;
            String str;
            Format format = new Format();
            format.id = this.id;
            String strNormalizeLanguageCode = Util.normalizeLanguageCode(this.language);
            format.language = strNormalizeLanguageCode;
            if (this.labels.isEmpty() && this.label != null) {
                format.labels = ImmutableList.of((Object) new Label(strNormalizeLanguageCode, this.label));
                format.label = this.label;
            } else if (!this.labels.isEmpty() && this.label == null) {
                ImmutableList immutableList = this.labels;
                format.labels = immutableList;
                int size = immutableList.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        str = ((Label) immutableList.get(0)).value;
                        break;
                    }
                    E e = immutableList.get(i);
                    i++;
                    Label label = (Label) e;
                    if (TextUtils.equals(label.language, strNormalizeLanguageCode)) {
                        str = label.value;
                        break;
                    }
                }
                format.label = str;
            } else if (this.labels.isEmpty() && this.label == null) {
                z = true;
                Preconditions.checkState(z);
                format.labels = this.labels;
                format.label = this.label;
            } else {
                for (int i2 = 0; i2 < this.labels.size(); i2++) {
                    if (((Label) this.labels.get(i2)).value.equals(this.label)) {
                        z = true;
                        break;
                    }
                }
                z = false;
                Preconditions.checkState(z);
                format.labels = this.labels;
                format.label = this.label;
            }
            format.selectionFlags = this.selectionFlags;
            Preconditions.checkState(this.auxiliaryTrackType == 0 || (this.roleFlags & 32768) != 0, "Auxiliary track type must only be set to a value other than AUXILIARY_TRACK_TYPE_UNDEFINED only when ROLE_FLAG_AUXILIARY is set");
            format.roleFlags = this.roleFlags;
            format.auxiliaryTrackType = this.auxiliaryTrackType;
            int i3 = this.averageBitrate;
            format.averageBitrate = i3;
            int i4 = this.peakBitrate;
            format.peakBitrate = i4;
            if (i4 != -1) {
                i3 = i4;
            }
            format.bitrate = i3;
            format.codecs = this.codecs;
            format.customData = this.customData;
            format.containerMimeType = this.containerMimeType;
            format.sampleMimeType = this.sampleMimeType;
            format.maxInputSize = this.maxInputSize;
            List list = this.initializationData;
            if (list == null) {
                list = Collections.EMPTY_LIST;
            }
            format.initializationData = list;
            DrmInitData drmInitData = this.drmInitData;
            format.drmInitData = drmInitData;
            format.subsampleOffsetUs = this.subsampleOffsetUs;
            format.width = this.width;
            format.height = this.height;
            format.decodedWidth = this.decodedWidth;
            format.decodedHeight = this.decodedHeight;
            format.frameRate = this.frameRate;
            int i5 = this.rotationDegrees;
            if (i5 == -1) {
                i5 = 0;
            }
            format.rotationDegrees = i5;
            float f = this.pixelWidthHeightRatio;
            if (f == -1.0f) {
                f = 1.0f;
            }
            format.pixelWidthHeightRatio = f;
            format.projectionData = this.projectionData;
            format.stereoMode = this.stereoMode;
            format.colorInfo = this.colorInfo;
            format.maxSubLayers = this.maxSubLayers;
            format.channelCount = this.channelCount;
            format.sampleRate = this.sampleRate;
            format.pcmEncoding = this.pcmEncoding;
            int i6 = this.encoderDelay;
            if (i6 == -1) {
                i6 = 0;
            }
            format.encoderDelay = i6;
            int i7 = this.encoderPadding;
            format.encoderPadding = i7 != -1 ? i7 : 0;
            format.accessibilityChannel = this.accessibilityChannel;
            format.tileCountHorizontal = this.tileCountHorizontal;
            format.tileCountVertical = this.tileCountVertical;
            int i8 = this.cryptoType;
            if (i8 != 0 || drmInitData == null) {
                format.cryptoType = i8;
            } else {
                format.cryptoType = 1;
            }
            VarHandle.storeStoreFence();
            return format;
        }

        public Builder setAccessibilityChannel(int i) {
            this.accessibilityChannel = i;
            return this;
        }

        public Builder setAuxiliaryTrackType(int i) {
            this.auxiliaryTrackType = i;
            return this;
        }

        public Builder setAverageBitrate(int i) {
            this.averageBitrate = i;
            return this;
        }

        public Builder setChannelCount(int i) {
            this.channelCount = i;
            return this;
        }

        public Builder setCodecs(String str) {
            this.codecs = str;
            return this;
        }

        public Builder setColorInfo(ColorInfo colorInfo) {
            this.colorInfo = colorInfo;
            return this;
        }

        public Builder setContainerMimeType(String str) {
            this.containerMimeType = MimeTypes.normalizeMimeType(str);
            return this;
        }

        public Builder setCryptoType(int i) {
            this.cryptoType = i;
            return this;
        }

        public Builder setCueReplacementBehavior(int i) {
            return this;
        }

        public Builder setCustomData(Object obj) {
            this.customData = obj;
            return this;
        }

        public Builder setDecodedHeight(int i) {
            this.decodedHeight = i;
            return this;
        }

        public Builder setDecodedWidth(int i) {
            this.decodedWidth = i;
            return this;
        }

        public Builder setDrmInitData(DrmInitData drmInitData) {
            this.drmInitData = drmInitData;
            return this;
        }

        public Builder setEncoderDelay(int i) {
            this.encoderDelay = i;
            return this;
        }

        public Builder setEncoderPadding(int i) {
            this.encoderPadding = i;
            return this;
        }

        public Builder setFrameRate(float f) {
            this.frameRate = f;
            return this;
        }

        public Builder setHasPrerollSamples(boolean z) {
            return this;
        }

        public Builder setHeight(int i) {
            this.height = i;
            return this;
        }

        public Builder setId(int i) {
            this.id = Integer.toString(i);
            return this;
        }

        public Builder setInitializationData(List<byte[]> list) {
            this.initializationData = list;
            return this;
        }

        public Builder setLabel(String str) {
            this.label = str;
            return this;
        }

        public Builder setLabels(List<Label> list) {
            this.labels = ImmutableList.copyOf((Collection) list);
            return this;
        }

        public Builder setLanguage(String str) {
            this.language = str;
            return this;
        }

        public Builder setMaxInputSize(int i) {
            this.maxInputSize = i;
            return this;
        }

        public Builder setMaxNumReorderSamples(int i) {
            return this;
        }

        public Builder setMaxSubLayers(int i) {
            this.maxSubLayers = i;
            return this;
        }

        public Builder setMetadata(Metadata metadata) {
            return this;
        }

        public Builder setPcmEncoding(int i) {
            this.pcmEncoding = i;
            return this;
        }

        public Builder setPeakBitrate(int i) {
            this.peakBitrate = i;
            return this;
        }

        public Builder setPixelWidthHeightRatio(float f) {
            this.pixelWidthHeightRatio = f;
            return this;
        }

        public Builder setProjectionData(byte[] bArr) {
            this.projectionData = bArr;
            return this;
        }

        public Builder setRoleFlags(int i) {
            this.roleFlags = i;
            return this;
        }

        public Builder setRotationDegrees(int i) {
            this.rotationDegrees = i;
            return this;
        }

        public Builder setSampleMimeType(String str) {
            this.sampleMimeType = MimeTypes.normalizeMimeType(str);
            return this;
        }

        public Builder setSampleRate(int i) {
            this.sampleRate = i;
            return this;
        }

        public Builder setSelectionFlags(int i) {
            this.selectionFlags = i;
            return this;
        }

        public Builder setStereoMode(int i) {
            this.stereoMode = i;
            return this;
        }

        public Builder setSubsampleOffsetUs(long j) {
            this.subsampleOffsetUs = j;
            return this;
        }

        public Builder setTileCountHorizontal(int i) {
            this.tileCountHorizontal = i;
            return this;
        }

        public Builder setTileCountVertical(int i) {
            this.tileCountVertical = i;
            return this;
        }

        public Builder setWidth(int i) {
            this.width = i;
            return this;
        }

        public Builder setId(String str) {
            this.id = str;
            return this;
        }
    }
}
