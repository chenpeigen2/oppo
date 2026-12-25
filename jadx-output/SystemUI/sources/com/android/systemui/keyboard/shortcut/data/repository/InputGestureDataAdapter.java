package com.android.systemui.keyboard.shortcut.data.repository;

import android.app.role.RoleManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.hardware.input.AppLaunchData;
import android.util.Log;
import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.internal.app.ResolverActivity;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType;
import com.android.systemui.settings.UserTracker;
import com.oplus.transition.OplusAnimationController;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class InputGestureDataAdapter {
    private static final Companion Companion = new Companion();
    private static final String TAG = "InputGestureDataUtils";
    private final Context context;
    private final InputGestureMaps inputGestureMaps;
    private final UserTracker userTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public InputGestureDataAdapter(UserTracker userTracker, InputGestureMaps inputGestureMaps, Context context) {
        this.userTracker = userTracker;
        this.inputGestureMaps = inputGestureMaps;
        this.context = context;
    }

    private final Context getUserContext() {
        UserTracker userTracker = this.userTracker;
        return userTracker.createCurrentUserContext(userTracker.getUserContext());
    }

    public final Intent buildIntentFromComponentName(ComponentName componentName) throws PackageManager.NameNotFoundException {
        try {
            getUserContext().getPackageManager().getActivityInfo(componentName, 794624);
            Intent intent = new Intent("android.intent.action.MAIN");
            intent.addCategory("android.intent.category.LAUNCHER");
            intent.setComponent(componentName);
            return intent;
        } catch (PackageManager.NameNotFoundException unused) {
            Log.w(TAG, "Unable to find activity info for componentName: " + componentName);
            return null;
        }
    }

    public final Intent fetchIntentFromAppLaunchData(AppLaunchData appLaunchData) throws PackageManager.NameNotFoundException {
        if (appLaunchData instanceof AppLaunchData.CategoryData) {
            return Intent.makeMainSelectorActivity("android.intent.action.MAIN", ((AppLaunchData.CategoryData) appLaunchData).getCategory());
        }
        if (!(appLaunchData instanceof AppLaunchData.RoleData)) {
            if (appLaunchData instanceof AppLaunchData.ComponentData) {
                AppLaunchData.ComponentData componentData = (AppLaunchData.ComponentData) appLaunchData;
                String packageName = componentData.getPackageName();
                String className = componentData.getClassName();
                Intent intentBuildIntentFromComponentName = buildIntentFromComponentName(new ComponentName(packageName, className));
                if (intentBuildIntentFromComponentName != null) {
                    return intentBuildIntentFromComponentName;
                }
                Intent intentBuildIntentFromComponentName2 = buildIntentFromComponentName(new ComponentName(getUserContext().getPackageManager().canonicalToCurrentPackageNames(new String[]{packageName})[0], className));
                if (intentBuildIntentFromComponentName2 != null) {
                    return intentBuildIntentFromComponentName2;
                }
            }
            return null;
        }
        String role = ((AppLaunchData.RoleData) appLaunchData).getRole();
        PackageManager packageManager = getUserContext().getPackageManager();
        Object systemService = getUserContext().getSystemService((Class<Object>) RoleManager.class);
        systemService.getClass();
        RoleManager roleManager = (RoleManager) systemService;
        if (!roleManager.isRoleAvailable(role)) {
            ConstraintSet$$ExternalSyntheticOutline0.m("Role ", role, " is not available.", TAG);
            return null;
        }
        String defaultApplication = roleManager.getDefaultApplication(role);
        if (defaultApplication != null) {
            Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(defaultApplication);
            if (launchIntentForPackage != null) {
                return launchIntentForPackage;
            }
            MotionLayout$$ExternalSyntheticOutline0.m("No launch intent for role ", role, TAG);
            return null;
        }
        Log.w(TAG, "No default application for role " + role + ", user= " + getUserContext().getUser());
        return null;
    }

    public final Integer getKeyGestureTypeForShortcut(String str, ShortcutCategoryType shortcutCategoryType) {
        if (Intrinsics.areEqual(shortcutCategoryType, ShortcutCategoryType.AppCategories.INSTANCE)) {
            return 51;
        }
        return this.inputGestureMaps.getShortcutLabelToKeyGestureTypeMap().get(str);
    }

    public final ActivityInfo resolveSingleMatchingActivityFrom(Intent intent) {
        ActivityInfo activityInfoResolveActivityInfo = intent.resolveActivityInfo(getUserContext().getPackageManager(), OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS);
        if (activityInfoResolveActivityInfo == null || StringsKt__StringsJVMKt.equals(Reflection.getOrCreateKotlinClass(ResolverActivity.class).getQualifiedName(), activityInfoResolveActivityInfo.name, false)) {
            return null;
        }
        return activityInfoResolveActivityInfo;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:62:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0192  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.android.systemui.keyboard.shortcut.data.model.InternalGroupsSource> toInternalGroupSources(java.util.List<android.hardware.input.InputGestureData> r15) throws android.content.pm.PackageManager.NameNotFoundException {
        /*
            Method dump skipped, instructions count: 480
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.shortcut.data.repository.InputGestureDataAdapter.toInternalGroupSources(java.util.List):java.util.List");
    }
}
