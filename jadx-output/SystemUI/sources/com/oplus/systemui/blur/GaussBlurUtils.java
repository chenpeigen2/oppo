package com.oplus.systemui.blur;

import android.os.OplusPropertyList;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import com.oplus.systemui.qs.observer.SuperPowerSaveSettingsObserver;
import com.oplusos.systemui.common.feature.NotificationFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class GaussBlurUtils {
    private static final String TAG = "GaussBlurUtils";
    public static final GaussBlurUtils INSTANCE = new GaussBlurUtils();
    private static final String PROJECT_ID = Objects.toString(OplusPropertyList.SEPARATE_SOFT, "");
    private static final List<String> PROJECT_CODES_OS16_FOLDER_BG_DEFAULT_ON = CollectionsKt__CollectionsKt.mutableListOf("25695", "25697", "25704", "25696", "25666", "25665", "25667", "25731", "25685", "25610", "25686", "25676");

    public static final boolean isGaussBlurDisabled() {
        NotificationFeatureOption.INSTANCE.getClass();
        return NotificationFeatureOption.isGaussBlurDisabled || SuperPowerSaveSettingsObserver.Companion.getInstance().isSuperPowerSaveState;
    }

    public static final boolean isOs16BgDefaultOn() {
        String str = PROJECT_ID;
        LogUtil.i$default(LogUtil.TAG_COMMON, TAG, FileProvider$$ExternalSyntheticOutline0.m("PROJECT_ID：", str), null, 8);
        return PROJECT_CODES_OS16_FOLDER_BG_DEFAULT_ON.contains(str);
    }

    public static final boolean isQSGaussBlurDisabled() {
        return SuperPowerSaveSettingsObserver.Companion.getInstance().isSuperPowerSaveState;
    }
}
