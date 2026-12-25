package com.android.wm.shell.common;

import android.app.ActivityManager;
import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.UserHandle;
import android.window.DesktopExperienceFlags;
import android.window.WindowContainerTransaction;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.protolog.ShellProtoLogGroup;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class HomeIntentProvider {
    private final Context context;

    public HomeIntentProvider(Context context) {
        this.context = context;
    }

    public static /* synthetic */ void addLaunchHomePendingIntent$default(HomeIntentProvider homeIntentProvider, WindowContainerTransaction windowContainerTransaction, int i, Integer num, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            num = null;
        }
        homeIntentProvider.addLaunchHomePendingIntent(windowContainerTransaction, i, num);
    }

    public final void addLaunchHomePendingIntent(WindowContainerTransaction windowContainerTransaction, int i, Integer num) {
        if (i == -1) {
            ProtoLog.w(ShellProtoLogGroup.WM_SHELL, "HomeIntentProvider: attempted to add launch home intent for invalid display", new Object[0]);
            return;
        }
        UserHandle userHandleOf = num != null ? UserHandle.of(num.intValue()) : UserHandle.of(ActivityManager.getCurrentUser());
        Intent intent = new Intent("android.intent.action.MAIN");
        if (i != 0) {
            intent.addCategory("android.intent.category.SECONDARY_HOME");
        } else {
            intent.addCategory("android.intent.category.HOME");
        }
        ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
        activityOptionsMakeBasic.setLaunchWindowingMode(1);
        activityOptionsMakeBasic.setPendingIntentBackgroundActivityStartMode(3);
        if (DesktopExperienceFlags.ENABLE_PER_DISPLAY_DESKTOP_WALLPAPER_ACTIVITY.isTrue()) {
            activityOptionsMakeBasic.setLaunchDisplayId(i);
        }
        windowContainerTransaction.sendPendingIntent(PendingIntent.getActivityAsUser(this.context, 0, intent, 67108864, null, userHandleOf), intent, activityOptionsMakeBasic.toBundle());
    }
}
