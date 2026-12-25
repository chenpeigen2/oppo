package com.oplus.base.ocrscanner.oseesdk;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.appcompat.app.AlertDialog;
import com.android.compose.nestedscroll.PriorityNestedScrollConnection$$ExternalSyntheticOutline0;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.dialog.COUIRotatingDialogBuilder;
import com.oplus.base.ocrscanner.oseesdk.api.JumpStatus;
import com.oplus.base.ocrscanner.oseesdk.uninstall.RemovableAppServiceSystemVersionT;
import com.oplus.base.ocrscanner.oseesdk.utils.ApplicationUtil;
import com.oplus.base.ocrscanner.oseesdk.utils.BusinessEntranceUtils;
import com.oplus.base.ocrscanner.oseesdk.utils.Constants;
import com.oplus.base.ocrscanner.oseesdk.utils.LogHelper;
import com.oplus.base.ocrscanner.oseesdk.utils.PkgUtils;
import java.lang.invoke.VarHandle;
import kotlin.Pair;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class OseeSdkHandler {
    private static final long INSTALL_DELAY_MS = 100;
    public static final OseeSdkHandler INSTANCE = new OseeSdkHandler();
    private static final String TAG = "OseeSdkHandler_";

    private OseeSdkHandler() {
    }

    public static final Pair<Intent, Integer> getAppIntent(Context context, Intent intent) throws PackageManager.NameNotFoundException {
        LogHelper logHelper = LogHelper.INSTANCE;
        LogHelper.d$default(logHelper, TAG, "[getAppIntent]", null, 4, null);
        int iIsScannerSupport = isScannerSupport(context);
        if (intent == null) {
            intent = new Intent();
        }
        switch (iIsScannerSupport) {
            case 1001:
            case 1003:
                intent.setPackage("com.coloros.ocrscanner");
                return new Pair<>(intent, Integer.valueOf(JumpStatus.JUMP_TO_SCANNER));
            case 1002:
                intent.setPackage(Constants.OSEE_BASE_PACKAGE_NAME);
                intent.setAction(Constants.ACTION_OSEE_BASE);
                return new Pair<>(intent, Integer.valueOf(JumpStatus.JUMP_TO_SCANNER_BASE));
            default:
                logHelper.d(TAG, "startScannerActivity", "startScannerActivity else " + iIsScannerSupport);
                return new Pair<>(null, 3000);
        }
    }

    public static final boolean getMetaDataBoolean(Context context, String str) {
        LogHelper.i$default(LogHelper.INSTANCE, TAG, FileProvider$$ExternalSyntheticOutline0.m("getMetaDataBoolean: ", str), null, 4, null);
        return PkgUtils.isScannerFullInstalled(context) ? ApplicationUtil.getMetaDataBoolean$default(context, "com.coloros.ocrscanner", str, false, 8, null) : BusinessEntranceUtils.getMetaBoolean$default(context, str, false, 4, null);
    }

    public static final int getMetaDataInt(Context context, String str) {
        LogHelper.i$default(LogHelper.INSTANCE, TAG, FileProvider$$ExternalSyntheticOutline0.m("getMetaDataInt: ", str), null, 4, null);
        return PkgUtils.isScannerFullInstalled(context) ? ApplicationUtil.getMetaDataInt$default(context, "com.coloros.ocrscanner", str, 0, 8, null) : BusinessEntranceUtils.getMetaDataInt$default(context, str, 0, 4, null);
    }

    public static final boolean hasAction(Context context, String str) {
        LogHelper.i$default(LogHelper.INSTANCE, TAG, FileProvider$$ExternalSyntheticOutline0.m("hasAction: ", str), null, 4, null);
        return PkgUtils.isScannerFullInstalled(context) ? ApplicationUtil.hasAction(context, "com.coloros.ocrscanner", str) : BusinessEntranceUtils.hasAction(context, str);
    }

    public static final boolean hasMetaData(Context context, String str) {
        LogHelper.i$default(LogHelper.INSTANCE, TAG, FileProvider$$ExternalSyntheticOutline0.m("hasMetaData: ", str), null, 4, null);
        return PkgUtils.isScannerFullInstalled(context) ? ApplicationUtil.hasMetaData(context, "com.coloros.ocrscanner", str) : BusinessEntranceUtils.hasMetaData(context, str);
    }

    public static final int isScannerSupport(Context context) throws PackageManager.NameNotFoundException {
        boolean zIsAppInstalled = PkgUtils.isAppInstalled(context, Constants.OSEE_BASE_PACKAGE_NAME);
        boolean zIsScannerFullInstalled = PkgUtils.isScannerFullInstalled(context);
        LogHelper.INSTANCE.d(TAG, "queryScannerStatus", PriorityNestedScrollConnection$$ExternalSyntheticOutline0.m("isOseeBaseInstalled = ", ", isOseeFullInstalled = ", zIsAppInstalled, zIsScannerFullInstalled));
        return !zIsAppInstalled ? !zIsScannerFullInstalled ? 1000 : 1001 : !zIsScannerFullInstalled ? 1002 : 1003;
    }

    public static final void showInstallDialog(Activity activity) {
        ApplicationHolder.INSTANCE.setApp(activity.getApplication());
        RemovableAppServiceSystemVersionT.INSTANCE.binderService();
        Handler handler = new Handler(Looper.getMainLooper());
        OseeSdkHandler$$ExternalSyntheticLambda3 oseeSdkHandler$$ExternalSyntheticLambda3 = new OseeSdkHandler$$ExternalSyntheticLambda3();
        oseeSdkHandler$$ExternalSyntheticLambda3.f$0 = activity;
        VarHandle.storeStoreFence();
        handler.postDelayed(oseeSdkHandler$$ExternalSyntheticLambda3, 100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showInstallDialog$lambda$12(Activity activity) {
        if (RemovableAppServiceSystemVersionT.INSTANCE.isConnected()) {
            String string = activity.getString(R.string.app_name_base_v2);
            COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(activity);
            cOUIAlertDialogBuilder.setTitle((CharSequence) activity.getString(R.string.osee_basic_install_title, string));
            cOUIAlertDialogBuilder.setMessage((CharSequence) activity.getString(R.string.osee_basic_install_message, string));
            String string2 = activity.getString(R.string.osee_basic_install_conform);
            OseeSdkHandler$$ExternalSyntheticLambda0 oseeSdkHandler$$ExternalSyntheticLambda0 = new OseeSdkHandler$$ExternalSyntheticLambda0();
            oseeSdkHandler$$ExternalSyntheticLambda0.f$0 = cOUIAlertDialogBuilder;
            oseeSdkHandler$$ExternalSyntheticLambda0.f$1 = activity;
            oseeSdkHandler$$ExternalSyntheticLambda0.f$2 = string;
            VarHandle.storeStoreFence();
            cOUIAlertDialogBuilder.m8902setPositiveButton((CharSequence) string2, (DialogInterface.OnClickListener) oseeSdkHandler$$ExternalSyntheticLambda0);
            cOUIAlertDialogBuilder.m8898setNegativeButton((CharSequence) activity.getString(R.string.osee_basic_install_cancel), (DialogInterface.OnClickListener) new OseeSdkHandler$$ExternalSyntheticLambda1());
            cOUIAlertDialogBuilder.setCancelable(false);
            cOUIAlertDialogBuilder.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showInstallDialog$lambda$12$lambda$11$lambda$10$lambda$8(COUIAlertDialogBuilder cOUIAlertDialogBuilder, Activity activity, String str, DialogInterface dialogInterface, int i) {
        AlertDialog alertDialogShowInstallingDialog = showInstallingDialog(cOUIAlertDialogBuilder.getContext());
        LogHelper.d$default(LogHelper.INSTANCE, TAG, "installingDialog=" + alertDialogShowInstallingDialog, null, 4, null);
        Handler handler = new Handler(Looper.getMainLooper());
        OseeSdkHandler$$ExternalSyntheticLambda2 oseeSdkHandler$$ExternalSyntheticLambda2 = new OseeSdkHandler$$ExternalSyntheticLambda2();
        oseeSdkHandler$$ExternalSyntheticLambda2.f$0 = alertDialogShowInstallingDialog;
        oseeSdkHandler$$ExternalSyntheticLambda2.f$1 = activity;
        oseeSdkHandler$$ExternalSyntheticLambda2.f$2 = str;
        VarHandle.storeStoreFence();
        handler.post(oseeSdkHandler$$ExternalSyntheticLambda2);
        dialogInterface.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showInstallDialog$lambda$12$lambda$11$lambda$10$lambda$8$lambda$7(AlertDialog alertDialog, Activity activity, String str) {
        RemovableAppServiceSystemVersionT.INSTANCE.restoreApp("com.coloros.ocrscanner", new OseeSdkHandler$showInstallDialog$1$1$1$1$1$1(alertDialog, activity, str));
    }

    private static final AlertDialog showInstallingDialog(Context context) {
        if (context == null) {
            return null;
        }
        LogHelper.d$default(LogHelper.INSTANCE, TAG, "[showInstallingDialog] builder", null, 4, null);
        AlertDialog alertDialogShow = new COUIRotatingDialogBuilder(context, context.getString(R.string.osee_basic_installing_tip)).show();
        alertDialogShow.setCanceledOnTouchOutside(false);
        return alertDialogShow;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0076 A[Catch: all -> 0x0073, TryCatch #0 {all -> 0x0073, blocks: (B:12:0x0069, B:14:0x006d, B:18:0x0079, B:17:0x0076), top: B:42:0x0069 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00bb A[Catch: all -> 0x00b8, TryCatch #1 {all -> 0x00b8, blocks: (B:27:0x00ae, B:29:0x00b2, B:33:0x00be, B:32:0x00bb), top: B:44:0x00ae }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int startScannerActivity(android.content.Context r7, android.content.Intent r8, android.os.Bundle r9) throws android.content.pm.PackageManager.NameNotFoundException {
        /*
            com.oplus.base.ocrscanner.oseesdk.utils.LogHelper r0 = com.oplus.base.ocrscanner.oseesdk.utils.LogHelper.INSTANCE
            r4 = 4
            r5 = 0
            java.lang.String r1 = "OseeSdkHandler_"
            java.lang.String r2 = "startScannerActivity"
            r3 = 0
            com.oplus.base.ocrscanner.oseesdk.utils.LogHelper.d$default(r0, r1, r2, r3, r4, r5)
            int r9 = isScannerSupport(r7)
            boolean r1 = r7 instanceof android.app.Activity
            java.lang.String r2 = "startScannerActivity"
            java.lang.String r3 = "OseeSdkHandler_"
            if (r1 == 0) goto L1b
            goto L25
        L1b:
            java.lang.String r1 = "context is null, use application context"
            r0.d(r3, r2, r1)
            r1 = 268435456(0x10000000, float:2.524355E-29)
            r8.addFlags(r1)
        L25:
            java.lang.String r1 = "startActivityForResult"
            r4 = 0
            boolean r1 = r8.getBooleanExtra(r1, r4)
            java.lang.String r5 = "sta="
            java.lang.String r6 = " activityLaunchMode: "
            java.lang.String r5 = com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0.m(r5, r9, r6, r1)
            r0.d(r3, r2, r5)
            java.lang.String r5 = "startScannerActivity error "
            r6 = 3000(0xbb8, float:4.204E-42)
            switch(r9) {
                case 1000: goto Lec;
                case 1001: goto La7;
                case 1002: goto L54;
                case 1003: goto La7;
                default: goto L41;
            }
        L41:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "startScannerActivity else "
            r7.<init>(r8)
            r7.append(r9)
            java.lang.String r7 = r7.toString()
            r0.d(r3, r2, r7)
            return r6
        L54:
            java.lang.String r9 = "com.coloros.baseocrscanner"
            r8.setPackage(r9)
            java.lang.String r9 = r8.getAction()
            java.lang.String r0 = "action_type"
            r8.putExtra(r0, r9)
            java.lang.String r9 = "coloros.intent.action.OSEE_BASE"
            r8.setAction(r9)
            if (r1 == 0) goto L76
            boolean r9 = r7 instanceof android.app.Activity     // Catch: java.lang.Throwable -> L73
            if (r9 == 0) goto L76
            android.app.Activity r7 = (android.app.Activity) r7     // Catch: java.lang.Throwable -> L73
            r7.startActivityForResult(r8, r4)     // Catch: java.lang.Throwable -> L73
            goto L79
        L73:
            r0 = move-exception
            r7 = r0
            goto L80
        L76:
            r7.startActivity(r8)     // Catch: java.lang.Throwable -> L73
        L79:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L73
            java.lang.Object r7 = kotlin.Result.m10817constructorimpl(r7)     // Catch: java.lang.Throwable -> L73
            goto L88
        L80:
            java.lang.Object r7 = kotlin.ResultKt.createFailure(r7)
            java.lang.Object r7 = kotlin.Result.m10817constructorimpl(r7)
        L88:
            java.lang.Throwable r8 = kotlin.Result.m10818exceptionOrNullimpl(r7)
            if (r8 != 0) goto L93
            kotlin.Unit r7 = (kotlin.Unit) r7
            r7 = 3002(0xbba, float:4.207E-42)
            goto Leb
        L93:
            com.oplus.base.ocrscanner.oseesdk.utils.LogHelper r7 = com.oplus.base.ocrscanner.oseesdk.utils.LogHelper.INSTANCE
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>(r5)
            r9.append(r8)
            java.lang.String r8 = r9.toString()
            r7.w(r3, r2, r8)
            r7 = 3004(0xbbc, float:4.21E-42)
            goto Leb
        La7:
            java.lang.String r9 = "com.coloros.ocrscanner"
            r8.setPackage(r9)
            if (r1 == 0) goto Lbb
            boolean r9 = r7 instanceof android.app.Activity     // Catch: java.lang.Throwable -> Lb8
            if (r9 == 0) goto Lbb
            android.app.Activity r7 = (android.app.Activity) r7     // Catch: java.lang.Throwable -> Lb8
            r7.startActivityForResult(r8, r4)     // Catch: java.lang.Throwable -> Lb8
            goto Lbe
        Lb8:
            r0 = move-exception
            r7 = r0
            goto Lc5
        Lbb:
            r7.startActivity(r8)     // Catch: java.lang.Throwable -> Lb8
        Lbe:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> Lb8
            java.lang.Object r7 = kotlin.Result.m10817constructorimpl(r7)     // Catch: java.lang.Throwable -> Lb8
            goto Lcd
        Lc5:
            java.lang.Object r7 = kotlin.ResultKt.createFailure(r7)
            java.lang.Object r7 = kotlin.Result.m10817constructorimpl(r7)
        Lcd:
            java.lang.Throwable r8 = kotlin.Result.m10818exceptionOrNullimpl(r7)
            if (r8 != 0) goto Ld8
            kotlin.Unit r7 = (kotlin.Unit) r7
            r7 = 3001(0xbb9, float:4.205E-42)
            goto Leb
        Ld8:
            com.oplus.base.ocrscanner.oseesdk.utils.LogHelper r7 = com.oplus.base.ocrscanner.oseesdk.utils.LogHelper.INSTANCE
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>(r5)
            r9.append(r8)
            java.lang.String r8 = r9.toString()
            r7.w(r3, r2, r8)
            r7 = 3003(0xbbb, float:4.208E-42)
        Leb:
            return r7
        Lec:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.base.ocrscanner.oseesdk.OseeSdkHandler.startScannerActivity(android.content.Context, android.content.Intent, android.os.Bundle):int");
    }

    public static /* synthetic */ int startScannerActivity$default(Context context, Intent intent, Bundle bundle, int i, Object obj) {
        if ((i & 4) != 0) {
            bundle = null;
        }
        return startScannerActivity(context, intent, bundle);
    }
}
