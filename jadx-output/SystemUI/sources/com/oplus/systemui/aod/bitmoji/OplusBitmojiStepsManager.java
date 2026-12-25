package com.oplus.systemui.aod.bitmoji;

import android.app.AlarmManager;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.Log;
import androidx.car.app.model.TimerSpan$$ExternalSyntheticOutline0;
import com.google.android.collect.Lists;
import com.oplus.systemui.aod.proxy.AodSettingsValueProxy;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusBitmojiStepsManager implements AlarmManager.OnAlarmListener {
    private static final String STEPS_QUERY_TAG = "Bitmoji#StepsQuery";
    private static final String TAG = "OplusBitmojiSetpsHelper";
    private static OplusBitmojiStepsManager sInstance;
    private final AlarmManager mAlarmManager;
    private OplusBitmojiManager mBitmojiManager;
    private final Context mContext;
    public boolean mIsAodEnabled;
    public boolean mIsBitmojiAodEnabled;
    private final AodEnabledObserver mObserver;
    private Thread mQueryTask;
    public static final Companion Companion = new Companion();
    public static final Uri STEPS_INFO_CONTENT_URI = Uri.parse("content://com.oplus.healthservice.stepprovider/step_data");
    public static final Uri AOD_ENABLED_URI = Settings.Secure.getUriFor("Setting_AodSwitchEnable");
    public static final Uri BITMOJI_ENABLED_URI = Settings.Secure.getUriFor("Setting_AodClockModeFolder");
    private final ArrayList<WeakReference<StepsChangeCallBack>> mCallbacks = Lists.newArrayList();
    public int steps = -1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AodEnabledObserver extends ContentObserver {
        public AodEnabledObserver(Handler handler) {
            super(handler);
            onChange(true);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z, Uri uri) {
            super.onChange(z, uri);
            if (!Intrinsics.areEqual(uri, OplusBitmojiStepsManager.AOD_ENABLED_URI)) {
                if (Intrinsics.areEqual(uri, OplusBitmojiStepsManager.BITMOJI_ENABLED_URI)) {
                    OplusBitmojiStepsManager oplusBitmojiStepsManager = OplusBitmojiStepsManager.this;
                    oplusBitmojiStepsManager.mIsBitmojiAodEnabled = oplusBitmojiStepsManager.isBitmojiAodInUsed();
                    OplusBitmojiStepsManager oplusBitmojiStepsManager2 = OplusBitmojiStepsManager.this;
                    if (oplusBitmojiStepsManager2.mIsBitmojiAodEnabled && oplusBitmojiStepsManager2.isAodSwitchOn()) {
                        OplusBitmojiStepsManager.this.queryStepsIfNeeded();
                        return;
                    } else {
                        OplusBitmojiStepsManager.this.cancelSchedule();
                        return;
                    }
                }
                return;
            }
            OplusBitmojiStepsManager oplusBitmojiStepsManager3 = OplusBitmojiStepsManager.this;
            oplusBitmojiStepsManager3.mIsAodEnabled = oplusBitmojiStepsManager3.isAodSwitchOn();
            OplusBitmojiStepsManager oplusBitmojiStepsManager4 = OplusBitmojiStepsManager.this;
            if (!oplusBitmojiStepsManager4.mIsAodEnabled) {
                oplusBitmojiStepsManager4.cancelSchedule();
                return;
            }
            oplusBitmojiStepsManager4.mIsBitmojiAodEnabled = oplusBitmojiStepsManager4.isBitmojiAodInUsed();
            OplusBitmojiStepsManager oplusBitmojiStepsManager5 = OplusBitmojiStepsManager.this;
            if (oplusBitmojiStepsManager5.mIsBitmojiAodEnabled) {
                oplusBitmojiStepsManager5.queryStepsIfNeeded();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static /* synthetic */ void getInstance$annotations() {
        }

        public final OplusBitmojiStepsManager getInstance() {
            OplusBitmojiStepsManager oplusBitmojiStepsManager;
            synchronized (OplusBitmojiStepsManager.class) {
                oplusBitmojiStepsManager = OplusBitmojiStepsManager.sInstance;
            }
            return oplusBitmojiStepsManager;
        }

        public final void init(Context context, OplusBitmojiManager oplusBitmojiManager) {
            synchronized (OplusBitmojiStepsManager.class) {
                if (OplusBitmojiStepsManager.sInstance == null) {
                    OplusBitmojiStepsManager.sInstance = new OplusBitmojiStepsManager(context, oplusBitmojiManager);
                    return;
                }
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                    Log.d("SystemUi--Aod", "OplusBitmojiSetpsHelper-->already init.");
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface StepsChangeCallBack {
        void onStepsChange(int i);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.bitmoji.OplusBitmojiStepsManager$queryStepsIfNeeded$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ OplusBitmojiStepsManager this$0;

        @Override // java.lang.Runnable
        public final void run() {
            ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
            OplusBitmojiStepsManager oplusBitmojiStepsManager = this.this$0;
            OplusBitmojiStepsManager$queryStepsIfNeeded$1$future$1 oplusBitmojiStepsManager$queryStepsIfNeeded$1$future$1 = new OplusBitmojiStepsManager$queryStepsIfNeeded$1$future$1();
            oplusBitmojiStepsManager$queryStepsIfNeeded$1$future$1.this$0 = oplusBitmojiStepsManager;
            VarHandle.storeStoreFence();
            executorServiceNewSingleThreadExecutor.execute(new FutureTask(oplusBitmojiStepsManager$queryStepsIfNeeded$1$future$1));
            this.this$0.mQueryTask = null;
        }
    }

    public OplusBitmojiStepsManager(Context context, OplusBitmojiManager oplusBitmojiManager) {
        this.mContext = context;
        this.mAlarmManager = (AlarmManager) context.getSystemService(AlarmManager.class);
        this.mBitmojiManager = oplusBitmojiManager;
        AodEnabledObserver aodEnabledObserver = new AodEnabledObserver(oplusBitmojiManager.getHandler());
        this.mObserver = aodEnabledObserver;
        context.getContentResolver().registerContentObserver(BITMOJI_ENABLED_URI, false, aodEnabledObserver);
        context.getContentResolver().registerContentObserver(AOD_ENABLED_URI, false, aodEnabledObserver);
        if (isAodSwitchOn() && OplusBitmojiHelper.isClockBitmoji(context)) {
            queryStepsIfNeeded();
        }
    }

    public static final String access$getBeforeTime(OplusBitmojiStepsManager oplusBitmojiStepsManager) {
        Calendar calendar = Calendar.getInstance();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd-HH-mm");
        calendar.set(11, calendar.get(11) - 1);
        return simpleDateFormat.format(calendar.getTime());
    }

    public static final void access$startSchedule(OplusBitmojiStepsManager oplusBitmojiStepsManager, long j) {
        oplusBitmojiStepsManager.cancelSchedule();
        long jCurrentTimeMillis = j - System.currentTimeMillis();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            StringBuilder sbM = TimerSpan$$ExternalSyntheticOutline0.m(j, "startSchedule: nextQueryTime= ", ", delayTime= ");
            sbM.append(jCurrentTimeMillis);
            Log.d("SystemUi--Aod", "OplusBitmojiSetpsHelper-->".concat(sbM.toString()));
        }
        if (jCurrentTimeMillis > 0) {
            oplusBitmojiStepsManager.mAlarmManager.setExact(2, SystemClock.elapsedRealtime() + jCurrentTimeMillis, STEPS_QUERY_TAG, oplusBitmojiStepsManager, oplusBitmojiStepsManager.mBitmojiManager.getHandler());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getCurrentStringTime() {
        return new SimpleDateFormat("yyyy-MM-dd-HH-mm").format(Calendar.getInstance().getTime());
    }

    public static final OplusBitmojiStepsManager getInstance() {
        return Companion.getInstance();
    }

    public static final void init(Context context, OplusBitmojiManager oplusBitmojiManager) {
        Companion.init(context, oplusBitmojiManager);
    }

    public final void cancelSchedule() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            Log.d("SystemUi--Aod", "OplusBitmojiSetpsHelper-->cancelSchedule");
        }
        this.mAlarmManager.cancel(this);
    }

    public final int getSteps() {
        return this.steps;
    }

    public final boolean isAodSwitchOn() {
        return AodSettingsValueProxy.getAodSwitchEnable(this.mContext) == 1;
    }

    public final boolean isBitmojiAodInUsed() {
        return OplusBitmojiHelper.isClockBitmoji(this.mContext);
    }

    @Override // android.app.AlarmManager.OnAlarmListener
    public final void onAlarm() {
        queryStepsIfNeeded();
    }

    public final void queryStepsIfNeeded() {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        Thread thread = new Thread(anonymousClass1);
        this.mQueryTask = thread;
        thread.start();
    }

    public final void registerCallback(StepsChangeCallBack stepsChangeCallBack) {
        this.mCallbacks.add(new WeakReference<>(stepsChangeCallBack));
    }
}
