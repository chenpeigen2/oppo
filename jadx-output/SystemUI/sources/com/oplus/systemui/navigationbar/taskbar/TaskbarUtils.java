package com.oplus.systemui.navigationbar.taskbar;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.oplus.systemui.navigationbar.observer.TaskbarSettingsOberver;
import com.oplusos.systemui.common.feature.NavBarFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class TaskbarUtils {
    public static final TaskbarUtils INSTANCE = new TaskbarUtils();
    private static final String KEY_LAUNCHER_TASKBAR_METADATA = "com.android.launcher.support.taskbar";
    private static final String PACKAGENAME_LAUNCHER = "com.android.launcher";
    private static final String TAG = "TaskbarUtils";
    public static int isLauncherSupportTaskbar = -1;

    public static final boolean isEnableTaskbar(Context context) {
        boolean z = false;
        boolean z2 = 1 == TaskbarSettingsOberver.INSTANCE.getTaskbarEnable();
        NavBarFeatureOption.INSTANCE.getClass();
        boolean z3 = NavBarFeatureOption.sIsSupportTaskbar;
        if (z2 && z3 && isSupportTaskbarLauncher(context)) {
            z = true;
        }
        StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m(" isSupportTaskbarFeature ", " taskbarEnable ", " isInitTaskbar = ", z3, z2);
        sbM.append(z);
        LogUtil.i$default(LogUtil.TAG_NAVBAR, TAG, sbM.toString(), null, 8);
        return z;
    }

    public static final boolean isSupportTaskbarLauncher(Context context) throws PackageManager.NameNotFoundException {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NAVBAR)) {
            KeyguardService$$ExternalSyntheticOutline0.m(isLauncherSupportTaskbar, " isLauncherSupportTaskbar ", "TaskbarUtils-->", "SystemUi--NavBar");
        }
        int i = isLauncherSupportTaskbar;
        if (i != -1) {
            if (i == 1) {
                return true;
            }
        } else if (context != null) {
            try {
                ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo("com.android.launcher", 128);
                Bundle bundle = applicationInfo != null ? applicationInfo.metaData : null;
                if (bundle != null && bundle.getBoolean(KEY_LAUNCHER_TASKBAR_METADATA, false)) {
                    isLauncherSupportTaskbar = 1;
                    return true;
                }
            } catch (PackageManager.NameNotFoundException unused) {
                LogUtil.e$default(LogUtil.TAG_NAVBAR, TAG, "failed to get taskbar metadata", null, 8);
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NAVBAR)) {
                Log.d("SystemUi--NavBar", "TaskbarUtils-->launcher not support taskbar");
            }
            isLauncherSupportTaskbar = 0;
            return false;
        }
        return false;
    }
}
