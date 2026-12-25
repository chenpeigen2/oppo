package com.oplus.systemui.aod.bitmoji;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.os.SystemClock;
import android.text.TextUtils;
import com.android.compose.nestedscroll.PriorityNestedScrollConnection$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.R;
import com.android.systemui.qs.deprecated.PagedTileLayout$2$$ExternalSyntheticOutline0;
import com.oplus.keyguard.settings.KeyguardSettingUtil;
import com.oplus.ocs.icdf.utils.a$$ExternalSyntheticBUOutline0;
import com.oplus.systemui.aod.aodclock.constant.AodConstants;
import com.oplus.systemui.aod.aodclock.util.AodThreadUtil;
import com.oplus.systemui.aod.bitmoji.download.OplusBitmojiDownloadInfo;
import com.oplus.systemui.aod.bitmoji.download.OplusBitmojiDownloadManager;
import com.oplus.systemui.aod.bitmoji.download.OplusBitmojiDownloadManager.H;
import com.oplus.systemui.aod.bitmoji.download.OplusBitmojiDownloader;
import com.oplus.systemui.aod.bitmoji.download.OplusBitmojiNetworkTypeObserver;
import com.oplus.systemui.aod.bitmoji.download.item.Avatar;
import com.oplus.systemui.aod.plugin.AodApkUtil;
import com.oplus.systemui.aod.plugin.AodDataMigration;
import com.oplusos.systemui.common.concurrency.OplusThreadFactoryImpl;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.File;
import java.lang.invoke.VarHandle;
import java.util.Calendar;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusBitmojiHelper {
    public static OplusBitmojiHelper sInstance;
    public final AlarmManager mAlarmManager;
    public final OplusBitmojiManager mBitmojiManager;
    public final Context mContext;
    public OplusBitmojiDownloadManager mDownloadManager;
    public int mDownloadStatus;
    public boolean mInitialized;
    public final OplusBitmojiNotificationManager mNotificationManager;
    public final OplusBitmojiObserver mObserver;
    public final OplusBitmojiReceiver mReceiver;
    public boolean mRegistered;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface BitmojiCallback {
        void bitmojiStatusCallback(int i);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class OplusBitmojiObserver extends ContentObserver {
        public OplusBitmojiDownloadManager mDownloadManager;

        @Override // android.database.ContentObserver
        public final void onChange(boolean z, Uri uri) {
            if (OplusBitmojiHelper.getInstance().getSelfieUri().equals(uri)) {
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_AOD, "OplusBitmojiObserver", "onChange: selfie");
                }
                OplusBitmojiHelper oplusBitmojiHelper = OplusBitmojiHelper.getInstance();
                oplusBitmojiHelper.getClass();
                OplusBitmojiHelper$$ExternalSyntheticLambda0 oplusBitmojiHelper$$ExternalSyntheticLambda0 = new OplusBitmojiHelper$$ExternalSyntheticLambda0();
                oplusBitmojiHelper$$ExternalSyntheticLambda0.f$0 = oplusBitmojiHelper;
                VarHandle.storeStoreFence();
                oplusBitmojiHelper.getBitmojiStatusWithCb(oplusBitmojiHelper$$ExternalSyntheticLambda0);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class OplusBitmojiReceiver extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) throws JSONException {
            String action = intent.getAction();
            LogUtil.i(LogUtil.TAG_AOD, "OplusBitmojiReceiver", "onReceive: action= " + action);
            Uri data = intent.getData();
            if (data == null) {
                if ("com.oplus.systemui.aod.update_stickers".equals(action)) {
                    if (LogUtil.getNormalDebug()) {
                        LogUtil.d(LogUtil.TAG_AOD, "OplusBitmojiReceiver", "check update stickers");
                    }
                    OplusBitmojiHelper oplusBitmojiHelper = OplusBitmojiHelper.getInstance();
                    oplusBitmojiHelper.getClass();
                    OplusBitmojiHelper$$ExternalSyntheticLambda0 oplusBitmojiHelper$$ExternalSyntheticLambda0 = new OplusBitmojiHelper$$ExternalSyntheticLambda0();
                    oplusBitmojiHelper$$ExternalSyntheticLambda0.f$0 = oplusBitmojiHelper;
                    VarHandle.storeStoreFence();
                    oplusBitmojiHelper.getBitmojiStatusWithCb(oplusBitmojiHelper$$ExternalSyntheticLambda0);
                    OplusBitmojiHelper.getInstance().registerCheckUpdateStickerAlarm();
                    return;
                }
                return;
            }
            if ("com.bitstrips.imoji".equals(data.getSchemeSpecificPart())) {
                action.hashCode();
                switch (action) {
                    case "com.android.launcher.action.ACTION_PACKAGE_INSTALLING":
                    case "com.android.launcher.action.ACTION_PACKAGE_DEQUEUED":
                    case "com.android.launcher.action.ACTION_PACKAGE_ENQUEUED":
                    case "com.android.launcher.action.ACTION_PACKAGE_DOWNLOADING":
                        OplusBitmojiHelper oplusBitmojiHelper2 = OplusBitmojiHelper.getInstance();
                        oplusBitmojiHelper2.getClass();
                        String action2 = intent.getAction();
                        Bundle extras = intent.getExtras();
                        boolean z = extras != null ? extras.getBoolean("com.android.launcher.action.INSTALL_COMPLETED", false) : false;
                        if ("com.android.launcher.action.ACTION_PACKAGE_DEQUEUED".equals(action2) && z) {
                            oplusBitmojiHelper2.clearStatusFromStore();
                        } else {
                            SharedPreferences sharedPreferences = oplusBitmojiHelper2.mContext.getSharedPreferences("bitmoji_info_prefs", 0);
                            JSONObject jSONObject = new JSONObject();
                            try {
                                jSONObject.put("action", action2);
                                if (extras != null && extras.containsKey("com.android.launcher.action.INSTALL_COMPLETED")) {
                                    jSONObject.put("success", z);
                                }
                                jSONObject.put("timestemp", SystemClock.elapsedRealtime());
                            } catch (JSONException unused) {
                                LogUtil.e(LogUtil.TAG_AOD, "OplusBitmojiHelper", "updateStatusFromStore occur error : JSONException");
                            }
                            sharedPreferences.edit().putString("status_from_store", jSONObject.toString()).commit();
                        }
                        OplusBitmojiAodProvider.notifyPlayStoreStatusChanged(context);
                        break;
                    case "android.intent.action.PACKAGE_REMOVED":
                        OplusBitmojiHelper.getInstance().avatarSet(false);
                        OplusBitmojiHelper.getInstance().clearStatusFromStore();
                        OplusBitmojiHelper.getInstance().getNotificationManager().clearShowReadyNotificationFlag();
                        OplusBitmojiHelper oplusBitmojiHelper3 = OplusBitmojiHelper.getInstance();
                        if (oplusBitmojiHelper3.mRegistered) {
                            oplusBitmojiHelper3.mContext.getContentResolver().unregisterContentObserver(oplusBitmojiHelper3.mObserver);
                            oplusBitmojiHelper3.mRegistered = false;
                        }
                        OplusBitmojiHelper.getInstance().cancelCheckUpdateStickerAlarm();
                        OplusBitmojiHelper.getInstance().migrateAvatarPreview();
                        break;
                    case "android.intent.action.PACKAGE_ADDED":
                        OplusBitmojiHelper.getInstance().clearStatusFromStore();
                        OplusBitmojiHelper.getInstance().registerBitmojiObserver();
                        OplusBitmojiHelper.getInstance().registerCheckUpdateStickerAlarm();
                        OplusBitmojiHelper.getInstance().migrateAvatarPreview();
                        break;
                }
            }
        }
    }

    public OplusBitmojiHelper(Context context, OplusBitmojiManager oplusBitmojiManager) {
        this.mContext = context;
        this.mBitmojiManager = oplusBitmojiManager;
        OplusBitmojiNotificationManager oplusBitmojiNotificationManager = new OplusBitmojiNotificationManager(context);
        this.mNotificationManager = oplusBitmojiNotificationManager;
        OplusBitmojiDownloadManager oplusBitmojiDownloadManager = new OplusBitmojiDownloadManager();
        new Handler(Looper.getMainLooper());
        OplusBitmojiDownloadManager.AnonymousClass1 anonymousClass1 = new OplusBitmojiDownloadManager.AnonymousClass1();
        anonymousClass1.this$0 = oplusBitmojiDownloadManager;
        VarHandle.storeStoreFence();
        OplusBitmojiDownloadManager.AnonymousClass2 anonymousClass2 = new OplusBitmojiDownloadManager.AnonymousClass2();
        anonymousClass2.this$0 = oplusBitmojiDownloadManager;
        VarHandle.storeStoreFence();
        oplusBitmojiDownloadManager.mContext = context;
        oplusBitmojiDownloadManager.mDownloadInfo = new OplusBitmojiDownloadInfo(context);
        OplusBitmojiDownloader oplusBitmojiDownloader = new OplusBitmojiDownloader(context);
        oplusBitmojiDownloadManager.mDownloader = oplusBitmojiDownloader;
        oplusBitmojiDownloadManager.mNotificationManager = oplusBitmojiNotificationManager;
        oplusBitmojiNotificationManager.setDownloadInfo(oplusBitmojiDownloader, anonymousClass1);
        oplusBitmojiDownloadManager.mNetworkObserver = new OplusBitmojiNetworkTypeObserver(context, anonymousClass2);
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) context.getSystemService("power")).newWakeLock(1, "OplusBitmojiDownloadManager:run");
        oplusBitmojiDownloadManager.mWakeLock = wakeLockNewWakeLock;
        wakeLockNewWakeLock.setReferenceCounted(false);
        oplusBitmojiDownloadManager.mBgHandler = oplusBitmojiDownloadManager.new H(OplusThreadFactoryImpl.INSTANCE.buildNewThread("OplusBitmojiDownloadManager").getLooper());
        this.mDownloadManager = oplusBitmojiDownloadManager;
        this.mObserver = new OplusBitmojiObserver(new Handler((Looper) Dependency.sDependency.getDependencyInner(Dependency.BG_LOOPER)));
        this.mReceiver = new OplusBitmojiReceiver();
        this.mAlarmManager = (AlarmManager) context.getSystemService(AlarmManager.class);
    }

    private PendingIntent getCHeckUpdateStickerAlarmPendingIntent() {
        Intent intent = new Intent("com.oplus.systemui.aod.update_stickers");
        intent.setPackage(this.mContext.getPackageName());
        return PendingIntent.getBroadcast(this.mContext, 0, intent, 335544320);
    }

    public static OplusBitmojiHelper getInstance() {
        OplusBitmojiHelper oplusBitmojiHelper = sInstance;
        if (oplusBitmojiHelper != null) {
            return oplusBitmojiHelper;
        }
        LogUtil.e(LogUtil.TAG_AOD, "OplusBitmojiHelper", "not initial yet, call init before.");
        a$$ExternalSyntheticBUOutline0.m("not initial yet, call init before.");
        return null;
    }

    public static Uri getUriInner(String... strArr) {
        Uri.Builder builderAuthority = new Uri.Builder().scheme("content").authority("com.bitstrips.imoji.provider");
        for (String str : strArr) {
            builderAuthority.appendPath(str);
        }
        return builderAuthority.build();
    }

    public static boolean isClockBitmoji(Context context) {
        String defaultAodFolder = AodConstants.getDefaultAodFolder(context);
        String secureStringValue = AbsSettingsValueProxy.getSecureStringValue(context, "Setting_AodClockModeFolder", 0);
        if (!TextUtils.isEmpty(secureStringValue)) {
            AodApkUtil.getInstance(context).getClass();
            if (AodApkUtil.mIsAodInstalled) {
                String absolutePath = context.getFilesDir().getAbsolutePath();
                if (secureStringValue.contains(absolutePath) && new File(secureStringValue).exists()) {
                    AbsSettingsValueProxy.setSecureStringValue(context, "Setting_AodClockModeFolder", secureStringValue.substring(absolutePath.length() + 1), 0);
                }
            } else if (!new File(secureStringValue).exists()) {
                AbsSettingsValueProxy.setSecureStringValue(context, "Setting_AodClockModeFolder", defaultAodFolder, 0);
            }
            defaultAodFolder = secureStringValue;
        }
        FeatureOption.INSTANCE.getClass();
        return defaultAodFolder.equals(FeatureOption.isExpRegion() ? context.getString(R.string.aod_clock_bmj_style_exp) : context.getString(R.string.aod_clock_bmj_style));
    }

    public static boolean isDownloadViaMobile(Context context) {
        return context.getSharedPreferences("bitmoji_info_prefs", 0).getBoolean("download_via_mobile", true);
    }

    public final void avatarSet(boolean z) {
        this.mContext.getSharedPreferences("bitmoji_info_prefs", 0).edit().putBoolean("avatar_set", z).commit();
    }

    public final void cancelCheckUpdateStickerAlarm() {
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_AOD, "OplusBitmojiHelper", "cancelCheckUpdateStickerAlarm");
        }
        this.mAlarmManager.cancel(getCHeckUpdateStickerAlarmPendingIntent());
    }

    public final void checkVersion() {
        SharedPreferences sharedPreferences = this.mContext.getSharedPreferences("bitmoji_info_prefs", 0);
        int i = sharedPreferences.getInt("version", 0);
        if (i != 2) {
            if (i != 0) {
                if (i <= 2) {
                    if (LogUtil.getNormalDebug()) {
                        LogUtil.d(LogUtil.TAG_AOD, "OplusBitmojiHelper", "onUpgrade: oldVersion= " + i + ", currentVersion= 2");
                    }
                    if (i == 1 && getAvatarFile().exists()) {
                        avatarSet(true);
                    }
                    if (i != 2) {
                        this.mDownloadManager.showStickerUpdateNotificationIfPossible();
                    }
                } else if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_AOD, "OplusBitmojiHelper", "onDowngrade: oldVersion= " + i + ", currentVersion= 2");
                }
            }
            sharedPreferences.edit().putInt("version", 2).commit();
        }
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_AOD, "OplusBitmojiHelper", "version: 2");
        }
    }

    public final void clearStatusFromStore() {
        this.mContext.getSharedPreferences("bitmoji_info_prefs", 0).edit().remove("status_from_store").apply();
    }

    public File getAvatarFile() {
        return new File(getRootFolder(), Avatar.KEY_AVATAR);
    }

    public int getBitmojiDownloadStatus() {
        return this.mDownloadStatus;
    }

    public OplusBitmojiManager getBitmojiManager() {
        return this.mBitmojiManager;
    }

    public int getBitmojiStatus() {
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = this.mContext.getContentResolver().query(getStatusUri(), null, null, null);
                if (cursorQuery != null && cursorQuery.moveToNext()) {
                    String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("status"));
                    if ("no_access".equals(string)) {
                        cursorQuery.close();
                        return 3;
                    }
                    if ("no_avatar".equals(string)) {
                        cursorQuery.close();
                        return 2;
                    }
                    if ("ready".equals(string)) {
                        cursorQuery.close();
                        return 1;
                    }
                }
                if (cursorQuery == null) {
                    return 0;
                }
            } catch (Exception unused) {
                LogUtil.e(LogUtil.TAG_AOD, "OplusBitmojiHelper", "Fail to query data from bitmoji provider.");
                if (cursorQuery == null) {
                    return 0;
                }
            }
            cursorQuery.close();
            return 0;
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
    }

    public final void getBitmojiStatusWithCb(BitmojiCallback bitmojiCallback) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            bitmojiCallback.bitmojiStatusCallback(getBitmojiStatus());
            return;
        }
        OplusBitmojiHelper$$ExternalSyntheticLambda1 oplusBitmojiHelper$$ExternalSyntheticLambda1 = new OplusBitmojiHelper$$ExternalSyntheticLambda1();
        oplusBitmojiHelper$$ExternalSyntheticLambda1.f$0 = this;
        oplusBitmojiHelper$$ExternalSyntheticLambda1.f$1 = bitmojiCallback;
        VarHandle.storeStoreFence();
        AodThreadUtil.runOnWorkThread(oplusBitmojiHelper$$ExternalSyntheticLambda1);
    }

    public final String[] getImagesPathByPackId(String str) {
        File[] fileArrListFiles;
        File file = new File(getRootFolder(), str);
        if (!file.exists() || (fileArrListFiles = file.listFiles()) == null || fileArrListFiles.length <= 0) {
            return null;
        }
        String[] strArr = new String[fileArrListFiles.length];
        for (int i = 0; i < fileArrListFiles.length; i++) {
            strArr[i] = fileArrListFiles[i].toString();
        }
        return strArr;
    }

    public OplusBitmojiNotificationManager getNotificationManager() {
        return this.mNotificationManager;
    }

    public int getOpBitmojiStatus() throws JSONException {
        int bitmojiStatus = getBitmojiStatus();
        if (bitmojiStatus == 1) {
            return bitmojiStatus;
        }
        if (bitmojiStatus == 3 && !this.mContext.getSharedPreferences("bitmoji_info_prefs", 0).getBoolean("avatar_set", false)) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_AOD, "OplusBitmojiHelper", "status is no access but avatar is not set yet.");
            }
            bitmojiStatus = 2;
        }
        int statusFromStore = getStatusFromStore();
        if (statusFromStore != 0) {
            PagedTileLayout$2$$ExternalSyntheticOutline0.m(statusFromStore, "getStatusFromStore: ", LogUtil.TAG_AOD, "OplusBitmojiHelper");
        }
        if (statusFromStore == 1 || statusFromStore == 2) {
            return 4;
        }
        if (statusFromStore != 3) {
            return bitmojiStatus;
        }
        return 5;
    }

    public File getRootFolder() {
        return this.mContext.getDir("bitmojiAod", 0);
    }

    public Uri getSelfieUri() {
        return getUriInner("me");
    }

    public int getStatusFromStore() throws JSONException {
        String string = this.mContext.getSharedPreferences("bitmoji_info_prefs", 0).getString("status_from_store", null);
        if (!TextUtils.isEmpty(string)) {
            try {
                JSONObject jSONObject = new JSONObject(string);
                long j = jSONObject.getLong("timestemp");
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (jElapsedRealtime >= j && jElapsedRealtime - j <= 300000) {
                    String string2 = jSONObject.getString("action");
                    boolean zOptBoolean = jSONObject.optBoolean("success");
                    switch (string2.hashCode()) {
                        case -1349147213:
                            if (string2.equals("com.android.launcher.action.ACTION_PACKAGE_INSTALLING")) {
                                return 3;
                            }
                            break;
                        case -544688768:
                            if (string2.equals("com.android.launcher.action.ACTION_PACKAGE_DEQUEUED")) {
                                return zOptBoolean ? 5 : 4;
                            }
                            break;
                        case 595720104:
                            if (string2.equals("com.android.launcher.action.ACTION_PACKAGE_ENQUEUED")) {
                                return 1;
                            }
                            break;
                        case 2065788526:
                            if (string2.equals("com.android.launcher.action.ACTION_PACKAGE_DOWNLOADING")) {
                                return 2;
                            }
                            break;
                    }
                }
            } catch (JSONException unused) {
                LogUtil.e(LogUtil.TAG_AOD, "OplusBitmojiHelper", "getStatusFromStore occur error : JSONException");
            }
        }
        return 0;
    }

    public Uri getStatusUri() {
        return getUriInner("status");
    }

    public final boolean isApplyFirstTime() {
        return this.mContext.getSharedPreferences("bitmoji_info_prefs", 0).getBoolean("apply_first_time", true);
    }

    public final void migrateAvatarPreview() {
        AodApkUtil.getInstance(this.mContext).getClass();
        if (AodApkUtil.mIsAodInstalled) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_AOD, "OplusBitmojiHelper", "migrateAvatarPreview");
            }
            AodDataMigration.getInstance().bindAodService(1000, this.mContext);
        }
    }

    public final void registerBitmojiObserver() {
        if (this.mRegistered) {
            LogUtil.i(LogUtil.TAG_AOD, "OplusBitmojiHelper", "registerBitmojiObserver: already registered");
            return;
        }
        try {
            this.mContext.getContentResolver().registerContentObserver(getSelfieUri(), true, this.mObserver);
            LogUtil.i(LogUtil.TAG_AOD, "OplusBitmojiHelper", "registerBitmojiObserver: success");
            this.mRegistered = true;
        } catch (Exception unused) {
            LogUtil.e(LogUtil.TAG_AOD, "OplusBitmojiHelper", "registerBitmojiObserver: occur error");
        }
    }

    public final void registerCheckUpdateStickerAlarm() {
        boolean zIsApplyFirstTime = isApplyFirstTime();
        boolean z = !zIsApplyFirstTime;
        boolean zIsPackageInstalled = KeyguardSettingUtil.isPackageInstalled(this.mContext, "com.bitstrips.imoji");
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_AOD, "OplusBitmojiHelper", PriorityNestedScrollConnection$$ExternalSyntheticOutline0.m("registerCheckUpdateStickerAlarm: hasInstalled= ", ", hasApply= ", zIsPackageInstalled, z));
        }
        if (!zIsPackageInstalled || zIsApplyFirstTime) {
            return;
        }
        PendingIntent cHeckUpdateStickerAlarmPendingIntent = getCHeckUpdateStickerAlarmPendingIntent();
        Calendar calendar = Calendar.getInstance();
        calendar.add(2, 1);
        calendar.set(5, 1);
        calendar.clear(11);
        calendar.clear(12);
        calendar.clear(13);
        this.mAlarmManager.setExact(1, calendar.getTimeInMillis(), cHeckUpdateStickerAlarmPendingIntent);
    }

    public void setDownloadViaMobile(boolean z) {
        this.mContext.getSharedPreferences("bitmoji_info_prefs", 0).edit().putBoolean("download_via_mobile", z).commit();
        shouldNotifyDownloadStatusChange();
        OplusBitmojiDownloadManager oplusBitmojiDownloadManager = this.mDownloadManager;
        if (!z && oplusBitmojiDownloadManager.mNetworkObserver.mNetworkType != 0) {
            oplusBitmojiDownloadManager.stopAllTask();
        }
        oplusBitmojiDownloadManager.showStickerUpdateNotificationIfPossible();
    }

    public final void shouldNotifyDownloadStatusChange() {
        int downloadStatus = this.mDownloadManager.getDownloadStatus();
        if (this.mDownloadStatus != downloadStatus) {
            this.mDownloadStatus = downloadStatus;
            OplusBitmojiAodProvider.notifyDownloadStatusUpdate(this.mContext);
        }
    }
}
