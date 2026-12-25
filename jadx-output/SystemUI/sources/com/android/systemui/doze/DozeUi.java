package com.android.systemui.doze;

import android.app.AlarmManager;
import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import com.android.systemui.doze.DozeMachine;
import com.android.systemui.statusbar.phone.DozeParameters;
import com.android.systemui.util.AlarmTimeout;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.wakelock.WakeLock;
import java.lang.invoke.VarHandle;
import java.util.Calendar;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class DozeUi implements DozeMachine.Part {
    public final DelayableExecutor mBgExecutor;
    public final boolean mCanAnimateTransition;
    public final AnonymousClass1 mCancelTimeTickerRunnable;
    public final Context mContext;
    public final DozeLog mDozeLog;
    public final DozeParameters mDozeParameters;
    public final Handler mHandler;
    public final DozeHost mHost;
    public DozeMachine mMachine;
    public volatile boolean mTimeTickScheduled;
    public final AlarmTimeout mTimeTicker;
    public final WakeLock mWakeLock;
    public DozeMachine.State mState = null;
    public volatile long mLastTimeTickElapsed = 0;
    public final Set invalidTimeTickStates = Set.of(DozeMachine.State.DOZE, DozeMachine.State.DOZE_AOD_PAUSED, DozeMachine.State.DOZE_SUSPEND_TRIGGERS, DozeMachine.State.FINISH);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.doze.DozeUi$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ DozeUi this$0;

        @Override // java.lang.Runnable
        public final void run() {
            DozeUi dozeUi = this.this$0;
            DozeLog dozeLog = dozeUi.mDozeLog;
            dozeLog.mLogger.logPendingUnscheduleTimeTick(false, dozeUi.mTimeTickScheduled);
            if (this.this$0.mTimeTickScheduled) {
                return;
            }
            this.this$0.mTimeTicker.cancel();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.doze.DozeUi$2, reason: invalid class name */
    public final class AnonymousClass2 {
        public /* synthetic */ DozeUi this$0;
        public /* synthetic */ int val$reason;
    }

    public DozeUi(Context context, AlarmManager alarmManager, WakeLock wakeLock, DozeHost dozeHost, Handler handler, Handler handler2, DozeParameters dozeParameters, DelayableExecutor delayableExecutor, DozeLog dozeLog) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mCancelTimeTickerRunnable = anonymousClass1;
        this.mContext = context;
        this.mWakeLock = wakeLock;
        this.mHost = dozeHost;
        this.mHandler = handler;
        this.mBgExecutor = delayableExecutor;
        this.mCanAnimateTransition = !dozeParameters.getDisplayNeedsBlanking();
        this.mDozeParameters = dozeParameters;
        DozeUi$$ExternalSyntheticLambda0 dozeUi$$ExternalSyntheticLambda0 = new DozeUi$$ExternalSyntheticLambda0();
        dozeUi$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mTimeTicker = new AlarmTimeout(alarmManager, dozeUi$$ExternalSyntheticLambda0, "doze_time_tick", handler2);
        this.mDozeLog = dozeLog;
    }

    public void scheduleTimeTick() {
        if (this.mTimeTickScheduled) {
            return;
        }
        if (this.invalidTimeTickStates.contains(this.mState)) {
            DozeLog dozeLog = this.mDozeLog;
            dozeLog.mLogger.logTimeTickIgnored(this.mState);
            return;
        }
        this.mTimeTickScheduled = true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(jCurrentTimeMillis);
        calendar.set(14, 0);
        calendar.set(13, 0);
        calendar.add(12, 1);
        long timeInMillis = calendar.getTimeInMillis() - jCurrentTimeMillis;
        if (this.mTimeTicker.schedule(2, 2, timeInMillis)) {
            this.mDozeLog.mLogger.logTimeTickScheduled(jCurrentTimeMillis, timeInMillis + jCurrentTimeMillis);
        }
        this.mLastTimeTickElapsed = SystemClock.elapsedRealtime();
    }

    @Override // com.android.systemui.doze.DozeMachine.Part
    public void setDozeMachine(DozeMachine dozeMachine) {
        this.mMachine = dozeMachine;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x009b  */
    @Override // com.android.systemui.doze.DozeMachine.Part
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void transitionTo(com.android.systemui.doze.DozeMachine.State r7, com.android.systemui.doze.DozeMachine.State r8) {
        /*
            r6 = this;
            com.android.systemui.doze.DozeHost r0 = r6.mHost
            r6.mState = r8
            int r1 = r8.ordinal()
            r2 = 0
            r3 = 1
            if (r1 == r3) goto Lb5
            r4 = 2
            if (r1 == r4) goto L9b
            r4 = 3
            if (r1 == r4) goto L9b
            r4 = 4
            if (r1 == r4) goto L60
            r4 = 5
            if (r1 == r4) goto L44
            switch(r1) {
                case 11: goto L22;
                case 12: goto L9b;
                case 13: goto L1d;
                case 14: goto L60;
                default: goto L1b;
            }
        L1b:
            goto Lbb
        L1d:
            r6.scheduleTimeTick()
            goto Lbb
        L22:
            r7 = r0
            com.android.systemui.statusbar.phone.DozeServiceHost r7 = (com.android.systemui.statusbar.phone.DozeServiceHost) r7
            r7.stopDozing()
            boolean r7 = r6.mTimeTickScheduled
            if (r7 != 0) goto L2e
            goto Lbb
        L2e:
            r6.mTimeTickScheduled = r2
            com.android.systemui.doze.DozeLog r7 = r6.mDozeLog
            boolean r1 = r6.mTimeTickScheduled
            com.android.systemui.doze.DozeLogger r7 = r7.mLogger
            r7.logPendingUnscheduleTimeTick(r3, r1)
            com.android.systemui.util.concurrency.DelayableExecutor r7 = r6.mBgExecutor
            com.android.systemui.doze.DozeUi$1 r1 = r6.mCancelTimeTickerRunnable
            com.android.systemui.util.concurrency.ExecutorImpl r7 = (com.android.systemui.util.concurrency.ExecutorImpl) r7
            r7.execute(r1)
            goto Lbb
        L44:
            r6.scheduleTimeTick()
            com.android.systemui.doze.DozeMachine r7 = r6.mMachine
            int r7 = r7.getPulseReason()
            com.android.systemui.doze.DozeUi$2 r1 = new com.android.systemui.doze.DozeUi$2
            r1.<init>()
            r1.this$0 = r6
            r1.val$reason = r7
            java.lang.invoke.VarHandle.storeStoreFence()
            r4 = r0
            com.android.systemui.statusbar.phone.DozeServiceHost r4 = (com.android.systemui.statusbar.phone.DozeServiceHost) r4
            r4.pulseWhileDozing(r1, r7)
            goto Lbb
        L60:
            com.android.systemui.doze.DozeMachine$State r1 = com.android.systemui.doze.DozeMachine.State.DOZE_AOD_PAUSED
            if (r7 == r1) goto L68
            com.android.systemui.doze.DozeMachine$State r1 = com.android.systemui.doze.DozeMachine.State.DOZE
            if (r7 != r1) goto L97
        L68:
            r7 = r0
            com.android.systemui.statusbar.phone.DozeServiceHost r7 = (com.android.systemui.statusbar.phone.DozeServiceHost) r7
            r7.getClass()
            com.android.systemui.statusbar.phone.DozeServiceHost$$ExternalSyntheticLambda3 r1 = new com.android.systemui.statusbar.phone.DozeServiceHost$$ExternalSyntheticLambda3
            r1.<init>()
            r1.f$0 = r7
            java.lang.invoke.VarHandle.storeStoreFence()
            java.lang.String r7 = "DozeServiceHost#dozeTimeTick"
            com.android.app.tracing.TraceUtils.trace(r7, r1)
            android.os.Handler r7 = r6.mHandler
            com.android.systemui.util.wakelock.WakeLock r1 = r6.mWakeLock
            java.util.Objects.requireNonNull(r0)
            com.android.systemui.doze.DozeUi$$ExternalSyntheticLambda1 r4 = new com.android.systemui.doze.DozeUi$$ExternalSyntheticLambda1
            r4.<init>()
            r4.f$0 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            java.lang.Runnable r1 = r1.wrap(r4)
            r4 = 500(0x1f4, double:2.47E-321)
            r7.postDelayed(r1, r4)
        L97:
            r6.scheduleTimeTick()
            goto Lbb
        L9b:
            boolean r7 = r6.mTimeTickScheduled
            if (r7 != 0) goto La0
            goto Lbb
        La0:
            r6.mTimeTickScheduled = r2
            com.android.systemui.doze.DozeLog r7 = r6.mDozeLog
            boolean r1 = r6.mTimeTickScheduled
            com.android.systemui.doze.DozeLogger r7 = r7.mLogger
            r7.logPendingUnscheduleTimeTick(r3, r1)
            com.android.systemui.util.concurrency.DelayableExecutor r7 = r6.mBgExecutor
            com.android.systemui.doze.DozeUi$1 r1 = r6.mCancelTimeTickerRunnable
            com.android.systemui.util.concurrency.ExecutorImpl r7 = (com.android.systemui.util.concurrency.ExecutorImpl) r7
            r7.execute(r1)
            goto Lbb
        Lb5:
            r7 = r0
            com.android.systemui.statusbar.phone.DozeServiceHost r7 = (com.android.systemui.statusbar.phone.DozeServiceHost) r7
            r7.startDozing()
        Lbb:
            int r7 = r8.ordinal()
            switch(r7) {
                case 5: goto Ld3;
                case 6: goto Ld3;
                case 7: goto Ld3;
                case 8: goto Ld3;
                case 9: goto Ld3;
                case 10: goto Ld3;
                case 11: goto Ld2;
                default: goto Lc2;
            }
        Lc2:
            boolean r7 = r6.mCanAnimateTransition
            if (r7 == 0) goto Lcf
            com.android.systemui.statusbar.phone.DozeParameters r6 = r6.mDozeParameters
            boolean r6 = r6.getAlwaysOn()
            if (r6 == 0) goto Lcf
            r2 = r3
        Lcf:
            r0.setAnimateWakeup(r2)
        Ld2:
            return
        Ld3:
            r0.setAnimateWakeup(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.doze.DozeUi.transitionTo(com.android.systemui.doze.DozeMachine$State, com.android.systemui.doze.DozeMachine$State):void");
    }
}
