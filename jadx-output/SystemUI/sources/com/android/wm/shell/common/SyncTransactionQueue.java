package com.android.wm.shell.common;

import android.annotation.NonNull;
import android.os.SystemProperties;
import android.util.Slog;
import android.view.SurfaceControl;
import android.window.WindowContainerTransaction;
import android.window.WindowContainerTransactionCallback;
import android.window.WindowOrganizer;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.systemui.locationbutton.ui.session.LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.TransactionPool;
import com.google.protobuf.Internal$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SyncTransactionQueue {
    private static final boolean DEBUG = SystemProperties.getBoolean("persist.sys.assert.panic", false);
    private static final int REPLY_TIMEOUT = 5300;
    private static final String TAG = "SyncTransactionQueue";
    private final SyncTransactionQueueExt mExtImpl;
    private final ShellExecutor mMainExecutor;
    private final Runnable mOnReplyTimeout;
    private final TransactionPool mTransactionPool;
    private final ArrayList<SyncCallback> mQueue = new ArrayList<>();
    private SyncCallback mInFlight = null;
    private final ArrayList<TransactionRunnable> mRunnables = new ArrayList<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class SyncCallback extends WindowContainerTransactionCallback {
        int mId = -1;
        final WindowContainerTransaction mWCT;

        public SyncCallback(WindowContainerTransaction windowContainerTransaction) {
            this.mWCT = windowContainerTransaction;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onTransactionReady$0(int i, SurfaceControl.Transaction transaction) {
            synchronized (SyncTransactionQueue.this.mQueue) {
                try {
                    if (this.mId != i) {
                        Slog.e(SyncTransactionQueue.TAG, "Got an unexpected onTransactionReady. Expected " + this.mId + " but got " + i);
                        return;
                    }
                    SyncTransactionQueue.this.mInFlight = null;
                    SyncTransactionQueue.this.mMainExecutor.removeCallbacks(SyncTransactionQueue.this.mOnReplyTimeout);
                    if (SyncTransactionQueue.DEBUG) {
                        Slog.d(SyncTransactionQueue.TAG, "onTransactionReady id=" + this.mId);
                    }
                    SyncTransactionQueue.this.mQueue.remove(this);
                    SyncTransactionQueue.this.onTransactionReceived(transaction);
                    if (ProtoLogImpl_938057023.Cache.WM_SHELL_enabled[0]) {
                        ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL, -1043029834526673881L, 1L, Long.valueOf(i));
                    }
                    transaction.apply();
                    transaction.close();
                    boolean zIsEmpty = SyncTransactionQueue.this.mQueue.isEmpty();
                    SyncTransactionQueue syncTransactionQueue = SyncTransactionQueue.this;
                    if (zIsEmpty) {
                        syncTransactionQueue.mExtImpl.onQueueIdleLocked();
                    } else {
                        ((SyncCallback) syncTransactionQueue.mQueue.get(0)).send();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void onTransactionReady(int i, @NonNull SurfaceControl.Transaction transaction) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL, -2814372736326485080L, 1L, Long.valueOf(i));
            }
            ShellExecutor shellExecutor = SyncTransactionQueue.this.mMainExecutor;
            SyncTransactionQueue$SyncCallback$$ExternalSyntheticLambda0 syncTransactionQueue$SyncCallback$$ExternalSyntheticLambda0 = new SyncTransactionQueue$SyncCallback$$ExternalSyntheticLambda0();
            syncTransactionQueue$SyncCallback$$ExternalSyntheticLambda0.f$0 = this;
            syncTransactionQueue$SyncCallback$$ExternalSyntheticLambda0.f$1 = i;
            syncTransactionQueue$SyncCallback$$ExternalSyntheticLambda0.f$2 = transaction;
            VarHandle.storeStoreFence();
            shellExecutor.execute(syncTransactionQueue$SyncCallback$$ExternalSyntheticLambda0);
        }

        public void send() {
            if (SyncTransactionQueue.this.mInFlight == this) {
                return;
            }
            if (SyncTransactionQueue.this.mInFlight != null) {
                Internal$$ExternalSyntheticBUOutline0.m("Sync Transactions must be serialized. In Flight: ", SyncTransactionQueue.this.mInFlight.mId, " - ", SyncTransactionQueue.this.mInFlight.mWCT);
                return;
            }
            if (SyncTransactionQueue.DEBUG) {
                Slog.d(SyncTransactionQueue.TAG, "Sending sync transaction: " + this.mWCT);
            }
            try {
                this.mId = new WindowOrganizer().applySyncTransaction(this.mWCT, this);
                if (SyncTransactionQueue.DEBUG) {
                    LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0.m(this.mId, SyncTransactionQueue.TAG, new StringBuilder(" Sent sync transaction. Got id="));
                }
                SyncTransactionQueue.this.mInFlight = this;
                SyncTransactionQueue.this.mMainExecutor.executeDelayed(SyncTransactionQueue.this.mOnReplyTimeout, 5300L);
            } catch (RuntimeException e) {
                Slog.e(SyncTransactionQueue.TAG, "Send failed", e);
                onTransactionReady(this.mId, new SurfaceControl.Transaction());
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface TransactionRunnable {
        void runWithTransaction(SurfaceControl.Transaction transaction);
    }

    public SyncTransactionQueue(TransactionPool transactionPool, ShellExecutor shellExecutor) {
        SyncTransactionQueue$$ExternalSyntheticLambda0 syncTransactionQueue$$ExternalSyntheticLambda0 = new SyncTransactionQueue$$ExternalSyntheticLambda0();
        syncTransactionQueue$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mOnReplyTimeout = syncTransactionQueue$$ExternalSyntheticLambda0;
        this.mExtImpl = new SyncTransactionQueueExt();
        this.mTransactionPool = transactionPool;
        this.mMainExecutor = shellExecutor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        synchronized (this.mQueue) {
            try {
                SyncCallback syncCallback = this.mInFlight;
                if (syncCallback != null && this.mQueue.contains(syncCallback)) {
                    Slog.w(TAG, "Sync Transaction timed-out: " + this.mInFlight.mWCT);
                    SyncCallback syncCallback2 = this.mInFlight;
                    syncCallback2.onTransactionReady(syncCallback2.mId, new SurfaceControl.Transaction());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onTransactionReceived(@NonNull SurfaceControl.Transaction transaction) {
        if (DEBUG) {
            Slog.d(TAG, "  Running " + this.mRunnables.size() + " sync runnables");
        }
        int size = this.mRunnables.size();
        int i = 0;
        while (true) {
            ArrayList<TransactionRunnable> arrayList = this.mRunnables;
            if (i >= size) {
                arrayList.subList(0, size).clear();
                return;
            } else {
                arrayList.get(i).runWithTransaction(transaction);
                i++;
            }
        }
    }

    public void addIdleHandler(Runnable runnable) {
        synchronized (this.mQueue) {
            try {
                if (this.mQueue.isEmpty()) {
                    runnable.run();
                } else {
                    this.mExtImpl.addIdleHandlerLocked(runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public SyncTransactionQueueExt getExtImpl() {
        return this.mExtImpl;
    }

    public void queue(WindowContainerTransaction windowContainerTransaction) {
        if (windowContainerTransaction.isEmpty()) {
            if (DEBUG) {
                Slog.d(TAG, "Skip queue due to transaction change is empty");
                return;
            }
            return;
        }
        SyncCallback syncCallback = new SyncCallback(windowContainerTransaction);
        synchronized (this.mQueue) {
            try {
                if (DEBUG) {
                    Slog.d(TAG, "Queueing up " + windowContainerTransaction);
                }
                this.mQueue.add(syncCallback);
                if (this.mQueue.size() == 1) {
                    syncCallback.send();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean queueIfWaiting(WindowContainerTransaction windowContainerTransaction) {
        if (windowContainerTransaction.isEmpty()) {
            if (DEBUG) {
                Slog.d(TAG, "Skip queueIfWaiting due to transaction change is empty");
            }
            return false;
        }
        synchronized (this.mQueue) {
            try {
                if (this.mQueue.isEmpty()) {
                    if (DEBUG) {
                        Slog.d(TAG, "Nothing in queue, so skip queueing up " + windowContainerTransaction);
                    }
                    return false;
                }
                if (DEBUG) {
                    Slog.d(TAG, "Queue is non-empty, so queueing up " + windowContainerTransaction);
                }
                SyncCallback syncCallback = new SyncCallback(windowContainerTransaction);
                this.mQueue.add(syncCallback);
                if (this.mQueue.size() == 1) {
                    syncCallback.send();
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void removeIdleHandler(Runnable runnable) {
        synchronized (this.mQueue) {
            this.mExtImpl.removeIdleHandlerLocked(runnable);
        }
    }

    public void runInSync(TransactionRunnable transactionRunnable) {
        synchronized (this.mQueue) {
            try {
                if (DEBUG) {
                    Slog.d(TAG, "Run in sync. mInFlight=" + this.mInFlight);
                }
                if (this.mInFlight != null) {
                    this.mRunnables.add(transactionRunnable);
                    return;
                }
                SurfaceControl.Transaction transactionAcquire = this.mTransactionPool.acquire();
                transactionRunnable.runWithTransaction(transactionAcquire);
                transactionAcquire.apply();
                this.mTransactionPool.release(transactionAcquire);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
