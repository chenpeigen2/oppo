package com.android.systemui.statusbar.notification.row;

import android.content.Context;
import android.os.UserHandle;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.android.systemui.R;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.InflationTask;
import com.android.systemui.statusbar.notification.collection.BundleEntry;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.coordinator.BundleCoordinator;
import com.android.systemui.statusbar.notification.row.AsyncRowInflater;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class RowInflaterTask implements InflationTask, AsyncRowInflater.OnInflateFinishedListener {
    public final AsyncRowInflater mAsyncRowInflater;
    public BundleEntry mBundleEntry;
    public boolean mCancelled;
    public NotificationEntry mEntry;
    public Throwable mInflateOrigin;
    public long mInflateStartTimeMs;
    public RowInflationFinishedListener mListener;
    public final RowInflaterTaskLogger mLogger;
    public final SystemClock mSystemClock;
    public final UserTracker mUserTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface RowInflationFinishedListener {
        void onInflationFinished(ExpandableNotificationRow expandableNotificationRow);
    }

    public RowInflaterTask(SystemClock systemClock, RowInflaterTaskLogger rowInflaterTaskLogger, UserTracker userTracker, AsyncRowInflater asyncRowInflater) {
        this.mSystemClock = systemClock;
        this.mLogger = rowInflaterTaskLogger;
        this.mUserTracker = userTracker;
        this.mAsyncRowInflater = asyncRowInflater;
    }

    @Override // com.android.systemui.statusbar.InflationTask
    public final void abort() {
        this.mCancelled = true;
    }

    public void inflate(Context context, ViewGroup viewGroup, NotificationEntry notificationEntry, Executor executor, RowInflationFinishedListener rowInflationFinishedListener) {
        this.mInflateOrigin = new Throwable("inflate requested here");
        this.mListener = rowInflationFinishedListener;
        RowAsyncLayoutFactory rowAsyncLayoutFactoryMakeRowFactory = makeRowFactory(notificationEntry);
        this.mEntry = notificationEntry;
        notificationEntry.setInflationTask(this);
        this.mLogger.logInflateStart(notificationEntry);
        ((SystemClockImpl) this.mSystemClock).getClass();
        this.mInflateStartTimeMs = android.os.SystemClock.elapsedRealtime();
        this.mAsyncRowInflater.inflate(context, rowAsyncLayoutFactoryMakeRowFactory, R.layout.status_bar_notification_row, viewGroup, this);
    }

    public ExpandableNotificationRow inflateSynchronously(Context context, ViewGroup viewGroup, PipelineEntry pipelineEntry) {
        BasicRowInflater basicRowInflater = new BasicRowInflater(context);
        basicRowInflater.setFactory2(makeRowFactory(pipelineEntry));
        return (ExpandableNotificationRow) basicRowInflater.inflate(R.layout.status_bar_notification_row, viewGroup, false);
    }

    public final RowAsyncLayoutFactory makeRowFactory(PipelineEntry pipelineEntry) {
        boolean z = pipelineEntry instanceof NotificationEntry;
        UserTracker userTracker = this.mUserTracker;
        RowInflaterTaskLogger rowInflaterTaskLogger = this.mLogger;
        SystemClock systemClock = this.mSystemClock;
        if (!z) {
            if (pipelineEntry instanceof BundleEntry) {
                return new RowAsyncLayoutFactory(systemClock, rowInflaterTaskLogger, userTracker.getUserHandle());
            }
            Path$$ExternalSyntheticBUOutline0.m("Entry must be either NotificationEntry or BundleEntry");
            return null;
        }
        UserHandle userHandle = userTracker.getUserHandle();
        RowAsyncLayoutFactory rowAsyncLayoutFactory = new RowAsyncLayoutFactory();
        rowAsyncLayoutFactory.mEntry = (NotificationEntry) pipelineEntry;
        rowAsyncLayoutFactory.mSystemClock = systemClock;
        rowAsyncLayoutFactory.mLogger = rowInflaterTaskLogger;
        rowAsyncLayoutFactory.mTargetUser = userHandle;
        VarHandle.storeStoreFence();
        return rowAsyncLayoutFactory;
    }

    @Override // com.android.systemui.statusbar.notification.row.AsyncRowInflater.OnInflateFinishedListener
    public final void onInflateFinished(View view, int i, ViewGroup viewGroup) {
        RowInflaterTask$$ExternalSyntheticLambda2 rowInflaterTask$$ExternalSyntheticLambda2 = new RowInflaterTask$$ExternalSyntheticLambda2();
        rowInflaterTask$$ExternalSyntheticLambda2.f$0 = this;
        rowInflaterTask$$ExternalSyntheticLambda2.f$1 = view;
        rowInflaterTask$$ExternalSyntheticLambda2.f$2 = viewGroup;
        VarHandle.storeStoreFence();
        BundleCoordinator.debugBundleLog("RowInflaterTask", rowInflaterTask$$ExternalSyntheticLambda2);
        ((SystemClockImpl) this.mSystemClock).getClass();
        long jElapsedRealtime = android.os.SystemClock.elapsedRealtime() - this.mInflateStartTimeMs;
        NotificationEntry notificationEntry = this.mEntry;
        if (notificationEntry == null) {
            if (this.mBundleEntry == null || this.mCancelled) {
                return;
            }
            RowInflaterTask$$ExternalSyntheticLambda1 rowInflaterTask$$ExternalSyntheticLambda1 = new RowInflaterTask$$ExternalSyntheticLambda1(1);
            rowInflaterTask$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            BundleCoordinator.debugBundleLog("RowInflaterTask", rowInflaterTask$$ExternalSyntheticLambda1);
            this.mListener.onInflationFinished((ExpandableNotificationRow) view);
            return;
        }
        this.mLogger.logInflateFinish(notificationEntry, jElapsedRealtime, this.mCancelled);
        if (this.mCancelled) {
            return;
        }
        try {
            this.mEntry.mRunningTask = null;
            this.mListener.onInflationFinished((ExpandableNotificationRow) view);
        } catch (Throwable th) {
            if (this.mInflateOrigin != null) {
                Log.e("RowInflaterTask", RowInflaterTask$$ExternalSyntheticOutline0.m("Error in inflation finished listener: ", th), this.mInflateOrigin);
                th.addSuppressed(this.mInflateOrigin);
            }
            throw th;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class RowAsyncLayoutFactory implements LayoutInflater.Factory2 {
        public NotificationEntry mEntry = null;
        public RowInflaterTaskLogger mLogger;
        public SystemClock mSystemClock;
        public UserHandle mTargetUser;

        public RowAsyncLayoutFactory(SystemClock systemClock, RowInflaterTaskLogger rowInflaterTaskLogger, UserHandle userHandle) {
            this.mSystemClock = systemClock;
            this.mLogger = rowInflaterTaskLogger;
            this.mTargetUser = userHandle;
        }

        @Override // android.view.LayoutInflater.Factory2
        public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
            if (!str.equals(ExpandableNotificationRow.class.getName())) {
                return null;
            }
            ((SystemClockImpl) this.mSystemClock).getClass();
            long jElapsedRealtime = android.os.SystemClock.elapsedRealtime();
            ExpandableNotificationRow expandableNotificationRow = new ExpandableNotificationRow(context, attributeSet, this.mTargetUser);
            ((SystemClockImpl) this.mSystemClock).getClass();
            long jElapsedRealtime2 = android.os.SystemClock.elapsedRealtime() - jElapsedRealtime;
            NotificationEntry notificationEntry = this.mEntry;
            if (notificationEntry != null) {
                this.mLogger.logCreatedRow(notificationEntry, jElapsedRealtime2);
            }
            return expandableNotificationRow;
        }

        @Override // android.view.LayoutInflater.Factory
        public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
            return null;
        }
    }
}
