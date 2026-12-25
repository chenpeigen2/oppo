package com.android.wm.shell.compatui;

import android.annotation.NonNull;
import android.app.TaskInfo;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class CompatUIUtils {
    private CompatUIUtils() {
    }

    public static boolean shouldShowSizeCompatRestartForPhoneScreen(@NonNull TaskInfo taskInfo) {
        return !taskInfo.isAppBubble && taskInfo.configuration.smallestScreenWidthDp < 600;
    }
}
