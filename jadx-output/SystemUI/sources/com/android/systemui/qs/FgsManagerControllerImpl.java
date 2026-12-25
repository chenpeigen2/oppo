package com.android.systemui.qs;

import android.app.IActivityManager;
import android.app.IForegroundServiceObserver;
import android.app.job.IUserVisibleJobObserver;
import android.app.job.JobScheduler;
import android.app.job.UserVisibleJobSummary;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.IBinder;
import android.os.UserHandle;
import android.text.format.DateUtils;
import android.util.ArrayMap;
import android.util.IndentingPrintWriter;
import android.util.StatsEvent;
import android.util.StatsLog;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.car.app.model.TimerSpan$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.R;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.Expandable;
import com.android.systemui.biometrics.BiometricMessageDeferral$$ExternalSyntheticOutline0;
import com.android.systemui.broadcast.ActionReceiver$$ExternalSyntheticOutline1;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.dump.DumpHandler;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.qs.FgsManagerController;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.shade.domain.interactor.ShadeDialogContextInteractor;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.util.DeviceConfigProxy;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FgsManagerControllerImpl implements Dumpable, FgsManagerController {
    public static final Companion Companion = new Companion();
    private static final String INTERACTION_JANK_TAG = "active_background_apps";
    private final MutableStateFlow _showFooterDot;
    private final IActivityManager activityManager;
    private final AppListAdapter appListAdapter;
    private final Executor backgroundExecutor;
    private final BroadcastDispatcher broadcastDispatcher;
    private Set<Integer> currentProfileIds;
    private final DeviceConfigProxy deviceConfigProxy;
    private SystemUIDialog dialog;
    private final DialogTransitionAnimator dialogTransitionAnimator;
    private final DumpManager dumpManager;
    private final ForegroundServiceObserver foregroundServiceObserver;
    public boolean informJobSchedulerOfPendingAppStop;
    public boolean initialized;
    private final JobScheduler jobScheduler;
    public int lastNumberOfVisiblePackages;
    private final Object lock;
    private final Executor mainExecutor;
    public boolean newChangesSinceDialogWasDismissed;
    private final Set<FgsManagerController.OnDialogDismissedListener> onDialogDismissedListeners;
    private final Set<FgsManagerController.OnNumberOfPackagesChangedListener> onNumberOfPackagesChangedListeners;
    private final PackageManager packageManager;
    private final Resources resources;
    private ArrayMap<UserPackage, RunningApp> runningApps;
    private final Map<UserPackage, StartTimeAndIdentifiers> runningTaskIdentifiers;
    private final ShadeDialogContextInteractor shadeDialogContextRepository;
    private final StateFlow showFooterDot;
    public boolean showStopBtnForUserAllowlistedApps;
    public boolean showUserVisibleJobs;
    private final Lazy stoppableApps$delegate;
    private final SystemClock systemClock;
    private final SystemUIDialog.Factory systemUIDialogFactory;
    private final UserTracker userTracker;
    private final FgsManagerControllerImpl$userTrackerCallback$1 userTrackerCallback;
    private final UserVisibleJobObserver userVisibleJobObserver;
    private final Lazy vendorStoppableApps$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AppItemViewHolder extends RecyclerView.ViewHolder {
        private final TextView appLabelView;
        private final TextView durationView;
        private final ImageView iconView;
        private final Button stopButton;

        public AppItemViewHolder(View view) {
            super(view);
            this.appLabelView = (TextView) view.requireViewById(R.id.fgs_manager_app_item_label);
            this.durationView = (TextView) view.requireViewById(R.id.fgs_manager_app_item_duration);
            this.iconView = (ImageView) view.requireViewById(R.id.fgs_manager_app_item_icon);
            this.stopButton = (Button) view.requireViewById(R.id.fgs_manager_app_item_stop_button);
        }

        public final TextView getAppLabelView() {
            return this.appLabelView;
        }

        public final TextView getDurationView() {
            return this.durationView;
        }

        public final ImageView getIconView() {
            return this.iconView;
        }

        public final Button getStopButton() {
            return this.stopButton;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AppListAdapter extends RecyclerView.Adapter {
        private final Object lock = new Object();
        private List<RunningApp> data = CollectionsKt__CollectionsKt.emptyList();

        public AppListAdapter() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.data.size();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r7v1, types: [T, java.lang.Object] */
        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(AppItemViewHolder appItemViewHolder, int i) {
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            synchronized (this.lock) {
                ref$ObjectRef.element = this.data.get(i);
            }
            FgsManagerControllerImpl fgsManagerControllerImpl = FgsManagerControllerImpl.this;
            appItemViewHolder.getIconView().setImageDrawable(((RunningApp) ref$ObjectRef.element).getIcon());
            appItemViewHolder.getAppLabelView().setText(((RunningApp) ref$ObjectRef.element).getAppLabel());
            TextView durationView = appItemViewHolder.getDurationView();
            ((SystemClockImpl) fgsManagerControllerImpl.systemClock).getClass();
            durationView.setText(DateUtils.formatDuration(Math.max(android.os.SystemClock.elapsedRealtime() - ((RunningApp) ref$ObjectRef.element).getTimeStarted(), 60000L), 20));
            Button stopButton = appItemViewHolder.getStopButton();
            FgsManagerControllerImpl$AppListAdapter$onBindViewHolder$2$1 fgsManagerControllerImpl$AppListAdapter$onBindViewHolder$2$1 = new FgsManagerControllerImpl$AppListAdapter$onBindViewHolder$2$1();
            fgsManagerControllerImpl$AppListAdapter$onBindViewHolder$2$1.$this_with = appItemViewHolder;
            fgsManagerControllerImpl$AppListAdapter$onBindViewHolder$2$1.this$0 = fgsManagerControllerImpl;
            fgsManagerControllerImpl$AppListAdapter$onBindViewHolder$2$1.$runningApp = ref$ObjectRef;
            VarHandle.storeStoreFence();
            stopButton.setOnClickListener(fgsManagerControllerImpl$AppListAdapter$onBindViewHolder$2$1);
            if (((RunningApp) ref$ObjectRef.element).getUiControl() == UIControl.HIDE_BUTTON) {
                appItemViewHolder.getStopButton().setVisibility(4);
            }
            if (((RunningApp) ref$ObjectRef.element).getStopped()) {
                appItemViewHolder.getStopButton().setEnabled(false);
                appItemViewHolder.getStopButton().setText(R.string.fgs_manager_app_item_stop_button_stopped_label);
                appItemViewHolder.getDurationView().setVisibility(8);
            } else {
                appItemViewHolder.getStopButton().setEnabled(true);
                appItemViewHolder.getStopButton().setText(R.string.fgs_manager_app_item_stop_button_label);
                appItemViewHolder.getDurationView().setVisibility(0);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public AppItemViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            return new AppItemViewHolder(OplusLockIconView$$ExternalSyntheticOutline0.m(viewGroup, R.layout.fgs_manager_app_item, viewGroup, false));
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [T, java.util.List<com.android.systemui.qs.FgsManagerControllerImpl$RunningApp>] */
        public final void setData(List<RunningApp> list) {
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            ref$ObjectRef.element = this.data;
            this.data = list;
            FgsManagerControllerImpl$AppListAdapter$setData$1 fgsManagerControllerImpl$AppListAdapter$setData$1 = new FgsManagerControllerImpl$AppListAdapter$setData$1();
            fgsManagerControllerImpl$AppListAdapter$setData$1.$oldData = ref$ObjectRef;
            fgsManagerControllerImpl$AppListAdapter$setData$1.$newData = list;
            VarHandle.storeStoreFence();
            DiffUtil.calculateDiff(fgsManagerControllerImpl$AppListAdapter$setData$1).dispatchUpdatesTo(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class ForegroundServiceObserver extends IForegroundServiceObserver.Stub {
        public ForegroundServiceObserver() {
        }

        public void onForegroundStateChanged(IBinder iBinder, String str, int i, boolean z) {
            Object obj = FgsManagerControllerImpl.this.lock;
            FgsManagerControllerImpl fgsManagerControllerImpl = FgsManagerControllerImpl.this;
            synchronized (obj) {
                try {
                    UserPackage userPackage = fgsManagerControllerImpl.new UserPackage(i, str);
                    if (z) {
                        Map map = fgsManagerControllerImpl.runningTaskIdentifiers;
                        Object startTimeAndIdentifiers = map.get(userPackage);
                        if (startTimeAndIdentifiers == null) {
                            startTimeAndIdentifiers = new StartTimeAndIdentifiers(fgsManagerControllerImpl.systemClock);
                            map.put(userPackage, startTimeAndIdentifiers);
                        }
                        ((StartTimeAndIdentifiers) startTimeAndIdentifiers).addFgsToken(iBinder);
                    } else {
                        StartTimeAndIdentifiers startTimeAndIdentifiers2 = (StartTimeAndIdentifiers) fgsManagerControllerImpl.runningTaskIdentifiers.get(userPackage);
                        if (startTimeAndIdentifiers2 != null) {
                            startTimeAndIdentifiers2.removeFgsToken(iBinder);
                            if (startTimeAndIdentifiers2.isEmpty()) {
                                fgsManagerControllerImpl.runningTaskIdentifiers.remove(userPackage);
                            }
                        }
                    }
                    fgsManagerControllerImpl.updateNumberOfVisibleRunningPackagesLocked();
                    fgsManagerControllerImpl.updateAppItemsLocked(false);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class StartTimeAndIdentifiers {
        private final Set<IBinder> fgsTokens;
        private final Set<UserVisibleJobSummary> jobSummaries;
        public final long startTime;
        private final SystemClock systemClock;

        public StartTimeAndIdentifiers(SystemClock systemClock) {
            this.systemClock = systemClock;
            ((SystemClockImpl) systemClock).getClass();
            this.startTime = android.os.SystemClock.elapsedRealtime();
            this.fgsTokens = new LinkedHashSet();
            this.jobSummaries = new LinkedHashSet();
        }

        public final void addFgsToken(IBinder iBinder) {
            this.fgsTokens.add(iBinder);
        }

        public final void addJobSummary(UserVisibleJobSummary userVisibleJobSummary) {
            this.jobSummaries.add(userVisibleJobSummary);
        }

        public final void clearJobSummaries() {
            this.jobSummaries.clear();
        }

        public final SystemClock component1() {
            return this.systemClock;
        }

        public final StartTimeAndIdentifiers copy(SystemClock systemClock) {
            return new StartTimeAndIdentifiers(systemClock);
        }

        public final void dump(PrintWriter printWriter) {
            printWriter.println("StartTimeAndIdentifiers: [");
            boolean z = printWriter instanceof IndentingPrintWriter;
            if (z) {
                ((IndentingPrintWriter) printWriter).increaseIndent();
            }
            ((SystemClockImpl) this.systemClock).getClass();
            long jElapsedRealtime = android.os.SystemClock.elapsedRealtime();
            long j = this.startTime;
            long j2 = jElapsedRealtime - j;
            StringBuilder sbM = TimerSpan$$ExternalSyntheticOutline0.m(j, "startTime=", " (time running = ");
            sbM.append(j2);
            sbM.append("ms)");
            printWriter.println(sbM.toString());
            printWriter.println("fgs tokens: [");
            if (z) {
                ((IndentingPrintWriter) printWriter).increaseIndent();
            }
            Iterator<IBinder> it = this.fgsTokens.iterator();
            while (it.hasNext()) {
                printWriter.println(String.valueOf(it.next()));
            }
            if (z) {
                ((IndentingPrintWriter) printWriter).decreaseIndent();
            }
            printWriter.println("job summaries: [");
            if (z) {
                ((IndentingPrintWriter) printWriter).increaseIndent();
            }
            Iterator<UserVisibleJobSummary> it2 = this.jobSummaries.iterator();
            while (it2.hasNext()) {
                printWriter.println(String.valueOf(it2.next()));
            }
            if (z) {
                ((IndentingPrintWriter) printWriter).decreaseIndent();
            }
            printWriter.println("]");
            if (z) {
                ((IndentingPrintWriter) printWriter).decreaseIndent();
            }
            printWriter.println("]");
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof StartTimeAndIdentifiers) && Intrinsics.areEqual(this.systemClock, ((StartTimeAndIdentifiers) obj).systemClock);
        }

        public final Set<IBinder> getFgsTokens() {
            return this.fgsTokens;
        }

        public final Set<UserVisibleJobSummary> getJobSummaries() {
            return this.jobSummaries;
        }

        public final long getStartTime() {
            return this.startTime;
        }

        public final SystemClock getSystemClock() {
            return this.systemClock;
        }

        public final boolean hasFgs() {
            return !this.fgsTokens.isEmpty();
        }

        public final int hashCode() {
            return this.systemClock.hashCode();
        }

        public final boolean isEmpty() {
            return this.fgsTokens.isEmpty() && this.jobSummaries.isEmpty();
        }

        public final void removeFgsToken(IBinder iBinder) {
            this.fgsTokens.remove(iBinder);
        }

        public final void removeJobSummary(UserVisibleJobSummary userVisibleJobSummary) {
            this.jobSummaries.remove(userVisibleJobSummary);
        }

        public String toString() {
            return "StartTimeAndIdentifiers(systemClock=" + this.systemClock + ")";
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class UIControl {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ UIControl[] $VALUES;
        public static final UIControl HIDE_BUTTON;
        public static final UIControl HIDE_ENTRY;
        public static final UIControl NORMAL;

        static {
            UIControl uIControl = new UIControl(DumpHandler.PRIORITY_ARG_NORMAL, 0);
            NORMAL = uIControl;
            UIControl uIControl2 = new UIControl("HIDE_BUTTON", 1);
            HIDE_BUTTON = uIControl2;
            UIControl uIControl3 = new UIControl("HIDE_ENTRY", 2);
            HIDE_ENTRY = uIControl3;
            UIControl[] uIControlArr = {uIControl, uIControl2, uIControl3};
            $VALUES = uIControlArr;
            $ENTRIES = EnumEntriesKt.enumEntries(uIControlArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static UIControl valueOf(String str) {
            return (UIControl) Enum.valueOf(UIControl.class, str);
        }

        public static UIControl[] values() {
            return (UIControl[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class UserPackage {
        public int backgroundRestrictionExemptionReason;
        private final String packageName;
        private UIControl uiControl;
        public boolean uiControlInitialized;
        private final Lazy uid$delegate;
        public final int userId;

        public UserPackage(int i, String str) {
            this.userId = i;
            this.packageName = str;
            FgsManagerControllerImpl$UserPackage$$ExternalSyntheticLambda0 fgsManagerControllerImpl$UserPackage$$ExternalSyntheticLambda0 = new FgsManagerControllerImpl$UserPackage$$ExternalSyntheticLambda0();
            fgsManagerControllerImpl$UserPackage$$ExternalSyntheticLambda0.f$0 = FgsManagerControllerImpl.this;
            fgsManagerControllerImpl$UserPackage$$ExternalSyntheticLambda0.f$1 = this;
            VarHandle.storeStoreFence();
            this.uid$delegate = LazyKt__LazyJVMKt.lazy(fgsManagerControllerImpl$UserPackage$$ExternalSyntheticLambda0);
            this.backgroundRestrictionExemptionReason = -1;
            this.uiControl = UIControl.NORMAL;
        }

        public final void dump(PrintWriter printWriter) {
            printWriter.println("UserPackage: [");
            boolean z = printWriter instanceof IndentingPrintWriter;
            if (z) {
                ((IndentingPrintWriter) printWriter).increaseIndent();
            }
            BiometricMessageDeferral$$ExternalSyntheticOutline0.m("userId=", this.userId, printWriter);
            printWriter.println("packageName=" + this.packageName);
            printWriter.println("uiControl=" + getUiControl() + " (reason=" + this.backgroundRestrictionExemptionReason + ")");
            if (z) {
                ((IndentingPrintWriter) printWriter).decreaseIndent();
            }
            printWriter.println("]");
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof UserPackage)) {
                return false;
            }
            UserPackage userPackage = (UserPackage) obj;
            return Intrinsics.areEqual(userPackage.packageName, this.packageName) && userPackage.userId == this.userId;
        }

        public final int getBackgroundRestrictionExemptionReason() {
            return this.backgroundRestrictionExemptionReason;
        }

        public final String getPackageName() {
            return this.packageName;
        }

        public final UIControl getUiControl() {
            if (!this.uiControlInitialized) {
                updateUiControl();
            }
            return this.uiControl;
        }

        public final int getUid() {
            return ((Number) this.uid$delegate.getValue()).intValue();
        }

        public final int getUserId() {
            return this.userId;
        }

        public final int hashCode() {
            return Objects.hash(Integer.valueOf(this.userId), this.packageName);
        }

        public final boolean isStoppableApp(String str) {
            FgsManagerControllerImpl fgsManagerControllerImpl = FgsManagerControllerImpl.this;
            return ArraysKt___ArraysKt.contains(fgsManagerControllerImpl.getStoppableApps(), str) || ArraysKt___ArraysKt.contains(fgsManagerControllerImpl.getVendorStoppableApps(), str);
        }

        public final void setBackgroundRestrictionExemptionReason(int i) {
            this.backgroundRestrictionExemptionReason = i;
        }

        /* JADX WARN: Removed duplicated region for block: B:31:0x004f  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void updateUiControl() {
            /*
                r3 = this;
                com.android.systemui.qs.FgsManagerControllerImpl r0 = com.android.systemui.qs.FgsManagerControllerImpl.this
                android.app.IActivityManager r1 = com.android.systemui.qs.FgsManagerControllerImpl.access$getActivityManager$p(r0)
                int r2 = r3.getUid()
                int r1 = r1.getBackgroundRestrictionExemptionReason(r2)
                r3.backgroundRestrictionExemptionReason = r1
                r2 = 10
                if (r1 == r2) goto L4f
                r2 = 11
                if (r1 == r2) goto L4f
                r2 = 51
                if (r1 == r2) goto L4c
                r2 = 63
                if (r1 == r2) goto L4c
                r2 = 65
                if (r1 == r2) goto L42
                r0 = 300(0x12c, float:4.2E-43)
                if (r1 == r0) goto L4f
                r0 = 318(0x13e, float:4.46E-43)
                if (r1 == r0) goto L4f
                r0 = 320(0x140, float:4.48E-43)
                if (r1 == r0) goto L4f
                r0 = 327(0x147, float:4.58E-43)
                if (r1 == r0) goto L4f
                r0 = 55
                if (r1 == r0) goto L4f
                r0 = 56
                if (r1 == r0) goto L4f
                switch(r1) {
                    case 322: goto L4f;
                    case 323: goto L4f;
                    case 324: goto L4f;
                    default: goto L3f;
                }
            L3f:
                com.android.systemui.qs.FgsManagerControllerImpl$UIControl r0 = com.android.systemui.qs.FgsManagerControllerImpl.UIControl.NORMAL
                goto L51
            L42:
                boolean r0 = r0.showStopBtnForUserAllowlistedApps
                if (r0 == 0) goto L49
                com.android.systemui.qs.FgsManagerControllerImpl$UIControl r0 = com.android.systemui.qs.FgsManagerControllerImpl.UIControl.NORMAL
                goto L51
            L49:
                com.android.systemui.qs.FgsManagerControllerImpl$UIControl r0 = com.android.systemui.qs.FgsManagerControllerImpl.UIControl.HIDE_BUTTON
                goto L51
            L4c:
                com.android.systemui.qs.FgsManagerControllerImpl$UIControl r0 = com.android.systemui.qs.FgsManagerControllerImpl.UIControl.HIDE_ENTRY
                goto L51
            L4f:
                com.android.systemui.qs.FgsManagerControllerImpl$UIControl r0 = com.android.systemui.qs.FgsManagerControllerImpl.UIControl.HIDE_BUTTON
            L51:
                r3.uiControl = r0
                java.lang.String r0 = r3.packageName
                boolean r0 = r3.isStoppableApp(r0)
                if (r0 == 0) goto L5f
                com.android.systemui.qs.FgsManagerControllerImpl$UIControl r0 = com.android.systemui.qs.FgsManagerControllerImpl.UIControl.NORMAL
                r3.uiControl = r0
            L5f:
                r0 = 1
                r3.uiControlInitialized = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.FgsManagerControllerImpl.UserPackage.updateUiControl():void");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class UserVisibleJobObserver extends IUserVisibleJobObserver.Stub {
        public UserVisibleJobObserver() {
        }

        public void onUserVisibleJobStateChanged(UserVisibleJobSummary userVisibleJobSummary, boolean z) {
            Object obj = FgsManagerControllerImpl.this.lock;
            FgsManagerControllerImpl fgsManagerControllerImpl = FgsManagerControllerImpl.this;
            synchronized (obj) {
                try {
                    UserPackage userPackage = fgsManagerControllerImpl.new UserPackage(UserHandle.getUserId(userVisibleJobSummary.getCallingUid()), userVisibleJobSummary.getCallingPackageName());
                    if (z) {
                        Map map = fgsManagerControllerImpl.runningTaskIdentifiers;
                        Object startTimeAndIdentifiers = map.get(userPackage);
                        if (startTimeAndIdentifiers == null) {
                            startTimeAndIdentifiers = new StartTimeAndIdentifiers(fgsManagerControllerImpl.systemClock);
                            map.put(userPackage, startTimeAndIdentifiers);
                        }
                        ((StartTimeAndIdentifiers) startTimeAndIdentifiers).addJobSummary(userVisibleJobSummary);
                    } else {
                        StartTimeAndIdentifiers startTimeAndIdentifiers2 = (StartTimeAndIdentifiers) fgsManagerControllerImpl.runningTaskIdentifiers.get(userPackage);
                        if (startTimeAndIdentifiers2 != null) {
                            startTimeAndIdentifiers2.removeJobSummary(userVisibleJobSummary);
                            if (startTimeAndIdentifiers2.isEmpty()) {
                                fgsManagerControllerImpl.runningTaskIdentifiers.remove(userPackage);
                            }
                        }
                    }
                    fgsManagerControllerImpl.updateNumberOfVisibleRunningPackagesLocked();
                    fgsManagerControllerImpl.updateAppItemsLocked(false);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.FgsManagerControllerImpl$logEvent$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ int $event;
        public /* synthetic */ String $packageName;
        public /* synthetic */ long $timeLogged;
        public /* synthetic */ long $timeStarted;
        public /* synthetic */ int $userId;
        public /* synthetic */ FgsManagerControllerImpl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            int packageUidAsUser = this.this$0.packageManager.getPackageUidAsUser(this.$packageName, this.$userId);
            int i = this.$event;
            long j = this.$timeLogged - this.$timeStarted;
            StatsEvent.Builder builderNewBuilder = StatsEvent.newBuilder();
            builderNewBuilder.setAtomId(450);
            builderNewBuilder.writeInt(packageUidAsUser);
            builderNewBuilder.addBooleanAnnotation((byte) 1, true);
            builderNewBuilder.writeInt(i);
            builderNewBuilder.writeLong(j);
            builderNewBuilder.usePooledBuffer();
            StatsLog.write(builderNewBuilder.build());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.FgsManagerControllerImpl$updateAppItemsLocked$2, reason: invalid class name */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ Map $packagesToStartTime;
        public /* synthetic */ Set $profileIds;
        public /* synthetic */ boolean $refreshUiControls;
        public /* synthetic */ FgsManagerControllerImpl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            FgsManagerControllerImpl.access$updateAppItems(this.this$0, this.$packagesToStartTime, this.$profileIds, this.$refreshUiControls);
        }
    }

    public FgsManagerControllerImpl(Resources resources, Executor executor, Executor executor2, SystemClock systemClock, IActivityManager iActivityManager, JobScheduler jobScheduler, PackageManager packageManager, UserTracker userTracker, DeviceConfigProxy deviceConfigProxy, DialogTransitionAnimator dialogTransitionAnimator, BroadcastDispatcher broadcastDispatcher, DumpManager dumpManager, SystemUIDialog.Factory factory, ShadeDialogContextInteractor shadeDialogContextInteractor) {
        this.resources = resources;
        this.mainExecutor = executor;
        this.backgroundExecutor = executor2;
        this.systemClock = systemClock;
        this.activityManager = iActivityManager;
        this.jobScheduler = jobScheduler;
        this.packageManager = packageManager;
        this.userTracker = userTracker;
        this.deviceConfigProxy = deviceConfigProxy;
        this.dialogTransitionAnimator = dialogTransitionAnimator;
        this.broadcastDispatcher = broadcastDispatcher;
        this.dumpManager = dumpManager;
        this.systemUIDialogFactory = factory;
        this.shadeDialogContextRepository = shadeDialogContextInteractor;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this._showFooterDot = MutableStateFlow;
        this.showFooterDot = FlowKt.asStateFlow(MutableStateFlow);
        this.showUserVisibleJobs = true;
        this.informJobSchedulerOfPendingAppStop = true;
        this.lock = new Object();
        this.currentProfileIds = new LinkedHashSet();
        this.runningTaskIdentifiers = new LinkedHashMap();
        this.appListAdapter = new AppListAdapter();
        this.runningApps = new ArrayMap<>();
        FgsManagerControllerImpl$userTrackerCallback$1 fgsManagerControllerImpl$userTrackerCallback$1 = new FgsManagerControllerImpl$userTrackerCallback$1();
        fgsManagerControllerImpl$userTrackerCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.userTrackerCallback = fgsManagerControllerImpl$userTrackerCallback$1;
        this.foregroundServiceObserver = new ForegroundServiceObserver();
        this.userVisibleJobObserver = new UserVisibleJobObserver();
        FgsManagerControllerImpl$$ExternalSyntheticLambda0 fgsManagerControllerImpl$$ExternalSyntheticLambda0 = new FgsManagerControllerImpl$$ExternalSyntheticLambda0(0);
        fgsManagerControllerImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.stoppableApps$delegate = LazyKt__LazyJVMKt.lazy(fgsManagerControllerImpl$$ExternalSyntheticLambda0);
        FgsManagerControllerImpl$$ExternalSyntheticLambda0 fgsManagerControllerImpl$$ExternalSyntheticLambda02 = new FgsManagerControllerImpl$$ExternalSyntheticLambda0(1);
        fgsManagerControllerImpl$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.vendorStoppableApps$delegate = LazyKt__LazyJVMKt.lazy(fgsManagerControllerImpl$$ExternalSyntheticLambda02);
        this.onNumberOfPackagesChangedListeners = new LinkedHashSet();
        this.onDialogDismissedListeners = new LinkedHashSet();
    }

    public static final void access$onShowUserVisibleJobsFlagChanged(FgsManagerControllerImpl fgsManagerControllerImpl) {
        boolean z = fgsManagerControllerImpl.showUserVisibleJobs;
        JobScheduler jobScheduler = fgsManagerControllerImpl.jobScheduler;
        UserVisibleJobObserver userVisibleJobObserver = fgsManagerControllerImpl.userVisibleJobObserver;
        if (z) {
            jobScheduler.registerUserVisibleJobObserver(userVisibleJobObserver);
            return;
        }
        jobScheduler.unregisterUserVisibleJobObserver(userVisibleJobObserver);
        synchronized (fgsManagerControllerImpl.lock) {
            try {
                for (Map.Entry<UserPackage, StartTimeAndIdentifiers> entry : fgsManagerControllerImpl.runningTaskIdentifiers.entrySet()) {
                    UserPackage key = entry.getKey();
                    StartTimeAndIdentifiers value = entry.getValue();
                    if (value.hasFgs()) {
                        value.clearJobSummaries();
                    } else {
                        fgsManagerControllerImpl.runningTaskIdentifiers.remove(key);
                    }
                }
                fgsManagerControllerImpl.updateNumberOfVisibleRunningPackagesLocked();
                fgsManagerControllerImpl.updateAppItemsLocked(false);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final void access$stopPackage(FgsManagerControllerImpl fgsManagerControllerImpl, int i, String str, long j) {
        fgsManagerControllerImpl.logEvent(i, j, str, true);
        fgsManagerControllerImpl.new UserPackage(i, str);
        if (fgsManagerControllerImpl.showUserVisibleJobs || fgsManagerControllerImpl.informJobSchedulerOfPendingAppStop) {
            fgsManagerControllerImpl.jobScheduler.notePendingUserRequestedAppStop(str, i, "task manager");
        }
        fgsManagerControllerImpl.activityManager.stopAppForUser(str, i);
    }

    public static final void access$updateAppItems(FgsManagerControllerImpl fgsManagerControllerImpl, Map map, Set set, boolean z) {
        RunningApp runningApp;
        if (z) {
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                ((UserPackage) ((Map.Entry) it.next()).getKey()).updateUiControl();
            }
        }
        Set setKeySet = map.keySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            UserPackage userPackage = (UserPackage) obj;
            if (set.contains(Integer.valueOf(userPackage.getUserId())) && userPackage.getUiControl() != UIControl.HIDE_ENTRY && ((runningApp = fgsManagerControllerImpl.runningApps.get(userPackage)) == null || !runningApp.getStopped())) {
                arrayList.add(obj);
            }
        }
        Set<UserPackage> setKeySet2 = fgsManagerControllerImpl.runningApps.keySet();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : setKeySet2) {
            if (!map.containsKey((UserPackage) obj2)) {
                arrayList2.add(obj2);
            }
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            int i3 = i2 + 1;
            UserPackage userPackage2 = (UserPackage) arrayList.get(i2);
            ApplicationInfo applicationInfoAsUser = fgsManagerControllerImpl.packageManager.getApplicationInfoAsUser(userPackage2.getPackageName(), 0, userPackage2.getUserId());
            ArrayMap<UserPackage, RunningApp> arrayMap = fgsManagerControllerImpl.runningApps;
            int userId = userPackage2.getUserId();
            String packageName = userPackage2.getPackageName();
            Object obj3 = map.get(userPackage2);
            obj3.getClass();
            long jLongValue = ((Number) obj3).longValue();
            UIControl uiControl = userPackage2.getUiControl();
            CharSequence applicationLabel = fgsManagerControllerImpl.packageManager.getApplicationLabel(applicationInfoAsUser);
            PackageManager packageManager = fgsManagerControllerImpl.packageManager;
            arrayMap.put(userPackage2, new RunningApp(userId, packageName, jLongValue, uiControl, applicationLabel, packageManager.getUserBadgedIcon(packageManager.getApplicationIcon(applicationInfoAsUser), UserHandle.of(userPackage2.getUserId()))));
            String packageName2 = userPackage2.getPackageName();
            int userId2 = userPackage2.getUserId();
            RunningApp runningApp2 = fgsManagerControllerImpl.runningApps.get(userPackage2);
            runningApp2.getClass();
            fgsManagerControllerImpl.logEvent(userId2, runningApp2.getTimeStarted(), packageName2, false);
            i2 = i3;
        }
        int size2 = arrayList2.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj4 = arrayList2.get(i4);
            i4++;
            UserPackage userPackage3 = (UserPackage) obj4;
            RunningApp runningApp3 = fgsManagerControllerImpl.runningApps.get(userPackage3);
            runningApp3.getClass();
            RunningApp runningApp4 = runningApp3;
            RunningApp runningAppCopy$default = RunningApp.copy$default(runningApp4);
            runningAppCopy$default.setStopped(true);
            runningAppCopy$default.setAppLabel(runningApp4.getAppLabel());
            runningAppCopy$default.setIcon(runningApp4.getIcon());
            fgsManagerControllerImpl.runningApps.put(userPackage3, runningAppCopy$default);
        }
        Executor executor = fgsManagerControllerImpl.mainExecutor;
        FgsManagerControllerImpl$updateAppItems$4 fgsManagerControllerImpl$updateAppItems$4 = new FgsManagerControllerImpl$updateAppItems$4(i);
        fgsManagerControllerImpl$updateAppItems$4.this$0 = fgsManagerControllerImpl;
        VarHandle.storeStoreFence();
        executor.execute(fgsManagerControllerImpl$updateAppItems$4);
    }

    private final int getNumVisibleButtonsLocked() {
        Set<UserPackage> setKeySet = this.runningTaskIdentifiers.keySet();
        int i = 0;
        if ((setKeySet instanceof Collection) && setKeySet.isEmpty()) {
            return 0;
        }
        for (UserPackage userPackage : setKeySet) {
            if (userPackage.getUiControl() != UIControl.HIDE_BUTTON && this.currentProfileIds.contains(Integer.valueOf(userPackage.getUserId())) && (i = i + 1) < 0) {
                CollectionsKt__CollectionsKt.throwCountOverflow();
                throw null;
            }
        }
        return i;
    }

    private final int getNumVisiblePackagesLocked() {
        Set<UserPackage> setKeySet = this.runningTaskIdentifiers.keySet();
        int i = 0;
        if ((setKeySet instanceof Collection) && setKeySet.isEmpty()) {
            return 0;
        }
        for (UserPackage userPackage : setKeySet) {
            if (userPackage.getUiControl() != UIControl.HIDE_ENTRY && this.currentProfileIds.contains(Integer.valueOf(userPackage.getUserId())) && (i = i + 1) < 0) {
                CollectionsKt__CollectionsKt.throwCountOverflow();
                throw null;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String[] getStoppableApps() {
        return (String[]) this.stoppableApps$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String[] getVendorStoppableApps() {
        return (String[]) this.vendorStoppableApps$delegate.getValue();
    }

    @Override // com.android.systemui.qs.FgsManagerController
    public void addOnDialogDismissedListener(FgsManagerController.OnDialogDismissedListener onDialogDismissedListener) {
        synchronized (this.lock) {
            this.onDialogDismissedListeners.add(onDialogDismissedListener);
        }
    }

    @Override // com.android.systemui.qs.FgsManagerController
    public void addOnNumberOfPackagesChangedListener(FgsManagerController.OnNumberOfPackagesChangedListener onNumberOfPackagesChangedListener) {
        synchronized (this.lock) {
            this.onNumberOfPackagesChangedListeners.add(onNumberOfPackagesChangedListener);
        }
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        PrintWriter indentingPrintWriter = new IndentingPrintWriter(printWriter);
        synchronized (this.lock) {
            try {
                indentingPrintWriter.println("current user profiles = " + this.currentProfileIds);
                indentingPrintWriter.println("newChangesSinceDialogWasShown=" + getNewChangesSinceDialogWasDismissed());
                indentingPrintWriter.println("Running task identifiers: [");
                indentingPrintWriter.increaseIndent();
                for (Map.Entry<UserPackage, StartTimeAndIdentifiers> entry : this.runningTaskIdentifiers.entrySet()) {
                    UserPackage key = entry.getKey();
                    StartTimeAndIdentifiers value = entry.getValue();
                    indentingPrintWriter.println("{");
                    indentingPrintWriter.increaseIndent();
                    key.dump(indentingPrintWriter);
                    value.dump(indentingPrintWriter);
                    indentingPrintWriter.decreaseIndent();
                    indentingPrintWriter.println("}");
                }
                indentingPrintWriter.decreaseIndent();
                indentingPrintWriter.println("]");
                indentingPrintWriter.println("Loaded package UI info: [");
                indentingPrintWriter.increaseIndent();
                for (Map.Entry<UserPackage, RunningApp> entry2 : this.runningApps.entrySet()) {
                    UserPackage key2 = entry2.getKey();
                    RunningApp value2 = entry2.getValue();
                    indentingPrintWriter.println("{");
                    indentingPrintWriter.increaseIndent();
                    key2.dump(indentingPrintWriter);
                    value2.dump(indentingPrintWriter, this.systemClock);
                    indentingPrintWriter.decreaseIndent();
                    indentingPrintWriter.println("}");
                }
                indentingPrintWriter.decreaseIndent();
                indentingPrintWriter.println("]");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.android.systemui.qs.FgsManagerController
    public boolean getIncludesUserVisibleJobs() {
        return this.showUserVisibleJobs;
    }

    public final boolean getInitialized() {
        return this.initialized;
    }

    @Override // com.android.systemui.qs.FgsManagerController
    public boolean getNewChangesSinceDialogWasDismissed() {
        return this.newChangesSinceDialogWasDismissed;
    }

    @Override // com.android.systemui.qs.FgsManagerController
    public int getNumRunningPackages() {
        int numVisiblePackagesLocked;
        synchronized (this.lock) {
            numVisiblePackagesLocked = getNumVisiblePackagesLocked();
        }
        return numVisiblePackagesLocked;
    }

    @Override // com.android.systemui.qs.FgsManagerController
    public StateFlow getShowFooterDot() {
        return this.showFooterDot;
    }

    public final MutableStateFlow get_showFooterDot() {
        return this._showFooterDot;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0073 A[Catch: all -> 0x003f, LOOP:0: B:18:0x006d->B:20:0x0073, LOOP_END, TryCatch #1 {, blocks: (B:4:0x0003, B:8:0x0009, B:9:0x002c, B:11:0x0037, B:17:0x004b, B:18:0x006d, B:20:0x0073, B:21:0x0083, B:16:0x0044), top: B:28:0x0003, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void init() {
        /*
            r12 = this;
            java.lang.Object r1 = r12.lock
            monitor-enter(r1)
            boolean r0 = r12.initialized     // Catch: java.lang.Throwable -> L3f
            if (r0 == 0) goto L9
            monitor-exit(r1)
            return
        L9:
            com.android.systemui.util.DeviceConfigProxy r0 = r12.deviceConfigProxy     // Catch: java.lang.Throwable -> L3f
            java.lang.String r2 = "systemui"
            java.lang.String r3 = "task_manager_show_user_visible_jobs"
            r0.getClass()     // Catch: java.lang.Throwable -> L3f
            r4 = 1
            boolean r0 = android.provider.DeviceConfig.getBoolean(r2, r3, r4)     // Catch: java.lang.Throwable -> L3f
            r12.showUserVisibleJobs = r0     // Catch: java.lang.Throwable -> L3f
            com.android.systemui.util.DeviceConfigProxy r0 = r12.deviceConfigProxy     // Catch: java.lang.Throwable -> L3f
            java.lang.String r2 = "systemui"
            java.lang.String r3 = "task_manager_inform_job_scheduler_of_pending_app_stop"
            r0.getClass()     // Catch: java.lang.Throwable -> L3f
            boolean r0 = android.provider.DeviceConfig.getBoolean(r2, r3, r4)     // Catch: java.lang.Throwable -> L3f
            r12.informJobSchedulerOfPendingAppStop = r0     // Catch: java.lang.Throwable -> L3f
            android.app.IActivityManager r0 = r12.activityManager     // Catch: java.lang.Throwable -> L3f android.os.RemoteException -> L43
            com.android.systemui.qs.FgsManagerControllerImpl$ForegroundServiceObserver r2 = r12.foregroundServiceObserver     // Catch: java.lang.Throwable -> L3f android.os.RemoteException -> L43
            r0.registerForegroundServiceObserver(r2)     // Catch: java.lang.Throwable -> L3f android.os.RemoteException -> L43
            boolean r0 = r12.showUserVisibleJobs     // Catch: java.lang.Throwable -> L3f android.os.RemoteException -> L43
            if (r0 == 0) goto L4b
            android.app.job.JobScheduler r0 = r12.jobScheduler     // Catch: java.lang.Throwable -> L3f android.os.RemoteException -> L43
            com.android.systemui.qs.FgsManagerControllerImpl$UserVisibleJobObserver r2 = r12.userVisibleJobObserver     // Catch: java.lang.Throwable -> L3f android.os.RemoteException -> L43
            r0.registerUserVisibleJobObserver(r2)     // Catch: java.lang.Throwable -> L3f android.os.RemoteException -> L43
            goto L4b
        L3f:
            r0 = move-exception
            r12 = r0
            goto Le7
        L43:
            r0 = move-exception
            java.lang.RuntimeException r0 = r0.rethrowFromSystemServer()     // Catch: java.lang.Throwable -> L3f
            r0.getClass()     // Catch: java.lang.Throwable -> L3f
        L4b:
            com.android.systemui.settings.UserTracker r0 = r12.userTracker     // Catch: java.lang.Throwable -> L3f
            com.android.systemui.qs.FgsManagerControllerImpl$userTrackerCallback$1 r2 = r12.userTrackerCallback     // Catch: java.lang.Throwable -> L3f
            java.util.concurrent.Executor r3 = r12.backgroundExecutor     // Catch: java.lang.Throwable -> L3f
            r0.addCallback(r2, r3)     // Catch: java.lang.Throwable -> L3f
            java.util.Set<java.lang.Integer> r0 = r12.currentProfileIds     // Catch: java.lang.Throwable -> L3f
            com.android.systemui.settings.UserTracker r2 = r12.userTracker     // Catch: java.lang.Throwable -> L3f
            java.util.List r2 = r2.getUserProfiles()     // Catch: java.lang.Throwable -> L3f
            java.lang.Iterable r2 = (java.lang.Iterable) r2     // Catch: java.lang.Throwable -> L3f
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L3f
            r5 = 10
            int r5 = kotlin.collections.CollectionsKt__IterablesKt.collectionSizeOrDefault(r2, r5)     // Catch: java.lang.Throwable -> L3f
            r3.<init>(r5)     // Catch: java.lang.Throwable -> L3f
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> L3f
        L6d:
            boolean r5 = r2.hasNext()     // Catch: java.lang.Throwable -> L3f
            if (r5 == 0) goto L83
            java.lang.Object r5 = r2.next()     // Catch: java.lang.Throwable -> L3f
            android.content.pm.UserInfo r5 = (android.content.pm.UserInfo) r5     // Catch: java.lang.Throwable -> L3f
            int r5 = r5.id     // Catch: java.lang.Throwable -> L3f
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch: java.lang.Throwable -> L3f
            r3.add(r5)     // Catch: java.lang.Throwable -> L3f
            goto L6d
        L83:
            r0.addAll(r3)     // Catch: java.lang.Throwable -> L3f
            com.android.systemui.util.DeviceConfigProxy r0 = r12.deviceConfigProxy     // Catch: java.lang.Throwable -> L3f
            java.lang.String r2 = "systemui"
            java.util.concurrent.Executor r3 = r12.backgroundExecutor     // Catch: java.lang.Throwable -> L3f
            com.android.systemui.qs.FgsManagerControllerImpl$init$1$2 r5 = new com.android.systemui.qs.FgsManagerControllerImpl$init$1$2     // Catch: java.lang.Throwable -> L3f
            r5.<init>()     // Catch: java.lang.Throwable -> L3f
            r5.this$0 = r12     // Catch: java.lang.Throwable -> L3f
            java.lang.invoke.VarHandle.storeStoreFence()     // Catch: java.lang.Throwable -> L3f
            r0.getClass()     // Catch: java.lang.Throwable -> L3f
            android.provider.DeviceConfig.addOnPropertiesChangedListener(r2, r3, r5)     // Catch: java.lang.Throwable -> L3f
            kotlinx.coroutines.flow.MutableStateFlow r0 = r12._showFooterDot     // Catch: java.lang.Throwable -> L3f
            com.android.systemui.util.DeviceConfigProxy r2 = r12.deviceConfigProxy     // Catch: java.lang.Throwable -> L3f
            java.lang.String r3 = "systemui"
            java.lang.String r5 = "task_manager_show_footer_dot"
            r2.getClass()     // Catch: java.lang.Throwable -> L3f
            r2 = 0
            boolean r2 = android.provider.DeviceConfig.getBoolean(r3, r5, r2)     // Catch: java.lang.Throwable -> L3f
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)     // Catch: java.lang.Throwable -> L3f
            r0.setValue(r2)     // Catch: java.lang.Throwable -> L3f
            com.android.systemui.util.DeviceConfigProxy r0 = r12.deviceConfigProxy     // Catch: java.lang.Throwable -> L3f
            java.lang.String r2 = "systemui"
            java.lang.String r3 = "show_stop_button_for_user_allowlisted_apps"
            r0.getClass()     // Catch: java.lang.Throwable -> L3f
            boolean r0 = android.provider.DeviceConfig.getBoolean(r2, r3, r4)     // Catch: java.lang.Throwable -> L3f
            r12.showStopBtnForUserAllowlistedApps = r0     // Catch: java.lang.Throwable -> L3f
            com.android.systemui.dump.DumpManager r0 = r12.dumpManager     // Catch: java.lang.Throwable -> L3f
            r0.registerDumpable(r12)     // Catch: java.lang.Throwable -> L3f
            com.android.systemui.broadcast.BroadcastDispatcher r5 = r12.broadcastDispatcher     // Catch: java.lang.Throwable -> L3f
            com.android.systemui.qs.FgsManagerControllerImpl$init$1$3 r6 = new com.android.systemui.qs.FgsManagerControllerImpl$init$1$3     // Catch: java.lang.Throwable -> L3f
            r6.<init>()     // Catch: java.lang.Throwable -> L3f
            android.content.IntentFilter r7 = new android.content.IntentFilter     // Catch: java.lang.Throwable -> L3f
            java.lang.String r0 = "android.intent.action.SHOW_FOREGROUND_SERVICE_MANAGER"
            r7.<init>(r0)     // Catch: java.lang.Throwable -> L3f
            java.util.concurrent.Executor r8 = r12.mainExecutor     // Catch: java.lang.Throwable -> L3f
            r10 = 4
            r11 = 40
            r9 = 0
            com.android.systemui.broadcast.BroadcastDispatcher.registerReceiver$default(r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L3f
            r12.initialized = r4     // Catch: java.lang.Throwable -> L3f
            monitor-exit(r1)
            return
        Le7:
            monitor-exit(r1)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.FgsManagerControllerImpl.init():void");
    }

    public final void logEvent(int i, long j, String str, boolean z) {
        ((SystemClockImpl) this.systemClock).getClass();
        long jElapsedRealtime = android.os.SystemClock.elapsedRealtime();
        int i2 = z ? 2 : 1;
        Executor executor = this.backgroundExecutor;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$packageName = str;
        anonymousClass1.$userId = i;
        anonymousClass1.$event = i2;
        anonymousClass1.$timeLogged = jElapsedRealtime;
        anonymousClass1.$timeStarted = j;
        VarHandle.storeStoreFence();
        executor.execute(anonymousClass1);
    }

    @Override // com.android.systemui.qs.FgsManagerController
    public void removeOnDialogDismissedListener(FgsManagerController.OnDialogDismissedListener onDialogDismissedListener) {
        synchronized (this.lock) {
            this.onDialogDismissedListeners.remove(onDialogDismissedListener);
        }
    }

    @Override // com.android.systemui.qs.FgsManagerController
    public void removeOnNumberOfPackagesChangedListener(FgsManagerController.OnNumberOfPackagesChangedListener onNumberOfPackagesChangedListener) {
        synchronized (this.lock) {
            this.onNumberOfPackagesChangedListeners.remove(onNumberOfPackagesChangedListener);
        }
    }

    public final void setInitialized(boolean z) {
        this.initialized = z;
    }

    @Override // com.android.systemui.qs.FgsManagerController
    public void showDialog(Expandable expandable) {
        synchronized (this.lock) {
            if (this.dialog == null) {
                SystemUIDialog systemUIDialogCreate = this.systemUIDialogFactory.create(this.shadeDialogContextRepository.getContext());
                systemUIDialogCreate.setTitle(R.string.fgs_manager_dialog_title);
                systemUIDialogCreate.setMessage(R.string.fgs_manager_dialog_message);
                Context context = systemUIDialogCreate.getContext();
                RecyclerView recyclerView = new RecyclerView(context);
                recyclerView.setLayoutManager(new LinearLayoutManager(context));
                recyclerView.setAdapter(this.appListAdapter);
                systemUIDialogCreate.setView(recyclerView, 0, context.getResources().getDimensionPixelSize(R.dimen.fgs_manager_list_top_spacing), 0, 0);
                this.dialog = systemUIDialogCreate;
                FgsManagerControllerImpl$showDialog$1$1 fgsManagerControllerImpl$showDialog$1$1 = new FgsManagerControllerImpl$showDialog$1$1();
                fgsManagerControllerImpl$showDialog$1$1.this$0 = this;
                fgsManagerControllerImpl$showDialog$1$1.$recyclerView = recyclerView;
                VarHandle.storeStoreFence();
                systemUIDialogCreate.setOnDismissListener(fgsManagerControllerImpl$showDialog$1$1);
                Executor executor = this.mainExecutor;
                FgsManagerControllerImpl$showDialog$1$2 fgsManagerControllerImpl$showDialog$1$2 = new FgsManagerControllerImpl$showDialog$1$2();
                fgsManagerControllerImpl$showDialog$1$2.$expandable = expandable;
                fgsManagerControllerImpl$showDialog$1$2.this$0 = this;
                fgsManagerControllerImpl$showDialog$1$2.$dialog = systemUIDialogCreate;
                VarHandle.storeStoreFence();
                executor.execute(fgsManagerControllerImpl$showDialog$1$2);
                updateAppItemsLocked(true);
            }
        }
    }

    public final void updateAppItemsLocked(boolean z) {
        if (this.dialog == null) {
            Executor executor = this.backgroundExecutor;
            FgsManagerControllerImpl$updateAppItems$4 fgsManagerControllerImpl$updateAppItems$4 = new FgsManagerControllerImpl$updateAppItems$4(1);
            fgsManagerControllerImpl$updateAppItems$4.this$0 = this;
            VarHandle.storeStoreFence();
            executor.execute(fgsManagerControllerImpl$updateAppItems$4);
            return;
        }
        Map<UserPackage, StartTimeAndIdentifiers> map = this.runningTaskIdentifiers;
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), Long.valueOf(((StartTimeAndIdentifiers) entry.getValue()).getStartTime()));
        }
        Set set = CollectionsKt___CollectionsKt.toSet(this.currentProfileIds);
        Executor executor2 = this.backgroundExecutor;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        anonymousClass2.$packagesToStartTime = linkedHashMap;
        anonymousClass2.$profileIds = set;
        anonymousClass2.$refreshUiControls = z;
        VarHandle.storeStoreFence();
        executor2.execute(anonymousClass2);
    }

    public final void updateNumberOfVisibleRunningPackagesLocked() {
        int numVisiblePackagesLocked = getNumVisiblePackagesLocked();
        if (numVisiblePackagesLocked != this.lastNumberOfVisiblePackages) {
            this.lastNumberOfVisiblePackages = numVisiblePackagesLocked;
            this.newChangesSinceDialogWasDismissed = true;
            for (FgsManagerController.OnNumberOfPackagesChangedListener onNumberOfPackagesChangedListener : this.onNumberOfPackagesChangedListeners) {
                Executor executor = this.backgroundExecutor;
                FgsManagerControllerImpl$updateNumberOfVisibleRunningPackagesLocked$1$1 fgsManagerControllerImpl$updateNumberOfVisibleRunningPackagesLocked$1$1 = new FgsManagerControllerImpl$updateNumberOfVisibleRunningPackagesLocked$1$1();
                fgsManagerControllerImpl$updateNumberOfVisibleRunningPackagesLocked$1$1.$it = onNumberOfPackagesChangedListener;
                fgsManagerControllerImpl$updateNumberOfVisibleRunningPackagesLocked$1$1.$num = numVisiblePackagesLocked;
                VarHandle.storeStoreFence();
                executor.execute(fgsManagerControllerImpl$updateNumberOfVisibleRunningPackagesLocked$1$1);
            }
        }
    }

    @Override // com.android.systemui.qs.FgsManagerController
    public final int visibleButtonsCount() {
        int numVisibleButtonsLocked;
        synchronized (this.lock) {
            numVisibleButtonsLocked = getNumVisibleButtonsLocked();
        }
        return numVisibleButtonsLocked;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class RunningApp {
        private CharSequence appLabel;
        private Drawable icon;
        private final String packageName;
        public boolean stopped;
        public final long timeStarted;
        private final UIControl uiControl;
        public final int userId;

        public RunningApp(int i, String str, long j, UIControl uIControl) {
            this.userId = i;
            this.packageName = str;
            this.timeStarted = j;
            this.uiControl = uIControl;
            this.appLabel = "";
        }

        public static /* synthetic */ RunningApp copy$default(RunningApp runningApp) {
            return runningApp.copy(runningApp.userId, runningApp.packageName, runningApp.timeStarted, runningApp.uiControl);
        }

        public final String component2() {
            return this.packageName;
        }

        public final UIControl component4() {
            return this.uiControl;
        }

        public final RunningApp copy(int i, String str, long j, UIControl uIControl) {
            return new RunningApp(i, str, j, uIControl);
        }

        public final void dump(PrintWriter printWriter, SystemClock systemClock) {
            printWriter.println("RunningApp: [");
            boolean z = printWriter instanceof IndentingPrintWriter;
            if (z) {
                ((IndentingPrintWriter) printWriter).increaseIndent();
            }
            BiometricMessageDeferral$$ExternalSyntheticOutline0.m("userId=", this.userId, printWriter);
            ActionReceiver$$ExternalSyntheticOutline1.m("packageName=", this.packageName, printWriter);
            ((SystemClockImpl) systemClock).getClass();
            long jElapsedRealtime = android.os.SystemClock.elapsedRealtime();
            long j = this.timeStarted;
            StringBuilder sbM = TimerSpan$$ExternalSyntheticOutline0.m(j, "timeStarted=", " (time since start = ");
            sbM.append(jElapsedRealtime - j);
            sbM.append("ms)");
            printWriter.println(sbM.toString());
            printWriter.println("uiControl=" + this.uiControl);
            printWriter.println("appLabel=" + ((Object) this.appLabel));
            printWriter.println("icon=" + this.icon);
            OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "stopped=", this.stopped);
            if (z) {
                ((IndentingPrintWriter) printWriter).decreaseIndent();
            }
            printWriter.println("]");
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RunningApp)) {
                return false;
            }
            RunningApp runningApp = (RunningApp) obj;
            return this.userId == runningApp.userId && Intrinsics.areEqual(this.packageName, runningApp.packageName) && this.timeStarted == runningApp.timeStarted && this.uiControl == runningApp.uiControl;
        }

        public final CharSequence getAppLabel() {
            return this.appLabel;
        }

        public final Drawable getIcon() {
            return this.icon;
        }

        public final String getPackageName() {
            return this.packageName;
        }

        public final boolean getStopped() {
            return this.stopped;
        }

        public final long getTimeStarted() {
            return this.timeStarted;
        }

        public final UIControl getUiControl() {
            return this.uiControl;
        }

        public final int getUserId() {
            return this.userId;
        }

        public final int hashCode() {
            return this.uiControl.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(Integer.hashCode(this.userId) * 31, 31, this.packageName), 31, this.timeStarted);
        }

        public final void setAppLabel(CharSequence charSequence) {
            this.appLabel = charSequence;
        }

        public final void setIcon(Drawable drawable) {
            this.icon = drawable;
        }

        public final void setStopped(boolean z) {
            this.stopped = z;
        }

        public String toString() {
            String str = this.packageName;
            UIControl uIControl = this.uiControl;
            StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m(this.userId, "RunningApp(userId=", ", packageName=", str, ", timeStarted=");
            sbM.append(this.timeStarted);
            sbM.append(", uiControl=");
            sbM.append(uIControl);
            sbM.append(")");
            return sbM.toString();
        }

        public RunningApp(int i, String str, long j, UIControl uIControl, CharSequence charSequence, Drawable drawable) {
            this(i, str, j, uIControl);
            this.appLabel = charSequence;
            this.icon = drawable;
        }
    }
}
