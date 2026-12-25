package com.oplus.systemui.aod.bitmoji.download;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.Log;
import com.android.compose.nestedscroll.PriorityNestedScrollConnection$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.R;
import com.android.systemui.doze.DozeLogger$$ExternalSyntheticOutline0;
import com.android.systemui.mediaprojection.permission.MediaProjectionPermissionActivity$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.policy.FlashlightControllerImpl$2$$ExternalSyntheticOutline0;
import com.oplus.systemui.aod.bitmoji.MdmLogger;
import com.oplus.systemui.aod.bitmoji.OplusBitmojiHelper;
import com.oplus.systemui.aod.bitmoji.OplusBitmojiNotificationManager;
import com.oplus.systemui.aod.bitmoji.download.OplusBitmojiNetworkTypeObserver;
import com.oplus.systemui.aod.bitmoji.download.item.Avatar;
import com.oplus.systemui.aod.bitmoji.download.item.LocalPack;
import com.oplus.systemui.aod.bitmoji.download.item.Pack;
import com.oplus.systemui.aod.bitmoji.triggers.BatteryTrigger;
import com.oplus.systemui.aod.bitmoji.triggers.LieInTrigger;
import com.oplus.systemui.aod.bitmoji.triggers.StationaryTrigger;
import com.oplus.systemui.aod.bitmoji.triggers.TGIFTrigger;
import com.oplus.systemui.aod.bitmoji.triggers.WalkingRunningTrigger;
import com.oplus.systemui.aod.bitmoji.triggers.WorkdayTrigger;
import com.oplus.systemui.aod.bitmoji.triggers.ZenModeTrigger;
import com.oplus.systemui.keyguard.data.personalise.PersonalityData;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.File;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusBitmojiDownloadManager {
    public static final HashMap DOWNLOAD_PACK_INFO;
    public H mBgHandler;
    public Context mContext;
    public OplusBitmojiDownloadInfo mDownloadInfo;
    public OplusBitmojiDownloader mDownloader;
    public AnonymousClass2 mNetworkCallback;
    public OplusBitmojiNetworkTypeObserver mNetworkObserver;
    public AnonymousClass1 mNotificationListener;
    public OplusBitmojiNotificationManager mNotificationManager;
    public PowerManager.WakeLock mWakeLock;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.bitmoji.download.OplusBitmojiDownloadManager$1, reason: invalid class name */
    public final class AnonymousClass1 implements OplusBitmojiNotificationManager.OnDownloadNotificationActionListener {
        public /* synthetic */ OplusBitmojiDownloadManager this$0;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.bitmoji.download.OplusBitmojiDownloadManager$2, reason: invalid class name */
    public final class AnonymousClass2 implements OplusBitmojiNetworkTypeObserver.OnNetworkTypeChangeListener {
        public /* synthetic */ OplusBitmojiDownloadManager this$0;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class H extends Handler {
        public H(Looper looper) {
            super(looper);
        }

        /* JADX WARN: Removed duplicated region for block: B:133:0x027a  */
        /* JADX WARN: Removed duplicated region for block: B:82:0x0148  */
        @Override // android.os.Handler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void handleMessage(android.os.Message r20) throws java.lang.Throwable {
            /*
                Method dump skipped, instructions count: 786
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.aod.bitmoji.download.OplusBitmojiDownloadManager.H.handleMessage(android.os.Message):void");
        }
    }

    static {
        HashMap map = new HashMap();
        DOWNLOAD_PACK_INFO = map;
        map.put("mornin", "time");
        map.put("afternoon", "time");
        map.put("evening", "time");
        map.put("night", "time");
        map.put("weekday", "date");
        map.put("weekend", "date");
        map.put("sun", PersonalityData.WEATHER_LIVE_CLOCK);
        map.put("cloud", PersonalityData.WEATHER_LIVE_CLOCK);
        map.put("rain", PersonalityData.WEATHER_LIVE_CLOCK);
        map.put("snow", PersonalityData.WEATHER_LIVE_CLOCK);
        map.put("tunes", "music");
        map.put("watching", "video");
        map.put("gaming", "gaming");
        map.put("camera", "camera");
        map.put("front_camera", "front_camera");
        map.put("messaging", "messaging");
        map.put(BatteryTrigger.BATTERY_LOW, "battery");
        map.put(BatteryTrigger.CHARGING, "battery");
        map.put(ZenModeTrigger.TRIGGER_ID, ZenModeTrigger.TRIGGER_ID);
        map.put(WorkdayTrigger.TRIGGER_ID, WorkdayTrigger.TRIGGER_ID);
        map.put(LieInTrigger.TRIGGER_ID, LieInTrigger.TRIGGER_ID);
        map.put(StationaryTrigger.TRIGGER_ID, StationaryTrigger.TRIGGER_ID);
        map.put(WalkingRunningTrigger.TRIGGER_ID, WalkingRunningTrigger.TRIGGER_ID);
        map.put(TGIFTrigger.TRIGGER_ID, TGIFTrigger.TRIGGER_ID);
    }

    public static void createPackDirIfNeeded(String str) {
        File file = new File(OplusBitmojiHelper.getInstance().getRootFolder(), str);
        if (file.exists() || file.mkdirs()) {
            return;
        }
        Log.e("OplusBitmojiDownloadManager", "createPackDirIfNeeded: failed. packId= " + str);
    }

    public final boolean checkAccessAvaiable(int i, boolean z) {
        if (i == -1) {
            i = OplusBitmojiHelper.getInstance().getBitmojiStatus();
        }
        if (i != 1) {
            if (LogUtil.getNormalDebug()) {
                MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m(i, "checkAccessAvaiable: fail! status= ", LogUtil.TAG_AOD, "OplusBitmojiDownloadManager");
            }
            return false;
        }
        OplusBitmojiNetworkTypeObserver oplusBitmojiNetworkTypeObserver = this.mNetworkObserver;
        if (oplusBitmojiNetworkTypeObserver.mNetworkType != -1) {
            if (!z) {
                boolean zIsDownloadViaMobile = OplusBitmojiHelper.isDownloadViaMobile(this.mContext);
                if (oplusBitmojiNetworkTypeObserver.mNetworkType == 0 && !zIsDownloadViaMobile) {
                    Log.d("OplusBitmojiDownloadManager", "user choose wifi-only, but current network type is mobile");
                }
            }
            return true;
        }
        Log.d("OplusBitmojiDownloadManager", "network unavailable");
        Log.d("OplusBitmojiDownloadManager", "checkAccessAvaiable: network is not available or fit");
        return false;
    }

    public final void checkIfPackNeedsToDownload(String str, boolean z) {
        H h = this.mBgHandler;
        if (this.mDownloadInfo.isPackNeedsUpdateOrDownload(str)) {
            wakeLockAcquire();
            h.sendMessage(h.obtainMessage(3, z ? 1 : 0, 0, str));
        } else if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_AOD, "OplusBitmojiDownloadManager", "pack " + str + " no needs to download");
        }
    }

    public final ArrayList getDownloadPackList(boolean z) {
        OplusBitmojiDownloadInfo oplusBitmojiDownloadInfo = this.mDownloadInfo;
        boolean zIsDownloadViaMobile = OplusBitmojiHelper.isDownloadViaMobile(this.mContext);
        OplusBitmojiNetworkTypeObserver oplusBitmojiNetworkTypeObserver = this.mNetworkObserver;
        boolean z2 = oplusBitmojiNetworkTypeObserver.mNetworkType == 0;
        ArrayList arrayList = new ArrayList();
        if (oplusBitmojiNetworkTypeObserver.mNetworkType == -1) {
            return arrayList;
        }
        if (!z2 || zIsDownloadViaMobile || z) {
            for (Map.Entry entry : DOWNLOAD_PACK_INFO.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                if (z || !z2 || "time".equals(str2) || "date".equals(str2)) {
                    if (oplusBitmojiDownloadInfo.isPackNeedsUpdateOrDownload(str)) {
                        arrayList.add(str);
                    }
                }
            }
            if (!z && z2) {
                String activePack = OplusBitmojiHelper.getInstance().getBitmojiManager().getActivePack();
                if (!TextUtils.isEmpty(activePack) && !arrayList.contains(activePack) && oplusBitmojiDownloadInfo.isPackNeedsUpdateOrDownload(activePack)) {
                    arrayList.add(activePack);
                }
            }
        }
        return arrayList;
    }

    public int getDownloadStatus() {
        int i = 0;
        boolean z = this.mNetworkObserver.mNetworkType == 1;
        boolean zIsDownloadViaMobile = OplusBitmojiHelper.isDownloadViaMobile(this.mContext);
        if (hasNewOrUpdateData(true) && !z && !zIsDownloadViaMobile) {
            OplusBitmojiDownloader oplusBitmojiDownloader = this.mDownloader;
            synchronized (oplusBitmojiDownloader.mDownloadMap) {
                Iterator it = oplusBitmojiDownloader.mForceMap.entrySet().iterator();
                while (it.hasNext()) {
                    if (((Boolean) ((Map.Entry) it.next()).getValue()).booleanValue()) {
                        if (LogUtil.getNormalDebug()) {
                            LogUtil.d(LogUtil.TAG_AOD, "OplusBitmojiDownloadManager", "has force download task");
                        }
                    }
                }
                return 2;
            }
        }
        ArrayList<String> downloadingList = this.mDownloader.getDownloadingList();
        if (downloadingList.size() <= 0) {
            return 0;
        }
        int size = downloadingList.size();
        while (i < size) {
            String str = downloadingList.get(i);
            i++;
            Pack pack = (Pack) this.mDownloadInfo.mPackMap.get(str);
            if (pack != null && (pack.mIsNew || pack.mNeedsUpdate)) {
                return 3;
            }
        }
        return 1;
    }

    public final boolean hasNewOrUpdateData(boolean z) {
        return getDownloadPackList(z).size() > 0 || this.mDownloadInfo.isAvatarNeedsUpdate();
    }

    public final boolean isOwnerClockBitmoji() {
        return KeyguardUpdateMonitor.getCurrentUser() == 0 && OplusBitmojiHelper.isClockBitmoji(this.mContext);
    }

    public final void logUpdateStickerEvent(boolean z) {
        int i = z ? 3 : this.mNetworkObserver.mNetworkType == 0 ? 1 : 2;
        MdmLogger mdmLogger = MdmLogger.getInstance(this.mContext);
        mdmLogger.getClass();
        mdmLogger.doCounterAndSave("update_how@" + i, null);
    }

    public final void onDownloadFail(String str) {
        if (LogUtil.getNormalDebug()) {
            FlashlightControllerImpl$2$$ExternalSyntheticOutline0.m("onDownloadFail: key= ", str, LogUtil.TAG_AOD, "OplusBitmojiDownloadManager");
        }
        this.mNotificationManager.updateDownloadNotification();
        wakeLockRelease();
    }

    public final void onDownloadSuccess(String str) {
        if (LogUtil.getNormalDebug()) {
            FlashlightControllerImpl$2$$ExternalSyntheticOutline0.m("onDownloadSuccess: key= ", str, LogUtil.TAG_AOD, "OplusBitmojiDownloadManager");
        }
        this.mNotificationManager.updateDownloadNotification();
        wakeLockRelease();
    }

    public final void prepare() {
        this.mNetworkObserver.prepare();
        OplusBitmojiDownloadInfo oplusBitmojiDownloadInfo = this.mDownloadInfo;
        oplusBitmojiDownloadInfo.getClass();
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_AOD, "OplusBitmojiDownloadInfo", "prepare");
        }
        SharedPreferences sharedPreferences = oplusBitmojiDownloadInfo.mContext.getSharedPreferences("bitmoji_info_prefs", 0);
        Map<String, ?> all = sharedPreferences.getAll();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (!TextUtils.isEmpty(key)) {
                if (key.startsWith("pack_")) {
                    String strSubstring = key.substring(5);
                    if (DOWNLOAD_PACK_INFO.containsKey(strSubstring)) {
                        try {
                            JSONObject jSONObject = new JSONObject((String) value);
                            oplusBitmojiDownloadInfo.mPackMap.put(strSubstring, (BatteryTrigger.BATTERY_LOW.equals(strSubstring) || BatteryTrigger.CHARGING.equals(strSubstring)) ? new LocalPack(jSONObject) : new Pack(jSONObject));
                        } catch (JSONException e) {
                            Log.e("OplusBitmojiDownloadInfo", "parse pack error", e);
                        }
                    } else if (OplusBitmojiHelper.getInstance() != null) {
                        arrayList.add(key);
                        File file = new File(OplusBitmojiHelper.getInstance().getRootFolder(), strSubstring);
                        if (file.exists()) {
                            file.delete();
                        }
                    }
                } else if (key.equals(Avatar.KEY_AVATAR)) {
                    oplusBitmojiDownloadInfo.mAvatar.setNeedsUpdate(((Boolean) value).booleanValue());
                }
            }
        }
        if (arrayList.size() > 0) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_AOD, "OplusBitmojiDownloadInfo", "prepare: remove invalid data. " + arrayList);
            }
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                editorEdit.remove((String) obj);
            }
            editorEdit.apply();
        }
        boolean z = oplusBitmojiDownloadInfo.mPackMap.size() > 0;
        for (String str : DOWNLOAD_PACK_INFO.keySet()) {
            if (!oplusBitmojiDownloadInfo.mPackMap.containsKey(str)) {
                if (BatteryTrigger.BATTERY_LOW.equals(str) || BatteryTrigger.CHARGING.equals(str)) {
                    oplusBitmojiDownloadInfo.mPackMap.put(str, new LocalPack(str, z));
                } else {
                    oplusBitmojiDownloadInfo.mPackMap.put(str, new Pack(str, z));
                }
            }
        }
    }

    public final void showStickerUpdateNotificationIfPossible() {
        OplusBitmojiNotificationManager oplusBitmojiNotificationManager = this.mNotificationManager;
        if (isOwnerClockBitmoji()) {
            boolean zIsDownloadViaMobile = OplusBitmojiHelper.isDownloadViaMobile(this.mContext);
            boolean z = this.mNetworkObserver.mNetworkType == 0;
            if (hasNewOrUpdateData(true) && !zIsDownloadViaMobile && z) {
                oplusBitmojiNotificationManager.updateNotificationInner(3, R.string.op_bitmoji_sticker_update_title, R.string.op_bitmoji_sticker_update_msg);
            } else {
                oplusBitmojiNotificationManager.removeStickerUpdateNotification();
            }
        }
    }

    public final void startDownloadAll(boolean z, boolean z2) {
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_AOD, "OplusBitmojiDownloadManager", PriorityNestedScrollConnection$$ExternalSyntheticOutline0.m("startDownloadAll: force= ", ", contentChange= ", z, z2));
        }
        OplusBitmojiHelper oplusBitmojiHelper = OplusBitmojiHelper.getInstance();
        OplusBitmojiDownloadManager$$ExternalSyntheticLambda1 oplusBitmojiDownloadManager$$ExternalSyntheticLambda1 = new OplusBitmojiDownloadManager$$ExternalSyntheticLambda1();
        oplusBitmojiDownloadManager$$ExternalSyntheticLambda1.f$0 = this;
        oplusBitmojiDownloadManager$$ExternalSyntheticLambda1.f$1 = z;
        oplusBitmojiDownloadManager$$ExternalSyntheticLambda1.f$2 = z2;
        VarHandle.storeStoreFence();
        oplusBitmojiHelper.getBitmojiStatusWithCb(oplusBitmojiDownloadManager$$ExternalSyntheticLambda1);
    }

    public final void startDownloadAvatar(boolean z) {
        if (LogUtil.getNormalDebug()) {
            MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m("startDownloadAvatar: force= ", LogUtil.TAG_AOD, "OplusBitmojiDownloadManager", z);
        }
        OplusBitmojiHelper oplusBitmojiHelper = OplusBitmojiHelper.getInstance();
        OplusBitmojiDownloadManager$$ExternalSyntheticLambda2 oplusBitmojiDownloadManager$$ExternalSyntheticLambda2 = new OplusBitmojiDownloadManager$$ExternalSyntheticLambda2(0);
        oplusBitmojiDownloadManager$$ExternalSyntheticLambda2.f$0 = this;
        oplusBitmojiDownloadManager$$ExternalSyntheticLambda2.f$1 = z;
        VarHandle.storeStoreFence();
        oplusBitmojiHelper.getBitmojiStatusWithCb(oplusBitmojiDownloadManager$$ExternalSyntheticLambda2);
    }

    public final void stopAllTask() {
        H h = this.mBgHandler;
        h.removeCallbacksAndMessages(null);
        if (!this.mDownloader.hasUndoneTask()) {
            wakeLockRelease();
        } else {
            wakeLockAcquire();
            h.sendEmptyMessage(4);
        }
    }

    public final void wakeLockAcquire() {
        if (this.mWakeLock.isHeld()) {
            return;
        }
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_AOD, "OplusBitmojiDownloadManager", "wakeLockAcquire()");
        }
        this.mWakeLock.acquire();
    }

    public final void wakeLockRelease() {
        if (!this.mWakeLock.isHeld() || this.mBgHandler.hasMessagesOrCallbacks()) {
            return;
        }
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_AOD, "OplusBitmojiDownloadManager", "wakeLockRelease()");
        }
        this.mWakeLock.release();
    }

    public final void startDownloadAll(String str, boolean z) {
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_AOD, "OplusBitmojiDownloadManager", DozeLogger$$ExternalSyntheticOutline0.m("startDownloadAll: force= ", ", reason= ", str, z));
        }
        if (hasNewOrUpdateData(z)) {
            startDownloadAll(z, false);
        }
    }
}
