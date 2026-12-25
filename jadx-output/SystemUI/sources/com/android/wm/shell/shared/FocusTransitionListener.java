package com.android.wm.shell.shared;

import android.app.ActivityManager;
import android.window.DesktopExperienceFlags;
import com.android.wm.shell.shared.annotations.ExternalThread;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@ExternalThread
/* loaded from: classes2.dex */
public interface FocusTransitionListener {
    static boolean isDisplayLocalIsFocusedMigrationEnabled() {
        DesktopExperienceFlags.ENABLE_INTERACTIVE_PICTURE_IN_PICTURE.isTrue();
        return false;
    }

    default void onFocusedDisplayChanged(int i) {
    }

    default void onFocusedTaskChanged(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, boolean z2) {
    }
}
