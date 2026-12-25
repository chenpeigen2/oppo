package com.android.systemui.controls.ui;

import android.app.Activity;
import android.app.Dialog;
import android.app.PendingIntent;
import android.content.Context;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.service.controls.Control;
import android.util.Log;
import android.view.ViewGroup;
import com.android.internal.annotations.VisibleForTesting;
import com.android.systemui.broadcast.BroadcastSender;
import com.android.systemui.broadcast.BroadcastSender$$ExternalSyntheticLambda0;
import com.android.systemui.controls.ControlsMetricsLogger;
import com.android.systemui.controls.settings.ControlsSettingsRepository;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.statusbar.VibratorHelper;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.wm.shell.taskview.TaskView;
import com.android.wm.shell.taskview.TaskViewFactory;
import com.oplus.transition.OplusAnimationController;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.Consumer;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ControlActionCoordinatorImpl implements ControlActionCoordinator {
    public static final Companion Companion = new Companion();
    private Set<String> actionsInProgress = new LinkedHashSet();
    private Context activityContext;
    public WeakReference activityReference;
    private final ActivityStarter activityStarter;
    private final DelayableExecutor bgExecutor;
    private final BroadcastSender broadcastSender;
    private final Context context;
    private final ControlsMetricsLogger controlsMetricsLogger;
    private final ControlsSettingsRepository controlsSettingsRepository;
    private Dialog dialog;
    private final KeyguardStateController keyguardStateController;
    private Action pendingAction;
    private final Optional<TaskViewFactory> taskViewFactory;
    private final DelayableExecutor uiExecutor;
    private final VibratorHelper vibrator;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Action {
        public final boolean authIsRequired;
        public final boolean blockable;
        private final String controlId;
        private final Function0 f;

        public Action(String str, Function0 function0, boolean z, boolean z2) {
            this.controlId = str;
            this.f = function0;
            this.blockable = z;
            this.authIsRequired = z2;
        }

        public final boolean getAuthIsRequired() {
            return this.authIsRequired;
        }

        public final boolean getBlockable() {
            return this.blockable;
        }

        public final String getControlId() {
            return this.controlId;
        }

        public final Function0 getF() {
            return this.f;
        }

        public final void invoke() {
            if (!this.blockable || ControlActionCoordinatorImpl.access$shouldRunAction(ControlActionCoordinatorImpl.this, this.controlId)) {
                this.f.invoke();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.controls.ui.ControlActionCoordinatorImpl$bouncerOrRun$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 implements ActivityStarter.OnDismissAction {
        public /* synthetic */ Action $action;

        @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
        public final boolean onDismiss() {
            Log.d("ControlsUiController", "Device unlocked, invoking controls action");
            this.$action.invoke();
            return true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.controls.ui.ControlActionCoordinatorImpl$bouncerOrRun$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ ControlActionCoordinatorImpl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.pendingAction = null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.controls.ui.ControlActionCoordinatorImpl$showDetail$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    public final class RunnableC13081 implements Runnable {
        public /* synthetic */ ControlViewHolder $cvh;
        public /* synthetic */ PendingIntent $pendingIntent;
        public /* synthetic */ ControlActionCoordinatorImpl this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.controls.ui.ControlActionCoordinatorImpl$showDetail$1$1, reason: invalid class name and collision with other inner class name */
        public final class RunnableC01671 implements Runnable {
            public /* synthetic */ List $activities;
            public /* synthetic */ ControlViewHolder $cvh;
            public /* synthetic */ PendingIntent $pendingIntent;
            public /* synthetic */ ControlActionCoordinatorImpl this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.controls.ui.ControlActionCoordinatorImpl$showDetail$1$1$1, reason: invalid class name and collision with other inner class name */
            public final class C01681 implements Consumer {
                public /* synthetic */ ControlViewHolder $cvh;
                public /* synthetic */ PendingIntent $pendingIntent;
                public /* synthetic */ ControlActionCoordinatorImpl this$0;

                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    TaskView taskView = (TaskView) obj;
                    ControlActionCoordinatorImpl controlActionCoordinatorImpl = this.this$0;
                    Context activityContext = this.this$0.getActivityContext();
                    BroadcastSender broadcastSender = this.this$0.broadcastSender;
                    taskView.getClass();
                    DetailDialog detailDialog = new DetailDialog(activityContext, broadcastSender, taskView, this.$pendingIntent, this.$cvh, this.this$0.keyguardStateController, this.this$0.activityStarter);
                    ControlActionCoordinatorImpl controlActionCoordinatorImpl2 = this.this$0;
                    ControlActionCoordinatorImpl$showDetail$1$1$1$1$1 controlActionCoordinatorImpl$showDetail$1$1$1$1$1 = new ControlActionCoordinatorImpl$showDetail$1$1$1$1$1();
                    controlActionCoordinatorImpl$showDetail$1$1$1$1$1.this$0 = controlActionCoordinatorImpl2;
                    VarHandle.storeStoreFence();
                    detailDialog.setOnDismissListener(controlActionCoordinatorImpl$showDetail$1$1$1$1$1);
                    detailDialog.show();
                    controlActionCoordinatorImpl.dialog = detailDialog;
                }
            }

            @Override // java.lang.Runnable
            public final void run() throws Resources.NotFoundException {
                if (this.$activities.isEmpty() || !this.this$0.taskViewFactory.isPresent()) {
                    this.$cvh.setErrorStatus();
                    return;
                }
                TaskViewFactory taskViewFactory = (TaskViewFactory) this.this$0.taskViewFactory.get();
                Context context = this.this$0.context;
                DelayableExecutor delayableExecutor = this.this$0.uiExecutor;
                ControlActionCoordinatorImpl controlActionCoordinatorImpl = this.this$0;
                PendingIntent pendingIntent = this.$pendingIntent;
                ControlViewHolder controlViewHolder = this.$cvh;
                C01681 c01681 = new C01681();
                c01681.this$0 = controlActionCoordinatorImpl;
                c01681.$pendingIntent = pendingIntent;
                c01681.$cvh = controlViewHolder;
                VarHandle.storeStoreFence();
                taskViewFactory.create(context, delayableExecutor, c01681);
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            List<ResolveInfo> listQueryIntentActivities = this.this$0.context.getPackageManager().queryIntentActivities(this.$pendingIntent.getIntent(), OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS);
            DelayableExecutor delayableExecutor = this.this$0.uiExecutor;
            ControlActionCoordinatorImpl controlActionCoordinatorImpl = this.this$0;
            ControlViewHolder controlViewHolder = this.$cvh;
            PendingIntent pendingIntent = this.$pendingIntent;
            RunnableC01671 runnableC01671 = new RunnableC01671();
            runnableC01671.$activities = listQueryIntentActivities;
            runnableC01671.this$0 = controlActionCoordinatorImpl;
            runnableC01671.$cvh = controlViewHolder;
            runnableC01671.$pendingIntent = pendingIntent;
            VarHandle.storeStoreFence();
            ((ExecutorImpl) delayableExecutor).execute(runnableC01671);
        }
    }

    public ControlActionCoordinatorImpl(Context context, DelayableExecutor delayableExecutor, DelayableExecutor delayableExecutor2, ActivityStarter activityStarter, BroadcastSender broadcastSender, KeyguardStateController keyguardStateController, Optional<TaskViewFactory> optional, ControlsMetricsLogger controlsMetricsLogger, VibratorHelper vibratorHelper, ControlsSettingsRepository controlsSettingsRepository) {
        this.context = context;
        this.bgExecutor = delayableExecutor;
        this.uiExecutor = delayableExecutor2;
        this.activityStarter = activityStarter;
        this.broadcastSender = broadcastSender;
        this.keyguardStateController = keyguardStateController;
        this.taskViewFactory = optional;
        this.controlsMetricsLogger = controlsMetricsLogger;
        this.vibrator = vibratorHelper;
        this.controlsSettingsRepository = controlsSettingsRepository;
        this.activityContext = context;
    }

    public static final boolean access$shouldRunAction(ControlActionCoordinatorImpl controlActionCoordinatorImpl, String str) {
        if (!controlActionCoordinatorImpl.actionsInProgress.add(str)) {
            return false;
        }
        DelayableExecutor delayableExecutor = controlActionCoordinatorImpl.uiExecutor;
        ControlActionCoordinatorImpl$shouldRunAction$1 controlActionCoordinatorImpl$shouldRunAction$1 = new ControlActionCoordinatorImpl$shouldRunAction$1();
        controlActionCoordinatorImpl$shouldRunAction$1.this$0 = controlActionCoordinatorImpl;
        controlActionCoordinatorImpl$shouldRunAction$1.$controlId = str;
        VarHandle.storeStoreFence();
        delayableExecutor.executeDelayed(controlActionCoordinatorImpl$shouldRunAction$1, 3000L);
        return true;
    }

    private final boolean getAllowTrivialControls() {
        return ((Boolean) this.controlsSettingsRepository.getAllowActionOnTrivialControlsInLockscreen().getValue()).booleanValue();
    }

    @VisibleForTesting
    public final void bouncerOrRun(Action action) {
        boolean z = action.getAuthIsRequired() || !getAllowTrivialControls();
        if (!((KeyguardStateControllerImpl) this.keyguardStateController).mShowing || !z) {
            action.invoke();
            return;
        }
        if (isLocked()) {
            BroadcastSender broadcastSender = this.broadcastSender;
            broadcastSender.getClass();
            BroadcastSender$$ExternalSyntheticLambda0 broadcastSender$$ExternalSyntheticLambda0 = new BroadcastSender$$ExternalSyntheticLambda0();
            broadcastSender$$ExternalSyntheticLambda0.f$0 = broadcastSender;
            VarHandle.storeStoreFence();
            broadcastSender.sendInBackground("closeSystemDialogs", broadcastSender$$ExternalSyntheticLambda0);
            this.pendingAction = action;
        }
        ActivityStarter activityStarter = this.activityStarter;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$action = action;
        VarHandle.storeStoreFence();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        activityStarter.dismissKeyguardThenExecute(anonymousClass1, anonymousClass2, true);
    }

    public final void closeDialogs() {
        Boolean boolValueOf;
        Context activityContext = getActivityContext();
        Activity activity = activityContext instanceof Activity ? (Activity) activityContext : null;
        if (activity != null) {
            boolValueOf = Boolean.valueOf(activity.isFinishing() || activity.isDestroyed());
        } else {
            boolValueOf = null;
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            this.dialog = null;
            return;
        }
        Dialog dialog = this.dialog;
        if (dialog == null || !dialog.isShowing()) {
            return;
        }
        Dialog dialog2 = this.dialog;
        if (dialog2 != null) {
            dialog2.dismiss();
        }
        this.dialog = null;
    }

    @VisibleForTesting
    public final Action createAction(String str, Function0 function0, boolean z, boolean z2) {
        return new Action(str, function0, z, z2);
    }

    @Override // com.android.systemui.controls.ui.ControlActionCoordinator
    public void drag(ControlViewHolder controlViewHolder, boolean z) {
        int i = z ? 26 : 27;
        VibratorHelper vibratorHelper = this.vibrator;
        ViewGroup layout = controlViewHolder.getLayout();
        vibratorHelper.getClass();
        layout.performHapticFeedback(i);
    }

    @Override // com.android.systemui.controls.ui.ControlActionCoordinator
    public void enableActionOnTouch(String str) {
        this.actionsInProgress.remove(str);
    }

    @Override // com.android.systemui.controls.ui.ControlActionCoordinator
    public Context getActivityContext() {
        Context context = getActivityReference().get();
        return context == null ? this.context : context;
    }

    @Override // com.android.systemui.controls.ui.ControlActionCoordinator
    public WeakReference<Context> getActivityReference() {
        WeakReference<Context> weakReference = this.activityReference;
        if (weakReference != null) {
            return weakReference;
        }
        return null;
    }

    public final boolean isLocked() {
        return !this.keyguardStateController.isUnlocked();
    }

    @Override // com.android.systemui.controls.ui.ControlActionCoordinator
    public void longPress(ControlViewHolder controlViewHolder) {
        this.controlsMetricsLogger.longPress(controlViewHolder, isLocked());
        String controlId = controlViewHolder.getCws().getCi().getControlId();
        ControlActionCoordinatorImpl$$ExternalSyntheticLambda1 controlActionCoordinatorImpl$$ExternalSyntheticLambda1 = new ControlActionCoordinatorImpl$$ExternalSyntheticLambda1();
        controlActionCoordinatorImpl$$ExternalSyntheticLambda1.f$0 = controlViewHolder;
        controlActionCoordinatorImpl$$ExternalSyntheticLambda1.f$1 = this;
        VarHandle.storeStoreFence();
        Control control = controlViewHolder.getCws().getControl();
        bouncerOrRun(createAction(controlId, controlActionCoordinatorImpl$$ExternalSyntheticLambda1, false, control != null ? control.isAuthRequired() : true));
    }

    @Override // com.android.systemui.controls.ui.ControlActionCoordinator
    public void runPendingAction(String str) {
        if (isLocked()) {
            return;
        }
        Action action = this.pendingAction;
        if (Intrinsics.areEqual(action != null ? action.getControlId() : null, str)) {
            Action action2 = this.pendingAction;
            if (action2 != null) {
                action2.invoke();
            }
            this.pendingAction = null;
        }
    }

    @Override // com.android.systemui.controls.ui.ControlActionCoordinator
    public void setActivityContext(Context context) {
        this.activityContext = context;
    }

    @Override // com.android.systemui.controls.ui.ControlActionCoordinator
    public void setActivityReference(WeakReference<Context> weakReference) {
        this.activityReference = weakReference;
    }

    @Override // com.android.systemui.controls.ui.ControlActionCoordinator
    public void setValue(ControlViewHolder controlViewHolder, String str, float f) {
        this.controlsMetricsLogger.drag(controlViewHolder, isLocked());
        String controlId = controlViewHolder.getCws().getCi().getControlId();
        ControlActionCoordinatorImpl$$ExternalSyntheticLambda3 controlActionCoordinatorImpl$$ExternalSyntheticLambda3 = new ControlActionCoordinatorImpl$$ExternalSyntheticLambda3();
        controlActionCoordinatorImpl$$ExternalSyntheticLambda3.f$0 = controlViewHolder;
        controlActionCoordinatorImpl$$ExternalSyntheticLambda3.f$1 = str;
        controlActionCoordinatorImpl$$ExternalSyntheticLambda3.f$2 = f;
        VarHandle.storeStoreFence();
        Control control = controlViewHolder.getCws().getControl();
        bouncerOrRun(createAction(controlId, controlActionCoordinatorImpl$$ExternalSyntheticLambda3, false, control != null ? control.isAuthRequired() : true));
    }

    public final void showDetail(ControlViewHolder controlViewHolder, PendingIntent pendingIntent) {
        DelayableExecutor delayableExecutor = this.bgExecutor;
        RunnableC13081 runnableC13081 = new RunnableC13081();
        runnableC13081.this$0 = this;
        runnableC13081.$pendingIntent = pendingIntent;
        runnableC13081.$cvh = controlViewHolder;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) delayableExecutor).execute(runnableC13081);
    }

    @Override // com.android.systemui.controls.ui.ControlActionCoordinator
    public void toggle(ControlViewHolder controlViewHolder, String str, boolean z) {
        this.controlsMetricsLogger.touch(controlViewHolder, isLocked());
        String controlId = controlViewHolder.getCws().getCi().getControlId();
        ControlActionCoordinatorImpl$$ExternalSyntheticLambda0 controlActionCoordinatorImpl$$ExternalSyntheticLambda0 = new ControlActionCoordinatorImpl$$ExternalSyntheticLambda0();
        controlActionCoordinatorImpl$$ExternalSyntheticLambda0.f$0 = controlViewHolder;
        controlActionCoordinatorImpl$$ExternalSyntheticLambda0.f$1 = str;
        controlActionCoordinatorImpl$$ExternalSyntheticLambda0.f$2 = z;
        VarHandle.storeStoreFence();
        Control control = controlViewHolder.getCws().getControl();
        bouncerOrRun(createAction(controlId, controlActionCoordinatorImpl$$ExternalSyntheticLambda0, true, control != null ? control.isAuthRequired() : true));
    }

    @Override // com.android.systemui.controls.ui.ControlActionCoordinator
    public void touch(ControlViewHolder controlViewHolder, String str, Control control) {
        this.controlsMetricsLogger.touch(controlViewHolder, isLocked());
        boolean zUsePanel = controlViewHolder.usePanel();
        String controlId = controlViewHolder.getCws().getCi().getControlId();
        ControlActionCoordinatorImpl$$ExternalSyntheticLambda2 controlActionCoordinatorImpl$$ExternalSyntheticLambda2 = new ControlActionCoordinatorImpl$$ExternalSyntheticLambda2();
        controlActionCoordinatorImpl$$ExternalSyntheticLambda2.f$0 = controlViewHolder;
        controlActionCoordinatorImpl$$ExternalSyntheticLambda2.f$1 = this;
        controlActionCoordinatorImpl$$ExternalSyntheticLambda2.f$2 = control;
        controlActionCoordinatorImpl$$ExternalSyntheticLambda2.f$3 = str;
        VarHandle.storeStoreFence();
        Control control2 = controlViewHolder.getCws().getControl();
        bouncerOrRun(createAction(controlId, controlActionCoordinatorImpl$$ExternalSyntheticLambda2, zUsePanel, control2 != null ? control2.isAuthRequired() : true));
    }
}
