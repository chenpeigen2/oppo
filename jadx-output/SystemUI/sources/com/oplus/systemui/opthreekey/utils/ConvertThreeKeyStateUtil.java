package com.oplus.systemui.opthreekey.utils;

import android.util.SparseArray;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.oplusos.systemui.common.feature.VolumeFeatureOption;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ConvertThreeKeyStateUtil {
    public static final ConvertThreeKeyStateUtil INSTANCE = new ConvertThreeKeyStateUtil();
    private static final String TAG = "ConvertThreeKeyStateUtil";
    private static final SparseArray<Integer> mStealthModeStateMap;

    static {
        ConvertThreeKeyStateUtil$mStealthModeStateMap$1 convertThreeKeyStateUtil$mStealthModeStateMap$1 = new ConvertThreeKeyStateUtil$mStealthModeStateMap$1();
        convertThreeKeyStateUtil$mStealthModeStateMap$1.put(5, 1);
        convertThreeKeyStateUtil$mStealthModeStateMap$1.put(1, 2);
        convertThreeKeyStateUtil$mStealthModeStateMap$1.put(3, 3);
        mStealthModeStateMap = convertThreeKeyStateUtil$mStealthModeStateMap$1;
    }

    public static final int convertThreeKeyStatus(int i) {
        Integer num;
        SparseArray<Integer> sparseArray = mStealthModeStateMap;
        VolumeFeatureOption.INSTANCE.getClass();
        if (!VolumeFeatureOption.isSupportsStealthMode()) {
            sparseArray = null;
        }
        int iIntValue = (sparseArray == null || (num = sparseArray.get(i)) == null) ? i : num.intValue();
        ExifInterface$$ExternalSyntheticOutline1.m("convertThreeKeyStatus: state is ", i, iIntValue, " and map state is ", TAG);
        return iIntValue;
    }

    private static /* synthetic */ void getMStealthModeStateMap$annotations() {
    }
}
