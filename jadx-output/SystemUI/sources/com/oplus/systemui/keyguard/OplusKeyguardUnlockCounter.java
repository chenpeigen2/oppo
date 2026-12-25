package com.oplus.systemui.keyguard;

import android.app.AlarmManager;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import android.text.format.DateUtils;
import android.util.Log;
import android.util.Pair;
import androidx.car.app.model.TimerSpan$$ExternalSyntheticOutline0;
import com.android.internal.widget.LockPatternUtils;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.systemui.Dependency;
import com.oplus.systemui.ext.BaseAodPluginCallImplExt;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ReflectionUtils;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.nio.charset.StandardCharsets;
import java.time.DateTimeException;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Stack;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class OplusKeyguardUnlockCounter {
    private static final String SETTINGS_KEY_UNLOCK_COUNT = "kgd_unlock_count";
    private static final String STATISTICS_UNLOCK_BASE_TIME = "06:00";
    private static final int SYNC_DURATION = 1800000;
    private static final String SYNC_FROM_DISK_TAG = "OplusKeyguardUnlockCounterExImpl-SYNC";
    private static final String TAG = "OplusKeyguardUnlockCounterExImpl";
    private static final long TOTAL_MILLISECONDS_A_DAY = 86400000;
    private static final int TOTAL_MINUTES_A_HOUR = 60;
    private static final int TOTAL_SECONDS_A_HOUR = 3600;
    private static final int TOTAL_SECONDS_UNLOCK_BASE_TIME = 21600;
    private static final String UNLOCK_RECORD_FILE_NAME = "unlockData";
    private AlarmManager.OnAlarmListener mAlarmListener;
    private AlarmManager mAlarmManager;
    private Context mContext;
    private H mHandler;
    private UnlockEvent mLastEvent;
    private KeyguardUpdateMonitorCallback mMonitorCallback;
    private OpRelativeTimeHelper mRelativeTimeHelper;
    private static final DateTimeFormatter UNLOCK_BASE_TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm");
    private static volatile OplusKeyguardUnlockCounter sInstance = null;
    private Object mLock = new Object();
    private ArrayList<IKeyguardUnlockCounterListener> mListeners = new ArrayList<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.OplusKeyguardUnlockCounter$1, reason: invalid class name */
    public final class AnonymousClass1 extends KeyguardUpdateMonitorCallback {
        public /* synthetic */ OplusKeyguardUnlockCounter this$0;

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onTimeChanged() {
            this.this$0.timestamp();
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onUserSwitchComplete(int i) {
            OplusKeyguardUnlockCounter oplusKeyguardUnlockCounter = this.this$0;
            H h = oplusKeyguardUnlockCounter.mHandler;
            OplusKeyguardUnlockCounter$$ExternalSyntheticLambda0 oplusKeyguardUnlockCounter$$ExternalSyntheticLambda0 = new OplusKeyguardUnlockCounter$$ExternalSyntheticLambda0(3);
            oplusKeyguardUnlockCounter$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            h.post(oplusKeyguardUnlockCounter$$ExternalSyntheticLambda0);
            if (i == 0) {
                oplusKeyguardUnlockCounter.doSync();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.OplusKeyguardUnlockCounter$2, reason: invalid class name */
    public final class AnonymousClass2 implements AlarmManager.OnAlarmListener {
        public /* synthetic */ OplusKeyguardUnlockCounter this$0;

        @Override // android.app.AlarmManager.OnAlarmListener
        public final void onAlarm() {
            FeatureOption.INSTANCE.getClass();
            if (FeatureOption.isPanicVersion()) {
                Log.d(OplusKeyguardUnlockCounter.TAG, "onAlarm");
            }
            this.this$0.doSync();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class H extends Handler {
        public H(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i = message.what;
            OplusKeyguardUnlockCounter oplusKeyguardUnlockCounter = OplusKeyguardUnlockCounter.this;
            if (i == 0) {
                oplusKeyguardUnlockCounter.syncRecordFromDisk();
            } else {
                if (i != 1) {
                    return;
                }
                oplusKeyguardUnlockCounter.writeToDisk((UnlockEvent) message.obj);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public interface IKeyguardUnlockCounterListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class UnlockEvent {
        public final long mTriggerTime;
        public final int mType;

        public UnlockEvent(int i, long j) {
            this.mType = i;
            this.mTriggerTime = j;
        }

        public static UnlockEvent parse(String str) {
            String[] strArrSplit;
            if (TextUtils.isEmpty(str) || (strArrSplit = str.split("\\|")) == null || strArrSplit.length != 2) {
                return null;
            }
            try {
                return new UnlockEvent(Integer.parseInt(strArrSplit[0]), Long.parseLong(strArrSplit[1]));
            } catch (NumberFormatException unused) {
                Log.e(OplusKeyguardUnlockCounter.TAG, "parse error: ".concat(str));
                return null;
            }
        }

        public final String toString() {
            return String.format("%d|%d", Integer.valueOf(this.mType), Long.valueOf(this.mTriggerTime)).toString();
        }
    }

    public OplusKeyguardUnlockCounter(Context context) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mMonitorCallback = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mAlarmListener = anonymousClass2;
        this.mContext = context;
        this.mHandler = new H((Looper) Dependency.sDependency.getDependencyInner(Dependency.BG_LOOPER));
        this.mAlarmManager = (AlarmManager) context.getSystemService(AlarmManager.class);
        this.mRelativeTimeHelper = new OpRelativeTimeHelper(context);
        Handler handler = new Handler(Looper.getMainLooper());
        OplusKeyguardUnlockCounter$$ExternalSyntheticLambda0 oplusKeyguardUnlockCounter$$ExternalSyntheticLambda0 = new OplusKeyguardUnlockCounter$$ExternalSyntheticLambda0(1);
        oplusKeyguardUnlockCounter$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        handler.post(oplusKeyguardUnlockCounter$$ExternalSyntheticLambda0);
        doSync();
    }

    private static int convertToSeconds(String str) {
        if (TextUtils.isEmpty(str)) {
            return TOTAL_SECONDS_UNLOCK_BASE_TIME;
        }
        try {
            LocalTime localTime = LocalTime.parse(str, UNLOCK_BASE_TIME_FORMAT);
            return (localTime.getMinute() * 60) + (localTime.getHour() * TOTAL_SECONDS_A_HOUR);
        } catch (DateTimeException e) {
            Log.e(TAG, "convertToSeconds occur parse exception", e);
            return TOTAL_SECONDS_UNLOCK_BASE_TIME;
        }
    }

    private void dispatchUnlockDataChanged() {
        Object obj;
        if (validUser()) {
            synchronized (this.mListeners) {
                try {
                    if (this.mListeners.size() == 0) {
                        return;
                    }
                    ArrayList<IKeyguardUnlockCounterListener> arrayList = this.mListeners;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        IKeyguardUnlockCounterListener iKeyguardUnlockCounterListener = arrayList.get(i);
                        i++;
                        IKeyguardUnlockCounterListener iKeyguardUnlockCounterListener2 = iKeyguardUnlockCounterListener;
                        if (iKeyguardUnlockCounterListener2 != null && (obj = ((BaseAodPluginCallImplExt.AnonymousClass1) iKeyguardUnlockCounterListener2).this$0.mUnlockRecordObserver) != null) {
                            ReflectionUtils.methodInvoke(obj, "onUnlockDataChanged");
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doSync() {
        H h = this.mHandler;
        OplusKeyguardUnlockCounter$$ExternalSyntheticLambda0 oplusKeyguardUnlockCounter$$ExternalSyntheticLambda0 = new OplusKeyguardUnlockCounter$$ExternalSyntheticLambda0(0);
        oplusKeyguardUnlockCounter$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        h.post(oplusKeyguardUnlockCounter$$ExternalSyntheticLambda0);
        this.mHandler.sendEmptyMessage(0);
    }

    private long getBeginTime(long j) {
        if (j > TOTAL_MILLISECONDS_A_DAY) {
            return j - TOTAL_MILLISECONDS_A_DAY;
        }
        return 0L;
    }

    public static OplusKeyguardUnlockCounter getInstance(Context context) {
        if (sInstance == null) {
            synchronized (OplusKeyguardUnlockCounter.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new OplusKeyguardUnlockCounter(context);
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    private static long getStatisticsInterval() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iConvertToSeconds = convertToSeconds(STATISTICS_UNLOCK_BASE_TIME);
        int i = iConvertToSeconds / TOTAL_SECONDS_A_HOUR;
        int i2 = (iConvertToSeconds - (i * TOTAL_SECONDS_A_HOUR)) / 60;
        int iConvertToSeconds2 = convertToSeconds(jCurrentTimeMillis);
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(jCurrentTimeMillis);
        if (iConvertToSeconds2 - iConvertToSeconds >= 0) {
            calendar.set(11, i);
            calendar.set(12, i2);
            calendar.set(13, 0);
        } else {
            calendar.add(5, -1);
            calendar.set(11, i);
            calendar.set(12, i2);
            calendar.set(13, 0);
        }
        long timeInMillis = jCurrentTimeMillis - calendar.getTimeInMillis();
        if (timeInMillis < 0) {
            return 0L;
        }
        return timeInMillis;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$new$0() {
        ((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).registerCallback(this.mMonitorCallback);
    }

    public static String logFormatTime(long j) {
        return DateUtils.formatElapsedTime(j / 1000);
    }

    private void reportEvent(boolean z, long j) {
        if (!validUser()) {
            Log.i(TAG, "not user owner, do not record!!!");
            return;
        }
        this.mHandler.sendMessage(this.mHandler.obtainMessage(1, new UnlockEvent(!z ? 1 : 0, this.mRelativeTimeHelper.getBeginTime() + j)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0035, code lost:
    
        com.oplusos.systemui.common.feature.FeatureOption.INSTANCE.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x003e, code lost:
    
        if (com.oplusos.systemui.common.feature.FeatureOption.isPanicVersion() == false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0040, code lost:
    
        android.util.Log.w(com.oplus.systemui.keyguard.OplusKeyguardUnlockCounter.TAG, "retrieveInStack: event invalid: " + r3.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005e, code lost:
    
        r4.clear();
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0062, code lost:
    
        r0.close();
     */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0080 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean retrieveInStack(java.util.Stack<com.oplus.systemui.keyguard.OplusKeyguardUnlockCounter.UnlockEvent> r4, long r5, long r7) throws java.lang.Throwable {
        /*
            r3 = this;
            java.lang.String r5 = "OplusKeyguardUnlockCounterExImpl"
            java.io.File r6 = new java.io.File
            android.content.Context r3 = r3.mContext
            java.io.File r3 = r3.getFilesDir()
            java.lang.String r0 = "unlockData"
            r6.<init>(r3, r0)
            boolean r3 = r6.exists()
            if (r3 == 0) goto L84
            r3 = 0
            java.io.BufferedReader r0 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L6e java.lang.Exception -> L72
            java.io.FileReader r1 = new java.io.FileReader     // Catch: java.lang.Throwable -> L6e java.lang.Exception -> L72
            java.nio.charset.Charset r2 = java.nio.charset.StandardCharsets.UTF_8     // Catch: java.lang.Throwable -> L6e java.lang.Exception -> L72
            r1.<init>(r6, r2)     // Catch: java.lang.Throwable -> L6e java.lang.Exception -> L72
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L6e java.lang.Exception -> L72
        L23:
            java.lang.String r3 = r0.readLine()     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5c
            if (r3 == 0) goto L6a
            com.oplus.systemui.keyguard.OplusKeyguardUnlockCounter$UnlockEvent r3 = com.oplus.systemui.keyguard.OplusKeyguardUnlockCounter.UnlockEvent.parse(r3)     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5c
            if (r3 == 0) goto L23
            long r1 = r3.mTriggerTime     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5c
            int r6 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r6 <= 0) goto L66
            com.oplusos.systemui.common.feature.FeatureOption r6 = com.oplusos.systemui.common.feature.FeatureOption.INSTANCE     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5c
            r6.getClass()     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5c
            boolean r6 = com.oplusos.systemui.common.feature.FeatureOption.isPanicVersion()     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5c
            if (r6 == 0) goto L5e
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5c
            r6.<init>()     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5c
            java.lang.String r7 = "retrieveInStack: event invalid: "
            r6.append(r7)     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5c
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5c
            r6.append(r3)     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5c
            java.lang.String r3 = r6.toString()     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5c
            android.util.Log.w(r5, r3)     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5c
            goto L5e
        L5a:
            r3 = move-exception
            goto L7e
        L5c:
            r3 = move-exception
            goto L75
        L5e:
            r4.clear()     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5c
            r3 = 0
            r0.close()     // Catch: java.lang.Exception -> L65
        L65:
            return r3
        L66:
            r4.push(r3)     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5c
            goto L23
        L6a:
            r0.close()     // Catch: java.lang.Exception -> L84
            goto L84
        L6e:
            r4 = move-exception
            r0 = r3
            r3 = r4
            goto L7e
        L72:
            r4 = move-exception
            r0 = r3
            r3 = r4
        L75:
            java.lang.String r4 = "syncRecordFromDisk: read file occur error"
            android.util.Log.e(r5, r4, r3)     // Catch: java.lang.Throwable -> L5a
            if (r0 == 0) goto L84
            goto L6a
        L7e:
            if (r0 == 0) goto L83
            r0.close()     // Catch: java.lang.Exception -> L83
        L83:
            throw r3
        L84:
            r3 = 1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.OplusKeyguardUnlockCounter.retrieveInStack(java.util.Stack, long, long):boolean");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startSchedule() {
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isPanicVersion()) {
            Log.d(TAG, "startSchedule");
        }
        this.mAlarmManager.setExact(3, SystemClock.elapsedRealtime() + 1800000, SYNC_FROM_DISK_TAG, this.mAlarmListener, this.mHandler);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopSchedule() {
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isPanicVersion()) {
            Log.d(TAG, "stopSchedule");
        }
        this.mAlarmManager.cancel(this.mAlarmListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void syncRecordFromDisk() {
        OplusKeyguardUnlockCounter oplusKeyguardUnlockCounter;
        Exception exc;
        Throwable th;
        PrintWriter printWriter;
        PrintWriter printWriter2;
        UnlockEvent unlockEventPop;
        int i;
        synchronized (this.mLock) {
            PrintWriter printWriter3 = null;
            String str = null;
            PrintWriter printWriter4 = null;
            try {
                this.mLastEvent = null;
                File file = new File(this.mContext.getFilesDir(), UNLOCK_RECORD_FILE_NAME);
                if (file.exists()) {
                    long beginTime = this.mRelativeTimeHelper.getBeginTime() + SystemClock.elapsedRealtime();
                    long beginTime2 = getBeginTime(beginTime);
                    FeatureOption.INSTANCE.getClass();
                    if (FeatureOption.isPanicVersion()) {
                        Log.d(TAG, "syncRecordFromDisk: currentElapsedTime= " + logFormatTime(beginTime) + ", beginTime= " + logFormatTime(beginTime2));
                    }
                    Stack<UnlockEvent> stack = new Stack<>();
                    oplusKeyguardUnlockCounter = this;
                    oplusKeyguardUnlockCounter.retrieveInStack(stack, beginTime2, beginTime);
                    file.delete();
                    if (!stack.empty()) {
                        ArrayList arrayList = new ArrayList();
                        UnlockEvent unlockEvent = null;
                        while (!stack.empty() && ((i = (unlockEventPop = stack.pop()).mType) != 0 || unlockEventPop.mTriggerTime > beginTime2)) {
                            if (unlockEvent == null || unlockEvent.mType != i) {
                                arrayList.add(unlockEventPop);
                                unlockEvent = unlockEventPop;
                            } else {
                                FeatureOption.INSTANCE.getClass();
                                if (FeatureOption.isPanicVersion()) {
                                    Log.w(TAG, "syncRecordFromDisk: filter out unpair event. " + String.format("%d|%s", Integer.valueOf(unlockEventPop.mType), logFormatTime(unlockEventPop.mTriggerTime)));
                                }
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            try {
                                oplusKeyguardUnlockCounter.mLastEvent = (UnlockEvent) arrayList.get(0);
                                try {
                                    try {
                                        printWriter2 = new PrintWriter(new FileWriter(file, StandardCharsets.UTF_8, true));
                                    } catch (Throwable th2) {
                                        th = th2;
                                        printWriter = printWriter3;
                                    }
                                } catch (Exception e) {
                                    exc = e;
                                }
                            } catch (Exception unused) {
                            }
                            try {
                                int size = arrayList.size() - 1;
                                while (size >= 0) {
                                    String string = ((UnlockEvent) arrayList.get(size)).toString();
                                    printWriter2.println(string);
                                    size--;
                                    str = string;
                                }
                                printWriter2.close();
                                printWriter3 = str;
                            } catch (Exception e2) {
                                exc = e2;
                                printWriter4 = printWriter2;
                                Log.e(TAG, "syncRecordFromDisk: write file occur error", exc);
                                printWriter3 = printWriter4;
                                if (printWriter4 != null) {
                                    printWriter4.close();
                                    printWriter3 = printWriter4;
                                }
                                oplusKeyguardUnlockCounter.dispatchUnlockDataChanged();
                            } catch (Throwable th3) {
                                th = th3;
                                printWriter = printWriter2;
                                if (printWriter == null) {
                                    throw th;
                                }
                                try {
                                    printWriter.close();
                                    throw th;
                                } catch (Exception unused2) {
                                    throw th;
                                }
                            }
                        }
                    }
                } else {
                    oplusKeyguardUnlockCounter = this;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        oplusKeyguardUnlockCounter.dispatchUnlockDataChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void timestamp() {
        OpRelativeTimeHelper opRelativeTimeHelper = this.mRelativeTimeHelper;
        opRelativeTimeHelper.mContext.getSharedPreferences("unlockcounter_prefs", 0).edit().putLong("last_elapsed_real_time", SystemClock.elapsedRealtime() + opRelativeTimeHelper.mBeginTime).apply();
        OpRelativeTimeHelper opRelativeTimeHelper2 = this.mRelativeTimeHelper;
        opRelativeTimeHelper2.getClass();
        opRelativeTimeHelper2.mContext.getSharedPreferences("unlockcounter_prefs", 0).edit().putString("last_active_time", OpRelativeTimeHelper.TIMESTAMP_FORMAT.format(Calendar.getInstance().getTime())).apply();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: updateUnlockCountSettings, reason: merged with bridge method [inline-methods] */
    public void lambda$notifyUnlockCounter$1() {
        try {
            int size = retrieveRecords(getRelativeTime(SystemClock.elapsedRealtime()), getStatisticsInterval()).size();
            Settings.Secure.putInt(this.mContext.getContentResolver(), SETTINGS_KEY_UNLOCK_COUNT, size);
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d(TAG, "updateUnlockCountSettings count:" + size);
            }
        } catch (Exception e) {
            KgdLogUtil.e(TAG, "updateUnlockCountSettings fail=" + e.getMessage());
        }
    }

    private boolean validUser() {
        return KeyguardUpdateMonitor.getCurrentUser() == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void writeToDisk(UnlockEvent unlockEvent) {
        PrintWriter printWriter;
        synchronized (this.mLock) {
            try {
                FeatureOption.INSTANCE.getClass();
                if (FeatureOption.isPanicVersion()) {
                    Log.d(TAG, "writeToDisk: event= ".concat(String.format("%d|%s", Integer.valueOf(unlockEvent.mType), logFormatTime(unlockEvent.mTriggerTime))));
                }
                UnlockEvent unlockEvent2 = this.mLastEvent;
                if (unlockEvent2 != null && unlockEvent2.mType == unlockEvent.mType) {
                    Log.d(TAG, "writeToDisk: same event type, abandon.");
                    return;
                }
                this.mLastEvent = unlockEvent;
                File file = new File(this.mContext.getFilesDir(), UNLOCK_RECORD_FILE_NAME);
                if (!file.exists()) {
                    try {
                        file.createNewFile();
                    } catch (Exception e) {
                        Log.e(TAG, "writeToDisk: create file failed!", e);
                        return;
                    }
                }
                PrintWriter printWriter2 = null;
                try {
                    try {
                        try {
                            printWriter = new PrintWriter(new FileWriter(file, StandardCharsets.UTF_8, true));
                        } catch (Exception e2) {
                            e = e2;
                        }
                    } catch (Throwable th) {
                        th = th;
                    }
                } catch (Exception unused) {
                }
                try {
                    printWriter.println(unlockEvent.toString());
                    printWriter.close();
                } catch (Exception e3) {
                    e = e3;
                    printWriter2 = printWriter;
                    Log.e(TAG, "writeToDisk: occur error", e);
                    if (printWriter2 != null) {
                        printWriter2.close();
                    }
                    dispatchUnlockDataChanged();
                } catch (Throwable th2) {
                    th = th2;
                    printWriter2 = printWriter;
                    if (printWriter2 != null) {
                        try {
                            printWriter2.close();
                        } catch (Exception unused2) {
                        }
                    }
                    throw th;
                }
                dispatchUnlockDataChanged();
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public void addListener(IKeyguardUnlockCounterListener iKeyguardUnlockCounterListener) {
        if (iKeyguardUnlockCounterListener == null || !validUser()) {
            return;
        }
        synchronized (this.mListeners) {
            try {
                if (!this.mListeners.contains(iKeyguardUnlockCounterListener)) {
                    this.mListeners.add(iKeyguardUnlockCounterListener);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        dispatchUnlockDataChanged();
    }

    public long getRelativeTime(long j) {
        return this.mRelativeTimeHelper.getBeginTime() + j;
    }

    public void notifyUnlockCounter(boolean z) {
        reportEvent(z, SystemClock.elapsedRealtime());
        if (z) {
            return;
        }
        H h = this.mHandler;
        OplusKeyguardUnlockCounter$$ExternalSyntheticLambda0 oplusKeyguardUnlockCounter$$ExternalSyntheticLambda0 = new OplusKeyguardUnlockCounter$$ExternalSyntheticLambda0(2);
        oplusKeyguardUnlockCounter$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        h.post(oplusKeyguardUnlockCounter$$ExternalSyntheticLambda0);
    }

    public void onShuttingDown() {
        reportEvent(true, SystemClock.elapsedRealtime());
        timestamp();
    }

    public void removeListener(IKeyguardUnlockCounterListener iKeyguardUnlockCounterListener) {
        if (iKeyguardUnlockCounterListener == null) {
            return;
        }
        synchronized (this.mListeners) {
            this.mListeners.remove(iKeyguardUnlockCounterListener);
        }
    }

    public ArrayList<Pair<Long, Long>> retrieveRecords(long j, long j2) {
        long j3 = j > j2 ? j - j2 : 0L;
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isPanicVersion()) {
            StringBuilder sbM = TimerSpan$$ExternalSyntheticOutline0.m(j3, "retrieveRecords: beginTime= ", ", currentElapsedTime= ");
            sbM.append(j);
            Log.d(TAG, sbM.toString());
        }
        ArrayList<Pair<Long, Long>> arrayList = new ArrayList<>();
        synchronized (this.mLock) {
            try {
                Stack<UnlockEvent> stack = new Stack<>();
                retrieveInStack(stack, j3, j);
                loop0: while (true) {
                    long j4 = 0;
                    while (!stack.empty()) {
                        UnlockEvent unlockEventPop = stack.pop();
                        int i = unlockEventPop.mType;
                        if (i == 0) {
                            j4 = unlockEventPop.mTriggerTime;
                            if (j4 <= j3) {
                            }
                        } else if (i == 1) {
                            long j5 = unlockEventPop.mTriggerTime;
                            if (j5 <= j3) {
                                j5 = 0;
                            }
                            arrayList.add(Pair.create(Long.valueOf(j5), Long.valueOf(j4)));
                        }
                    }
                    break loop0;
                }
            } finally {
            }
        }
        return arrayList;
    }

    public void notifyUnlockCounter(LockPatternUtils lockPatternUtils, int i, boolean z) {
        if (lockPatternUtils.isLockScreenDisabled(i)) {
            notifyUnlockCounter(z);
        }
    }

    private static int convertToSeconds(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        return calendar.get(13) + (calendar.get(12) * 60) + (calendar.get(11) * TOTAL_SECONDS_A_HOUR);
    }
}
