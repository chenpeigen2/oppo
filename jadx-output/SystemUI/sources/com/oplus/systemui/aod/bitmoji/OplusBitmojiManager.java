package com.oplus.systemui.aod.bitmoji;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.text.TextUtils;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.statusbar.policy.FlashlightControllerImpl$2$$ExternalSyntheticOutline0;
import com.oplus.systemui.aod.bitmoji.download.OplusBitmojiDownloadManager;
import com.oplus.systemui.aod.bitmoji.download.OplusBitmojiDownloadManager$$ExternalSyntheticLambda0;
import com.oplus.systemui.aod.bitmoji.triggers.LieInTrigger;
import com.oplus.systemui.aod.bitmoji.triggers.MusicTrigger;
import com.oplus.systemui.aod.bitmoji.triggers.StationaryTrigger;
import com.oplus.systemui.aod.bitmoji.triggers.TGIFTrigger;
import com.oplus.systemui.aod.bitmoji.triggers.VideoTrigger;
import com.oplus.systemui.aod.bitmoji.triggers.WalkingRunningTrigger;
import com.oplus.systemui.aod.bitmoji.triggers.WorkdayTrigger;
import com.oplus.systemui.aod.bitmoji.triggers.ZenModeTrigger;
import com.oplus.systemui.aod.bitmoji.triggers.base.DelayTrigger;
import com.oplus.systemui.aod.bitmoji.triggers.base.Trigger;
import com.oplus.systemui.keyguard.data.personalise.PersonalityData;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class OplusBitmojiManager {
    public static final String[] CASUAL_TRIGGERS_ID = {"time", "date", PersonalityData.WEATHER_LIVE_CLOCK};
    public static final String[] USER_TRIGGERS_ID = {"battery", ZenModeTrigger.TRIGGER_ID, "gaming", "camera", "music", WalkingRunningTrigger.TRIGGER_ID, StationaryTrigger.TRIGGER_ID, "messaging", "front_camera", TGIFTrigger.TRIGGER_ID, WorkdayTrigger.TRIGGER_ID, LieInTrigger.TRIGGER_ID, "video"};
    public final Context mContext;
    public Trigger mCurrentTrigger;
    public final Handler mHandler;
    public String mLastPackId;
    public final ArrayList mListeners;
    public final MdmLogger mMdmLogger;
    public final HashMap mTriggers;
    public final KeyguardUpdateMonitorCallback mUpdateCallback;
    public KeyguardUpdateMonitor mUpdateMonitor;
    public final OplusBitmojiManager$$ExternalSyntheticLambda0 mUpdateUI;
    public PowerManager.WakeLock mWakeLock;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.bitmoji.OplusBitmojiManager$1, reason: invalid class name */
    public final class AnonymousClass1 extends KeyguardUpdateMonitorCallback {
        public /* synthetic */ OplusBitmojiManager this$0;

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onTimeChanged() {
            OplusBitmojiManager oplusBitmojiManager = this.this$0;
            OplusBitmojiManager$$ExternalSyntheticLambda0 oplusBitmojiManager$$ExternalSyntheticLambda0 = oplusBitmojiManager.mUpdateUI;
            Handler handler = oplusBitmojiManager.mHandler;
            if (handler != null) {
                handler.removeCallbacks(oplusBitmojiManager$$ExternalSyntheticLambda0);
                handler.post(oplusBitmojiManager$$ExternalSyntheticLambda0);
            }
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onUserUnlocked() {
            OplusBitmojiManager oplusBitmojiManager = this.this$0;
            Handler handler = oplusBitmojiManager.mHandler;
            if (handler == null) {
                LogUtil.i(LogUtil.TAG_AOD, "OplusBitmojiManager", "onUserUnlocked: handler is null");
                return;
            }
            OplusBitmojiManager$$ExternalSyntheticLambda0 oplusBitmojiManager$$ExternalSyntheticLambda0 = new OplusBitmojiManager$$ExternalSyntheticLambda0(1);
            oplusBitmojiManager$$ExternalSyntheticLambda0.f$0 = oplusBitmojiManager;
            VarHandle.storeStoreFence();
            handler.post(oplusBitmojiManager$$ExternalSyntheticLambda0);
        }
    }

    public OplusBitmojiManager(Context context) {
        OplusBitmojiManager$$ExternalSyntheticLambda0 oplusBitmojiManager$$ExternalSyntheticLambda0 = new OplusBitmojiManager$$ExternalSyntheticLambda0(0);
        oplusBitmojiManager$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mUpdateUI = oplusBitmojiManager$$ExternalSyntheticLambda0;
        this.mTriggers = new HashMap();
        this.mListeners = new ArrayList();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUpdateCallback = anonymousClass1;
        this.mContext = context;
        synchronized (OplusBitmojiHelper.class) {
            if (OplusBitmojiHelper.sInstance == null) {
                OplusBitmojiHelper oplusBitmojiHelper = new OplusBitmojiHelper(context, this);
                OplusBitmojiHelper.sInstance = oplusBitmojiHelper;
                synchronized (oplusBitmojiHelper) {
                    try {
                        if (!oplusBitmojiHelper.mInitialized) {
                            oplusBitmojiHelper.mDownloadManager.prepare();
                            oplusBitmojiHelper.mDownloadStatus = oplusBitmojiHelper.mDownloadManager.getDownloadStatus();
                            oplusBitmojiHelper.checkVersion();
                            oplusBitmojiHelper.mInitialized = true;
                        }
                    } finally {
                    }
                }
            } else {
                LogUtil.w(LogUtil.TAG_AOD, "OplusBitmojiHelper", "already init.");
            }
        }
        MdmLogger mdmLogger = MdmLogger.getInstance(context);
        this.mMdmLogger = mdmLogger;
        mdmLogger.onOwnerClockChanged();
        this.mHandler = new Handler(Looper.getMainLooper());
    }

    public final void computeCurrentTrigger(Trigger trigger) {
        for (int i = 0; i < 13; i++) {
            Trigger trigger2 = (Trigger) this.mTriggers.get(USER_TRIGGERS_ID[i]);
            if (trigger2 != null && trigger2.isActive() && trigger2 != trigger) {
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_AOD, "OplusBitmojiManager", "some user trigger event still active");
                }
                this.mCurrentTrigger = trigger2;
                return;
            }
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i2 = calendar.get(11);
        int i3 = (calendar.get(13) * 1000) + (calendar.get(12) * 60000) + (i2 * 3600000);
        int i4 = i3 / Trigger.IMAGE_PER_TIME;
        int i5 = !((Trigger) this.mTriggers.get(PersonalityData.WEATHER_LIVE_CLOCK)).isActive() ? 2 : 3;
        int i6 = (i4 / Trigger.IMAGES_PER_SET) % i5;
        Trigger trigger3 = (Trigger) this.mTriggers.get(CASUAL_TRIGGERS_ID[i6]);
        this.mCurrentTrigger = trigger3;
        trigger3.prepare();
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_AOD, "OplusBitmojiManager", Fragment$5$$ExternalSyntheticOutline0.m(FloatList$$ExternalSyntheticOutline0.m("computeCurrentTrigger: current= ", i3, i4, ", playCount= ", ", casualListSize= "), i5, i6, ", triggerIndex= "));
        }
    }

    public String getActivePack() {
        Trigger trigger = this.mCurrentTrigger;
        if (trigger != null) {
            return trigger.getCurrentPackId();
        }
        return null;
    }

    public Object[] getAodImage() {
        Object[] objArr = new Object[2];
        objArr[0] = getActivePack();
        Trigger trigger = this.mCurrentTrigger;
        if (trigger != null) {
            String imagePath = trigger.getImagePath();
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_AOD, "OplusBitmojiManager", "mCurrentTrigger : " + this.mCurrentTrigger + " , image path : " + imagePath);
            }
            if (imagePath != null) {
                objArr[1] = imagePath;
            } else if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_AOD, "OplusBitmojiManager", "getAodImage: path is null");
            }
        } else if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_AOD, "OplusBitmojiManager", "getAodImage: currentTrigger is null");
        }
        if (objArr[1] == null) {
            objArr[1] = Integer.valueOf(R.drawable.op_bitmoji_default);
        }
        return objArr;
    }

    public Handler getHandler() {
        return this.mHandler;
    }

    public KeyguardUpdateMonitor getKeyguardUpdateMonitor() {
        return this.mUpdateMonitor;
    }

    public PowerManager.WakeLock getWakeLock() {
        return this.mWakeLock;
    }

    public final void onImagePackUpdate(String str, String str2) {
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_AOD, "OplusBitmojiManager", CursorUtil$$ExternalSyntheticOutline0.m("onImagePackUpdate: triggerId= ", str, ", packId= ", str2));
        }
        OplusBitmojiManager$$ExternalSyntheticLambda1 oplusBitmojiManager$$ExternalSyntheticLambda1 = new OplusBitmojiManager$$ExternalSyntheticLambda1();
        oplusBitmojiManager$$ExternalSyntheticLambda1.f$0 = this;
        oplusBitmojiManager$$ExternalSyntheticLambda1.f$1 = str;
        oplusBitmojiManager$$ExternalSyntheticLambda1.f$2 = str2;
        VarHandle.storeStoreFence();
        this.mHandler.post(oplusBitmojiManager$$ExternalSyntheticLambda1);
    }

    public final void onSenerioChangedIfPossible() {
        String activePack = getActivePack();
        if (TextUtils.isEmpty(activePack)) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_AOD, "OplusBitmojiManager", "onSenerioChangedIfPossible: currentActivePackId is null");
                return;
            }
            return;
        }
        if (TextUtils.equals(this.mLastPackId, activePack)) {
            return;
        }
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_AOD, "OplusBitmojiManager", Fragment$5$$ExternalSyntheticOutline0.m(this.mLastPackId, ", current = ", activePack, new StringBuilder("onSenerioChangedIfPossible: last= ")));
        }
        this.mLastPackId = activePack;
        OplusBitmojiDownloadManager oplusBitmojiDownloadManager = OplusBitmojiHelper.getInstance().mDownloadManager;
        if (oplusBitmojiDownloadManager.isOwnerClockBitmoji()) {
            if (LogUtil.getNormalDebug()) {
                FlashlightControllerImpl$2$$ExternalSyntheticOutline0.m("startDownloadPackIfPossible: ", activePack, LogUtil.TAG_AOD, "OplusBitmojiDownloadManager");
            }
            OplusBitmojiHelper oplusBitmojiHelper = OplusBitmojiHelper.getInstance();
            OplusBitmojiDownloadManager$$ExternalSyntheticLambda0 oplusBitmojiDownloadManager$$ExternalSyntheticLambda0 = new OplusBitmojiDownloadManager$$ExternalSyntheticLambda0();
            oplusBitmojiDownloadManager$$ExternalSyntheticLambda0.f$0 = oplusBitmojiDownloadManager;
            oplusBitmojiDownloadManager$$ExternalSyntheticLambda0.f$1 = activePack;
            VarHandle.storeStoreFence();
            oplusBitmojiHelper.getBitmojiStatusWithCb(oplusBitmojiDownloadManager$$ExternalSyntheticLambda0);
        }
        this.mMdmLogger.logStickerEvent(this.mCurrentTrigger);
    }

    public final void onTriggerChanged(String str, boolean z) {
        Trigger trigger;
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_AOD, "OplusBitmojiManager", KeyguardLogger$$ExternalSyntheticOutline0.m("onTriggerChanged: triggerId= ", str, ", added= ", z));
        }
        Trigger trigger2 = this.mCurrentTrigger;
        Trigger trigger3 = (Trigger) this.mTriggers.get(str);
        if (trigger3 != null) {
            Trigger trigger4 = this.mCurrentTrigger;
            boolean z2 = true;
            int i = 0;
            if (z) {
                if (trigger3 == trigger4) {
                    if (LogUtil.getNormalDebug()) {
                        LogUtil.d(LogUtil.TAG_AOD, "OplusBitmojiManager", "onTriggerChanged: same as current, do nothing");
                    }
                } else if (trigger3.getPriority() < trigger2.getPriority()) {
                    if (LogUtil.getNormalDebug()) {
                        LogUtil.d(LogUtil.TAG_AOD, "OplusBitmojiManager", "onTriggerChanged: priority is not bigger than old one");
                    }
                    if (trigger3 instanceof DelayTrigger) {
                        ((DelayTrigger) trigger3).reset$1();
                    }
                } else if (((trigger3 instanceof MusicTrigger) && (trigger2 instanceof VideoTrigger)) ? !((VideoTrigger) trigger2).isActiveInner() : true) {
                    this.mCurrentTrigger = trigger3;
                    trigger3.prepare();
                } else if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_AOD, "OplusBitmojiManager", "onTriggerChanged: " + trigger2 + " can not be kicked out by " + trigger3);
                }
                z2 = false;
            } else if (trigger3 == trigger4) {
                computeCurrentTrigger(trigger3);
                z2 = false;
            } else if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_AOD, "OplusBitmojiManager", "onTriggerChanged: not currentTrigger, do nothing");
            }
            onSenerioChangedIfPossible();
            if (z2 || trigger2 == (trigger = this.mCurrentTrigger)) {
                return;
            }
            if (z) {
                if (trigger instanceof DelayTrigger) {
                    for (Trigger trigger5 : this.mTriggers.values()) {
                        if (trigger5 != this.mCurrentTrigger && (trigger5 instanceof DelayTrigger)) {
                            ((DelayTrigger) trigger5).reset$1();
                        }
                    }
                } else if (trigger2 instanceof DelayTrigger) {
                    ((DelayTrigger) trigger2).reset$1();
                }
            }
            synchronized (this.mListeners) {
                try {
                    ArrayList arrayList = this.mListeners;
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        if (obj != null) {
                            throw new ClassCastException();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            OplusBitmojiAodProvider.notifyTriggerChanged(this.mContext);
        }
    }
}
