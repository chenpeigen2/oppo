package androidx.media3.common;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.media3.common.util.BundleCollectionUtil;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import com.android.systemui.recordissue.IssueRecordingState;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.heytap.accessory.constant.FastPairConstants;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TrackGroup {
    public static final String FIELD_FORMATS;
    public static final String FIELD_ID;
    public final Format[] formats;
    public int hashCode;
    public final String id;
    public final int length;
    public final int type;

    static {
        String str = Util.DEVICE_DEBUG_INFO;
        FIELD_FORMATS = Integer.toString(0, 36);
        FIELD_ID = Integer.toString(1, 36);
    }

    public TrackGroup(String str, Format... formatArr) {
        Preconditions.checkArgument(formatArr.length > 0);
        this.id = str;
        this.formats = formatArr;
        this.length = formatArr.length;
        String str2 = formatArr[0].sampleMimeType;
        this.type = TextUtils.isEmpty(str2) ? MimeTypes.getTrackType(formatArr[0].containerMimeType) : MimeTypes.getTrackType(str2);
        String str3 = formatArr[0].language;
        str3 = (str3 == null || str3.equals("und")) ? "" : str3;
        int i = formatArr[0].roleFlags | FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR;
        for (int i2 = 1; i2 < formatArr.length; i2++) {
            String str4 = formatArr[i2].language;
            if (!str3.equals((str4 == null || str4.equals("und")) ? "" : str4)) {
                logErrorMessage(i2, "languages", formatArr[0].language, formatArr[i2].language);
                return;
            } else {
                if (i != (formatArr[i2].roleFlags | FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR)) {
                    logErrorMessage(i2, "role flags", Integer.toBinaryString(formatArr[0].roleFlags), Integer.toBinaryString(formatArr[i2].roleFlags));
                    return;
                }
            }
        }
    }

    public static TrackGroup fromBundle(Bundle bundle) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(FIELD_FORMATS);
        return new TrackGroup(bundle.getString(FIELD_ID, ""), (Format[]) (parcelableArrayList == null ? ImmutableList.of() : BundleCollectionUtil.fromBundleList(new TrackGroup$$ExternalSyntheticLambda0(), parcelableArrayList)).toArray(new Format[0]));
    }

    public static void logErrorMessage(int i, String str, String str2, String str3) {
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("Different ", str, " combined in one TrackGroup: '", str2, "' (track 0) and '");
        sbM.append(str3);
        sbM.append("' (track ");
        sbM.append(i);
        sbM.append(")");
        Log.e("TrackGroup", "", new IllegalStateException(sbM.toString()));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && TrackGroup.class == obj.getClass()) {
            TrackGroup trackGroup = (TrackGroup) obj;
            if (this.id.equals(trackGroup.id) && Arrays.equals(this.formats, trackGroup.formats)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.hashCode == 0) {
            this.hashCode = Arrays.hashCode(this.formats) + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(527, 31, this.id);
        }
        return this.hashCode;
    }

    public final String toString() {
        return this.id + IssueRecordingState.TAG_TITLE_DELIMITER + Arrays.toString(this.formats);
    }
}
