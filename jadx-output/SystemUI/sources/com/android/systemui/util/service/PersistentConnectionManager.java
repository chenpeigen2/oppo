package com.android.systemui.util.service;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.Log;
import com.android.app.tracing.TraceStateLogger;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.util.service.ObservableServiceConnection;
import com.android.systemui.util.service.Observer;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class PersistentConnectionManager implements Dumpable {
    public final int mBaseReconnectDelayMs;
    public final DelayableExecutor mBgExecutor;
    public final AnonymousClass1 mConnectRunnable;
    public final ObservableServiceConnection mConnection;
    public final ObservableServiceConnection.Callback mConnectionCallback;
    public final TraceStateLogger mConnectionReasonLogger;
    public ExecutorImpl.ExecutionToken mCurrentReconnectCancelable;
    public final DumpManager mDumpManager;
    public final String mDumpsysName;
    public final int mMaxReconnectAttempts;
    public final int mMinConnectionDuration;
    public final Observer mObserver;
    public final Observer.Callback mObserverCallback;
    public int mReconnectAttempts = 0;
    public final SystemClock mSystemClock;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.service.PersistentConnectionManager$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ PersistentConnectionManager this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.mConnectionReasonLogger.log("ConnectionReasonRetry");
            PersistentConnectionManager persistentConnectionManager = this.this$0;
            persistentConnectionManager.mCurrentReconnectCancelable = null;
            persistentConnectionManager.mConnection.bind();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.service.PersistentConnectionManager$2, reason: invalid class name */
    public final class AnonymousClass2 implements ObservableServiceConnection.Callback {
        public long mStartTime;
        public /* synthetic */ PersistentConnectionManager this$0;

        @Override // com.android.systemui.util.service.ObservableServiceConnection.Callback
        public final void onConnected(Object obj) {
            ((SystemClockImpl) this.this$0.mSystemClock).getClass();
            this.mStartTime = System.currentTimeMillis();
        }

        @Override // com.android.systemui.util.service.ObservableServiceConnection.Callback
        public final void onDisconnected(int i) {
            PersistentConnectionManager persistentConnectionManager = this.this$0;
            int i2 = persistentConnectionManager.mMinConnectionDuration;
            if (i == 4) {
                return;
            }
            if (this.mStartTime <= 0) {
                Log.e("PersistentConnManager", "onDisconnected called with invalid connection start time: " + this.mStartTime);
                return;
            }
            ((SystemClockImpl) persistentConnectionManager.mSystemClock).getClass();
            float fCurrentTimeMillis = System.currentTimeMillis() - this.mStartTime;
            this.mStartTime = -1L;
            if (fCurrentTimeMillis > i2) {
                Log.i("PersistentConnManager", "immediately reconnecting since service was connected for " + fCurrentTimeMillis + "ms which is longer than the min duration of " + i2 + "ms");
                persistentConnectionManager.mConnectionReasonLogger.log("ConnectionReasonMinDurationMet");
                persistentConnectionManager.mReconnectAttempts = 0;
                persistentConnectionManager.mConnection.bind();
                return;
            }
            ExecutorImpl.ExecutionToken executionToken = persistentConnectionManager.mCurrentReconnectCancelable;
            if (executionToken != null) {
                executionToken.run();
                persistentConnectionManager.mCurrentReconnectCancelable = null;
            }
            int i3 = persistentConnectionManager.mReconnectAttempts;
            if (i3 >= persistentConnectionManager.mMaxReconnectAttempts) {
                Log.d("PersistentConnManager", "exceeded max connection attempts.");
                return;
            }
            long jScalb = (long) Math.scalb(persistentConnectionManager.mBaseReconnectDelayMs, i3);
            Log.d("PersistentConnManager", "scheduling connection attempt in " + jScalb + "milliseconds");
            persistentConnectionManager.mCurrentReconnectCancelable = persistentConnectionManager.mBgExecutor.executeDelayed(persistentConnectionManager.mConnectRunnable, jScalb);
            persistentConnectionManager.mReconnectAttempts = persistentConnectionManager.mReconnectAttempts + 1;
        }
    }

    public PersistentConnectionManager(SystemClock systemClock, DelayableExecutor delayableExecutor, DumpManager dumpManager, String str, ObservableServiceConnection<Object> observableServiceConnection, int i, int i2, int i3, Observer observer) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mConnectRunnable = anonymousClass1;
        this.mObserverCallback = new PersistentConnectionManager$$ExternalSyntheticLambda0();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        anonymousClass2.mStartTime = -1L;
        VarHandle.storeStoreFence();
        this.mConnectionCallback = anonymousClass2;
        this.mSystemClock = systemClock;
        this.mBgExecutor = delayableExecutor;
        this.mConnection = observableServiceConnection;
        this.mObserver = observer;
        this.mDumpManager = dumpManager;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("PersistentConnManager#", str);
        this.mDumpsysName = strM;
        this.mConnectionReasonLogger = new TraceStateLogger(strM);
        this.mMaxReconnectAttempts = i;
        this.mBaseReconnectDelayMs = i2;
        this.mMinConnectionDuration = i3;
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder("mMaxReconnectAttempts: "), this.mMaxReconnectAttempts, printWriter, "mBaseReconnectDelayMs: "), this.mBaseReconnectDelayMs, printWriter, "mMinConnectionDuration: "), this.mMinConnectionDuration, printWriter, "mReconnectAttempts: "), this.mReconnectAttempts, printWriter);
        this.mConnection.dump(printWriter);
    }
}
