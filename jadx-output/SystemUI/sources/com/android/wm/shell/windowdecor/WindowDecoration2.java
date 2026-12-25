package com.android.wm.shell.windowdecor;

import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.graphics.Region;
import android.gui.BorderSettings;
import android.gui.BoxShadowSettings;
import android.os.Handler;
import android.os.Trace;
import android.view.Display;
import android.view.InsetsState;
import android.view.SurfaceControl;
import android.view.SurfaceControlViewHost;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowlessWindowManager;
import android.window.DesktopExperienceFlags;
import android.window.WindowContainerTransaction;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import com.android.app.tracing.TraceUtilsKt;
import com.android.internal.annotations.VisibleForTesting;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.BoxShadowHelper;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.TaskFocusStateConsumer;
import com.android.wm.shell.windowdecor.caption.CaptionController;
import com.android.wm.shell.windowdecor.extension.InsetsStateKt;
import com.android.wm.shell.windowdecor.extension.ResourcesKt;
import com.coe.expr.Expressions$28$$ExternalSyntheticBUOutline0;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.transition.OplusAnimationController;
import com.oplus.transition.ShellContinuousTransitionController;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class WindowDecoration2<T extends View & TaskFocusStateConsumer> implements AutoCloseable {
    public static final Companion Companion = new Companion(null);
    private static final int INPUT_SINK_Z_ORDER = -2;
    public static final int INVALID_CORNER_RADIUS = -1;
    public static final int INVALID_SHADOW_RADIUS = -1;
    private static final String TAG = "WindowDecoration2";
    private CaptionController<T> captionController;
    public Context decorWindowContext;
    private SurfaceControl decorationContainerSurface;
    private Display display;
    private final DisplayController displayController;
    private final Region exclusionRegion;
    private final Handler handler;
    private boolean hasGlobalFocus;
    private boolean isKeyguardVisibleAndOccluded;
    private boolean isStatusBarVisible;
    private Rect lastValidDragArea;
    private final CoroutineScope mainScope;
    private final DisplayController.OnDisplaysChangedListener onDisplaysChangedListener;
    private final Function0 surfaceControlBuilderSupplier;
    private final Function0 surfaceControlSupplier;
    private final Function0 surfaceControlTransactionSupplier;
    private TaskDragResizer taskDragResizer;
    private ActivityManager.RunningTaskInfo taskInfo;
    private final ShellTaskOrganizer taskOrganizer;
    private SurfaceControl taskSurface;
    private final Transitions transitions;
    private final Function1 updateDecorWindowContext;
    private final Function0 windowContainerTransactionSupplier;
    private Configuration windowDecorConfig;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface SurfaceControlViewHostFactory {
        static /* synthetic */ SurfaceControlViewHost create$default(SurfaceControlViewHostFactory surfaceControlViewHostFactory, Context context, Display display, WindowlessWindowManager windowlessWindowManager, String str, int i, Object obj) {
            if (obj != null) {
                Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: create");
                return null;
            }
            if ((i & 8) != 0) {
                str = WindowDecoration2.TAG;
            }
            return surfaceControlViewHostFactory.create(context, display, windowlessWindowManager, str);
        }

        default SurfaceControlViewHost create(Context context, Display display, WindowlessWindowManager windowlessWindowManager, String str) {
            return new SurfaceControlViewHost(context, display, windowlessWindowManager, str);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.windowdecor.WindowDecoration2$releaseCaptionController$1, reason: invalid class name and case insensitive filesystem */
    final class C19071 extends SuspendLambda implements Function2 {
        final /* synthetic */ WindowContainerTransaction $finalWct;
        int label;
        final /* synthetic */ WindowDecoration2<View> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C19071(WindowDecoration2<View> windowDecoration2, WindowContainerTransaction windowContainerTransaction, Continuation continuation) {
            super(2, continuation);
            this.this$0 = windowDecoration2;
            this.$finalWct = windowContainerTransaction;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C19071(this.this$0, this.$finalWct, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C19071) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            ((WindowDecoration2) this.this$0).transitions.startTransition(6, this.$finalWct, null);
            return Unit.INSTANCE;
        }
    }

    public WindowDecoration2(ActivityManager.RunningTaskInfo runningTaskInfo, Context context, DisplayController displayController, SurfaceControl surfaceControl, Function0 function0, ShellTaskOrganizer shellTaskOrganizer, @ShellMainThread Handler handler, @ShellMainThread CoroutineScope coroutineScope, Transitions transitions, Function0 function02, Function0 function03, Function0 function04) {
        this.taskInfo = runningTaskInfo;
        this.displayController = displayController;
        this.surfaceControlSupplier = function0;
        this.taskOrganizer = shellTaskOrganizer;
        this.handler = handler;
        this.mainScope = coroutineScope;
        this.transitions = transitions;
        this.surfaceControlBuilderSupplier = function02;
        this.surfaceControlTransactionSupplier = function03;
        this.windowContainerTransactionSupplier = function04;
        this.display = displayController.getDisplay(runningTaskInfo.displayId);
        this.exclusionRegion = Region.obtain();
        WindowDecoration2$$ExternalSyntheticLambda0 windowDecoration2$$ExternalSyntheticLambda0 = new WindowDecoration2$$ExternalSyntheticLambda0();
        windowDecoration2$$ExternalSyntheticLambda0.f$0 = this;
        windowDecoration2$$ExternalSyntheticLambda0.f$1 = context;
        VarHandle.storeStoreFence();
        this.updateDecorWindowContext = windowDecoration2$$ExternalSyntheticLambda0;
        this.onDisplaysChangedListener = new DisplayController.OnDisplaysChangedListener(this) { // from class: com.android.wm.shell.windowdecor.WindowDecoration2$onDisplaysChangedListener$1
            final /* synthetic */ WindowDecoration2<View> this$0;

            {
                this.this$0 = this;
            }

            @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
            public void onDisplayAdded(int i) {
                if (this.this$0.getTaskInfo().displayId != i) {
                    return;
                }
                ((WindowDecoration2) this.this$0).displayController.removeDisplayWindowListener(this);
                WindowDecoration2<View> windowDecoration2 = this.this$0;
                windowDecoration2.relayout(windowDecoration2.getTaskInfo(), this.this$0.getHasGlobalFocus(), this.this$0.getExclusionRegion());
            }
        };
        this.taskSurface = cloneSurfaceControl(surfaceControl, function0);
        InsetsState insetsState = displayController.getInsetsState(this.taskInfo.displayId);
        this.isStatusBarVisible = insetsState != null ? InsetsStateKt.isVisible(insetsState, WindowInsets.Type.statusBars()) : false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SurfaceControl.Builder _init_$lambda$0() {
        return new SurfaceControl.Builder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SurfaceControl.Transaction _init_$lambda$1() {
        return new SurfaceControl.Transaction();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowContainerTransaction _init_$lambda$2() {
        return new WindowContainerTransaction();
    }

    private final SurfaceControl cloneSurfaceControl(SurfaceControl surfaceControl, Function0 function0) {
        SurfaceControl surfaceControl2 = (SurfaceControl) function0.invoke();
        surfaceControl2.copyFrom(surfaceControl, TAG);
        return surfaceControl2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final int getBackgroundColor(android.content.Context r3) {
        /*
            r2 = this;
            r2 = 16842836(0x1010054, float:2.3693793E-38)
            r0 = 16844035(0x1010503, float:2.3697154E-38)
            int[] r2 = new int[]{r2, r0}
            android.content.res.TypedArray r2 = r3.obtainStyledAttributes(r2)
            r3 = 0
            android.graphics.drawable.Drawable r3 = r2.getDrawable(r3)
            r0 = 1
            android.graphics.drawable.Drawable r0 = r2.getDrawable(r0)
            boolean r1 = r3 instanceof android.graphics.drawable.ColorDrawable
            if (r1 == 0) goto L29
            android.graphics.drawable.ColorDrawable r3 = (android.graphics.drawable.ColorDrawable) r3
            int r1 = r3.getColor()
            if (r1 == 0) goto L29
            int r3 = r3.getColor()
            goto L3c
        L29:
            boolean r3 = r0 instanceof android.graphics.drawable.ColorDrawable
            if (r3 == 0) goto L3a
            android.graphics.drawable.ColorDrawable r0 = (android.graphics.drawable.ColorDrawable) r0
            int r3 = r0.getColor()
            if (r3 == 0) goto L3a
            int r3 = r0.getColor()
            goto L3c
        L3a:
            r3 = -16777216(0xffffffffff000000, float:-1.7014118E38)
        L3c:
            r2.recycle()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.windowdecor.WindowDecoration2.getBackgroundColor(android.content.Context):int");
    }

    @VisibleForTesting
    public static /* synthetic */ void getCaptionController$annotations() {
    }

    private final CaptionController<T> getOrCreateCaptionController(CaptionController.CaptionType captionType, WindowContainerTransaction windowContainerTransaction, SurfaceControl.Transaction transaction) {
        CaptionController<T> captionController = this.captionController;
        if (captionController == null) {
            this.captionController = createCaptionController(captionType);
        } else {
            if ((captionController != null ? captionController.getCaptionType() : null) != captionType) {
                releaseCaptionController(windowContainerTransaction, transaction);
                this.captionController = createCaptionController(captionType);
            }
        }
        return this.captionController;
    }

    public static /* synthetic */ CaptionController getOrCreateCaptionController$default(WindowDecoration2 windowDecoration2, CaptionController.CaptionType captionType, WindowContainerTransaction windowContainerTransaction, SurfaceControl.Transaction transaction, int i, Object obj) {
        if (obj != null) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: getOrCreateCaptionController");
            return null;
        }
        if ((i & 2) != 0) {
            windowContainerTransaction = null;
        }
        if ((i & 4) != 0) {
            transaction = null;
        }
        return windowDecoration2.getOrCreateCaptionController(captionType, windowContainerTransaction, transaction);
    }

    private final SurfaceControl getOrCreateDecorationSurface(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl.Transaction transaction) {
        SurfaceControl surfaceControl = this.decorationContainerSurface;
        if (surfaceControl != null) {
            if (surfaceControl != null) {
                return surfaceControl;
            }
            Path$$ExternalSyntheticBUOutline0.m$1("expected non-null decoration container surface");
            return null;
        }
        WdLog.logD(TAG, "Creating new decoration container surface for taskId=%d", Integer.valueOf(runningTaskInfo.taskId));
        SurfaceControl surfaceControlBuild = ((SurfaceControl.Builder) this.surfaceControlBuilderSupplier.invoke()).setName("Decor container of Task=" + runningTaskInfo.taskId).setContainerLayer().setParent(this.taskSurface).setCallsite("WindowDecoration2.getOrCreateDecorationSurface").build();
        transaction.setTrustedOverlay(surfaceControlBuild, true).setLayer(surfaceControlBuild, 40000);
        this.decorationContainerSurface = surfaceControlBuild;
        return surfaceControlBuild;
    }

    private final boolean obtainDisplayOrRegisterListener() {
        Display display = this.displayController.getDisplay(this.taskInfo.displayId);
        this.display = display;
        if (display != null) {
            return true;
        }
        this.handler.post(new Runnable(this) { // from class: com.android.wm.shell.windowdecor.WindowDecoration2.obtainDisplayOrRegisterListener.1
            final /* synthetic */ WindowDecoration2<View> this$0;

            {
                this.this$0 = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ((WindowDecoration2) this.this$0).displayController.addDisplayWindowListener(((WindowDecoration2) this.this$0).onDisplaysChangedListener);
            }
        });
        return false;
    }

    private final boolean releaseCaptionController(WindowContainerTransaction windowContainerTransaction, SurfaceControl.Transaction transaction) {
        boolean z;
        if (windowContainerTransaction != null && transaction != null) {
            z = false;
        } else {
            if (windowContainerTransaction != null || transaction != null) {
                Path$$ExternalSyntheticBUOutline0.m$1("Unsupported null and non-null transactions");
                return false;
            }
            z = true;
        }
        if (windowContainerTransaction == null) {
            windowContainerTransaction = (WindowContainerTransaction) this.windowContainerTransactionSupplier.invoke();
        }
        if (transaction == null) {
            transaction = (SurfaceControl.Transaction) this.surfaceControlTransactionSupplier.invoke();
        }
        CaptionController<T> captionController = this.captionController;
        boolean z2 = captionController != null && captionController.close(windowContainerTransaction, transaction);
        this.captionController = null;
        if (!z) {
            transaction.apply();
            if (!windowContainerTransaction.isEmpty()) {
                BuildersKt.launch$default(this.mainScope, null, null, new C19071(this, windowContainerTransaction, null), 3);
            }
        }
        return z2;
    }

    public static /* synthetic */ boolean releaseCaptionController$default(WindowDecoration2 windowDecoration2, WindowContainerTransaction windowContainerTransaction, SurfaceControl.Transaction transaction, int i, Object obj) {
        if (obj != null) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: releaseCaptionController");
            return false;
        }
        if ((i & 1) != 0) {
            windowContainerTransaction = null;
        }
        if ((i & 2) != 0) {
            transaction = null;
        }
        return windowDecoration2.releaseCaptionController(windowContainerTransaction, transaction);
    }

    private final void releaseViews(WindowContainerTransaction windowContainerTransaction) {
        String str = Trace.isTagEnabled(32L) ? "WindowDecoration2#releaseViews" : null;
        boolean z = false;
        boolean z2 = str != null;
        if (z2) {
            TraceUtilsKt.beginSlice(32L, str);
        }
        try {
            SurfaceControl.Transaction transaction = (SurfaceControl.Transaction) this.surfaceControlTransactionSupplier.invoke();
            SurfaceControl surfaceControl = this.decorationContainerSurface;
            if (surfaceControl != null) {
                transaction.remove(surfaceControl);
                this.decorationContainerSurface = null;
                z = true;
            }
            if (releaseCaptionController(windowContainerTransaction, transaction) | z) {
                transaction.apply();
            }
            if (z2) {
                Trace.traceEnd(32L);
            }
        } catch (Throwable th) {
            if (z2) {
                Trace.traceEnd(32L);
            }
            throw th;
        }
    }

    private final void releaseViewsIfNeeded(RelayoutParams relayoutParams, WindowContainerTransaction windowContainerTransaction) {
        Display display;
        String str = Trace.isTagEnabled(32L) ? "WindowDecoration2#relayout-releaseViewsIfNeeded" : null;
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(32L, str);
        }
        try {
            Configuration configuration = this.windowDecorConfig;
            boolean z2 = configuration != null;
            if (configuration == null) {
                configuration = this.taskInfo.configuration;
            }
            Configuration windowDecorConfig = relayoutParams.getWindowDecorConfig();
            if (windowDecorConfig == null) {
                windowDecorConfig = this.taskInfo.configuration;
            }
            if (windowDecorConfig == null) {
                throw new IllegalStateException("Expected Non-null Configuration for Window Decoration");
            }
            boolean z3 = configuration.fontScale == this.taskInfo.configuration.fontScale;
            boolean zAreEqual = Intrinsics.areEqual(configuration.getLocales(), this.taskInfo.configuration.getLocales());
            boolean z4 = configuration.densityDpi != windowDecorConfig.densityDpi;
            int i = configuration.uiMode & 48;
            int i2 = windowDecorConfig.uiMode & 48;
            int iDiff = windowDecorConfig.diff(configuration);
            boolean z5 = ((Integer.MIN_VALUE & iDiff) == 0 && (iDiff & 512) == 0) ? false : true;
            boolean z6 = (iDiff & 268435456) != 0;
            this.windowDecorConfig = windowDecorConfig;
            if (z4 || (display = this.display) == null || display == null || display.getDisplayId() != this.taskInfo.displayId || i != i2 || !z2 || !z3 || !zAreEqual || z5 || z6) {
                releaseViews(windowContainerTransaction);
                if (!obtainDisplayOrRegisterListener()) {
                    if (z) {
                        Trace.traceEnd(32L);
                        return;
                    }
                    return;
                }
                this.updateDecorWindowContext.invoke(windowDecorConfig);
            }
            if (z) {
                Trace.traceEnd(32L);
            }
        } catch (Throwable th) {
            if (z) {
                Trace.traceEnd(32L);
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateDecorWindowContext$lambda$4(WindowDecoration2 windowDecoration2, Context context, Configuration configuration) {
        Context contextCreateConfigurationContext = context.createConfigurationContext(configuration);
        contextCreateConfigurationContext.setTheme(context.getThemeResId());
        windowDecoration2.setDecorWindowContext(contextCreateConfigurationContext);
        return Unit.INSTANCE;
    }

    private final void updateDecorationContainerSurface(SurfaceControl.Transaction transaction, int i, int i2, boolean z) {
        if (!DesktopExperienceFlags.ENABLE_ADD_WINDOW_DECORATION_TO_ALL_TASKS.isTrue() || z) {
            SurfaceControl orCreateDecorationSurface = getOrCreateDecorationSurface(this.taskInfo, transaction);
            transaction.setWindowCrop(orCreateDecorationSurface, i, i2).show(orCreateDecorationSurface);
            return;
        }
        SurfaceControl surfaceControl = this.decorationContainerSurface;
        if (surfaceControl != null) {
            WdLog.logD(TAG, "Destroying decoration container surface for taskId=%d", Integer.valueOf(this.taskInfo.taskId));
            transaction.remove(surfaceControl);
            this.decorationContainerSurface = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void updateTaskSurface(com.android.wm.shell.windowdecor.WindowDecoration2.RelayoutParams r9, android.view.SurfaceControl.Transaction r10, android.view.SurfaceControl.Transaction r11, int r12, int r13, android.gui.BorderSettings r14, android.gui.BoxShadowSettings r15, int r16, int r17) {
        /*
            r8 = this;
            boolean r0 = r9.getSetTaskVisibilityPositionAndCrop()
            if (r0 == 0) goto L20
            android.app.ActivityManager$RunningTaskInfo r0 = r8.taskInfo
            android.graphics.Point r0 = r0.positionInParent
            android.view.SurfaceControl r1 = r8.taskSurface
            r10.setWindowCrop(r1, r12, r13)
            android.view.SurfaceControl r1 = r8.taskSurface
            android.view.SurfaceControl$Transaction r12 = r11.setWindowCrop(r1, r12, r13)
            android.view.SurfaceControl r13 = r8.taskSurface
            int r1 = r0.x
            float r1 = (float) r1
            int r0 = r0.y
            float r0 = (float) r0
            r12.setPosition(r13, r1, r0)
        L20:
            boolean r12 = r9.getSetTaskVisibilityPositionAndCrop()
            if (r12 == 0) goto L2b
            android.view.SurfaceControl r12 = r8.taskSurface
            r10.show(r12)
        L2b:
            boolean r12 = r9.getShouldSetBackground()
            if (r12 == 0) goto L99
            android.window.DesktopExperienceFlags r12 = android.window.DesktopExperienceFlags.ENABLE_ADD_WINDOW_DECORATION_TO_ALL_TASKS
            boolean r12 = r12.isTrue()
            if (r12 == 0) goto L61
            android.app.ActivityManager$RunningTaskInfo r12 = r9.getRunningTaskInfo()
            android.app.ActivityManager$TaskDescription r12 = r12.taskDescription
            if (r12 == 0) goto L58
            int r12 = r12.getBackgroundColor()
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            int r13 = r12.intValue()
            if (r13 == 0) goto L50
            goto L51
        L50:
            r12 = 0
        L51:
            if (r12 == 0) goto L58
            int r12 = r12.intValue()
            goto L69
        L58:
            android.content.Context r12 = r8.getDecorWindowContext()
            int r12 = r8.getBackgroundColor(r12)
            goto L69
        L61:
            android.content.Context r12 = r8.getDecorWindowContext()
            int r12 = r8.getBackgroundColor(r12)
        L69:
            int r13 = android.graphics.Color.red(r12)
            float r13 = (float) r13
            r0 = 1132396544(0x437f0000, float:255.0)
            float r13 = r13 / r0
            int r1 = android.graphics.Color.green(r12)
            float r1 = (float) r1
            float r1 = r1 / r0
            int r12 = android.graphics.Color.blue(r12)
            float r12 = (float) r12
            float r12 = r12 / r0
            r0 = 3
            float[] r0 = new float[r0]
            r2 = 0
            r0[r2] = r13
            r13 = 1
            r0[r13] = r1
            r13 = 2
            r0[r13] = r12
            android.view.SurfaceControl r12 = r8.taskSurface
            r10.setColor(r12, r0)
        L8e:
            r0 = r8
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r14
            r5 = r15
            r6 = r16
            r7 = r17
            goto L9f
        L99:
            android.view.SurfaceControl r12 = r8.taskSurface
            r10.unsetColor(r12)
            goto L8e
        L9f:
            r0.updateTaskSurfaceOutline(r1, r2, r3, r4, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.windowdecor.WindowDecoration2.updateTaskSurface(com.android.wm.shell.windowdecor.WindowDecoration2$RelayoutParams, android.view.SurfaceControl$Transaction, android.view.SurfaceControl$Transaction, int, int, android.gui.BorderSettings, android.gui.BoxShadowSettings, int, int):void");
    }

    private final void updateTaskSurfaceOutline(RelayoutParams relayoutParams, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, BorderSettings borderSettings, BoxShadowSettings boxShadowSettings, int i, int i2) {
        if (relayoutParams.getInSyncWithTransition()) {
            if (!DesktopExperienceFlags.ENABLE_ADD_WINDOW_DECORATION_TO_ALL_TASKS.isTrue() || relayoutParams.getShouldUpdateTaskSurfaceOutline()) {
                if (borderSettings != null && borderSettings.strokeWidth > 0.0f) {
                    transaction.setBorderSettings(this.taskSurface, borderSettings);
                    transaction2.setBorderSettings(this.taskSurface, borderSettings);
                }
                if (boxShadowSettings != null) {
                    if (!(boxShadowSettings.boxShadows.length == 0)) {
                        transaction.setBoxShadowSettings(this.taskSurface, boxShadowSettings);
                        transaction2.setBoxShadowSettings(this.taskSurface, boxShadowSettings);
                    }
                }
                if (i != -1) {
                    float f = i;
                    transaction.setShadowRadius(this.taskSurface, f);
                    transaction2.setShadowRadius(this.taskSurface, f);
                }
                if (i2 != -1) {
                    float f2 = i2;
                    transaction.setCornerRadius(this.taskSurface, f2);
                    transaction2.setCornerRadius(this.taskSurface, f2);
                }
            }
        }
    }

    public abstract Rect calculateValidDragArea();

    @Override // java.lang.AutoCloseable
    public void close() {
        String str = Trace.isTagEnabled(32L) ? "WindowDecoration2#close" : null;
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(32L, str);
        }
        try {
            this.displayController.removeDisplayWindowListener(this.onDisplaysChangedListener);
            TaskDragResizer taskDragResizer = this.taskDragResizer;
            if (taskDragResizer != null) {
                taskDragResizer.close();
            }
            WindowContainerTransaction windowContainerTransaction = (WindowContainerTransaction) this.windowContainerTransactionSupplier.invoke();
            releaseViews(windowContainerTransaction);
            if (!windowContainerTransaction.isEmpty()) {
                BuildersKt.launch$default(this.mainScope, null, null, new WindowDecoration2$close$1$1(this, windowContainerTransaction, null), 3);
            }
            this.taskSurface.release();
            if (z) {
                Trace.traceEnd(32L);
            }
        } catch (Throwable th) {
            if (z) {
                Trace.traceEnd(32L);
            }
            throw th;
        }
    }

    public abstract CaptionController<T> createCaptionController(CaptionController.CaptionType captionType);

    public final CaptionController<T> getCaptionController() {
        return this.captionController;
    }

    public final Context getDecorWindowContext() {
        Context context = this.decorWindowContext;
        if (context != null) {
            return context;
        }
        return null;
    }

    public final SurfaceControl getDecorationContainerSurface() {
        return this.decorationContainerSurface;
    }

    public final Display getDisplay() {
        return this.display;
    }

    public final Region getExclusionRegion() {
        return this.exclusionRegion;
    }

    public final boolean getHasGlobalFocus() {
        return this.hasGlobalFocus;
    }

    public final Rect getLastValidDragArea() {
        return this.lastValidDragArea;
    }

    public final TaskDragResizer getTaskDragResizer() {
        return this.taskDragResizer;
    }

    public final ActivityManager.RunningTaskInfo getTaskInfo() {
        return this.taskInfo;
    }

    public final SurfaceControl getTaskSurface() {
        return this.taskSurface;
    }

    public final boolean isKeyguardVisibleAndOccluded() {
        return this.isKeyguardVisibleAndOccluded;
    }

    public final boolean isStatusBarVisible() {
        return this.isStatusBarVisible;
    }

    public void onExclusionRegionChanged(Region region) {
        relayout(this.taskInfo, this.hasGlobalFocus, region);
    }

    public final void onInsetsStateChanged(InsetsState insetsState) {
        boolean z = this.isStatusBarVisible;
        boolean zIsVisible = InsetsStateKt.isVisible(insetsState, WindowInsets.Type.statusBars());
        this.isStatusBarVisible = zIsVisible;
        if (z != zIsVisible) {
            relayout(this.taskInfo, this.hasGlobalFocus, this.exclusionRegion);
        }
    }

    public final void onKeyguardStateChanged(boolean z, boolean z2) {
        boolean z3 = this.isKeyguardVisibleAndOccluded;
        boolean z4 = z && z2;
        this.isKeyguardVisibleAndOccluded = z4;
        if (z3 != z4) {
            relayout(this.taskInfo, this.hasGlobalFocus, this.exclusionRegion);
        }
    }

    public final RelayoutResult<T> relayout(RelayoutParams relayoutParams, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, WindowContainerTransaction windowContainerTransaction, SurfaceControl surfaceControl) {
        String str = Trace.isTagEnabled(32L) ? "WindowDecoration2#relayout" : null;
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(32L, str);
        }
        try {
            WdLog.logD(TAG, "relayout(task=%d) startT=%d finishT=%d", Integer.valueOf(this.taskInfo.taskId), Long.valueOf(transaction.getId()), Long.valueOf(transaction2.getId()));
            this.taskInfo = relayoutParams.getRunningTaskInfo();
            this.hasGlobalFocus = relayoutParams.getHasGlobalFocus();
            this.exclusionRegion.set(relayoutParams.getDisplayExclusionRegion());
            if (this.decorationContainerSurface != null && surfaceControl != null && !surfaceControl.isSameSurface(this.taskSurface)) {
                SurfaceControl surfaceControl2 = this.decorationContainerSurface;
                if (surfaceControl2 == null) {
                    throw new IllegalStateException("expected non-null decoration container surface");
                }
                this.taskSurface.release();
                SurfaceControl surfaceControlCloneSurfaceControl = cloneSurfaceControl(surfaceControl, this.surfaceControlSupplier);
                this.taskSurface = surfaceControlCloneSurfaceControl;
                transaction.reparent(surfaceControl2, surfaceControlCloneSurfaceControl);
            }
            if (!this.taskInfo.isVisible) {
                releaseViews(windowContainerTransaction);
                if (relayoutParams.getSetTaskVisibilityPositionAndCrop()) {
                    transaction2.hide(this.taskSurface);
                }
                CaptionController<T> captionController = this.captionController;
                this.lastValidDragArea = captionController != null ? captionController.calculateValidDragArea() : null;
                WdLog.logD(TAG, "relayout(task=%d) invisible task, skipping", Integer.valueOf(this.taskInfo.taskId));
                if (z) {
                    Trace.traceEnd(32L);
                }
                return null;
            }
            releaseViewsIfNeeded(relayoutParams, windowContainerTransaction);
            if (this.display == null) {
                WdLog.logD(TAG, "relayout(task=%d) null display, skipping", Integer.valueOf(this.taskInfo.taskId));
                if (z) {
                    Trace.traceEnd(32L);
                }
                return null;
            }
            Rect bounds = this.taskInfo.getConfiguration().windowConfiguration.getBounds();
            int iWidth = bounds.width();
            int iHeight = bounds.height();
            BorderSettings borderSettings = relayoutParams.getBorderSettingsId() != 0 ? BoxShadowHelper.getBorderSettings(getDecorWindowContext(), relayoutParams.getBorderSettingsId()) : null;
            BoxShadowSettings boxShadowSettings = relayoutParams.getBoxShadowSettingsIds() != null ? BoxShadowHelper.getBoxShadowSettings(getDecorWindowContext(), relayoutParams.getBoxShadowSettingsIds()) : null;
            int dimensionPixelSize = ResourcesKt.getDimensionPixelSize(getDecorWindowContext().getResources(), relayoutParams.getCornerRadiusId(), -1);
            int dimensionPixelSize2 = ResourcesKt.getDimensionPixelSize(getDecorWindowContext().getResources(), relayoutParams.getShadowRadiusId(), -1);
            String str2 = "WindowDecoration2#relayout-updateSurfacesAndInsets";
            if (!Trace.isTagEnabled(32L)) {
                str2 = null;
            }
            z = str2 != null;
            if (z) {
                TraceUtilsKt.beginSlice(32L, str2);
            }
            try {
                updateDecorationContainerSurface(transaction, iWidth, iHeight, relayoutParams.isDecorationSurfaceNeeded());
                BoxShadowSettings boxShadowSettings2 = boxShadowSettings;
                BorderSettings borderSettings2 = borderSettings;
                updateTaskSurface(relayoutParams, transaction, transaction2, iWidth, iHeight, borderSettings2, boxShadowSettings2, dimensionPixelSize2, dimensionPixelSize);
                if (z) {
                    Trace.traceEnd(32L);
                }
                CaptionController<T> orCreateCaptionController = getOrCreateCaptionController(relayoutParams.getCaptionType(), windowContainerTransaction, transaction);
                if (orCreateCaptionController == null) {
                    WdLog.logD(TAG, "relayout(task=%d) null caption controller, skipping", Integer.valueOf(this.taskInfo.taskId));
                    return null;
                }
                SurfaceControl surfaceControl3 = this.decorationContainerSurface;
                if (surfaceControl3 == null) {
                    throw new IllegalStateException("expected non-null decoration container surface control");
                }
                Display display = this.display;
                if (display == null) {
                    throw new IllegalStateException("expected non-null display");
                }
                CaptionController.CaptionRelayoutResult captionRelayoutResultRelayout = orCreateCaptionController.relayout(relayoutParams, surfaceControl3, display, getDecorWindowContext(), transaction, transaction2, windowContainerTransaction);
                CaptionController<T> captionController2 = this.captionController;
                this.lastValidDragArea = captionController2 != null ? captionController2.calculateValidDragArea() : null;
                RelayoutResult<T> relayoutResult = new RelayoutResult<>(captionRelayoutResultRelayout, bounds.width(), bounds.height(), dimensionPixelSize, dimensionPixelSize2, borderSettings2, boxShadowSettings2);
                if (z) {
                    Trace.traceEnd(32L);
                }
                return relayoutResult;
            } finally {
                if (z) {
                    Trace.traceEnd(32L);
                }
            }
        } catch (Throwable th) {
            if (z) {
                Trace.traceEnd(32L);
            }
            throw th;
        }
    }

    public abstract void relayout(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, Region region);

    public final void setCaptionController(CaptionController<T> captionController) {
        this.captionController = captionController;
    }

    public final void setDecorWindowContext(Context context) {
        this.decorWindowContext = context;
    }

    public final void setDecorationContainerSurface(SurfaceControl surfaceControl) {
        this.decorationContainerSurface = surfaceControl;
    }

    public final void setDisplay(Display display) {
        this.display = display;
    }

    public final void setHasGlobalFocus(boolean z) {
        this.hasGlobalFocus = z;
    }

    public final void setKeyguardVisibleAndOccluded(boolean z) {
        this.isKeyguardVisibleAndOccluded = z;
    }

    public final void setLastValidDragArea(Rect rect) {
        this.lastValidDragArea = rect;
    }

    public final void setStatusBarVisible(boolean z) {
        this.isStatusBarVisible = z;
    }

    public final void setTaskDragResizer(TaskDragResizer taskDragResizer) {
        this.taskDragResizer = taskDragResizer;
    }

    public final void setTaskInfo(ActivityManager.RunningTaskInfo runningTaskInfo) {
        this.taskInfo = runningTaskInfo;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class RelayoutResult<T extends View & TaskFocusStateConsumer> {
        private final BorderSettings borderSettings;
        private final BoxShadowSettings boxShadowSettings;
        private final CaptionController.CaptionRelayoutResult captionResult;
        private final int cornerRadius;
        private final int shadowRadius;
        private final int taskHeight;
        private final int taskWidth;

        public /* synthetic */ RelayoutResult(CaptionController.CaptionRelayoutResult captionRelayoutResult, int i, int i2, int i3, int i4, BorderSettings borderSettings, BoxShadowSettings boxShadowSettings, int i5, DefaultConstructorMarker defaultConstructorMarker) {
            this(captionRelayoutResult, i, i2, (i5 & 8) != 0 ? -1 : i3, (i5 & 16) != 0 ? -1 : i4, (i5 & 32) != 0 ? null : borderSettings, (i5 & 64) != 0 ? null : boxShadowSettings);
        }

        public static /* synthetic */ RelayoutResult copy$default(RelayoutResult relayoutResult, CaptionController.CaptionRelayoutResult captionRelayoutResult, int i, int i2, int i3, int i4, BorderSettings borderSettings, BoxShadowSettings boxShadowSettings, int i5, Object obj) {
            if ((i5 & 1) != 0) {
                captionRelayoutResult = relayoutResult.captionResult;
            }
            if ((i5 & 2) != 0) {
                i = relayoutResult.taskWidth;
            }
            if ((i5 & 4) != 0) {
                i2 = relayoutResult.taskHeight;
            }
            if ((i5 & 8) != 0) {
                i3 = relayoutResult.cornerRadius;
            }
            if ((i5 & 16) != 0) {
                i4 = relayoutResult.shadowRadius;
            }
            if ((i5 & 32) != 0) {
                borderSettings = relayoutResult.borderSettings;
            }
            if ((i5 & 64) != 0) {
                boxShadowSettings = relayoutResult.boxShadowSettings;
            }
            BorderSettings borderSettings2 = borderSettings;
            BoxShadowSettings boxShadowSettings2 = boxShadowSettings;
            int i6 = i4;
            int i7 = i2;
            return relayoutResult.copy(captionRelayoutResult, i, i7, i3, i6, borderSettings2, boxShadowSettings2);
        }

        public final CaptionController.CaptionRelayoutResult component1() {
            return this.captionResult;
        }

        public final int component2() {
            return this.taskWidth;
        }

        public final int component3() {
            return this.taskHeight;
        }

        public final int component4() {
            return this.cornerRadius;
        }

        public final int component5() {
            return this.shadowRadius;
        }

        public final BorderSettings component6() {
            return this.borderSettings;
        }

        public final BoxShadowSettings component7() {
            return this.boxShadowSettings;
        }

        public final RelayoutResult<T> copy(CaptionController.CaptionRelayoutResult captionRelayoutResult, int i, int i2, int i3, int i4, BorderSettings borderSettings, BoxShadowSettings boxShadowSettings) {
            return new RelayoutResult<>(captionRelayoutResult, i, i2, i3, i4, borderSettings, boxShadowSettings);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RelayoutResult)) {
                return false;
            }
            RelayoutResult relayoutResult = (RelayoutResult) obj;
            return Intrinsics.areEqual(this.captionResult, relayoutResult.captionResult) && this.taskWidth == relayoutResult.taskWidth && this.taskHeight == relayoutResult.taskHeight && this.cornerRadius == relayoutResult.cornerRadius && this.shadowRadius == relayoutResult.shadowRadius && Intrinsics.areEqual(this.borderSettings, relayoutResult.borderSettings) && Intrinsics.areEqual(this.boxShadowSettings, relayoutResult.boxShadowSettings);
        }

        public final BorderSettings getBorderSettings() {
            return this.borderSettings;
        }

        public final BoxShadowSettings getBoxShadowSettings() {
            return this.boxShadowSettings;
        }

        public final CaptionController.CaptionRelayoutResult getCaptionResult() {
            return this.captionResult;
        }

        public final int getCornerRadius() {
            return this.cornerRadius;
        }

        public final int getShadowRadius() {
            return this.shadowRadius;
        }

        public final int getTaskHeight() {
            return this.taskHeight;
        }

        public final int getTaskWidth() {
            return this.taskWidth;
        }

        public int hashCode() {
            int iM = MonoSpline$$ExternalSyntheticOutline0.m(this.shadowRadius, MonoSpline$$ExternalSyntheticOutline0.m(this.cornerRadius, MonoSpline$$ExternalSyntheticOutline0.m(this.taskHeight, MonoSpline$$ExternalSyntheticOutline0.m(this.taskWidth, this.captionResult.hashCode() * 31, 31), 31), 31), 31);
            BorderSettings borderSettings = this.borderSettings;
            int iHashCode = (iM + (borderSettings == null ? 0 : borderSettings.hashCode())) * 31;
            BoxShadowSettings boxShadowSettings = this.boxShadowSettings;
            return iHashCode + (boxShadowSettings != null ? boxShadowSettings.hashCode() : 0);
        }

        public String toString() {
            CaptionController.CaptionRelayoutResult captionRelayoutResult = this.captionResult;
            int i = this.taskWidth;
            int i2 = this.taskHeight;
            int i3 = this.cornerRadius;
            int i4 = this.shadowRadius;
            BorderSettings borderSettings = this.borderSettings;
            BoxShadowSettings boxShadowSettings = this.boxShadowSettings;
            StringBuilder sb = new StringBuilder("RelayoutResult(captionResult=");
            sb.append(captionRelayoutResult);
            sb.append(", taskWidth=");
            sb.append(i);
            sb.append(", taskHeight=");
            RectList$$ExternalSyntheticOutline0.m(i2, i3, ", cornerRadius=", ", shadowRadius=", sb);
            sb.append(i4);
            sb.append(", borderSettings=");
            sb.append(borderSettings);
            sb.append(", boxShadowSettings=");
            sb.append(boxShadowSettings);
            sb.append(")");
            return sb.toString();
        }

        public RelayoutResult(CaptionController.CaptionRelayoutResult captionRelayoutResult, int i, int i2, int i3, int i4, BorderSettings borderSettings, BoxShadowSettings boxShadowSettings) {
            this.captionResult = captionRelayoutResult;
            this.taskWidth = i;
            this.taskHeight = i2;
            this.cornerRadius = i3;
            this.shadowRadius = i4;
            this.borderSettings = borderSettings;
            this.boxShadowSettings = boxShadowSettings;
        }
    }

    public /* synthetic */ WindowDecoration2(ActivityManager.RunningTaskInfo runningTaskInfo, Context context, DisplayController displayController, SurfaceControl surfaceControl, Function0 function0, ShellTaskOrganizer shellTaskOrganizer, Handler handler, CoroutineScope coroutineScope, Transitions transitions, Function0 function02, Function0 function03, Function0 function04, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Function0 function05;
        Function0 function06;
        Function0 function07;
        if ((i & 512) != 0) {
            final int i2 = 0;
            function05 = new Function0() { // from class: com.android.wm.shell.windowdecor.WindowDecoration2$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    switch (i2) {
                        case 0:
                            return WindowDecoration2._init_$lambda$0();
                        case 1:
                            return WindowDecoration2._init_$lambda$1();
                        default:
                            return WindowDecoration2._init_$lambda$2();
                    }
                }
            };
        } else {
            function05 = function02;
        }
        if ((i & 1024) != 0) {
            final int i3 = 1;
            function06 = new Function0() { // from class: com.android.wm.shell.windowdecor.WindowDecoration2$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    switch (i3) {
                        case 0:
                            return WindowDecoration2._init_$lambda$0();
                        case 1:
                            return WindowDecoration2._init_$lambda$1();
                        default:
                            return WindowDecoration2._init_$lambda$2();
                    }
                }
            };
        } else {
            function06 = function03;
        }
        if ((i & 2048) != 0) {
            final int i4 = 2;
            function07 = new Function0() { // from class: com.android.wm.shell.windowdecor.WindowDecoration2$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    switch (i4) {
                        case 0:
                            return WindowDecoration2._init_$lambda$0();
                        case 1:
                            return WindowDecoration2._init_$lambda$1();
                        default:
                            return WindowDecoration2._init_$lambda$2();
                    }
                }
            };
        } else {
            function07 = function04;
        }
        this(runningTaskInfo, context, displayController, surfaceControl, function0, shellTaskOrganizer, handler, coroutineScope, transitions, function05, function06, function07);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class RelayoutParams {
        private final boolean applyStartTransactionOnDraw;
        private final boolean asyncViewHost;
        private final int borderSettingsId;
        private final int[] boxShadowSettingsIds;
        private final CaptionController.CaptionType captionType;
        private final int cornerRadiusId;
        private final Region displayExclusionRegion;
        private final boolean hasGlobalFocus;
        private final boolean inSyncWithTransition;
        private final int inputFeatures;
        private final int insetSourceFlags;
        private final boolean isCaptionVisible;
        private final boolean isDecorationSurfaceNeeded;
        private final boolean isInsetSource;
        private final ActivityManager.RunningTaskInfo runningTaskInfo;
        private final boolean setTaskVisibilityPositionAndCrop;
        private final int shadowRadiusId;
        private final boolean shouldSetAppBounds;
        private final boolean shouldSetBackground;
        private final boolean shouldUpdateTaskSurfaceOutline;
        private final Configuration windowDecorConfig;

        /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
            java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
            	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
            	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
            	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
            	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
            	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
            */
        public /* synthetic */ RelayoutParams(android.app.ActivityManager.RunningTaskInfo r26, com.android.wm.shell.windowdecor.caption.CaptionController.CaptionType r27, int r28, boolean r29, int r30, android.graphics.Region r31, int r32, int r33, int r34, int[] r35, boolean r36, android.content.res.Configuration r37, boolean r38, boolean r39, boolean r40, boolean r41, boolean r42, boolean r43, boolean r44, boolean r45, boolean r46, int r47, kotlin.jvm.internal.DefaultConstructorMarker r48) {
            /*
                Method dump skipped, instructions count: 193
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.windowdecor.WindowDecoration2.RelayoutParams.<init>(android.app.ActivityManager$RunningTaskInfo, com.android.wm.shell.windowdecor.caption.CaptionController$CaptionType, int, boolean, int, android.graphics.Region, int, int, int, int[], boolean, android.content.res.Configuration, boolean, boolean, boolean, boolean, boolean, boolean, boolean, boolean, boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
        }

        public static /* synthetic */ RelayoutParams copy$default(RelayoutParams relayoutParams, ActivityManager.RunningTaskInfo runningTaskInfo, CaptionController.CaptionType captionType, int i, boolean z, int i2, Region region, int i3, int i4, int i5, int[] iArr, boolean z2, Configuration configuration, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, int i6, Object obj) {
            boolean z12;
            boolean z13;
            ActivityManager.RunningTaskInfo runningTaskInfo2 = (i6 & 1) != 0 ? relayoutParams.runningTaskInfo : runningTaskInfo;
            CaptionController.CaptionType captionType2 = (i6 & 2) != 0 ? relayoutParams.captionType : captionType;
            int i7 = (i6 & 4) != 0 ? relayoutParams.inputFeatures : i;
            boolean z14 = (i6 & 8) != 0 ? relayoutParams.isInsetSource : z;
            int i8 = (i6 & 16) != 0 ? relayoutParams.insetSourceFlags : i2;
            Region region2 = (i6 & 32) != 0 ? relayoutParams.displayExclusionRegion : region;
            int i9 = (i6 & 64) != 0 ? relayoutParams.shadowRadiusId : i3;
            int i10 = (i6 & 128) != 0 ? relayoutParams.cornerRadiusId : i4;
            int i11 = (i6 & 256) != 0 ? relayoutParams.borderSettingsId : i5;
            int[] iArr2 = (i6 & 512) != 0 ? relayoutParams.boxShadowSettingsIds : iArr;
            boolean z15 = (i6 & 1024) != 0 ? relayoutParams.isCaptionVisible : z2;
            Configuration configuration2 = (i6 & 2048) != 0 ? relayoutParams.windowDecorConfig : configuration;
            boolean z16 = (i6 & 4096) != 0 ? relayoutParams.asyncViewHost : z3;
            boolean z17 = (i6 & 8192) != 0 ? relayoutParams.applyStartTransactionOnDraw : z4;
            ActivityManager.RunningTaskInfo runningTaskInfo3 = runningTaskInfo2;
            boolean z18 = (i6 & FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR) != 0 ? relayoutParams.setTaskVisibilityPositionAndCrop : z5;
            boolean z19 = (i6 & 32768) != 0 ? relayoutParams.hasGlobalFocus : z6;
            boolean z20 = (i6 & OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS) != 0 ? relayoutParams.shouldSetAppBounds : z7;
            boolean z21 = (i6 & 131072) != 0 ? relayoutParams.shouldSetBackground : z8;
            boolean z22 = (i6 & OplusAnimationController.FLAG_CANCEL_FIXED_ROTATION) != 0 ? relayoutParams.shouldUpdateTaskSurfaceOutline : z9;
            boolean z23 = (i6 & OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE) != 0 ? relayoutParams.inSyncWithTransition : z10;
            if ((i6 & ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE) != 0) {
                z13 = z23;
                z12 = relayoutParams.isDecorationSurfaceNeeded;
            } else {
                z12 = z11;
                z13 = z23;
            }
            return relayoutParams.copy(runningTaskInfo3, captionType2, i7, z14, i8, region2, i9, i10, i11, iArr2, z15, configuration2, z16, z17, z18, z19, z20, z21, z22, z13, z12);
        }

        public final ActivityManager.RunningTaskInfo component1() {
            return this.runningTaskInfo;
        }

        public final int[] component10() {
            return this.boxShadowSettingsIds;
        }

        public final boolean component11() {
            return this.isCaptionVisible;
        }

        public final Configuration component12() {
            return this.windowDecorConfig;
        }

        public final boolean component13() {
            return this.asyncViewHost;
        }

        public final boolean component14() {
            return this.applyStartTransactionOnDraw;
        }

        public final boolean component15() {
            return this.setTaskVisibilityPositionAndCrop;
        }

        public final boolean component16() {
            return this.hasGlobalFocus;
        }

        public final boolean component17() {
            return this.shouldSetAppBounds;
        }

        public final boolean component18() {
            return this.shouldSetBackground;
        }

        public final boolean component19() {
            return this.shouldUpdateTaskSurfaceOutline;
        }

        public final CaptionController.CaptionType component2() {
            return this.captionType;
        }

        public final boolean component20() {
            return this.inSyncWithTransition;
        }

        public final boolean component21() {
            return this.isDecorationSurfaceNeeded;
        }

        public final int component3() {
            return this.inputFeatures;
        }

        public final boolean component4() {
            return this.isInsetSource;
        }

        public final int component5() {
            return this.insetSourceFlags;
        }

        public final Region component6() {
            return this.displayExclusionRegion;
        }

        public final int component7() {
            return this.shadowRadiusId;
        }

        public final int component8() {
            return this.cornerRadiusId;
        }

        public final int component9() {
            return this.borderSettingsId;
        }

        public final RelayoutParams copy(ActivityManager.RunningTaskInfo runningTaskInfo, CaptionController.CaptionType captionType, int i, boolean z, int i2, Region region, int i3, int i4, int i5, int[] iArr, boolean z2, Configuration configuration, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11) {
            return new RelayoutParams(runningTaskInfo, captionType, i, z, i2, region, i3, i4, i5, iArr, z2, configuration, z3, z4, z5, z6, z7, z8, z9, z10, z11);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RelayoutParams)) {
                return false;
            }
            RelayoutParams relayoutParams = (RelayoutParams) obj;
            return Intrinsics.areEqual(this.runningTaskInfo, relayoutParams.runningTaskInfo) && this.captionType == relayoutParams.captionType && this.inputFeatures == relayoutParams.inputFeatures && this.isInsetSource == relayoutParams.isInsetSource && this.insetSourceFlags == relayoutParams.insetSourceFlags && Intrinsics.areEqual(this.displayExclusionRegion, relayoutParams.displayExclusionRegion) && this.shadowRadiusId == relayoutParams.shadowRadiusId && this.cornerRadiusId == relayoutParams.cornerRadiusId && this.borderSettingsId == relayoutParams.borderSettingsId && Intrinsics.areEqual(this.boxShadowSettingsIds, relayoutParams.boxShadowSettingsIds) && this.isCaptionVisible == relayoutParams.isCaptionVisible && Intrinsics.areEqual(this.windowDecorConfig, relayoutParams.windowDecorConfig) && this.asyncViewHost == relayoutParams.asyncViewHost && this.applyStartTransactionOnDraw == relayoutParams.applyStartTransactionOnDraw && this.setTaskVisibilityPositionAndCrop == relayoutParams.setTaskVisibilityPositionAndCrop && this.hasGlobalFocus == relayoutParams.hasGlobalFocus && this.shouldSetAppBounds == relayoutParams.shouldSetAppBounds && this.shouldSetBackground == relayoutParams.shouldSetBackground && this.shouldUpdateTaskSurfaceOutline == relayoutParams.shouldUpdateTaskSurfaceOutline && this.inSyncWithTransition == relayoutParams.inSyncWithTransition && this.isDecorationSurfaceNeeded == relayoutParams.isDecorationSurfaceNeeded;
        }

        public final boolean getApplyStartTransactionOnDraw() {
            return this.applyStartTransactionOnDraw;
        }

        public final boolean getAsyncViewHost() {
            return this.asyncViewHost;
        }

        public final int getBorderSettingsId() {
            return this.borderSettingsId;
        }

        public final int[] getBoxShadowSettingsIds() {
            return this.boxShadowSettingsIds;
        }

        public final CaptionController.CaptionType getCaptionType() {
            return this.captionType;
        }

        public final int getCornerRadiusId() {
            return this.cornerRadiusId;
        }

        public final Region getDisplayExclusionRegion() {
            return this.displayExclusionRegion;
        }

        public final boolean getHasGlobalFocus() {
            return this.hasGlobalFocus;
        }

        public final boolean getInSyncWithTransition() {
            return this.inSyncWithTransition;
        }

        public final int getInputFeatures() {
            return this.inputFeatures;
        }

        public final int getInsetSourceFlags() {
            return this.insetSourceFlags;
        }

        public final ActivityManager.RunningTaskInfo getRunningTaskInfo() {
            return this.runningTaskInfo;
        }

        public final boolean getSetTaskVisibilityPositionAndCrop() {
            return this.setTaskVisibilityPositionAndCrop;
        }

        public final int getShadowRadiusId() {
            return this.shadowRadiusId;
        }

        public final boolean getShouldSetAppBounds() {
            return this.shouldSetAppBounds;
        }

        public final boolean getShouldSetBackground() {
            return this.shouldSetBackground;
        }

        public final boolean getShouldUpdateTaskSurfaceOutline() {
            return this.shouldUpdateTaskSurfaceOutline;
        }

        public final Configuration getWindowDecorConfig() {
            return this.windowDecorConfig;
        }

        public int hashCode() {
            int iM = MonoSpline$$ExternalSyntheticOutline0.m(this.borderSettingsId, MonoSpline$$ExternalSyntheticOutline0.m(this.cornerRadiusId, MonoSpline$$ExternalSyntheticOutline0.m(this.shadowRadiusId, (this.displayExclusionRegion.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.insetSourceFlags, ChangeSize$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.inputFeatures, (this.captionType.hashCode() + (this.runningTaskInfo.hashCode() * 31)) * 31, 31), 31, this.isInsetSource), 31)) * 31, 31), 31), 31);
            int[] iArr = this.boxShadowSettingsIds;
            int iM2 = ChangeSize$$ExternalSyntheticOutline0.m((iM + (iArr == null ? 0 : Arrays.hashCode(iArr))) * 31, 31, this.isCaptionVisible);
            Configuration configuration = this.windowDecorConfig;
            return Boolean.hashCode(this.isDecorationSurfaceNeeded) + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m((iM2 + (configuration != null ? configuration.hashCode() : 0)) * 31, 31, this.asyncViewHost), 31, this.applyStartTransactionOnDraw), 31, this.setTaskVisibilityPositionAndCrop), 31, this.hasGlobalFocus), 31, this.shouldSetAppBounds), 31, this.shouldSetBackground), 31, this.shouldUpdateTaskSurfaceOutline), 31, this.inSyncWithTransition);
        }

        public final boolean isCaptionVisible() {
            return this.isCaptionVisible;
        }

        public final boolean isDecorationSurfaceNeeded() {
            return this.isDecorationSurfaceNeeded;
        }

        public final boolean isInsetSource() {
            return this.isInsetSource;
        }

        public String toString() {
            ActivityManager.RunningTaskInfo runningTaskInfo = this.runningTaskInfo;
            CaptionController.CaptionType captionType = this.captionType;
            int i = this.inputFeatures;
            boolean z = this.isInsetSource;
            int i2 = this.insetSourceFlags;
            Region region = this.displayExclusionRegion;
            int i3 = this.shadowRadiusId;
            int i4 = this.cornerRadiusId;
            int i5 = this.borderSettingsId;
            String string = Arrays.toString(this.boxShadowSettingsIds);
            boolean z2 = this.isCaptionVisible;
            Configuration configuration = this.windowDecorConfig;
            boolean z3 = this.asyncViewHost;
            boolean z4 = this.applyStartTransactionOnDraw;
            boolean z5 = this.setTaskVisibilityPositionAndCrop;
            boolean z6 = this.hasGlobalFocus;
            boolean z7 = this.shouldSetAppBounds;
            boolean z8 = this.shouldSetBackground;
            boolean z9 = this.shouldUpdateTaskSurfaceOutline;
            boolean z10 = this.inSyncWithTransition;
            boolean z11 = this.isDecorationSurfaceNeeded;
            StringBuilder sb = new StringBuilder("RelayoutParams(runningTaskInfo=");
            sb.append(runningTaskInfo);
            sb.append(", captionType=");
            sb.append(captionType);
            sb.append(", inputFeatures=");
            ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0.m(i, ", isInsetSource=", ", insetSourceFlags=", sb, z);
            sb.append(i2);
            sb.append(", displayExclusionRegion=");
            sb.append(region);
            sb.append(", shadowRadiusId=");
            RectList$$ExternalSyntheticOutline0.m(i3, i4, ", cornerRadiusId=", ", borderSettingsId=", sb);
            BluetoothUtils$$ExternalSyntheticOutline0.m(i5, ", boxShadowSettingsIds=", string, ", isCaptionVisible=", sb);
            sb.append(z2);
            sb.append(", windowDecorConfig=");
            sb.append(configuration);
            sb.append(", asyncViewHost=");
            KeyguardLogger$$ExternalSyntheticOutline0.m(", applyStartTransactionOnDraw=", ", setTaskVisibilityPositionAndCrop=", sb, z3, z4);
            KeyguardLogger$$ExternalSyntheticOutline0.m(", hasGlobalFocus=", ", shouldSetAppBounds=", sb, z5, z6);
            KeyguardLogger$$ExternalSyntheticOutline0.m(", shouldSetBackground=", ", shouldUpdateTaskSurfaceOutline=", sb, z7, z8);
            KeyguardLogger$$ExternalSyntheticOutline0.m(", inSyncWithTransition=", ", isDecorationSurfaceNeeded=", sb, z9, z10);
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sb, z11);
        }

        public RelayoutParams(ActivityManager.RunningTaskInfo runningTaskInfo, CaptionController.CaptionType captionType, int i, boolean z, int i2, Region region, int i3, int i4, int i5, int[] iArr, boolean z2, Configuration configuration, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11) {
            this.runningTaskInfo = runningTaskInfo;
            this.captionType = captionType;
            this.inputFeatures = i;
            this.isInsetSource = z;
            this.insetSourceFlags = i2;
            this.displayExclusionRegion = region;
            this.shadowRadiusId = i3;
            this.cornerRadiusId = i4;
            this.borderSettingsId = i5;
            this.boxShadowSettingsIds = iArr;
            this.isCaptionVisible = z2;
            this.windowDecorConfig = configuration;
            this.asyncViewHost = z3;
            this.applyStartTransactionOnDraw = z4;
            this.setTaskVisibilityPositionAndCrop = z5;
            this.hasGlobalFocus = z6;
            this.shouldSetAppBounds = z7;
            this.shouldSetBackground = z8;
            this.shouldUpdateTaskSurfaceOutline = z9;
            this.inSyncWithTransition = z10;
            this.isDecorationSurfaceNeeded = z11;
        }
    }
}
