package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.helper;

import android.app.ActivityOptions;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.LauncherApps;
import android.os.UserHandle;
import android.text.TextUtils;
import android.util.Log;
import com.android.systemui.R;
import com.oplus.base.ocrscanner.oseesdk.OseeSdk;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.QuickLaunchStatistic;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.QuickLaunchData;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.QuickLaunchItem;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.activity.FpQLSelectAppActivity;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.activity.FpQLSettingsActivity;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.quickfunction.BreenoScanObjectFunction;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.quickfunction.ScanDocumentFunction;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.FpQLHelper;
import com.oplus.systemui.qs.base.util.SeparateQSStatisicUtil;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.keyguard.fpquicklaunch.setting.quickfunction.QuickFunctionManager;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ActivityStartedHelper {
    public static final ActivityStartedHelper INSTANCE = new ActivityStartedHelper();
    private static final String TAG = "ActivityStartedHelper";

    public static void startActivityDirectly(Context context, int i, Intent intent) {
        if (intent == null) {
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "ActivityStartedHelper-->".concat("startActivityDirectly action=" + intent.getAction() + ", userId=" + i));
        }
        try {
            context.startActivityAsUser(intent, intent.getExtras(), new UserHandle(i));
        } catch (ActivityNotFoundException e) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "ActivityStartedHelper-->".concat("startActivityDirectly , ActivityNotFoundException :" + e));
            }
        } catch (Exception e2) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "ActivityStartedHelper-->".concat("startActivityDirectly , Exception :" + e2));
            }
        }
    }

    public final void startActivity(Context context, LauncherApps launcherApps, int i, QuickLaunchItem quickLaunchItem) {
        String packageNameHash;
        String str;
        List listSplit$default;
        if (quickLaunchItem == null) {
            return;
        }
        if (quickLaunchItem.getType() == 1 && Intrinsics.areEqual(quickLaunchItem.getPackageName(), "com.heytap.speechassist") && Intrinsics.areEqual(quickLaunchItem.getClassName(), QuickLaunchData.BREENO_CLASS_NAME)) {
            startBreenoService(context, 196608);
        } else if (quickLaunchItem.getType() == 2) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "ActivityStartedHelper-->startShortcut");
            }
            try {
                if (!TextUtils.isEmpty(quickLaunchItem.getPackageName()) && !TextUtils.isEmpty(quickLaunchItem.getClassName()) && !TextUtils.isEmpty(quickLaunchItem.getShortcutId())) {
                    Intent intent = new Intent();
                    String packageName = quickLaunchItem.getPackageName();
                    packageName.getClass();
                    String className = quickLaunchItem.getClassName();
                    className.getClass();
                    intent.setComponent(new ComponentName(packageName, className));
                    String packageName2 = quickLaunchItem.getPackageName();
                    packageName2.getClass();
                    String shortcutId = quickLaunchItem.getShortcutId();
                    shortcutId.getClass();
                    launcherApps.startShortcut(packageName2, shortcutId, intent.getSourceBounds(), null, UserHandle.of(quickLaunchItem.getUserId()));
                }
            } catch (Exception e) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    String string = e.getLocalizedMessage().toString();
                    if (string == null) {
                        string = "";
                    }
                    Log.d("SystemUi--Keyguard", "ActivityStartedHelper-->".concat(string));
                }
            }
        } else if (quickLaunchItem.getType() == 4) {
            QuickFunctionManager.INSTANCE.startTrafficQuickFunction(context);
        } else if (quickLaunchItem.getType() == 3 && Intrinsics.areEqual(quickLaunchItem.getPackageName(), "com.coloros.ocrscanner") && (Intrinsics.areEqual(quickLaunchItem.getClassName(), BreenoScanObjectFunction.QUICK_FUNCTION_FAKE_CLASSNAME_SCAN_OBJECT) || Intrinsics.areEqual(quickLaunchItem.getClassName(), ScanDocumentFunction.QUICK_FUNCTION_FAKE_CLASSNAME_SCAN_DOCUMENT))) {
            Intent intentByQuickLaunchItem = FpQLHelper.Companion.getInstance(context).getIntentByQuickLaunchItem(quickLaunchItem.getType(), quickLaunchItem.getPackageName(), quickLaunchItem.getClassName());
            if (intentByQuickLaunchItem != null) {
                INSTANCE.getClass();
                if (quickLaunchItem.isClone || quickLaunchItem.getUserId() != UserHandle.myUserId()) {
                    Pair<Intent, Integer> appIntent = OseeSdk.getAppIntent(context, intentByQuickLaunchItem);
                    Intent intent2 = (Intent) appIntent.component1();
                    int iIntValue = ((Number) appIntent.component2()).intValue();
                    if (iIntValue == 3001 || iIntValue == 3002) {
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                            Log.d("SystemUi--Keyguard", "ActivityStartedHelper-->".concat("startOcrScannerActivity intent=" + intentByQuickLaunchItem + ", userId=" + quickLaunchItem.getUserId()));
                        }
                        startActivityDirectly(context, quickLaunchItem.getUserId(), intent2);
                    } else {
                        KgdLogUtil.w(TAG, "startOcrScannerActivity failed, userId=" + quickLaunchItem.getUserId() + ", status=" + iIntValue);
                    }
                } else {
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                        Log.d("SystemUi--Keyguard", "ActivityStartedHelper-->".concat("startOcrScannerActivity intent=" + intentByQuickLaunchItem));
                    }
                    OseeSdk.startScannerActivity$default(context, intentByQuickLaunchItem, null, 4, null);
                }
            }
        } else {
            startActivityDirectly(context, quickLaunchItem.getUserId(), FpQLHelper.Companion.getInstance(context).getIntentByQuickLaunchItem(quickLaunchItem.getType(), quickLaunchItem.getPackageName(), quickLaunchItem.getClassName()));
        }
        String strValueOf = String.valueOf(i);
        String packageName3 = quickLaunchItem.getPackageName();
        if (packageName3 == null || (packageNameHash = SeparateQSStatisicUtil.getPackageNameHash(packageName3)) == null) {
            packageNameHash = "";
        }
        String className2 = quickLaunchItem.getClassName();
        if (className2 == null || (listSplit$default = StringsKt__StringsKt.split$default(className2, new String[]{"."}, 0, 6)) == null || (str = (String) CollectionsKt___CollectionsKt.lastOrNull(listSplit$default)) == null) {
            str = "";
        }
        String shortcutId2 = quickLaunchItem.getShortcutId();
        if (shortcutId2 == null) {
            shortcutId2 = "";
        }
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt__CollectionsKt.listOfNotNull((Object[]) new String[]{packageNameHash, str, shortcutId2}), "/", null, null, null, 62);
        String str2 = strJoinToString$default.length() > 0 ? strJoinToString$default : null;
        QuickLaunchStatistic.collectDataOfStartedAppInfo(context, strValueOf, str2 != null ? str2 : "");
    }

    public final void startBreenoService(Context context, int i) {
        try {
            Intent intent = new Intent("heytap.intent.action.ACTIVATE_SPEECH_ASSIST");
            intent.setComponent(new ComponentName("com.heytap.speechassist", QuickLaunchData.BREENO_SERVICE_NAME));
            intent.putExtra("caller_package", context.getPackageName());
            intent.putExtra("start_type", i);
            context.startForegroundServiceAsUser(intent, UserHandle.CURRENT);
        } catch (Exception e) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "ActivityStartedHelper-->".concat("startBreenoService, Exception :" + e));
            }
        }
    }

    public final void startFpQLEditActivity(Context context, int i, boolean z) {
        Intent intent = z ? new Intent(context, (Class<?>) FpQLSelectAppActivity.class) : new Intent(context, (Class<?>) FpQLSettingsActivity.class);
        try {
            if (z) {
                context.startActivityAsUser(intent, ActivityOptions.makeCustomAnimation(context, R.anim.fp_ql_push_up_enter, R.anim.fp_ql_zoom_fade_exit).toBundle(), UserHandle.CURRENT);
            } else {
                context.startActivityAsUser(intent, UserHandle.CURRENT);
            }
            ComponentName component = intent.getComponent();
            String packageName = component != null ? component.getPackageName() : null;
            ComponentName component2 = intent.getComponent();
            QuickLaunchStatistic.collectDataOfStartedAppInfo(context, String.valueOf(i), packageName + "/" + (component2 != null ? component2.getClassName() : null));
        } catch (ActivityNotFoundException e) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "ActivityStartedHelper-->".concat("startFpQLEditActivity , ActivityNotFoundException :" + e));
            }
        } catch (Exception e2) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "ActivityStartedHelper-->".concat("startFpQLEditActivity , Exception :" + e2));
            }
        }
    }
}
