package com.android.systemui.mediaprojection;

import android.content.pm.PackageManager;
import com.android.systemui.util.Utils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaProjectionUtils {
    public static final MediaProjectionUtils INSTANCE = new MediaProjectionUtils();

    public final boolean packageHasCastingCapabilities(PackageManager packageManager, String str) {
        return Utils.isHeadlessRemoteDisplayProvider(packageManager, str);
    }
}
