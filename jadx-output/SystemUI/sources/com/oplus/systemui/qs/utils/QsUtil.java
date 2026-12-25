package com.oplus.systemui.qs.utils;

import android.app.WallpaperColors;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.OplusPackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.net.Uri;
import android.util.Pair;
import android.view.View;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.qs.OplusQuickSettingsEx;
import com.android.systemui.statusbar.policy.BatteryController;
import com.android.systemui.statusbar.policy.BatteryControllerImpl;
import com.oplus.materialsdk.uxcolor.UxWallpaperColors;
import com.oplus.materialsdk.uxcolor.color.Material3ColorManager;
import com.oplus.materialsdk.uxcolor.color.MaterialStyle;
import com.oplus.systemui.qs.widget.OplusQSMultiUserSwitch;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Result;
import kotlin.ResultKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class QsUtil {
    private static final String AUTHORITY = "com.coloros.assistantscreen.config";
    private static final String TAG = "QsUtil";
    public static final QsUtil INSTANCE = new QsUtil();
    private static ArrayList<Integer> sQsStatusBarCutOutPaddingArray = new ArrayList<>();
    private static final String PATH_SYSTEMUI_ENTER_WXPAY = "systemui_enter_wxpay";
    public static final Uri URI_SYSTEMUI_ENTER_WXPAY = Uri.withAppendedPath(Uri.parse("content://com.coloros.assistantscreen.config"), PATH_SYSTEMUI_ENTER_WXPAY);

    public static final int dp2px(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static final void getAndUnFreezePackage(String str, int i, Context context) {
        Object objM10817constructorimpl;
        Object objM10817constructorimpl2;
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isSupportAppFrozen()) {
            OplusPackageManager oplusPackageManager = new OplusPackageManager(context);
            try {
                objM10817constructorimpl = Result.m10817constructorimpl(Integer.valueOf(oplusPackageManager.getOplusFreezePackageState(str, i)));
            } catch (Throwable th) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
            if (objM10817constructorimpl instanceof Result.Failure) {
                objM10817constructorimpl = 0;
            }
            int iIntValue = ((Number) objM10817constructorimpl).intValue();
            LogUtil.i$default(LogUtil.TAG_QS, TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("getAndUnFreezePackage packageName: ", str, " packageState: ", iIntValue), null, 8);
            OplusPackageManager oplusPackageManager2 = iIntValue == 2 ? oplusPackageManager : null;
            if (oplusPackageManager2 != null) {
                try {
                    objM10817constructorimpl2 = Result.m10817constructorimpl(Integer.valueOf(oplusPackageManager2.oplusUnFreezePackage(str, i, 1, 0, context.getPackageName())));
                } catch (Throwable th2) {
                    objM10817constructorimpl2 = Result.m10817constructorimpl(ResultKt.createFailure(th2));
                }
                if (Result.m10818exceptionOrNullimpl(objM10817constructorimpl2) != null) {
                    LogUtil.w$default(LogUtil.TAG_QS, TAG, "oplusUnFreezePackage RemoteException", null, 8);
                }
                if (!(objM10817constructorimpl2 instanceof Result.Failure)) {
                    ((Number) objM10817constructorimpl2).intValue();
                    LogUtil.i$default(LogUtil.TAG_QS, TAG, "getAndUnFreezePackage unfreeze Package", null, 8);
                }
            }
        }
    }

    @Deprecated
    public static final Float getCornerRadiusForShapeDrawable(View view) {
        if (view instanceof OplusQSMultiUserSwitch) {
            return Float.valueOf(dp2px(((OplusQSMultiUserSwitch) view).getContext(), 20.0f));
        }
        return null;
    }

    public static final List<Integer> getPrimaryColor(Context context, Bitmap bitmap, List<Double> list) {
        ArrayList arrayList = new ArrayList();
        if (bitmap != null) {
            int argb = WallpaperColors.fromBitmap(bitmap).getPrimaryColor().toArgb();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                double dDoubleValue = ((Number) it.next()).doubleValue();
                int i = UxWallpaperColors.COLOR_MIDDLE_GRAY;
                Context context2 = context;
                Integer uxPn = new Material3ColorManager().getUxPn(context2, argb, true, dDoubleValue, MaterialStyle.CONTENT);
                uxPn.getClass();
                arrayList.add(uxPn);
                context = context2;
            }
        }
        return arrayList;
    }

    public static final Pair<Integer, Integer> getQsStatusBarCutoutPadding() {
        if (sQsStatusBarCutOutPaddingArray.size() != 2) {
            return null;
        }
        return new Pair<>(sQsStatusBarCutOutPaddingArray.get(0), sQsStatusBarCutOutPaddingArray.get(1));
    }

    public static final boolean isPowerSavingMode() {
        return ((OplusQuickSettingsEx) DependencyEx.sDependency.getDependency(OplusQuickSettingsEx.class)).getSuperPowerSaveRepository().getInSuperPowerSaveMode() || ((BatteryControllerImpl) ((BatteryController) DependencyEx.sDependency.getDependency(BatteryController.class))).mPowerSave;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004d A[Catch: all -> 0x0048, RemoteException -> 0x004b, TryCatch #1 {all -> 0x0048, blocks: (B:6:0x001d, B:8:0x0023, B:10:0x002e, B:12:0x0034, B:17:0x004d, B:19:0x0053, B:21:0x0059, B:29:0x0076), top: B:36:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0089  */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void openWeChatPay(android.content.Context r10) throws java.lang.Throwable {
        /*
            java.lang.String r1 = "Statusbar"
            java.lang.String r0 = "systemui cursor:"
            java.lang.String r2 = "systemui state:"
            r3 = 0
            android.content.ContentResolver r4 = r10.getContentResolver()     // Catch: java.lang.Throwable -> L72 android.os.RemoteException -> L74
            android.net.Uri r5 = com.oplus.systemui.qs.utils.QsUtil.URI_SYSTEMUI_ENTER_WXPAY     // Catch: java.lang.Throwable -> L72 android.os.RemoteException -> L74
            r8 = 0
            r9 = 0
            r6 = 0
            r7 = 0
            android.database.Cursor r10 = r4.query(r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L72 android.os.RemoteException -> L74
            java.lang.String r4 = "SystemUi--Statusbar"
            java.lang.String r5 = "QsUtil-->"
            if (r10 == 0) goto L4d
            boolean r6 = r10.moveToFirst()     // Catch: java.lang.Throwable -> L48 android.os.RemoteException -> L4b
            if (r6 == 0) goto L4d
            r0 = 0
            int r0 = r10.getInt(r0)     // Catch: java.lang.Throwable -> L48 android.os.RemoteException -> L4b
            boolean r6 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()     // Catch: java.lang.Throwable -> L48 android.os.RemoteException -> L4b
            if (r6 == 0) goto L6c
            boolean r6 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r1)     // Catch: java.lang.Throwable -> L48 android.os.RemoteException -> L4b
            if (r6 == 0) goto L6c
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L48 android.os.RemoteException -> L4b
            r6.<init>(r2)     // Catch: java.lang.Throwable -> L48 android.os.RemoteException -> L4b
            r6.append(r0)     // Catch: java.lang.Throwable -> L48 android.os.RemoteException -> L4b
            java.lang.String r0 = r6.toString()     // Catch: java.lang.Throwable -> L48 android.os.RemoteException -> L4b
            java.lang.String r0 = r5.concat(r0)     // Catch: java.lang.Throwable -> L48 android.os.RemoteException -> L4b
            android.util.Log.d(r4, r0)     // Catch: java.lang.Throwable -> L48 android.os.RemoteException -> L4b
            goto L6c
        L48:
            r0 = move-exception
            r3 = r10
            goto L87
        L4b:
            r0 = move-exception
            goto L76
        L4d:
            boolean r2 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()     // Catch: java.lang.Throwable -> L48 android.os.RemoteException -> L4b
            if (r2 == 0) goto L6c
            boolean r2 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r1)     // Catch: java.lang.Throwable -> L48 android.os.RemoteException -> L4b
            if (r2 == 0) goto L6c
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L48 android.os.RemoteException -> L4b
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L48 android.os.RemoteException -> L4b
            r2.append(r10)     // Catch: java.lang.Throwable -> L48 android.os.RemoteException -> L4b
            java.lang.String r0 = r2.toString()     // Catch: java.lang.Throwable -> L48 android.os.RemoteException -> L4b
            java.lang.String r0 = r5.concat(r0)     // Catch: java.lang.Throwable -> L48 android.os.RemoteException -> L4b
            android.util.Log.d(r4, r0)     // Catch: java.lang.Throwable -> L48 android.os.RemoteException -> L4b
        L6c:
            if (r10 == 0) goto L86
            r10.close()
            return
        L72:
            r0 = move-exception
            goto L87
        L74:
            r0 = move-exception
            r10 = r3
        L76:
            java.lang.String r2 = "QsUtil"
            java.lang.String r0 = r0.getMessage()     // Catch: java.lang.Throwable -> L48
            r4 = 8
            com.oplusos.systemui.common.util.LogUtil.w$default(r1, r2, r0, r3, r4)     // Catch: java.lang.Throwable -> L48
            if (r10 == 0) goto L86
            r10.close()
        L86:
            return
        L87:
            if (r3 == 0) goto L8c
            r3.close()
        L8c:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.utils.QsUtil.openWeChatPay(android.content.Context):void");
    }

    public static final Intent resolveIntent(Context context, Intent intent) {
        ResolveInfo resolveInfoResolveActivity = context.getPackageManager().resolveActivity(intent, 0);
        if (resolveInfoResolveActivity == null) {
            return null;
        }
        Intent intent2 = new Intent(intent.getAction());
        ActivityInfo activityInfo = resolveInfoResolveActivity.activityInfo;
        return intent2.setClassName(activityInfo.packageName, activityInfo.name);
    }

    public static final void setQsStatusBarCutOutPadding(int i, int i2) {
        if (sQsStatusBarCutOutPaddingArray.size() != 2) {
            sQsStatusBarCutOutPaddingArray.clear();
            sQsStatusBarCutOutPaddingArray.add(Integer.valueOf(i));
            sQsStatusBarCutOutPaddingArray.add(Integer.valueOf(i2));
        }
    }
}
