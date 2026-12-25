package androidx.media3.common;

import android.os.Bundle;
import androidx.media3.common.Format;
import androidx.media3.common.util.BundleCollectionUtil;
import androidx.media3.common.util.Util;
import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TrackGroup$$ExternalSyntheticLambda0 implements Function {
    @Override // com.google.common.base.Function
    public final Object apply(Object obj) {
        Bundle bundle = (Bundle) obj;
        Format format = Format.DEFAULT;
        Format.Builder builder = new Format.Builder();
        if (bundle != null) {
            ClassLoader classLoader = BundleCollectionUtil.class.getClassLoader();
            String str = Util.DEVICE_DEBUG_INFO;
            bundle.setClassLoader(classLoader);
        }
        String string = bundle.getString(Format.FIELD_ID);
        String str2 = format.id;
        if (string == null) {
            string = str2;
        }
        Format.Builder id = builder.setId(string);
        String string2 = bundle.getString(Format.FIELD_LABEL);
        String str3 = format.label;
        if (string2 == null) {
            string2 = str3;
        }
        id.setLabel(string2);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(Format.FIELD_LABELS);
        Format.Builder labels = builder.setLabels(parcelableArrayList == null ? ImmutableList.of() : BundleCollectionUtil.fromBundleList(new Format$$ExternalSyntheticLambda0(), parcelableArrayList));
        String string3 = bundle.getString(Format.FIELD_LANGUAGE);
        String str4 = format.language;
        if (string3 == null) {
            string3 = str4;
        }
        Format.Builder peakBitrate = labels.setLanguage(string3).setSelectionFlags(bundle.getInt(Format.FIELD_SELECTION_FLAGS, format.selectionFlags)).setRoleFlags(bundle.getInt(Format.FIELD_ROLE_FLAGS, format.roleFlags)).setAuxiliaryTrackType(bundle.getInt(Format.FIELD_AUXILIARY_TRACK_TYPE, format.auxiliaryTrackType)).setAverageBitrate(bundle.getInt(Format.FIELD_AVERAGE_BITRATE, format.averageBitrate)).setPeakBitrate(bundle.getInt(Format.FIELD_PEAK_BITRATE, format.peakBitrate));
        String string4 = bundle.getString(Format.FIELD_CODECS);
        String str5 = format.codecs;
        if (string4 == null) {
            string4 = str5;
        }
        Format.Builder codecs = peakBitrate.setCodecs(string4);
        String string5 = bundle.getString(Format.FIELD_CONTAINER_MIME_TYPE);
        String str6 = format.containerMimeType;
        if (string5 == null) {
            string5 = str6;
        }
        Format.Builder containerMimeType = codecs.setContainerMimeType(string5);
        String string6 = bundle.getString(Format.FIELD_SAMPLE_MIME_TYPE);
        String str7 = format.sampleMimeType;
        if (string6 == null) {
            string6 = str7;
        }
        containerMimeType.setSampleMimeType(string6).setMaxInputSize(bundle.getInt(Format.FIELD_MAX_INPUT_SIZE, format.maxInputSize));
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            byte[] byteArray = bundle.getByteArray(Format.FIELD_INITIALIZATION_DATA + "_" + Integer.toString(i, 36));
            if (byteArray == null) {
                break;
            }
            arrayList.add(byteArray);
            i++;
        }
        builder.setInitializationData(arrayList).setDrmInitData((DrmInitData) bundle.getParcelable(Format.FIELD_DRM_INIT_DATA)).setSubsampleOffsetUs(bundle.getLong(Format.FIELD_SUBSAMPLE_OFFSET_US, format.subsampleOffsetUs)).setWidth(bundle.getInt(Format.FIELD_WIDTH, format.width)).setHeight(bundle.getInt(Format.FIELD_HEIGHT, format.height)).setDecodedWidth(bundle.getInt(Format.FIELD_DECODED_WIDTH, format.decodedWidth)).setDecodedHeight(bundle.getInt(Format.FIELD_DECODED_HEIGHT, format.decodedHeight)).setFrameRate(bundle.getFloat(Format.FIELD_FRAME_RATE, format.frameRate)).setRotationDegrees(bundle.getInt(Format.FIELD_ROTATION_DEGREES, format.rotationDegrees)).setPixelWidthHeightRatio(bundle.getFloat(Format.FIELD_PIXEL_WIDTH_HEIGHT_RATIO, format.pixelWidthHeightRatio)).setProjectionData(bundle.getByteArray(Format.FIELD_PROJECTION_DATA)).setStereoMode(bundle.getInt(Format.FIELD_STEREO_MODE, format.stereoMode)).setMaxSubLayers(bundle.getInt(Format.FIELD_MAX_SUB_LAYERS, format.maxSubLayers));
        Bundle bundle2 = bundle.getBundle(Format.FIELD_COLOR_INFO);
        if (bundle2 != null) {
            builder.setColorInfo(new ColorInfo(bundle2.getInt(ColorInfo.FIELD_COLOR_SPACE, -1), bundle2.getInt(ColorInfo.FIELD_COLOR_RANGE, -1), bundle2.getInt(ColorInfo.FIELD_COLOR_TRANSFER, -1), bundle2.getByteArray(ColorInfo.FIELD_HDR_STATIC_INFO), bundle2.getInt(ColorInfo.FIELD_LUMA_BITDEPTH, -1), bundle2.getInt(ColorInfo.FIELD_CHROMA_BITDEPTH, -1)));
        }
        builder.setChannelCount(bundle.getInt(Format.FIELD_CHANNEL_COUNT, format.channelCount)).setSampleRate(bundle.getInt(Format.FIELD_SAMPLE_RATE, format.sampleRate)).setPcmEncoding(bundle.getInt(Format.FIELD_PCM_ENCODING, format.pcmEncoding)).setEncoderDelay(bundle.getInt(Format.FIELD_ENCODER_DELAY, format.encoderDelay)).setEncoderPadding(bundle.getInt(Format.FIELD_ENCODER_PADDING, format.encoderPadding)).setAccessibilityChannel(bundle.getInt(Format.FIELD_ACCESSIBILITY_CHANNEL, format.accessibilityChannel)).setTileCountHorizontal(bundle.getInt(Format.FIELD_TILE_COUNT_HORIZONTAL, format.tileCountHorizontal)).setTileCountVertical(bundle.getInt(Format.FIELD_TILE_COUNT_VERTICAL, format.tileCountVertical)).setCryptoType(bundle.getInt(Format.FIELD_CRYPTO_TYPE, format.cryptoType));
        return builder.build();
    }
}
