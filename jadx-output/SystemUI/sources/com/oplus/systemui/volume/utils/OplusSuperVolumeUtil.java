package com.oplus.systemui.volume.utils;

import com.oplusos.systemui.common.feature.VolumeFeatureOption;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusSuperVolumeUtil {
    public static final OplusSuperVolumeUtil INSTANCE = new OplusSuperVolumeUtil();
    private static final String TAG = "OplusSuperVolumeUtil";

    public static final int getOplusSuperVolumeLevel() {
        VolumeFeatureOption.INSTANCE.getClass();
        if (VolumeFeatureOption.isOplusSuperVolumeMode4x()) {
            return 400;
        }
        if (VolumeFeatureOption.isOplusSuperVolumeMode3x()) {
            return 300;
        }
        return VolumeFeatureOption.isOplusSuperVolumeMode2x() ? 200 : 100;
    }
}
