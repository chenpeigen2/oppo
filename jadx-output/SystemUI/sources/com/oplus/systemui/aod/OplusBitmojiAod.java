package com.oplus.systemui.aod;

import android.app.ActivityManager;
import android.content.Context;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.hardware.camera2.CameraManager;
import android.os.PowerManager;
import android.os.UserHandle;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.Dependency;
import com.android.systemui.R;
import com.android.systemui.statusbar.policy.FlashlightControllerImpl$2$$ExternalSyntheticOutline0;
import com.oplus.systemui.aod.bitmoji.OplusBitmojiHelper;
import com.oplus.systemui.aod.bitmoji.OplusBitmojiManager;
import com.oplus.systemui.aod.bitmoji.OplusBitmojiNotificationManager;
import com.oplus.systemui.aod.bitmoji.OplusBitmojiStepsManager;
import com.oplus.systemui.aod.bitmoji.download.OplusBitmojiDownloadInfo;
import com.oplus.systemui.aod.bitmoji.download.OplusBitmojiDownloadManager;
import com.oplus.systemui.aod.bitmoji.download.item.Pack;
import com.oplus.systemui.aod.bitmoji.triggers.BatteryTrigger;
import com.oplus.systemui.aod.bitmoji.triggers.CameraTrigger;
import com.oplus.systemui.aod.bitmoji.triggers.DateTrigger;
import com.oplus.systemui.aod.bitmoji.triggers.GameTrigger;
import com.oplus.systemui.aod.bitmoji.triggers.GameTrigger.GameObserver;
import com.oplus.systemui.aod.bitmoji.triggers.LieInTrigger;
import com.oplus.systemui.aod.bitmoji.triggers.MusicTrigger;
import com.oplus.systemui.aod.bitmoji.triggers.PhoneTrigger;
import com.oplus.systemui.aod.bitmoji.triggers.SelfiesTrigger;
import com.oplus.systemui.aod.bitmoji.triggers.StationaryTrigger;
import com.oplus.systemui.aod.bitmoji.triggers.TGIFTrigger;
import com.oplus.systemui.aod.bitmoji.triggers.TimeTrigger;
import com.oplus.systemui.aod.bitmoji.triggers.VideoTrigger;
import com.oplus.systemui.aod.bitmoji.triggers.WalkingRunningTrigger;
import com.oplus.systemui.aod.bitmoji.triggers.WeatherTrigger;
import com.oplus.systemui.aod.bitmoji.triggers.WorkdayTrigger;
import com.oplus.systemui.aod.bitmoji.triggers.ZenModeTrigger;
import com.oplus.systemui.aod.bitmoji.triggers.base.Trigger;
import com.oplus.systemui.keyguard.data.personalise.PersonalityData;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.FlavorOneFeatureOption;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.utils.AppInfoUtil;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.collections.ArraysKt___ArraysJvmKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusBitmojiAod {
    public static final Companion Companion = new Companion();
    private static OplusBitmojiAod instance;
    private final Context context;
    private OplusBitmojiManager mBitmojiManager;

    public OplusBitmojiAod(Context context) {
        this.context = context;
    }

    public final void dump(PrintWriter printWriter, String[] strArr) {
        String str;
        if (strArr.length >= 2 && OplusBitmojiNotificationManager.VALUES_BITMOJI.equals(strArr[1])) {
            strArr = (String[]) ArraysKt___ArraysJvmKt.copyOfRange(strArr, 2, strArr.length);
        }
        OplusBitmojiManager oplusBitmojiManager = this.mBitmojiManager;
        if (oplusBitmojiManager != null) {
            if (strArr == null || strArr.length <= 0) {
                str = null;
            } else {
                str = strArr[0];
                if (strArr.length > 1 && oplusBitmojiManager.mTriggers.get(str) != null) {
                    ((Trigger) oplusBitmojiManager.mTriggers.get(str)).dynamicConfig(strArr);
                }
            }
            printWriter.println("OplusBitmojiManager:");
            printWriter.println("version: 2");
            printWriter.println("CurrentTrigger:");
            Trigger trigger = oplusBitmojiManager.mCurrentTrigger;
            if (trigger != null) {
                trigger.dump(printWriter, strArr);
            }
            if (oplusBitmojiManager.mTriggers.get(str) != null) {
                printWriter.println("-----------------------------------------------");
                printWriter.println("trigger: " + str);
                ((Trigger) oplusBitmojiManager.mTriggers.get(str)).dump(printWriter, strArr);
                printWriter.println("-----------------------------------------------");
            } else {
                printWriter.println();
                printWriter.println("PRINT ALL TRIGGERS:");
                printWriter.println("-----------------------------------------------");
                Iterator it = oplusBitmojiManager.mTriggers.entrySet().iterator();
                while (it.hasNext()) {
                    ((Trigger) ((Map.Entry) it.next()).getValue()).dump(printWriter, strArr);
                    printWriter.println("-----------------------------------------------");
                }
            }
            printWriter.println();
            printWriter.println("app version: " + AppInfoUtil.getVersion(oplusBitmojiManager.mContext, "com.bitstrips.imoji"));
            printWriter.println();
            OplusBitmojiDownloadManager oplusBitmojiDownloadManager = OplusBitmojiHelper.getInstance().mDownloadManager;
            oplusBitmojiDownloadManager.getClass();
            printWriter.println("OplusBitmojiDownloadManager:");
            OplusBitmojiDownloadInfo oplusBitmojiDownloadInfo = oplusBitmojiDownloadManager.mDownloadInfo;
            oplusBitmojiDownloadInfo.getClass();
            printWriter.println("  OplusBitmojiDownloadInfo:");
            printWriter.println("    Avatar: " + oplusBitmojiDownloadInfo.mAvatar.toString());
            if (oplusBitmojiDownloadInfo.mPackMap.size() == 0) {
                printWriter.println("    packMap is empty");
                return;
            }
            Iterator it2 = oplusBitmojiDownloadInfo.mPackMap.values().iterator();
            while (it2.hasNext()) {
                printWriter.println("    Pack[" + ((Pack) it2.next()).toString() + "]");
            }
        }
    }

    public final Context getContext() {
        return this.context;
    }

    public final void init() {
        FeatureOption.INSTANCE.getClass();
        if (!FeatureOption.isExpRegion() || (FeatureOption.isLightOs() && KeyguardFeatureOption.INSTANCE.getSKeyguardLightOsLevel() != 1)) {
            FlavorOneFeatureOption.INSTANCE.getClass();
            if (!FlavorOneFeatureOption.isFlavorOneDeviceExp()) {
                return;
            }
        }
        this.mBitmojiManager = new OplusBitmojiManager(this.context);
    }

    public final void onBootCompleted() {
        OplusBitmojiManager oplusBitmojiManager = this.mBitmojiManager;
        if (oplusBitmojiManager != null) {
            LogUtil.i(LogUtil.TAG_AOD, "OplusBitmojiManager", "onBootCompleted");
            OplusBitmojiHelper.getInstance().clearStatusFromStore();
            OplusBitmojiHelper.getInstance().registerBitmojiObserver();
            if (OplusBitmojiStepsManager.getInstance().isBitmojiAodInUsed() && OplusBitmojiStepsManager.getInstance().isAodSwitchOn()) {
                OplusBitmojiStepsManager.getInstance().queryStepsIfNeeded();
            }
            KeyguardUpdateMonitor keyguardUpdateMonitor = oplusBitmojiManager.mUpdateMonitor;
            if (keyguardUpdateMonitor == null || !keyguardUpdateMonitor.mUserManager.isUserUnlocked(0)) {
                return;
            }
            OplusBitmojiHelper.getInstance().registerCheckUpdateStickerAlarm();
        }
    }

    public final void start() throws Resources.NotFoundException {
        OplusBitmojiManager oplusBitmojiManager = this.mBitmojiManager;
        if (oplusBitmojiManager != null) {
            oplusBitmojiManager.mUpdateMonitor = (KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class);
            OplusBitmojiStepsManager.init(oplusBitmojiManager.mContext, OplusBitmojiHelper.getInstance().getBitmojiManager());
            PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) oplusBitmojiManager.mContext.getSystemService("power")).newWakeLock(1, "Trigger:check");
            oplusBitmojiManager.mWakeLock = wakeLockNewWakeLock;
            wakeLockNewWakeLock.setReferenceCounted(false);
            oplusBitmojiManager.mTriggers.put("time", new TimeTrigger(oplusBitmojiManager.mContext, oplusBitmojiManager));
            oplusBitmojiManager.mTriggers.put("date", new DateTrigger(oplusBitmojiManager.mContext, oplusBitmojiManager));
            oplusBitmojiManager.mTriggers.put(PersonalityData.WEATHER_LIVE_CLOCK, new WeatherTrigger(oplusBitmojiManager.mContext, oplusBitmojiManager));
            oplusBitmojiManager.mTriggers.put("music", new MusicTrigger(oplusBitmojiManager.mContext, oplusBitmojiManager));
            HashMap map = oplusBitmojiManager.mTriggers;
            Context context = oplusBitmojiManager.mContext;
            VideoTrigger videoTrigger = new VideoTrigger(context, oplusBitmojiManager);
            videoTrigger.mUsing = new AtomicBoolean(false);
            videoTrigger.mPlayStart2 = new AtomicLong(-1L);
            videoTrigger.mWhitelist = new ArrayList();
            String[] stringArray = context.getResources().getStringArray(R.array.op_bitmoji_video_whitelist);
            if (stringArray != null && stringArray.length > 0) {
                for (String str : stringArray) {
                    videoTrigger.mWhitelist.add(str);
                }
            }
            videoTrigger.mActivityManager = (ActivityManager) context.getSystemService("activity");
            map.put("video", videoTrigger);
            HashMap map2 = oplusBitmojiManager.mTriggers;
            GameTrigger gameTrigger = new GameTrigger(oplusBitmojiManager.mContext, oplusBitmojiManager);
            GameTrigger.GameObserver gameObserver = gameTrigger.new GameObserver(oplusBitmojiManager.getHandler());
            gameTrigger.mObserver = gameObserver;
            gameObserver.onChange(true);
            map2.put("gaming", gameTrigger);
            HashMap map3 = oplusBitmojiManager.mTriggers;
            Context context2 = oplusBitmojiManager.mContext;
            CameraTrigger cameraTrigger = new CameraTrigger(context2, oplusBitmojiManager);
            cameraTrigger.mCameraCallback = new CameraManager.AvailabilityCallback() { // from class: com.oplus.systemui.aod.bitmoji.triggers.CameraTrigger.1
                public AnonymousClass1() {
                }

                public final void onCameraClosed(String str2) {
                    if (LogUtil.getNormalDebug()) {
                        FlashlightControllerImpl$2$$ExternalSyntheticOutline0.m("onCameraClosed: cameraId= ", str2, LogUtil.TAG_AOD, CameraTrigger.this.mTag);
                    }
                    boolean zEquals = "1".equals(str2);
                    if (!zEquals) {
                        CameraTrigger.this.mCameraOpenBack = false;
                    }
                    CameraTrigger cameraTrigger2 = CameraTrigger.this;
                    boolean z = cameraTrigger2.mCameraOpenBack;
                    if (z && !zEquals) {
                        cameraTrigger2.onTriggerChanged("camera", true);
                    } else {
                        if (z) {
                            return;
                        }
                        cameraTrigger2.onTriggerChanged("camera", false);
                    }
                }

                public final void onCameraOpened(String str2, String str3) {
                    if (LogUtil.getNormalDebug()) {
                        LogUtil.d(LogUtil.TAG_AOD, CameraTrigger.this.mTag, CursorUtil$$ExternalSyntheticOutline0.m("onCameraOpened: cameraId= ", str2, ", packageId= ", str3));
                    }
                    boolean zEquals = "1".equals(str2);
                    CameraTrigger cameraTrigger2 = CameraTrigger.this;
                    if (zEquals) {
                        cameraTrigger2.mCameraOpenBack = false;
                    } else {
                        cameraTrigger2.mCameraOpenBack = true;
                    }
                    boolean z = cameraTrigger2.mCameraOpenBack;
                    if (z && !zEquals) {
                        cameraTrigger2.onTriggerChanged("camera", true);
                    } else {
                        if (z) {
                            return;
                        }
                        cameraTrigger2.onTriggerChanged("camera", false);
                    }
                }
            };
            cameraTrigger.mCameraManager = (CameraManager) context2.getSystemService("camera");
            map3.put("camera", cameraTrigger);
            oplusBitmojiManager.mTriggers.put("front_camera", new SelfiesTrigger(oplusBitmojiManager.mContext, oplusBitmojiManager));
            oplusBitmojiManager.mTriggers.put("messaging", new PhoneTrigger(oplusBitmojiManager.mContext, oplusBitmojiManager));
            oplusBitmojiManager.mTriggers.put(ZenModeTrigger.TRIGGER_ID, new ZenModeTrigger(oplusBitmojiManager.mContext, oplusBitmojiManager));
            oplusBitmojiManager.mTriggers.put(WalkingRunningTrigger.TRIGGER_ID, new WalkingRunningTrigger(oplusBitmojiManager.mContext, oplusBitmojiManager));
            oplusBitmojiManager.mTriggers.put(StationaryTrigger.TRIGGER_ID, new StationaryTrigger(oplusBitmojiManager.mContext, oplusBitmojiManager));
            oplusBitmojiManager.mTriggers.put("battery", new BatteryTrigger(oplusBitmojiManager.mContext, oplusBitmojiManager));
            oplusBitmojiManager.mTriggers.put(WorkdayTrigger.TRIGGER_ID, new WorkdayTrigger(oplusBitmojiManager.mContext, oplusBitmojiManager));
            oplusBitmojiManager.mTriggers.put(LieInTrigger.TRIGGER_ID, new LieInTrigger(oplusBitmojiManager.mContext, oplusBitmojiManager));
            oplusBitmojiManager.mTriggers.put(TGIFTrigger.TRIGGER_ID, new TGIFTrigger(oplusBitmojiManager.mContext, oplusBitmojiManager));
            oplusBitmojiManager.computeCurrentTrigger(null);
            oplusBitmojiManager.onSenerioChangedIfPossible();
            Iterator it = oplusBitmojiManager.mTriggers.values().iterator();
            while (it.hasNext()) {
                ((Trigger) it.next()).init();
            }
            oplusBitmojiManager.mUpdateMonitor.registerCallback(oplusBitmojiManager.mUpdateCallback);
            OplusBitmojiHelper oplusBitmojiHelper = OplusBitmojiHelper.getInstance();
            oplusBitmojiHelper.getClass();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
            intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
            intentFilter.addAction("com.android.launcher.action.ACTION_PACKAGE_ENQUEUED");
            intentFilter.addAction("com.android.launcher.action.ACTION_PACKAGE_DOWNLOADING");
            intentFilter.addAction("com.android.launcher.action.ACTION_PACKAGE_INSTALLING");
            intentFilter.addAction("com.android.launcher.action.ACTION_PACKAGE_DEQUEUED");
            intentFilter.addDataScheme("package");
            Context context3 = oplusBitmojiHelper.mContext;
            OplusBitmojiHelper.OplusBitmojiReceiver oplusBitmojiReceiver = oplusBitmojiHelper.mReceiver;
            UserHandle userHandle = UserHandle.OWNER;
            context3.registerReceiverAsUser(oplusBitmojiReceiver, userHandle, intentFilter, null, null, 2);
            oplusBitmojiHelper.mContext.registerReceiverAsUser(oplusBitmojiHelper.mReceiver, userHandle, new IntentFilter("com.oplus.systemui.aod.update_stickers"), null, null, 2);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public final OplusBitmojiAod getInstance(Context context) {
            OplusBitmojiAod companion;
            OplusBitmojiAod companion2 = getInstance();
            if (companion2 != null) {
                return companion2;
            }
            synchronized (OplusBitmojiAod.class) {
                Companion companion3 = OplusBitmojiAod.Companion;
                companion = companion3.getInstance();
                if (companion == null) {
                    companion = new OplusBitmojiAod(context);
                    companion3.setInstance(companion);
                }
            }
            return companion;
        }

        public final void setInstance(OplusBitmojiAod oplusBitmojiAod) {
            OplusBitmojiAod.instance = oplusBitmojiAod;
        }

        public final OplusBitmojiAod getInstance() {
            return OplusBitmojiAod.instance;
        }
    }
}
