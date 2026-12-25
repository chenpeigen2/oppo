package com.oplus.compatui;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.UserSwitchObserver;
import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteException;
import android.os.UserHandle;
import android.provider.Settings;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.text.TextUtils;
import android.util.Log;
import android.util.Slog;
import android.view.ContextThemeWrapper;
import android.view.Window;
import android.view.WindowManager;
import androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticOutline0;
import androidx.appcompat.app.AlertDialog;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.app.displaylib.PerDisplayInstanceRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.coui.appcompat.dialog.COUISecurityAlertDialogBuilder;
import com.coui.appcompat.theme.COUIThemeOverlay;
import com.oplus.app.OplusAppEnterInfo;
import com.oplus.app.OplusAppExitInfo;
import com.oplus.app.OplusAppSwitchConfig;
import com.oplus.app.OplusAppSwitchManager;
import com.oplus.compatmode.OplusCompatModeManager;
import com.oplus.compatui.FantasyWindowDBConstants;
import com.oplus.splitscreen.observer.DisplayConfigurationObserver;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class OplusFullscreenSwitchController implements DisplayConfigurationObserver.OnDisplayConfigChangeListener {
    private static final String COMPAT_SWITCH_CHANNEL_ID = "com.android.wm.shell";
    private static final String COMPAT_SWITCH_RESTORE_ACTION = "com.android.wm.shell.compat_switch_restore_action";
    private static final String COMPAT_SWITCH_SETTINGS_ACTION = "com.android.wm.shell.compat_switch_settings_action";
    private static final String NOTIFICATION_RESTART_IDENTIFIER = "compat_fullscreen_switch_restart_identifier";
    private static final String NOTIFICATION_TARGET_ID = "foldable_display_switch_notification_target_id";
    private static final String NOTIFICATION_TARGET_LABEL = "foldable_display_switch_notification_target_label";
    private static final String NOTIFICATION_TARGET_PKG = "foldable_display_switch_notification_target_pkg";
    private static final String NOTIFICATION_USER_ID = "foldable_display_switch_notification_user_id";
    private static final String SP_KEY_SWITCH_TO_FULLSCREEN = "compact_window_switch_to_fullscreen";
    private static final String TAG = "OplusFSC";
    private static final long sDelayTime = 300;
    private Context mContext;
    private volatile int mFoldingMode;
    private AlertDialog mFullScreenDialog;
    private String mFullScreenDialogPackageName;
    private Pair mAppWaitForFull = new Pair();
    private final HashMap<String, Integer> mNotificationIdMap = new HashMap<>();
    private boolean mReceiverRegistered = false;
    private boolean mAppSwitchObserveRegistered = false;
    private int mNotificationId = 1;
    private Context mExSystemServiceContext = null;
    private UserSwitchObserver mUserObserver = new UserSwitchObserver() { // from class: com.oplus.compatui.OplusFullscreenSwitchController.1
        public void onUserSwitchComplete(int i) {
            super.onUserSwitchComplete(i);
            KeyguardService$$ExternalSyntheticOutline0.m(i, "onUserSwitchComplete:", OplusFullscreenSwitchController.TAG);
            OplusFullscreenSwitchController.this.mUserId = i;
            OplusFullscreenSwitchController oplusFullscreenSwitchController = OplusFullscreenSwitchController.this;
            if (i > 0) {
                oplusFullscreenSwitchController.createExSystemServiceContext(i);
            } else {
                oplusFullscreenSwitchController.mExSystemServiceContext = oplusFullscreenSwitchController.mContext;
            }
        }
    };
    private final BroadcastReceiver mNotificationReceiver = new BroadcastReceiver() { // from class: com.oplus.compatui.OplusFullscreenSwitchController.2
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) throws Throwable {
            OplusFullscreenSwitchController.this.logD("onReceive action " + intent.getAction());
            if (OplusFullscreenSwitchController.COMPAT_SWITCH_RESTORE_ACTION.equals(intent.getAction())) {
                String stringExtra = intent.getStringExtra(OplusFullscreenSwitchController.NOTIFICATION_TARGET_ID);
                if (TextUtils.isEmpty(stringExtra)) {
                    return;
                }
                OplusFullscreenSwitchController.this.cancelSwitchFullscreenNotification(stringExtra, context);
                String[] strArrSplit = stringExtra.split("_");
                if (strArrSplit == null || strArrSplit.length != 2) {
                    return;
                }
                OplusFullscreenSwitchController.this.restoreCompatFromFullscreen(strArrSplit[0]);
                OplusCompatDcsUtils.reportCompatibleDcs(OplusFullscreenSwitchController.this.mContext, strArrSplit[0], "0");
                return;
            }
            if (OplusFullscreenSwitchController.COMPAT_SWITCH_SETTINGS_ACTION.equals(intent.getAction())) {
                String stringExtra2 = intent.getStringExtra(OplusFullscreenSwitchController.NOTIFICATION_TARGET_PKG);
                int intExtra = intent.getIntExtra(OplusFullscreenSwitchController.NOTIFICATION_USER_ID, -1);
                String stringExtra3 = intent.getStringExtra(OplusFullscreenSwitchController.NOTIFICATION_TARGET_ID);
                OplusFullscreenSwitchController oplusFullscreenSwitchController = OplusFullscreenSwitchController.this;
                StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(intExtra, "COMPAT_SWITCH_SETTINGS_ACTION ", stringExtra2, " userId ", " identifier ");
                sbM4621m.append(stringExtra3);
                oplusFullscreenSwitchController.logD(sbM4621m.toString());
                OplusFullscreenSwitchController.this.cancelSwitchFullscreenNotification(stringExtra3, context);
                if (stringExtra2 != null) {
                    OplusFullscreenSwitchController.this.startCompatibleActivityInSettings(stringExtra2);
                    OplusCompatDcsUtils.reportCompatibleDcs(OplusFullscreenSwitchController.this.mContext, stringExtra2, "1");
                }
            }
        }
    };
    private Runnable mReShowDialogRunnable = new Runnable() { // from class: com.oplus.compatui.OplusFullscreenSwitchController.5
        @Override // java.lang.Runnable
        public void run() throws Resources.NotFoundException {
            if (OplusFullscreenSwitchController.this.mFullScreenDialog == null || TextUtils.isEmpty(OplusFullscreenSwitchController.this.mFullScreenDialogPackageName)) {
                return;
            }
            String str = OplusFullscreenSwitchController.this.mFullScreenDialogPackageName;
            OplusFullscreenSwitchController.this.logD("reShowSwitchFullscreenDialog " + str);
            OplusFullscreenSwitchController.this.dismissFullscreenDialogOnly();
            OplusFullscreenSwitchController.this.createAndShowFullscreenDialog(str);
        }
    };
    private OplusAppSwitchManager.OnAppSwitchObserver mAppSwitchObserver = new OplusAppSwitchManager.OnAppSwitchObserver() { // from class: com.oplus.compatui.OplusFullscreenSwitchController.8
        public void onActivityEnter(OplusAppEnterInfo oplusAppEnterInfo) {
            OplusFullscreenSwitchController.this.logD("onActivityEnter fullscreen " + oplusAppEnterInfo);
        }

        public void onActivityExit(OplusAppExitInfo oplusAppExitInfo) {
            OplusFullscreenSwitchController.this.logD("onActivityExit fullscreen " + oplusAppExitInfo);
        }

        public void onAppEnter(OplusAppEnterInfo oplusAppEnterInfo) {
            OplusFullscreenSwitchController.this.logD("onAppEnter " + oplusAppEnterInfo + " wait " + OplusFullscreenSwitchController.this.mAppWaitForFull);
            int i = oplusAppEnterInfo.windowMode;
            String str = oplusAppEnterInfo.targetName;
            OplusFullscreenSwitchController oplusFullscreenSwitchController = OplusFullscreenSwitchController.this;
            if (i == 1) {
                if (str.equals(oplusFullscreenSwitchController.mAppWaitForFull.first) && OplusFullscreenSwitchController.this.mAppWaitForFull.second) {
                    OplusFullscreenSwitchController.this.mAppWaitForFull.second = false;
                    return;
                }
                return;
            }
            if (!str.equals(oplusFullscreenSwitchController.mAppWaitForFull.first) || OplusFullscreenSwitchController.this.mAppWaitForFull.second) {
                return;
            }
            OplusFullscreenSwitchController oplusFullscreenSwitchController2 = OplusFullscreenSwitchController.this;
            oplusFullscreenSwitchController2.cancelSwitchFullscreenNotification(oplusFullscreenSwitchController2.mAppWaitForFull.first);
        }

        public void onAppExit(OplusAppExitInfo oplusAppExitInfo) {
            OplusFullscreenSwitchController.this.logD("onAppExit " + oplusAppExitInfo);
            if (!oplusAppExitInfo.targetName.equals(OplusFullscreenSwitchController.this.mAppWaitForFull.first) || OplusFullscreenSwitchController.this.mAppWaitForFull.second) {
                return;
            }
            OplusFullscreenSwitchController oplusFullscreenSwitchController = OplusFullscreenSwitchController.this;
            oplusFullscreenSwitchController.cancelSwitchFullscreenNotification(oplusFullscreenSwitchController.mAppWaitForFull.first);
        }
    };
    private int mUserId = ActivityManager.getCurrentUser();
    private Handler mHandler = new Handler();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Pair {
        public String first;
        public boolean second;

        public void reset() {
            this.first = "";
            this.second = false;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("Pair{first='");
            sb.append(this.first);
            sb.append("', second=");
            return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.second, '}');
        }
    }

    public OplusFullscreenSwitchController(Context context) {
        this.mContext = context;
        initAndRegisterFoldingModeChangeObserver();
        registerUserSwitch();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cancelSwitchFullscreenNotification(String str, Context context) {
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        if (notificationManager == null) {
            Log.w(TAG, "system server not ready");
            return;
        }
        if (this.mNotificationIdMap.containsKey(str)) {
            StringBuilder sbM = ActivityResultRegistry$$ExternalSyntheticOutline0.m("cancelSwitchFullscreenNotification ", str, " ");
            sbM.append(this.mNotificationIdMap.get(str));
            logD(sbM.toString());
            notificationManager.cancelAsUser(null, this.mNotificationIdMap.get(str).intValue(), UserHandle.CURRENT);
            this.mNotificationIdMap.remove(str);
            if (this.mNotificationIdMap.isEmpty()) {
                unregisterReceiver(context);
                unregisterAppSwitchObserver();
                this.mAppWaitForFull.reset();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void createAndShowFullscreenDialog(String str) throws Resources.NotFoundException {
        OplusFullscreenSwitchController$$ExternalSyntheticLambda0 oplusFullscreenSwitchController$$ExternalSyntheticLambda0 = new OplusFullscreenSwitchController$$ExternalSyntheticLambda0();
        oplusFullscreenSwitchController$$ExternalSyntheticLambda0.f$0 = this;
        oplusFullscreenSwitchController$$ExternalSyntheticLambda0.f$1 = str;
        VarHandle.storeStoreFence();
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(new ContextThemeWrapper(this.mContext, isNightMode(this.mContext) ? R.style.Theme_COUI_Main_Dark : R.style.Theme_COUI_Main), R.style.COUIAlertDialog_Security);
        COUIThemeOverlay.getInstance().applyThemeOverlays(contextThemeWrapper);
        COUISecurityAlertDialogBuilder cOUISecurityAlertDialogBuilder = new COUISecurityAlertDialogBuilder(contextThemeWrapper);
        cOUISecurityAlertDialogBuilder.setHasCheckBox(true).setChecked(false).setPositiveString(com.android.wm.shell.R.string.switch_fullscreen_action_yes).setNegativeString(com.android.wm.shell.R.string.switch_fullscreen_action_no).setOnSelectedListener(oplusFullscreenSwitchController$$ExternalSyntheticLambda0).setWindowType(getWindowType()).setTitle(com.android.wm.shell.R.string.switch_fullscreen_content);
        if (FantasyWindowDBConstants.IS_TABLET) {
            cOUISecurityAlertDialogBuilder.setTitle(com.android.wm.shell.R.string.switch_fullscreen_content_for_table);
        }
        AlertDialog alertDialogShow = cOUISecurityAlertDialogBuilder.show();
        this.mFullScreenDialog = alertDialogShow;
        Window window = alertDialogShow.getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.setTitle("SwitchToFullScreen_WMShell");
        attributes.privateFlags = 16;
        window.setAttributes(attributes);
        this.mFullScreenDialog.setCanceledOnTouchOutside(false);
        this.mFullScreenDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.oplus.compatui.OplusFullscreenSwitchController.4
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                OplusFullscreenSwitchController.this.dismissFullscreenDialogIfNeed();
            }
        });
        this.mFullScreenDialogPackageName = str;
        logD(FileProvider$$ExternalSyntheticOutline0.m("showSwitchFullscreenDialog ", str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void createExSystemServiceContext(int i) {
        try {
            this.mExSystemServiceContext = this.mContext.createPackageContextAsUser(FantasyWindowDBConstants.EX_SYSTEM_SERVICE_PACKAGE, 4, UserHandle.of(i));
        } catch (PackageManager.NameNotFoundException e) {
            Slog.e(TAG, "createExSystemServiceContext error", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dismissFullscreenDialogIfNeed() {
        if (this.mFullScreenDialog != null) {
            logD("dismissFullscreenDialogIfNeed " + this.mFullScreenDialogPackageName);
            this.mFullScreenDialogPackageName = null;
            this.mFullScreenDialog = null;
            DisplayConfigurationObserver.getInstance().removeListener(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dismissFullscreenDialogOnly() {
        if (this.mFullScreenDialog != null) {
            logD("dismissFullscreenDialogOnly " + this.mFullScreenDialogPackageName);
            this.mFullScreenDialogPackageName = null;
            this.mFullScreenDialog.dismiss();
            this.mFullScreenDialog = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Context getExSystemServiceContext() {
        Context context = this.mExSystemServiceContext;
        return context != null ? context : this.mContext;
    }

    private Intent getLaunchIntentForPackage(String str) {
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.INFO");
        intent.setPackage(str);
        List listQueryIntentActivitiesAsUser = getExSystemServiceContext().getPackageManager().queryIntentActivitiesAsUser(intent, 0, this.mUserId);
        if (listQueryIntentActivitiesAsUser == null || listQueryIntentActivitiesAsUser.size() <= 0) {
            intent.removeCategory("android.intent.category.INFO");
            intent.addCategory("android.intent.category.LAUNCHER");
            intent.setPackage(str);
            listQueryIntentActivitiesAsUser = getExSystemServiceContext().getPackageManager().queryIntentActivitiesAsUser(intent, 0, this.mUserId);
        }
        if (listQueryIntentActivitiesAsUser == null || listQueryIntentActivitiesAsUser.size() <= 0) {
            return null;
        }
        Intent intent2 = new Intent(intent);
        intent2.setFlags(268435456);
        intent2.setClassName(((ResolveInfo) listQueryIntentActivitiesAsUser.get(0)).activityInfo.packageName, ((ResolveInfo) listQueryIntentActivitiesAsUser.get(0)).activityInfo.name);
        logD("getLaunchIntentForPackage intent " + intent2);
        return intent2;
    }

    private int getWindowType() {
        return 2038;
    }

    private static boolean isAndroidSystemApp(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("com.oppo.") || str.startsWith("com.realme") || str.startsWith("com.android") || str.startsWith("com.oplus") || str.startsWith("com.oneplus") || str.startsWith("com.heytap.") || str.startsWith("com.nearme.") || str.startsWith("com.oneoplus.") || str.startsWith("com.coloros.") || str.startsWith("com.coloros7.") || str.startsWith("com.coloros8.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isFolded() {
        return this.mFoldingMode == 0;
    }

    public static boolean isNightMode(Context context) {
        return 32 == (context.getResources().getConfiguration().uiMode & 48);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createAndShowFullscreenDialog$0(String str, int i, boolean z) throws Throwable {
        if (i == -2) {
            if (z) {
                OplusSharedPrefHelper.putBoolean(this.mContext, SP_KEY_SWITCH_TO_FULLSCREEN, this.mUserId, true);
            }
            dismissFullscreenDialog();
        } else {
            if (i != -1) {
                return;
            }
            if (z) {
                OplusSharedPrefHelper.putBoolean(this.mContext, SP_KEY_SWITCH_TO_FULLSCREEN, this.mUserId, true);
            }
            dismissFullscreenDialog();
            switchCompatToFullscreen(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void logD(String str) {
        if (LogUtil.getTagWithClassName()) {
            LogUtil.logD(TAG, str);
        } else {
            LogUtil.logD(str);
        }
    }

    private void logV(String str) {
        if (LogUtil.getTagWithClassName()) {
            LogUtil.logV(TAG, str);
        } else {
            LogUtil.logV(str);
        }
    }

    private void postDismissFullscreenDialogToMainThread() {
        this.mContext.getMainThreadHandler().post(new Runnable() { // from class: com.oplus.compatui.OplusFullscreenSwitchController.6
            @Override // java.lang.Runnable
            public void run() {
                OplusFullscreenSwitchController.this.dismissFullscreenDialog();
            }
        });
    }

    @SuppressLint({"Range"})
    private CompactWindowEntity queryCurrentCompactConfiguration(String str) throws Throwable {
        Throwable th;
        CompactWindowEntity compactWindowEntity = null;
        try {
            Cursor cursorQuery = getExSystemServiceContext().getContentResolver().query(FantasyWindowDBConstants.CLIENT_URI, new String[]{FantasyWindowDBConstants.ClientField.CONFIG, "status", FantasyWindowDBConstants.ClientField.CUSTOM_CONFIG_BODY}, "package_name=? AND use_function=? AND installed=?", new String[]{str, FantasyWindowDBConstants.COMPACT_WINDOW_FUNCTION, "1"}, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.getCount() > 0 && cursorQuery.moveToFirst()) {
                        String string = cursorQuery.getString(cursorQuery.getColumnIndex(FantasyWindowDBConstants.ClientField.CONFIG));
                        if (!TextUtils.isEmpty(string)) {
                            string = string.replace("^", "\"");
                        }
                        String str2 = string;
                        int i = cursorQuery.getInt(cursorQuery.getColumnIndex("status"));
                        String string2 = cursorQuery.getString(cursorQuery.getColumnIndex(FantasyWindowDBConstants.ClientField.CUSTOM_CONFIG_BODY));
                        if (!TextUtils.isEmpty(string2)) {
                            string2 = string2.replace("^", "\"");
                        }
                        String str3 = string2;
                        CompactWindowEntity compactWindowEntity2 = new CompactWindowEntity(str, i, 1, str2, -1, str3);
                        try {
                            logD("queryCurrentCompactConfiguration status " + i + " config " + str2 + " customconfig " + str3);
                            compactWindowEntity = compactWindowEntity2;
                        } catch (Throwable th2) {
                            th = th2;
                            compactWindowEntity = compactWindowEntity2;
                            try {
                                cursorQuery.close();
                                throw th;
                            } catch (Throwable th3) {
                                th.addSuppressed(th3);
                                throw th;
                            }
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return compactWindowEntity;
        } catch (Exception e) {
            Log.e(TAG, "query config from db failed", e);
            return compactWindowEntity;
        }
    }

    private void reShowSwitchFullscreenDialogIfNeeded() {
        if (this.mContext.getMainThreadHandler().hasCallbacks(this.mReShowDialogRunnable)) {
            this.mContext.getMainThreadHandler().removeCallbacks(this.mReShowDialogRunnable);
        }
        this.mContext.getMainThreadHandler().post(this.mReShowDialogRunnable);
    }

    private void registerReceiver(Context context) {
        if (this.mReceiverRegistered || context == null) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(COMPAT_SWITCH_RESTORE_ACTION);
        intentFilter.addAction(COMPAT_SWITCH_SETTINGS_ACTION);
        context.registerReceiver(this.mNotificationReceiver, intentFilter, 2);
        logD("registerReceiver");
        this.mReceiverRegistered = true;
    }

    private void registerUserSwitch() {
        try {
            ActivityManager.getService().registerUserSwitchObserver(this.mUserObserver, TAG);
        } catch (RemoteException e) {
            Slog.e(TAG, "registerUserSwitchObserver error", e);
        }
    }

    private void restartProcess(final String str, final boolean z) {
        StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str, "_");
        sbM16m.append(this.mUserId);
        cancelSwitchFullscreenNotification(sbM16m.toString(), this.mContext);
        try {
            logD("restartProcess " + str + " sendNotification " + z);
            OplusCompatModeManager.getInstance().restartProcessAsUser(str, this.mUserId);
            this.mContext.getMainThreadHandler().postDelayed(new Runnable() { // from class: com.oplus.compatui.OplusFullscreenSwitchController.7
                @Override // java.lang.Runnable
                public void run() {
                    Intent launchIntentForPackage = OplusFullscreenSwitchController.this.getExSystemServiceContext().getPackageManager().getLaunchIntentForPackage(str);
                    if (launchIntentForPackage != null) {
                        if (z) {
                            OplusFullscreenSwitchController.this.mAppWaitForFull.first = str;
                            OplusFullscreenSwitchController.this.mAppWaitForFull.second = true;
                            OplusFullscreenSwitchController.this.registerAppSwitchObserver(str);
                        }
                        launchIntentForPackage.addFlags(268435456);
                        launchIntentForPackage.setIdentifier(OplusFullscreenSwitchController.NOTIFICATION_RESTART_IDENTIFIER);
                        OplusFullscreenSwitchController.this.mContext.startActivityAsUser(launchIntentForPackage, UserHandle.CURRENT);
                        if (z) {
                            OplusFullscreenSwitchController.this.sendSwitchFullscreenNotification(str);
                        }
                    }
                }
            }, 300L);
        } catch (Exception e) {
            Log.e(TAG, "Restart current package " + str, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void restoreCompatFromFullscreen(String str) throws Throwable {
        CompactWindowEntity compactWindowEntityQueryCurrentCompactConfiguration = queryCurrentCompactConfiguration(str);
        if (compactWindowEntityQueryCurrentCompactConfiguration == null) {
            Log.e(TAG, "restoreFull compactEntity is null");
            return;
        }
        int status = compactWindowEntityQueryCurrentCompactConfiguration.getStatus();
        String config = compactWindowEntityQueryCurrentCompactConfiguration.getConfig();
        String customConfig = compactWindowEntityQueryCurrentCompactConfiguration.getCustomConfig();
        ContentValues contentValues = new ContentValues();
        contentValues.put(FantasyWindowDBConstants.ClientField.SOURCES, (Integer) 12);
        try {
            if (TextUtils.isEmpty(config) || status != 0) {
                return;
            }
            JSONObject jSONObject = new JSONObject(config);
            jSONObject.put(FantasyWindowDBConstants.ClientField.COMPACT_RATIO, !TextUtils.isEmpty(customConfig) ? new JSONObject(customConfig).optString(FantasyWindowDBConstants.ClientField.COMPACT_RATIO, "-1") : FantasyWindowDBConstants.translateModeToRatio(jSONObject.optInt(FantasyWindowDBConstants.ClientField.PREV_RATIO, 2)));
            jSONObject.put(FantasyWindowDBConstants.ClientField.PREV_RATIO, 1);
            String string = jSONObject.toString();
            contentValues.put("status", (Integer) 1);
            contentValues.put(FantasyWindowDBConstants.ClientField.CONFIG, string);
            int iUpdate = getExSystemServiceContext().getContentResolver().update(FantasyWindowDBConstants.CLIENT_URI, contentValues, "package_name=? AND use_function=?", new String[]{str, FantasyWindowDBConstants.COMPACT_WINDOW_FUNCTION});
            logD("restoreFull update db " + str + " value " + contentValues + " result " + iUpdate);
            if (iUpdate > 0) {
                notifyFWConfigChanged(str);
                restartProcess(str, false);
            }
        } catch (SQLiteException | JSONException e) {
            Log.e(TAG, "restoreFull update config error " + str + " error info ", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startCompatibleActivityInSettings(String str) {
        try {
            Intent intent = new Intent();
            intent.addFlags(268468224);
            intent.setPackage(FantasyWindowDBConstants.PACKAGE_NAME_SETTINGS);
            intent.setAction(FantasyWindowDBConstants.ACTION_NAME_SETTINGS);
            Bundle bundle = new Bundle();
            bundle.putString(FantasyWindowDBConstants.EXTRA_BUNDLE_NAME, str);
            intent.putExtras(bundle);
            this.mContext.startActivityAsUser(intent, UserHandle.CURRENT);
        } catch (Exception e) {
            Log.e(TAG, "Start compact settings activity error", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void switchCompatToFullscreen(String str) throws Throwable {
        boolean z = false;
        CompactWindowEntity compactWindowEntityQueryCurrentCompactConfiguration = queryCurrentCompactConfiguration(str);
        if (compactWindowEntityQueryCurrentCompactConfiguration == null) {
            Log.e(TAG, "switchFull compactEntity is null");
            return;
        }
        compactWindowEntityQueryCurrentCompactConfiguration.getStatus();
        String config = compactWindowEntityQueryCurrentCompactConfiguration.getConfig();
        String customConfig = compactWindowEntityQueryCurrentCompactConfiguration.getCustomConfig();
        ContentValues contentValues = new ContentValues();
        contentValues.put(FantasyWindowDBConstants.ClientField.SOURCES, (Integer) 12);
        boolean z2 = !FantasyWindowDBConstants.IS_TABLET;
        try {
            if (TextUtils.isEmpty(config)) {
                contentValues.put("status", (Integer) 0);
            } else {
                JSONObject jSONObject = new JSONObject(config);
                jSONObject.put(FantasyWindowDBConstants.ClientField.PREV_RATIO, FantasyWindowDBConstants.translateRatioToMode(jSONObject.optString(FantasyWindowDBConstants.ClientField.COMPACT_RATIO, "")));
                String string = jSONObject.toString();
                contentValues.put("status", (Integer) 0);
                contentValues.put(FantasyWindowDBConstants.ClientField.CONFIG, string);
            }
            if (!TextUtils.isEmpty(customConfig)) {
                String strOptString = new JSONObject(customConfig).optString(FantasyWindowDBConstants.ClientField.COMPACT_RATIO, "-1");
                if (!strOptString.equals(FantasyWindowDBConstants.ClientField.COMPATIBLE_RATIO_4_3) && !strOptString.equals(FantasyWindowDBConstants.ClientField.COMPATIBLE_RATIO_16_9)) {
                    z2 = false;
                }
            }
            int iUpdate = getExSystemServiceContext().getContentResolver().update(FantasyWindowDBConstants.CLIENT_URI, contentValues, "package_name=? AND use_function=?", new String[]{str, FantasyWindowDBConstants.COMPACT_WINDOW_FUNCTION});
            if (iUpdate > 0) {
                z = z2;
            }
            logD("switchFull update db " + str + " value " + contentValues + " result " + iUpdate + " sendNotification " + z);
            if (iUpdate > 0) {
                notifyFWConfigChanged(str);
                restartProcess(str, z);
            }
        } catch (SQLiteException | JSONException e) {
            Log.e(TAG, "switchFull update config error " + str + " error info ", e);
        }
    }

    private void unregisterReceiver(Context context) {
        try {
            if (this.mReceiverRegistered) {
                logD("unregisterReceiver");
                this.mReceiverRegistered = false;
                context.unregisterReceiver(this.mNotificationReceiver);
            }
        } catch (IllegalArgumentException e) {
            Log.e(TAG, "unregisterReceiver", e);
        }
    }

    public void clearSwitchFullscreenNotification() {
        NotificationManager notificationManager = (NotificationManager) this.mContext.getSystemService("notification");
        if (notificationManager == null) {
            Log.w(TAG, "system server not ready");
            return;
        }
        for (Map.Entry<String, Integer> entry : this.mNotificationIdMap.entrySet()) {
            logD("clearSwitchFullscreenNotification " + entry.getKey() + " - " + entry.getValue());
            notificationManager.cancel(entry.getValue().intValue());
        }
        this.mNotificationIdMap.clear();
        unregisterReceiver(this.mContext);
        unregisterAppSwitchObserver();
    }

    public void dismissFullscreenDialog() {
        dismissFullscreenDialogOnly();
        DisplayConfigurationObserver.getInstance().removeListener(this);
    }

    public void initAndRegisterFoldingModeChangeObserver() {
        this.mFoldingMode = Settings.Global.getInt(this.mContext.getContentResolver(), "oplus_system_folding_mode", -1);
        logD("Initial folding state " + this.mFoldingMode);
        this.mContext.getContentResolver().registerContentObserver(Settings.Global.getUriFor("oplus_system_folding_mode"), false, new ContentObserver(this.mHandler) { // from class: com.oplus.compatui.OplusFullscreenSwitchController.9
            @Override // android.database.ContentObserver
            public void onChange(boolean z, Uri uri) {
                OplusFullscreenSwitchController oplusFullscreenSwitchController = OplusFullscreenSwitchController.this;
                oplusFullscreenSwitchController.mFoldingMode = Settings.Global.getInt(oplusFullscreenSwitchController.mContext.getContentResolver(), "oplus_system_folding_mode", -1);
                OplusFullscreenSwitchController.this.logD("Current folding state " + OplusFullscreenSwitchController.this.mFoldingMode);
                if (OplusFullscreenSwitchController.this.isFolded()) {
                    OplusFullscreenSwitchController.this.clearSwitchFullscreenNotification();
                    OplusFullscreenSwitchController.this.dismissFullscreenDialog();
                }
                super.onChange(z, uri);
            }
        });
    }

    public void notifyFWConfigChanged(String str) {
        try {
            Bundle bundle = new Bundle();
            bundle.putString("package_name", str);
            bundle.putString(FantasyWindowDBConstants.ClientField.USE_FUNCTION, FantasyWindowDBConstants.COMPACT_WINDOW_FUNCTION);
            ContentResolver contentResolver = getExSystemServiceContext().getContentResolver();
            Uri uri = FantasyWindowDBConstants.BASE_URI;
            contentResolver.call(uri, FantasyWindowDBConstants.METHOD_PKG_STATUS_UPDATED, (String) null, bundle);
            getExSystemServiceContext().getContentResolver().call(uri, FantasyWindowDBConstants.METHOD_PKG_CONFIG_UPDATED, (String) null, bundle);
        } catch (IllegalArgumentException unused) {
            Log.e(TAG, "set last full scan finished config failed");
        }
    }

    @Override // com.oplus.splitscreen.observer.DisplayConfigurationObserver.OnDisplayConfigChangeListener
    @ShellMainThread
    public /* bridge */ /* synthetic */ void onDisplayRotationChange(int i, int i2) {
    }

    @Override // com.oplus.splitscreen.observer.DisplayConfigurationObserver.OnDisplayConfigChangeListener
    public void onDisplayUiModeChange(int i, int i2) {
        logD(TextFieldBuffer$$ExternalSyntheticOutline0.m(i, i2, "onDisplayUiModeChange ", " -> "));
        reShowSwitchFullscreenDialogIfNeeded();
    }

    public void onFinishRecents(String str) {
        logD("onFinishRecents " + this.mAppWaitForFull + " vs " + str);
        if (TextUtils.isEmpty(this.mAppWaitForFull.first) || str.equals(this.mAppWaitForFull.first)) {
            return;
        }
        Pair pair = this.mAppWaitForFull;
        if (pair.second) {
            return;
        }
        cancelSwitchFullscreenNotification(pair.first);
    }

    public void onRemoveLayout(String str) {
        if (!TextUtils.isEmpty(this.mFullScreenDialogPackageName) && this.mFullScreenDialogPackageName.equals(str)) {
            logD(FileProvider$$ExternalSyntheticOutline0.m("onRemoveLayout ", str));
            postDismissFullscreenDialogToMainThread();
        }
    }

    public void onStartRecents() {
        logD("onStartRecents " + this.mFullScreenDialogPackageName);
        if (TextUtils.isEmpty(this.mFullScreenDialogPackageName)) {
            return;
        }
        postDismissFullscreenDialogToMainThread();
    }

    public void registerAppSwitchObserver(String str) {
        if (this.mAppSwitchObserveRegistered) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        OplusAppSwitchConfig oplusAppSwitchConfig = new OplusAppSwitchConfig();
        oplusAppSwitchConfig.addAppConfig(2, arrayList);
        OplusAppSwitchManager.getInstance().unregisterAppSwitchObserver(getExSystemServiceContext(), this.mAppSwitchObserver);
        OplusAppSwitchManager.getInstance().registerAppSwitchObserver(getExSystemServiceContext(), this.mAppSwitchObserver, oplusAppSwitchConfig);
        this.mAppSwitchObserveRegistered = true;
        logD(FileProvider$$ExternalSyntheticOutline0.m("registerAppSwitchObserver ", str));
    }

    public void sendSwitchFullscreenNotification(String str) {
        if (TextUtils.isEmpty(str) || isFolded()) {
            return;
        }
        int i = this.mUserId;
        String strM = PerDisplayInstanceRepositoryImpl$$ExternalSyntheticOutline0.m(i, str, "_");
        logD(KeyguardLogger$$ExternalSyntheticOutline0.m("sendNotification pkgName:", str, " userId ", i));
        NotificationManager notificationManager = (NotificationManager) this.mContext.getSystemService("notification");
        if (notificationManager == null) {
            Log.i(TAG, "system server not ready");
            return;
        }
        this.mNotificationId++;
        String string = this.mContext.getString(com.android.wm.shell.R.string.full_screen_ex_title);
        NotificationChannel notificationChannel = new NotificationChannel(COMPAT_SWITCH_CHANNEL_ID, string, 4);
        notificationChannel.setSound(null, null);
        notificationChannel.setVibrationPattern(null);
        notificationManager.createNotificationChannel(notificationChannel);
        Notification.Builder builder = new Notification.Builder(this.mContext, COMPAT_SWITCH_CHANNEL_ID);
        builder.setSmallIcon(com.android.wm.shell.R.drawable.ic_foldable_switch_noti);
        builder.setAutoCancel(false);
        builder.setContentTitle(this.mContext.getString(com.android.wm.shell.R.string.full_screen_ex_content_title));
        builder.setContentText(this.mContext.getString(com.android.wm.shell.R.string.full_screen_ex_content_text));
        builder.setShowWhen(true);
        builder.setWhen(System.currentTimeMillis());
        Notification.BigTextStyle bigTextStyle = new Notification.BigTextStyle(builder);
        bigTextStyle.bigText(this.mContext.getString(com.android.wm.shell.R.string.full_screen_ex_content_text));
        builder.setStyle(bigTextStyle);
        Intent intent = new Intent(COMPAT_SWITCH_RESTORE_ACTION);
        Intent intent2 = new Intent(COMPAT_SWITCH_SETTINGS_ACTION);
        intent.putExtra(NOTIFICATION_TARGET_ID, strM);
        intent2.putExtra(NOTIFICATION_TARGET_PKG, str);
        intent2.putExtra(NOTIFICATION_TARGET_ID, strM);
        PendingIntent broadcast = PendingIntent.getBroadcast(this.mContext, this.mNotificationId, intent, 67108864);
        PendingIntent broadcast2 = PendingIntent.getBroadcast(this.mContext, this.mNotificationId, intent2, 67108864);
        builder.addAction(new Notification.Action(android.R.drawable.sym_def_app_icon, this.mContext.getString(com.android.wm.shell.R.string.full_screen_ex_restore), broadcast));
        builder.addAction(new Notification.Action(android.R.drawable.sym_def_app_icon, this.mContext.getString(com.android.wm.shell.R.string.full_screen_ex_settings), broadcast2));
        boolean z = this.mContext.getPackageManager().checkPermission("android.permission.SUBSTITUTE_NOTIFICATION_APP_NAME", this.mContext.getPackageName()) == 0;
        builder.setContentIntent(broadcast2);
        Notification notificationBuild = builder.build();
        if (z) {
            notificationBuild.extras.putString("android.substName", string);
        } else {
            logD("not have the permisson: android.permission.SUBSTITUTE_NOTIFICATION_APP_NAME");
        }
        notificationBuild.extras.putBoolean("force_heads_up", true);
        this.mNotificationIdMap.put(strM, Integer.valueOf(this.mNotificationId));
        notificationManager.notifyAsUser(null, this.mNotificationId, notificationBuild, UserHandle.CURRENT);
        registerReceiver(this.mContext);
    }

    public void showSwitchFullscreenDialog(final String str) {
        this.mContext.getMainThreadHandler().post(new Runnable() { // from class: com.oplus.compatui.OplusFullscreenSwitchController.3
            @Override // java.lang.Runnable
            public void run() throws Throwable {
                if (OplusFullscreenSwitchController.this.isFolded() || TextUtils.isEmpty(str)) {
                    return;
                }
                if (OplusFullscreenSwitchController.this.mFullScreenDialog != null && str.equals(OplusFullscreenSwitchController.this.mFullScreenDialogPackageName)) {
                    OplusFullscreenSwitchController.this.logD("showSwitchFullscreenDialog already exist!");
                    return;
                }
                OplusFullscreenSwitchController.this.dismissFullscreenDialog();
                boolean z = OplusSharedPrefHelper.getBoolean(OplusFullscreenSwitchController.this.mContext, OplusFullscreenSwitchController.SP_KEY_SWITCH_TO_FULLSCREEN, OplusFullscreenSwitchController.this.mUserId, false);
                OplusFullscreenSwitchController oplusFullscreenSwitchController = OplusFullscreenSwitchController.this;
                String str2 = str;
                if (z) {
                    oplusFullscreenSwitchController.switchCompatToFullscreen(str2);
                } else {
                    oplusFullscreenSwitchController.createAndShowFullscreenDialog(str2);
                    DisplayConfigurationObserver.getInstance().addListener(OplusFullscreenSwitchController.this);
                }
            }
        });
    }

    public void unregisterAppSwitchObserver() {
        if (this.mAppSwitchObserveRegistered) {
            OplusAppSwitchManager.getInstance().unregisterAppSwitchObserver(getExSystemServiceContext(), this.mAppSwitchObserver);
            this.mAppSwitchObserveRegistered = false;
            logD("unregisterAppSwitchObserver ");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public class CompactWindowEntity extends Entity {
        public CompactWindowEntity(String str, int i, int i2, String str2, int i3, String str3) {
            super(str, FantasyWindowDBConstants.COMPACT_WINDOW_FUNCTION, i, i2, str2, FantasyWindowDBConstants.PARALLEL_WINDOW_VERSION, 100, i3, str3);
        }

        public CompactWindowEntity(String str, int i, int i2, String str2, int i3) {
            super(str, FantasyWindowDBConstants.COMPACT_WINDOW_FUNCTION, i, i2, str2, FantasyWindowDBConstants.PARALLEL_WINDOW_VERSION, 100, i3);
        }

        public CompactWindowEntity(String str, int i, int i2, int i3) {
            super(str, FantasyWindowDBConstants.COMPACT_WINDOW_FUNCTION, i, i2, "", FantasyWindowDBConstants.PARALLEL_WINDOW_VERSION, 100, i3);
        }
    }

    public void cancelSwitchFullscreenNotification(String str, Bundle bundle, Context context) {
        StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str, "_");
        sbM16m.append(bundle.getInt(NOTIFICATION_USER_ID));
        cancelSwitchFullscreenNotification(sbM16m.toString(), context);
    }

    public void cancelSwitchFullscreenNotification(String str) {
        StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str, "_");
        sbM16m.append(this.mUserId);
        cancelSwitchFullscreenNotification(sbM16m.toString(), this.mContext);
    }
}
