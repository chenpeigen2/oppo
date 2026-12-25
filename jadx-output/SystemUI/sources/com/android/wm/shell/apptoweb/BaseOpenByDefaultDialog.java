package com.android.wm.shell.apptoweb;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.verify.domain.DomainVerificationManager;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Binder;
import android.util.Slog;
import android.view.Display;
import android.view.IWindow;
import android.view.SurfaceControl;
import android.view.SurfaceControlViewHost;
import android.view.View;
import android.view.WindowManager;
import android.view.WindowlessWindowManager;
import android.window.InputTransferToken;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.compatui.DialogAnimationController;
import com.android.wm.shell.compatui.DialogContainerSupplier;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.common.WindowDecorTaskResourceLoader;
import java.util.function.Supplier;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class BaseOpenByDefaultDialog<T extends View & DialogContainerSupplier> {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "BaseOpenByDefaultDialog";
    private final DialogAnimationController<T> animationController;
    private final Context context;
    protected T dialog;
    private DialogWindowManager dialogWindowManager;
    private final DisplayController displayController;
    private final DomainVerificationManager domainVerificationManager;
    private boolean isCloseRequested;
    private final DialogLifecycleListener listener;
    private Job loadAppInfoJob;
    private final CoroutineScope mainScope;
    private final String packageName;
    private final Supplier<SurfaceControl.Transaction> surfaceControlTransactionSupplier;
    private final Function4 surfaceControlViewHostFactory;
    private final ActivityManager.RunningTaskInfo taskInfo;
    private final WindowDecorTaskResourceLoader taskResourceLoader;
    private final SurfaceControl taskSurface;
    private final Transitions transitions;
    private final Context userContext;
    private SurfaceControlViewHost viewHost;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.apptoweb.BaseOpenByDefaultDialog$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ BaseOpenByDefaultDialog<View> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(BaseOpenByDefaultDialog<View> baseOpenByDefaultDialog, Continuation continuation) {
            super(2, continuation);
            this.this$0 = baseOpenByDefaultDialog;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (!CoroutineScopeKt.isActive(coroutineScope)) {
                    return Unit.INSTANCE;
                }
                WindowDecorTaskResourceLoader windowDecorTaskResourceLoader = ((BaseOpenByDefaultDialog) this.this$0).taskResourceLoader;
                ActivityManager.RunningTaskInfo taskInfo = this.this$0.getTaskInfo();
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.label = 1;
                obj = windowDecorTaskResourceLoader.getNameAndHeaderIcon(taskInfo, (Continuation) this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            Pair pair = (Pair) obj;
            CharSequence charSequence = (CharSequence) pair.component1();
            this.this$0.bindAppInfo((Bitmap) pair.component2(), charSequence);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class DialogWindowManager extends WindowlessWindowManager {
        private SurfaceControl leash;

        public DialogWindowManager(Configuration configuration) {
            super(configuration, (SurfaceControl) null, (InputTransferToken) null);
        }

        public SurfaceControl getParentSurface(IWindow iWindow, WindowManager.LayoutParams layoutParams) {
            SurfaceControl surfaceControlBuild = new SurfaceControl.Builder().setContainerLayer().setName(BaseOpenByDefaultDialog.this.getDialogName() + "Leash").setParent(((BaseOpenByDefaultDialog) BaseOpenByDefaultDialog.this).taskSurface).setCallsite(BaseOpenByDefaultDialog.this.getDialogName() + ".getParentSurface").build();
            this.leash = surfaceControlBuild;
            SurfaceControl.Transaction transaction = (SurfaceControl.Transaction) ((BaseOpenByDefaultDialog) BaseOpenByDefaultDialog.this).surfaceControlTransactionSupplier.get();
            Rect bounds = BaseOpenByDefaultDialog.this.getTaskInfo().configuration.windowConfiguration.getBounds();
            transaction.setPosition(surfaceControlBuild, 0.0f, 0.0f).setWindowCrop(surfaceControlBuild, bounds.width(), bounds.height()).setLayer(surfaceControlBuild, 20000).show(surfaceControlBuild).apply();
            return surfaceControlBuild;
        }

        public final void relayout(Rect rect) {
            SurfaceControl surfaceControl = this.leash;
            if (surfaceControl != null) {
                ((SurfaceControl.Transaction) ((BaseOpenByDefaultDialog) BaseOpenByDefaultDialog.this).surfaceControlTransactionSupplier.get()).setWindowCrop(surfaceControl, rect.width(), rect.height()).apply();
            }
        }

        public final void release() {
            SurfaceControl surfaceControl = this.leash;
            if (surfaceControl != null) {
                ((SurfaceControl.Transaction) ((BaseOpenByDefaultDialog) BaseOpenByDefaultDialog.this).surfaceControlTransactionSupplier.get()).remove(surfaceControl).apply();
            }
            this.leash = null;
        }
    }

    public BaseOpenByDefaultDialog(Context context, Context context2, Transitions transitions, ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, DisplayController displayController, WindowDecorTaskResourceLoader windowDecorTaskResourceLoader, Supplier<SurfaceControl.Transaction> supplier, @ShellMainThread CoroutineScope coroutineScope, DialogLifecycleListener dialogLifecycleListener, DialogAnimationController<T> dialogAnimationController, Function4 function4) {
        this.context = context;
        this.userContext = context2;
        this.transitions = transitions;
        this.taskInfo = runningTaskInfo;
        this.taskSurface = surfaceControl;
        this.displayController = displayController;
        this.taskResourceLoader = windowDecorTaskResourceLoader;
        this.surfaceControlTransactionSupplier = supplier;
        this.mainScope = coroutineScope;
        this.listener = dialogLifecycleListener;
        this.surfaceControlViewHostFactory = function4;
        Object systemService = context2.getSystemService((Class<Object>) DomainVerificationManager.class);
        if (systemService == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("Expected non-null DomainVerificationManager");
            throw null;
        }
        this.domainVerificationManager = (DomainVerificationManager) systemService;
        ComponentName componentName = runningTaskInfo.baseActivity;
        if (componentName == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("Expected non-null base activity");
            throw null;
        }
        this.packageName = componentName.getPackageName();
        this.animationController = dialogAnimationController == null ? new DialogAnimationController<>(context, getDialogName()) : dialogAnimationController;
        createDialog();
        dialogLifecycleListener.onDialogCreated();
        this.loadAppInfoJob = BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass2(this, null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SurfaceControlViewHost _init_$lambda$0(Context context, Display display, WindowlessWindowManager windowlessWindowManager, String str) {
        return new SurfaceControlViewHost(context, display, windowlessWindowManager, str);
    }

    public abstract void bindAppInfo(Bitmap bitmap, CharSequence charSequence);

    public final void closeMenu() {
        this.isCloseRequested = true;
        Job job = this.loadAppInfoJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        this.animationController.startExitAnimation((DialogContainerSupplier) getDialog(), new Runnable(this) { // from class: com.android.wm.shell.apptoweb.BaseOpenByDefaultDialog.closeMenu.1
            final /* synthetic */ BaseOpenByDefaultDialog<View> this$0;

            {
                this.this$0 = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                SurfaceControlViewHost viewHost = this.this$0.getViewHost();
                if (viewHost != null) {
                    viewHost.release();
                }
                DialogWindowManager dialogWindowManager = ((BaseOpenByDefaultDialog) this.this$0).dialogWindowManager;
                if (dialogWindowManager == null) {
                    dialogWindowManager = null;
                }
                dialogWindowManager.release();
                ((BaseOpenByDefaultDialog) this.this$0).listener.onDialogDismissed();
            }
        });
    }

    public abstract void createDialog();

    public final void dismiss() {
        closeMenu();
    }

    public final Context getContext() {
        return this.context;
    }

    public final T getDialog() {
        T t = this.dialog;
        if (t != null) {
            return t;
        }
        return null;
    }

    public abstract String getDialogName();

    public final DomainVerificationManager getDomainVerificationManager() {
        return this.domainVerificationManager;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final ActivityManager.RunningTaskInfo getTaskInfo() {
        return this.taskInfo;
    }

    public final Transitions getTransitions() {
        return this.transitions;
    }

    public final SurfaceControlViewHost getViewHost() {
        return this.viewHost;
    }

    public abstract void onAnimationEnded();

    public final void relayout(ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (this.dialogWindowManager == null) {
            return;
        }
        Rect bounds = runningTaskInfo.configuration.windowConfiguration.getBounds();
        DialogWindowManager dialogWindowManager = this.dialogWindowManager;
        if (dialogWindowManager == null) {
            dialogWindowManager = null;
        }
        dialogWindowManager.relayout(bounds);
        SurfaceControlViewHost surfaceControlViewHost = this.viewHost;
        if (surfaceControlViewHost != null) {
            surfaceControlViewHost.relayout(bounds.width(), bounds.height());
        }
    }

    public final void setDefaultLinkHandlingSetting(boolean z) {
        try {
            this.domainVerificationManager.setDomainVerificationLinkHandlingAllowed(this.packageName, z);
        } catch (PackageManager.NameNotFoundException e) {
            Slog.e(TAG, "Failed to change link handling policy due to the package name is not found: " + e);
        }
    }

    public final void setDialog(T t) {
        this.dialog = t;
    }

    public final void setViewHost(SurfaceControlViewHost surfaceControlViewHost) {
        this.viewHost = surfaceControlViewHost;
    }

    public final void showDialogWindow() {
        if (this.isCloseRequested) {
            Slog.w(TAG, "showDialogWindow: Dialog was already requested to be closed.");
            return;
        }
        Display display = this.displayController.getDisplay(this.taskInfo.displayId);
        Rect bounds = this.taskInfo.configuration.windowConfiguration.getBounds();
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(bounds.width(), bounds.height(), 1000, 32, -3);
        layoutParams.token = new Binder();
        layoutParams.setTitle(getDialogName() + " of task=" + this.taskInfo.taskId);
        layoutParams.setTrustedOverlay();
        this.dialogWindowManager = new DialogWindowManager(this.taskInfo.configuration);
        Function4 function4 = this.surfaceControlViewHostFactory;
        Context context = this.context;
        display.getClass();
        DialogWindowManager dialogWindowManager = this.dialogWindowManager;
        if (dialogWindowManager == null) {
            dialogWindowManager = null;
        }
        SurfaceControlViewHost surfaceControlViewHost = (SurfaceControlViewHost) function4.invoke(context, display, dialogWindowManager, "Dialog");
        surfaceControlViewHost.setView(getDialog(), layoutParams);
        this.viewHost = surfaceControlViewHost;
        this.animationController.startEnterAnimation((DialogContainerSupplier) getDialog(), new Runnable(this) { // from class: com.android.wm.shell.apptoweb.BaseOpenByDefaultDialog.showDialogWindow.3
            final /* synthetic */ BaseOpenByDefaultDialog<View> $tmp0;

            {
                this.$tmp0 = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.$tmp0.onAnimationEnded();
            }
        });
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public /* synthetic */ BaseOpenByDefaultDialog(Context context, Context context2, Transitions transitions, ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, DisplayController displayController, WindowDecorTaskResourceLoader windowDecorTaskResourceLoader, Supplier supplier, CoroutineScope coroutineScope, DialogLifecycleListener dialogLifecycleListener, DialogAnimationController dialogAnimationController, Function4 function4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, context2, transitions, runningTaskInfo, surfaceControl, displayController, windowDecorTaskResourceLoader, supplier, coroutineScope, dialogLifecycleListener, (i & 1024) != 0 ? null : dialogAnimationController, (i & 2048) != 0 ? new BaseOpenByDefaultDialog$$ExternalSyntheticLambda0() : function4);
    }
}
