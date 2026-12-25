package com.android.systemui.biometrics;

import android.app.ActivityManager;
import android.app.ActivityTaskManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.UserInfo;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Insets;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.hardware.biometrics.PromptInfo;
import android.hardware.biometrics.SensorPropertiesInternal;
import android.os.UserManager;
import android.util.Log;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import com.android.internal.widget.LockPatternUtils;
import com.android.systemui.biometrics.shared.model.PromptKind;
import com.android.systemui.utils.windowmanager.WindowManagerUtils;
import com.oplus.compatui.FantasyWindowDBConstants;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class Utils {
    public static final Utils INSTANCE = new Utils();
    private static final String TAG = "SysUIBiometricUtils";

    public static final float dpToPixels(Context context, float f) {
        return (context.getResources().getDisplayMetrics().densityDpi / 160.0f) * f;
    }

    public static final String ellipsize(String str, int i) {
        return str.length() <= i ? str : StringsKt__StringsKt.replaceRange(str, i, str.length(), "...").toString();
    }

    public static final <T extends SensorPropertiesInternal> T findFirstSensorProperties(List<? extends T> list, int[] iArr) {
        Object obj = null;
        if (list == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (ArraysKt___ArraysKt.contains(iArr, ((SensorPropertiesInternal) next).sensorId)) {
                obj = next;
                break;
            }
        }
        return (T) obj;
    }

    public static final PromptKind getCredentialType(LockPatternUtils lockPatternUtils, int i) {
        int credentialTypeForUser = lockPatternUtils.getCredentialTypeForUser(i);
        return credentialTypeForUser != 1 ? credentialTypeForUser != 3 ? credentialTypeForUser != 4 ? PromptKind.Password.INSTANCE : PromptKind.Password.INSTANCE : PromptKind.Pin.INSTANCE : PromptKind.Pattern.INSTANCE;
    }

    public static final Insets getInsetsOf(Context context, int i) {
        return WindowManagerUtils.getWindowManager(context).getMaximumWindowMetrics().getWindowInsets().getInsets(i);
    }

    public static final Insets getNavbarInsets(Context context) {
        return getInsetsOf(context, WindowInsets.Type.navigationBars());
    }

    public static final boolean isBiometricAllowed(PromptInfo promptInfo) {
        return (promptInfo.getAuthenticators() & 255) != 0;
    }

    public static final boolean isDeviceCredentialAllowed(PromptInfo promptInfo) {
        return (promptInfo.getAuthenticators() & 32768) != 0;
    }

    public static final boolean isIdentityCheck(PromptInfo promptInfo) {
        return promptInfo.isIdentityCheckActive();
    }

    public static final boolean isManagedProfile(Context context, int i) {
        UserManager userManager = (UserManager) context.getSystemService(UserManager.class);
        if (userManager != null) {
            return userManager.isManagedProfile(i);
        }
        return false;
    }

    public static final boolean isSettings(Context context, String str) {
        return context.checkCallingOrSelfPermission("android.permission.USE_BIOMETRIC_INTERNAL") == 0 && FantasyWindowDBConstants.PACKAGE_NAME_SETTINGS.equals(str);
    }

    public static final boolean isSupervisingProfile(Context context, int i) {
        UserInfo userInfo;
        UserManager userManager = (UserManager) context.getSystemService(UserManager.class);
        return Intrinsics.areEqual((userManager == null || (userInfo = userManager.getUserInfo(i)) == null) ? null : userInfo.userType, "android.os.usertype.profile.SUPERVISING");
    }

    public static final boolean isSystem(Context context, String str) {
        return context.checkCallingOrSelfPermission("android.permission.USE_BIOMETRIC_INTERNAL") == 0 && "android".equals(str);
    }

    public static final boolean isSystemAppOrInBackground(ActivityTaskManager activityTaskManager, Context context, String str, String str2) {
        List<ActivityManager.RunningTaskInfo> tasks = activityTaskManager.getTasks(Integer.MAX_VALUE);
        if (tasks == null || tasks.isEmpty()) {
            Log.w(TAG, "No running tasks reported");
            return false;
        }
        ComponentName componentName = ((ActivityManager.RunningTaskInfo) tasks.get(0)).topActivity;
        boolean zIsSystem = isSystem(context, str);
        componentName.getClass();
        boolean zAreEqual = Intrinsics.areEqual(componentName.getPackageName(), str);
        boolean z = str2 != null && isSettings(context, str);
        if (!INSTANCE.isClientInBackgroundOrNotVisible(zIsSystem, true, zAreEqual, z, str2, componentName.getClassName(), true)) {
            return false;
        }
        for (ActivityManager.RunningTaskInfo runningTaskInfo : tasks) {
            ComponentName componentName2 = runningTaskInfo.topActivity;
            componentName2.getClass();
            String packageName = componentName2.getPackageName();
            ComponentName componentName3 = runningTaskInfo.topActivity;
            componentName3.getClass();
            if (!INSTANCE.isClientInBackgroundOrNotVisible(false, runningTaskInfo.isVisible, Intrinsics.areEqual(packageName, str), z, str2, componentName3.getClassName(), false)) {
                return false;
            }
        }
        return true;
    }

    public static final void notifyAccessibilityContentChanged(AccessibilityManager accessibilityManager, ViewGroup viewGroup) {
        if (accessibilityManager.isEnabled()) {
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
            accessibilityEventObtain.setEventType(2048);
            accessibilityEventObtain.setContentChangeTypes(1);
            viewGroup.sendAccessibilityEventUnchecked(accessibilityEventObtain);
            viewGroup.notifySubtreeAccessibilityStateChanged(viewGroup, viewGroup, 1);
        }
    }

    public static final Bitmap toBitmap(Drawable drawable) {
        Bitmap bitmapCreateBitmap;
        if (drawable == null) {
            return null;
        }
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        if (drawable.getIntrinsicWidth() <= 0 || drawable.getIntrinsicHeight() <= 0) {
            bitmapCreateBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap.getClass();
        } else {
            bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap.getClass();
        }
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    public final boolean isClientInBackgroundOrNotVisible(boolean z, boolean z2, boolean z3, boolean z4, String str, String str2, boolean z5) {
        if (z2) {
            if (z || z3) {
                if (z4) {
                    return (z5 && Intrinsics.areEqual(str, str2)) ? false : true;
                }
                return false;
            }
            if (z5 && z4 && Intrinsics.areEqual(str, str2)) {
                return false;
            }
        }
        return true;
    }
}
