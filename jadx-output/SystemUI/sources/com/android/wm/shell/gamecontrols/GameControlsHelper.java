package com.android.wm.shell.gamecontrols;

import android.app.TaskInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.UserHandle;
import android.window.DesktopExperienceFlags;
import com.android.internal.protolog.ProtoLog;
import com.android.settingslib.metadata.UtilsKt$$ExternalSyntheticOutline0;
import com.android.wm.shell.R;
import com.android.wm.shell.protolog.ShellProtoLogGroup;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class GameControlsHelper {
    public static final GameControlsHelper INSTANCE = new GameControlsHelper();

    private GameControlsHelper() {
    }

    private final boolean canResolveGameControlsIntent(Context context, TaskInfo taskInfo) throws Resources.NotFoundException {
        if (createLaunchGameControlsIntent(context, taskInfo) == null) {
            return false;
        }
        return !context.getPackageManager().queryBroadcastReceivers(r0, 0).isEmpty();
    }

    private final Intent createLaunchGameControlsIntent(Context context, TaskInfo taskInfo) throws Resources.NotFoundException {
        String string = context.getResources().getString(R.string.config_gameControlsIntentReceiverPackage);
        String string2 = context.getResources().getString(R.string.config_gameControlsIntentAction);
        if (string.length() == 0 || string2.length() == 0) {
            ProtoLog.w(ShellProtoLogGroup.WM_SHELL_WINDOW_DECORATION, "GameControlsHelper: Intent receiver package or action is not defined.", new Object[0]);
            return null;
        }
        Intent intentM = UtilsKt$$ExternalSyntheticOutline0.m(string2, string);
        intentM.putExtra("android.intent.extra.TASK_ID", taskInfo.taskId);
        return intentM;
    }

    private final boolean gameControlsButtonFlagEnabled() {
        return DesktopExperienceFlags.ENABLE_GAME_CONTROLS_HANDLE_MENU_ENTRY.isTrue();
    }

    private final boolean hasGameControlsOptOutTag(Context context, TaskInfo taskInfo) throws Resources.NotFoundException {
        ComponentName componentName;
        String packageName;
        String string = context.getResources().getString(R.string.config_gameControlsOptOutMetadataKey);
        if (string.length() != 0 && (componentName = taskInfo.baseActivity) != null && (packageName = componentName.getPackageName()) != null) {
            try {
                Bundle bundle = context.getPackageManager().getApplicationInfoAsUser(packageName, 128, UserHandle.of(taskInfo.userId)).metaData;
                if (bundle != null) {
                    return bundle.getBoolean(string);
                }
                return false;
            } catch (PackageManager.NameNotFoundException unused) {
                ProtoLog.w(ShellProtoLogGroup.WM_SHELL_WINDOW_DECORATION, "GameControlsHelper: Could not get ApplicationInfo for %s with user %d", new Object[]{packageName, Integer.valueOf(taskInfo.userId)});
            }
        }
        return false;
    }

    private final boolean hasGameControlsSystemFeature(Context context) throws Resources.NotFoundException {
        String string = context.getResources().getString(R.string.config_gameControlsSystemFeature);
        if (string.length() == 0) {
            return false;
        }
        return context.getPackageManager().hasSystemFeature(string);
    }

    private final boolean isCategoryGame(TaskInfo taskInfo) {
        String packageName;
        ActivityInfo activityInfo = taskInfo.topActivityInfo;
        ApplicationInfo applicationInfo = activityInfo != null ? activityInfo.applicationInfo : null;
        if (applicationInfo != null) {
            return applicationInfo.category == 0;
        }
        ComponentName componentName = taskInfo.baseActivity;
        if (componentName == null || (packageName = componentName.getPackageName()) == null) {
            packageName = "unknown";
        }
        ProtoLog.w(ShellProtoLogGroup.WM_SHELL_WINDOW_DECORATION, "GameControlsHelper: Could not get ApplicationInfo for %s", new Object[]{packageName});
        return false;
    }

    public static final void onLaunchGameControls(Context context, TaskInfo taskInfo) throws Resources.NotFoundException {
        Intent intentCreateLaunchGameControlsIntent = INSTANCE.createLaunchGameControlsIntent(context, taskInfo);
        if (intentCreateLaunchGameControlsIntent == null) {
            return;
        }
        context.sendBroadcastAsUser(intentCreateLaunchGameControlsIntent, UserHandle.of(taskInfo.userId));
        ProtoLog.i(ShellProtoLogGroup.WM_SHELL_WINDOW_DECORATION, "GameControlsHelper: Sending the game controls intent %s to %s with task id %d", new Object[]{intentCreateLaunchGameControlsIntent, intentCreateLaunchGameControlsIntent.getPackage(), Integer.valueOf(intentCreateLaunchGameControlsIntent.getIntExtra("android.intent.extra.TASK_ID", -1))});
    }

    public static final boolean shouldShowGameControlsButton(Context context, TaskInfo taskInfo) {
        GameControlsHelper gameControlsHelper = INSTANCE;
        return gameControlsHelper.gameControlsButtonFlagEnabled() && gameControlsHelper.isCategoryGame(taskInfo) && gameControlsHelper.hasGameControlsSystemFeature(context) && !gameControlsHelper.hasGameControlsOptOutTag(context, taskInfo) && gameControlsHelper.canResolveGameControlsIntent(context, taskInfo);
    }
}
