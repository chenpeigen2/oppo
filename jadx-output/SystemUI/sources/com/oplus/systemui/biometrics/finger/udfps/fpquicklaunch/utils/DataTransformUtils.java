package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.OplusPackageManager;
import android.content.pm.ShortcutInfo;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import android.util.Slog;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.ItemInfo;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.FpQLHelper;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.keyguard.fpquicklaunch.setting.quickfunction.QuickFunctionManager;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class DataTransformUtils {
    public static final DataTransformUtils INSTANCE = new DataTransformUtils();
    public static final String KEY_ORIGINAL_QUICK_LAUNCH = "op_quick_launch_apps";
    public static final String TAG = "DataTransformUtils";
    private static OplusPackageManager sPackageManager;

    public static final String getAllQuickLaunchStrings(Context context) {
        String stringForUser = Settings.Secure.getStringForUser(context.getContentResolver(), KEY_ORIGINAL_QUICK_LAUNCH, -2);
        if (TextUtils.isEmpty(stringForUser)) {
            stringForUser = "";
        }
        stringForUser.getClass();
        return stringForUser;
    }

    private final OplusPackageManager getOplusPackageManager() {
        if (sPackageManager == null) {
            sPackageManager = new OplusPackageManager();
        }
        return sPackageManager;
    }

    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v34 */
    public final ArrayList<ItemInfo> parseAllQuickLaunchStrings(Context context) {
        boolean z;
        int i;
        Integer num;
        String id;
        String className;
        boolean z2;
        Object objInvoke;
        ArrayList<ItemInfo> arrayList = new ArrayList<>();
        String allQuickLaunchStrings = getAllQuickLaunchStrings(context);
        StringBuilder sb = new StringBuilder(getAllQuickLaunchStrings(context));
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("parseAllQuickLaunchStrings allQuickLaunch=", allQuickLaunchStrings, "DataTransformUtils-->", "SystemUi--Keyguard");
        }
        if (!TextUtils.isEmpty(allQuickLaunchStrings)) {
            int i2 = 0;
            int i3 = 6;
            String[] strArr = (String[]) StringsKt__StringsKt.split$default(allQuickLaunchStrings, new String[]{","}, 0, 6).toArray(new String[0]);
            int length = strArr.length;
            int i4 = 0;
            int i5 = 0;
            while (i4 < length) {
                if (StringsKt__StringsJVMKt.startsWith(strArr[i4], "OpenApp:", i2)) {
                    String[] strArr2 = (String[]) StringsKt__StringsKt.split$default(strArr[i4], new String[]{";"}, i2, i3).toArray(new String[i2]);
                    String str = strArr2[i2];
                    String strSubstring = str.substring(StringsKt__StringsKt.indexOf$default((CharSequence) str, UserA11yQsShortcutsRepository.SETTING_SEPARATOR, i2, (boolean) i2, i3) + 1);
                    try {
                        Class[] clsArr = new Class[2];
                        clsArr[i2] = Boolean.TYPE;
                        clsArr[1] = String.class;
                        objInvoke = OplusPackageManager.class.getMethod("getMigMappingPkgName", clsArr).invoke(getOplusPackageManager(), Boolean.FALSE, strSubstring);
                    } catch (Exception e) {
                        Slog.e(TAG, "getMigMappingPkgNameTemp Error! e : " + e.getMessage());
                    }
                    String str2 = objInvoke instanceof String ? (String) objInvoke : null;
                    FpQLHelper.Companion companion = FpQLHelper.Companion;
                    if (!companion.getInstance(context).isAppUnavailable(strSubstring, i2, i2)) {
                        z2 = i2;
                    } else if (TextUtils.isEmpty(str2) || companion.getInstance(context).isAppUnavailable(str2, i2, i2)) {
                        int iIndexOf = sb.indexOf(strArr[i4]);
                        sb.delete(iIndexOf, strArr[i4].length() + iIndexOf + 1);
                        z = i2;
                        i = 6;
                        i4++;
                        i2 = z;
                        i3 = i;
                    } else {
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                            Log.d("SystemUi--Keyguard", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("packageChanged ", strSubstring, " to ", str2, "DataTransformUtils-->"));
                        }
                        z2 = true;
                    }
                    Integer numValueOf = Integer.valueOf(strArr2[1]);
                    ItemInfo itemInfo = new ItemInfo(1, i5);
                    if (z2) {
                        strSubstring = str2;
                    }
                    itemInfo.setPackageName(strSubstring);
                    itemInfo.setUserId((numValueOf != null && numValueOf.intValue() == 99910090) ? 999 : 0);
                    arrayList.add(itemInfo);
                    z = false;
                    i = 6;
                } else {
                    if (StringsKt__StringsJVMKt.startsWith(strArr[i4], "OpenShortcut:", false)) {
                        String[] strArr3 = (String[]) StringsKt__StringsKt.split$default(strArr[i4], new String[]{";"}, 0, 6).toArray(new String[0]);
                        String str3 = strArr3[0];
                        String strSubstring2 = str3.substring(StringsKt__StringsKt.indexOf$default((CharSequence) str3, UserA11yQsShortcutsRepository.SETTING_SEPARATOR, 0, false, 6) + 1);
                        FpQLHelper.Companion companion2 = FpQLHelper.Companion;
                        if (companion2.getInstance(context).isAppUnavailable(strSubstring2, false, 0)) {
                            int iIndexOf2 = sb.indexOf(strArr[i4]);
                            sb.delete(iIndexOf2, strArr[i4].length() + iIndexOf2 + 1);
                            z = false;
                            i = 6;
                        } else {
                            String str4 = strArr3[1];
                            Integer numValueOf2 = Integer.valueOf(strArr3[2]);
                            ItemInfo itemInfo2 = new ItemInfo(2, i5);
                            List<ShortcutInfo> listQueryForShortcutSettings = companion2.getInstance(context).queryForShortcutSettings(strSubstring2);
                            if (listQueryForShortcutSettings != null) {
                                for (ShortcutInfo shortcutInfo : listQueryForShortcutSettings) {
                                    if (shortcutInfo != null) {
                                        num = numValueOf2;
                                        id = shortcutInfo.getId();
                                    } else {
                                        num = numValueOf2;
                                        id = null;
                                    }
                                    if (Intrinsics.areEqual(id, str4)) {
                                        ComponentName activity = shortcutInfo.getActivity();
                                        if (activity == null || (className = activity.getClassName()) == null) {
                                            className = "";
                                        }
                                        itemInfo2.setClassName(className);
                                    }
                                    numValueOf2 = num;
                                }
                            }
                            Integer num2 = numValueOf2;
                            itemInfo2.setPackageName(strSubstring2);
                            itemInfo2.setShortcutId(str4);
                            itemInfo2.setUserId((num2 != null && num2.intValue() == 99910090) ? 999 : 0);
                            arrayList.add(itemInfo2);
                            z = false;
                            i = 6;
                        }
                    } else if (StringsKt__StringsJVMKt.startsWith(strArr[i4], "OpenQuickPay:", false)) {
                        String[] strArr4 = (String[]) StringsKt__StringsKt.split$default(strArr[i4], new String[]{";"}, 0, 6).toArray(new String[0]);
                        String str5 = strArr4[0];
                        if (FpQLHelper.Companion.getInstance(context).isAppUnavailable(str5.substring(StringsKt__StringsKt.indexOf$default((CharSequence) str5, UserA11yQsShortcutsRepository.SETTING_SEPARATOR, 0, false, 6) + 1), false, 0)) {
                            int iIndexOf3 = sb.indexOf(strArr[i4]);
                            sb.delete(iIndexOf3, strArr[i4].length() + iIndexOf3 + 1);
                        } else {
                            Integer numValueOf3 = Integer.valueOf(strArr4[1]);
                            QuickFunctionManager quickFunctionManager = QuickFunctionManager.INSTANCE;
                            numValueOf3.getClass();
                            ItemInfo itemInfoOfQuickFunction = quickFunctionManager.getItemInfoOfQuickFunction(context, numValueOf3.intValue());
                            if (itemInfoOfQuickFunction != null) {
                                itemInfoOfQuickFunction.setPreviewPosition(i5);
                                arrayList.add(itemInfoOfQuickFunction);
                                z = false;
                                i = 6;
                            }
                        }
                        z = false;
                        i = 6;
                    } else {
                        z = false;
                        if (StringsKt__StringsJVMKt.startsWith(strArr[i4], "OpenWxMiniProgram:", false)) {
                            i = 6;
                            String str6 = ((String[]) StringsKt__StringsKt.split$default(strArr[i4], new String[]{";"}, 0, 6).toArray(new String[0]))[0];
                            if (FpQLHelper.Companion.getInstance(context).isAppUnavailable(str6.substring(StringsKt__StringsKt.indexOf$default((CharSequence) str6, UserA11yQsShortcutsRepository.SETTING_SEPARATOR, 0, false, 6) + 1), false, 0)) {
                                int iIndexOf4 = sb.indexOf(strArr[i4]);
                                sb.delete(iIndexOf4, strArr[i4].length() + iIndexOf4 + 1);
                            } else {
                                ItemInfo trafficQuickFunctionItem = QuickFunctionManager.INSTANCE.getTrafficQuickFunctionItem(context);
                                if (trafficQuickFunctionItem != null) {
                                    trafficQuickFunctionItem.setPreviewPosition(i5);
                                    arrayList.add(trafficQuickFunctionItem);
                                }
                            }
                        } else {
                            i = 6;
                        }
                    }
                    i4++;
                    i2 = z;
                    i3 = i;
                }
                i5++;
                i4++;
                i2 = z;
                i3 = i;
            }
        }
        return arrayList;
    }
}
