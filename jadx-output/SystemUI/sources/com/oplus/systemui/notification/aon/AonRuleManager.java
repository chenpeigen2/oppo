package com.oplus.systemui.notification.aon;

import android.content.Context;
import android.database.ContentObserver;
import android.os.Handler;
import android.provider.Settings;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.text.TextUtils;
import android.util.Log;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class AonRuleManager {
    public static final Companion Companion = new Companion();
    private static final String KEY_AON_INTERVAL_TIME = "aon_interval_time";
    private static final String KEY_AON_RULE_SWITCH = "aon_effect_switch";
    private static final String KEY_AON_RULE_SWITCH_AND_LISTS = "aon_rules";
    private static final String KEY_AON_RULE_SWITCH_AND_LISTS_SETTINGS = "aon_rules_settings";
    private static final String TAG = "AonRuleManager";
    private final Handler bgHandler;
    private final Context context;
    private final Runnable coolFalseTask;
    public volatile boolean cooling;
    private final Handler mainHandler;
    public volatile int notificationCount;
    private final Function1 onCoolingStateChanged;
    private final Runnable resetNotificationCountTask;
    public volatile boolean isEnabled = true;
    public long countIntervalTime = 3600000;
    private final List<Pair<Integer, Long>> ruleDetail = CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(50, 10000L), TuplesKt.to(100, 20000L), TuplesKt.to(200, 40000L), TuplesKt.to(300, 60000L), TuplesKt.to(400, 80000L)}));

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.aon.AonRuleManager$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ AonRuleManager this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    AonRuleManager.access$loadDataFromSettingProvider(this.this$0, "init");
                    return;
                case 1:
                    this.this$0.setCooling(false);
                    return;
                default:
                    AonRuleManager aonRuleManager = this.this$0;
                    synchronized (aonRuleManager) {
                        aonRuleManager.notificationCount = 0;
                        aonRuleManager.tryResetNotificationCountLater();
                    }
                    return;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public AonRuleManager(Context context, Handler handler, final Handler handler2, Function1 function1) {
        this.context = context;
        this.mainHandler = handler;
        this.bgHandler = handler2;
        this.onCoolingStateChanged = function1;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(2);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.resetNotificationCountTask = anonymousClass1;
        AnonymousClass1 anonymousClass12 = new AnonymousClass1(1);
        anonymousClass12.this$0 = this;
        VarHandle.storeStoreFence();
        this.coolFalseTask = anonymousClass12;
        AnonymousClass1 anonymousClass13 = new AnonymousClass1(0);
        anonymousClass13.this$0 = this;
        VarHandle.storeStoreFence();
        handler2.post(anonymousClass13);
        ContentObserver contentObserver = new ContentObserver(handler2) { // from class: com.oplus.systemui.notification.aon.AonRuleManager$registerContentObserver$aonRuleObserver$1
            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                AonRuleManager.access$loadDataFromSettingProvider(this.this$0, "onChange");
            }
        };
        context.getContentResolver().registerContentObserver(Settings.Secure.getUriFor(KEY_AON_RULE_SWITCH_AND_LISTS_SETTINGS), false, contentObserver, 0);
        tryResetNotificationCountLater();
    }

    public static final void access$loadDataFromSettingProvider(AonRuleManager aonRuleManager, String str) {
        Object objM10817constructorimpl;
        String stringForUser = Settings.Secure.getStringForUser(aonRuleManager.context.getContentResolver(), KEY_AON_RULE_SWITCH_AND_LISTS_SETTINGS, 0);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("[loadDataFromSettingProvider]", stringForUser, ", reason=", str, "AonRuleManager-->"));
        }
        if (TextUtils.isEmpty(stringForUser)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(stringForUser);
            boolean z = jSONObject.getInt(KEY_AON_RULE_SWITCH) == 1;
            String string = jSONObject.getString(KEY_AON_INTERVAL_TIME);
            string.getClass();
            long j = (long) (Double.parseDouble(string) * 3600000.0d);
            JSONObject jSONObject2 = jSONObject.getJSONObject(KEY_AON_RULE_SWITCH_AND_LISTS);
            Iterator<String> itKeys = jSONObject2.keys();
            ArrayList arrayList = new ArrayList();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                next.getClass();
                arrayList.add(new Pair(Integer.valueOf(Integer.parseInt(next)), Long.valueOf(jSONObject2.getLong(next) * 1000)));
            }
            Handler handler = aonRuleManager.mainHandler;
            AonRuleManager$loadDataFromSettingProvider$2$1 aonRuleManager$loadDataFromSettingProvider$2$1 = new AonRuleManager$loadDataFromSettingProvider$2$1();
            aonRuleManager$loadDataFromSettingProvider$2$1.this$0 = aonRuleManager;
            aonRuleManager$loadDataFromSettingProvider$2$1.$isEnabled = z;
            aonRuleManager$loadDataFromSettingProvider$2$1.$intervalTime = j;
            aonRuleManager$loadDataFromSettingProvider$2$1.$rules = arrayList;
            VarHandle.storeStoreFence();
            objM10817constructorimpl = Result.m10817constructorimpl(Boolean.valueOf(handler.postAtFrontOfQueue(aonRuleManager$loadDataFromSettingProvider$2$1)));
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            LogUtil.e$default(LogUtil.TAG_NOTIFICATION, TAG, FileProvider$$ExternalSyntheticOutline0.m("[loadDataFromSettingProvider] ", thM10818exceptionOrNullimpl.getMessage()), null, 8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCooling(boolean z) {
        if (this.cooling != z) {
            this.cooling = z;
            Function1 function1 = this.onCoolingStateChanged;
            if (function1 != null) {
                function1.invoke(Boolean.valueOf(z));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCountIntervalTime(long j) {
        if (this.countIntervalTime != j) {
            this.countIntervalTime = j;
            tryResetNotificationCountLater();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setEnabled(boolean z) {
        if (this.isEnabled != z) {
            this.isEnabled = z;
            if (z) {
                tryResetNotificationCountLater();
            } else {
                this.mainHandler.removeCallbacks(this.resetNotificationCountTask);
                reset();
            }
        }
    }

    public final void dump(FileDescriptor fileDescriptor, PrintWriter printWriter) {
        printWriter.println("\n isEnabled: " + this.isEnabled + "\n currentCount: " + this.notificationCount + "\n intervalTime: " + this.countIntervalTime + "\n cooling: " + this.cooling + "\n ruleDetail: " + this.ruleDetail);
    }

    public final boolean getCooling() {
        return this.cooling;
    }

    public final synchronized void reset() {
        this.mainHandler.removeCallbacks(this.coolFalseTask);
        setCooling(false);
        this.notificationCount = 0;
    }

    public final void tryResetNotificationCountLater() {
        if (this.isEnabled) {
            this.mainHandler.removeCallbacks(this.resetNotificationCountTask);
            this.mainHandler.postDelayed(this.resetNotificationCountTask, this.countIntervalTime);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0094, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00c9, code lost:
    
        throw r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void trySetCooling() {
        /*
            r7 = this;
            monitor-enter(r7)
            boolean r0 = r7.isEnabled     // Catch: java.lang.Throwable -> L94
            if (r0 == 0) goto Lc6
            boolean r0 = r7.cooling     // Catch: java.lang.Throwable -> L94
            if (r0 == 0) goto Lb
            goto Lc6
        Lb:
            int r0 = r7.notificationCount     // Catch: java.lang.Throwable -> L94
            monitor-enter(r7)     // Catch: java.lang.Throwable -> L94
            java.util.List<kotlin.Pair<java.lang.Integer, java.lang.Long>> r1 = r7.ruleDetail     // Catch: java.lang.Throwable -> L32
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L32
            r2 = -1
        L15:
            boolean r3 = r1.hasNext()     // Catch: java.lang.Throwable -> L32
            if (r3 == 0) goto L35
            java.lang.Object r3 = r1.next()     // Catch: java.lang.Throwable -> L32
            kotlin.Pair r3 = (kotlin.Pair) r3     // Catch: java.lang.Throwable -> L32
            java.lang.Object r3 = r3.component1()     // Catch: java.lang.Throwable -> L32
            java.lang.Number r3 = (java.lang.Number) r3     // Catch: java.lang.Throwable -> L32
            int r3 = r3.intValue()     // Catch: java.lang.Throwable -> L32
            if (r0 >= r3) goto L2f
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L94
            goto L36
        L2f:
            int r2 = r2 + 1
            goto L15
        L32:
            r0 = move-exception
            goto Lc4
        L35:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L94
        L36:
            java.lang.String r0 = "Notification"
            java.lang.String r1 = "AonRuleManager"
            boolean r3 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()     // Catch: java.lang.Throwable -> L94
            if (r3 == 0) goto L96
            boolean r3 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r0)     // Catch: java.lang.Throwable -> L94
            if (r3 == 0) goto L96
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L94
            r3.<init>()     // Catch: java.lang.Throwable -> L94
            java.lang.String r4 = "SystemUi--"
            r3.append(r4)     // Catch: java.lang.Throwable -> L94
            r3.append(r0)     // Catch: java.lang.Throwable -> L94
            java.lang.String r0 = r3.toString()     // Catch: java.lang.Throwable -> L94
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L94
            r3.<init>()     // Catch: java.lang.Throwable -> L94
            r3.append(r1)     // Catch: java.lang.Throwable -> L94
            java.lang.String r1 = "-->"
            r3.append(r1)     // Catch: java.lang.Throwable -> L94
            int r1 = r7.notificationCount     // Catch: java.lang.Throwable -> L94
            boolean r4 = r7.cooling     // Catch: java.lang.Throwable -> L94
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L94
            r5.<init>()     // Catch: java.lang.Throwable -> L94
            java.lang.String r6 = "[trySetCooling] notificationCount:"
            r5.append(r6)     // Catch: java.lang.Throwable -> L94
            r5.append(r1)     // Catch: java.lang.Throwable -> L94
            java.lang.String r1 = ", index="
            r5.append(r1)     // Catch: java.lang.Throwable -> L94
            r5.append(r2)     // Catch: java.lang.Throwable -> L94
            java.lang.String r1 = ", cooling="
            r5.append(r1)     // Catch: java.lang.Throwable -> L94
            r5.append(r4)     // Catch: java.lang.Throwable -> L94
            java.lang.String r1 = r5.toString()     // Catch: java.lang.Throwable -> L94
            r3.append(r1)     // Catch: java.lang.Throwable -> L94
            java.lang.String r1 = r3.toString()     // Catch: java.lang.Throwable -> L94
            android.util.Log.d(r0, r1)     // Catch: java.lang.Throwable -> L94
            goto L96
        L94:
            r0 = move-exception
            goto Lc8
        L96:
            if (r2 < 0) goto Lc2
            java.util.List<kotlin.Pair<java.lang.Integer, java.lang.Long>> r0 = r7.ruleDetail     // Catch: java.lang.Throwable -> L94
            java.lang.Object r0 = r0.get(r2)     // Catch: java.lang.Throwable -> L94
            kotlin.Pair r0 = (kotlin.Pair) r0     // Catch: java.lang.Throwable -> L94
            java.lang.Object r0 = r0.getSecond()     // Catch: java.lang.Throwable -> L94
            java.lang.Number r0 = (java.lang.Number) r0     // Catch: java.lang.Throwable -> L94
            long r0 = r0.longValue()     // Catch: java.lang.Throwable -> L94
            r2 = 0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 <= 0) goto Lc2
            r2 = 1
            r7.setCooling(r2)     // Catch: java.lang.Throwable -> L94
            android.os.Handler r2 = r7.mainHandler     // Catch: java.lang.Throwable -> L94
            java.lang.Runnable r3 = r7.coolFalseTask     // Catch: java.lang.Throwable -> L94
            r2.removeCallbacks(r3)     // Catch: java.lang.Throwable -> L94
            android.os.Handler r2 = r7.mainHandler     // Catch: java.lang.Throwable -> L94
            java.lang.Runnable r3 = r7.coolFalseTask     // Catch: java.lang.Throwable -> L94
            r2.postDelayed(r3, r0)     // Catch: java.lang.Throwable -> L94
        Lc2:
            monitor-exit(r7)
            return
        Lc4:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L32
            throw r0     // Catch: java.lang.Throwable -> L94
        Lc6:
            monitor-exit(r7)
            return
        Lc8:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L94
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.aon.AonRuleManager.trySetCooling():void");
    }
}
