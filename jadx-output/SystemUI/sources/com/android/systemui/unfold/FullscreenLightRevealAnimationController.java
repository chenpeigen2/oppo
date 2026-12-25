package com.android.systemui.unfold;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import android.view.Display;
import android.view.DisplayInfo;
import android.view.SurfaceControl;
import android.view.SurfaceControlViewHost;
import android.view.SurfaceSession;
import android.view.WindowManager;
import android.view.WindowlessWindowManager;
import android.window.InputTransferToken;
import com.android.app.tracing.TraceUtilsKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.settings.DisplayTracker;
import com.android.systemui.statusbar.LightRevealEffect;
import com.android.systemui.statusbar.LightRevealScrim;
import com.android.systemui.unfold.updates.RotationChangeProvider;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.util.concurrency.ThreadFactory;
import com.android.systemui.util.concurrency.ThreadFactoryImpl;
import com.android.wm.shell.common.split.SplitLayout;
import com.android.wm.shell.displayareahelper.DisplayAreaHelper;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.ExecutorsKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class FullscreenLightRevealAnimationController {
    public static final Companion Companion = new Companion();
    private static final String TAG = "FullscreenLightRevealAnimation";
    private final CoroutineScope applicationScope;
    public ExecutorImpl bgExecutor;
    private final Handler bgHandler;
    private final Context context;
    public int currentRotation;
    private final Optional<DisplayAreaHelper> displayAreaHelper;
    private final DisplayManager displayManager;
    private final Function1 displaySelector;
    private final DisplayTracker displayTracker;
    private final Executor executor;
    private final List<DisplayInfo> internalDisplayInfos;
    public boolean isTouchBlocked;
    private final Function1 lightRevealEffectFactory;
    private final String overlayTitle;
    private SurfaceControlViewHost root;
    private final RotationChangeProvider rotationChangeProvider;
    private final RotationWatcher rotationWatcher;
    private LightRevealScrim scrimView;
    private final ThreadFactory threadFactory;
    public WindowlessWindowManager wwm;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        FullscreenLightRevealAnimationController create(Function1 function1, Function1 function12, String str);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class RotationWatcher implements RotationChangeProvider.RotationListener {
        public /* synthetic */ FullscreenLightRevealAnimationController this$0;

        @Override // com.android.systemui.unfold.updates.RotationChangeProvider.RotationListener
        public final void onRotationChanged(int i) {
            FullscreenLightRevealAnimationController fullscreenLightRevealAnimationController = this.this$0;
            String str = Trace.isTagEnabled(4096L) ? "FullscreenLightRevealAnimation#onRotationChanged" : null;
            boolean z = str != null;
            if (z) {
                TraceUtilsKt.beginSlice(4096L, str);
            }
            try {
                fullscreenLightRevealAnimationController.ensureInBackground();
                if (fullscreenLightRevealAnimationController.currentRotation != i) {
                    fullscreenLightRevealAnimationController.currentRotation = i;
                    LightRevealScrim scrimView = fullscreenLightRevealAnimationController.getScrimView();
                    if (scrimView != null) {
                        scrimView.setRevealEffect((LightRevealEffect) fullscreenLightRevealAnimationController.lightRevealEffectFactory.invoke(Integer.valueOf(fullscreenLightRevealAnimationController.currentRotation)));
                    }
                    SurfaceControlViewHost surfaceControlViewHost = fullscreenLightRevealAnimationController.root;
                    if (surfaceControlViewHost != null) {
                        surfaceControlViewHost.relayout(fullscreenLightRevealAnimationController.getLayoutParams());
                    }
                }
                if (z) {
                    Trace.traceEnd(4096L);
                }
            } catch (Throwable th) {
                if (z) {
                    Trace.traceEnd(4096L);
                }
                throw th;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.unfold.FullscreenLightRevealAnimationController$init$1, reason: invalid class name */
    public final class AnonymousClass1 implements Consumer {
        public /* synthetic */ FullscreenLightRevealAnimationController this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.unfold.FullscreenLightRevealAnimationController$init$1$1, reason: invalid class name and collision with other inner class name */
        final class C05841 extends SuspendLambda implements Function2 {
            final /* synthetic */ SurfaceControl.Builder $builder;
            int label;
            final /* synthetic */ FullscreenLightRevealAnimationController this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C05841(SurfaceControl.Builder builder, FullscreenLightRevealAnimationController fullscreenLightRevealAnimationController, Continuation continuation) {
                super(2, continuation);
                this.$builder = builder;
                this.this$0 = fullscreenLightRevealAnimationController;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C05841(this.$builder, this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C05841) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                SurfaceControl surfaceControlBuild = this.$builder.build();
                new SurfaceControl.Transaction().setLayer(surfaceControlBuild, SplitLayout.RESTING_DIM_LAYER).show(surfaceControlBuild).apply();
                this.this$0.wwm = new WindowlessWindowManager(this.this$0.context.getResources().getConfiguration(), surfaceControlBuild, (InputTransferToken) null);
                return Unit.INSTANCE;
            }
        }

        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            CoroutineTracingKt.launchTraced$default(this.this$0.applicationScope, null, ExecutorsKt.from(this.this$0.executor), null, new C05841((SurfaceControl.Builder) obj, this.this$0, null), 5);
        }
    }

    public FullscreenLightRevealAnimationController(Context context, DisplayManager displayManager, ThreadFactory threadFactory, Handler handler, RotationChangeProvider rotationChangeProvider, Optional<DisplayAreaHelper> optional, DisplayTracker displayTracker, CoroutineScope coroutineScope, Executor executor, Function1 function1, Function1 function12, String str) {
        this.context = context;
        this.displayManager = displayManager;
        this.threadFactory = threadFactory;
        this.bgHandler = handler;
        this.rotationChangeProvider = rotationChangeProvider;
        this.displayAreaHelper = optional;
        this.displayTracker = displayTracker;
        this.applicationScope = coroutineScope;
        this.executor = executor;
        this.displaySelector = function1;
        this.lightRevealEffectFactory = function12;
        this.overlayTitle = str;
        this.currentRotation = context.getDisplay().getRotation();
        RotationWatcher rotationWatcher = new RotationWatcher();
        rotationWatcher.this$0 = this;
        VarHandle.storeStoreFence();
        this.rotationWatcher = rotationWatcher;
        Display[] displays = displayManager.getDisplays("android.hardware.display.category.ALL_INCLUDING_DISABLED");
        ArrayList arrayList = new ArrayList(displays.length);
        int i = 0;
        for (Display display : displays) {
            DisplayInfo displayInfo = new DisplayInfo();
            display.getDisplayInfo(displayInfo);
            arrayList.add(displayInfo);
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((DisplayInfo) obj).type == 1) {
                arrayList2.add(obj);
            }
        }
        this.internalDisplayInfos = arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WindowManager.LayoutParams getLayoutParams() {
        DisplayInfo displayInfo = (DisplayInfo) this.displaySelector.invoke(this.internalDisplayInfos);
        if (displayInfo == null) {
            Path$$ExternalSyntheticBUOutline0.m("No internal displays found!");
            return null;
        }
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        Companion companion = Companion;
        int i = this.currentRotation;
        companion.getClass();
        if (i == 0 || i == 2) {
            layoutParams.height = displayInfo.getNaturalHeight();
            layoutParams.width = displayInfo.getNaturalWidth();
        } else {
            layoutParams.height = displayInfo.getNaturalWidth();
            layoutParams.width = displayInfo.getNaturalHeight();
        }
        layoutParams.format = -3;
        layoutParams.type = 2026;
        layoutParams.setTitle(this.overlayTitle);
        layoutParams.layoutInDisplayCutoutMode = 3;
        layoutParams.setFitInsetsTypes(0);
        layoutParams.flags = 24;
        layoutParams.setTrustedOverlay();
        layoutParams.packageName = this.context.getOpPackageName();
        return layoutParams;
    }

    public final void addOverlay(float f, Runnable runnable) {
        if (this.wwm == null) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        ensureInBackground();
        ensureOverlayRemoved();
        WindowlessWindowManager windowlessWindowManager = this.wwm;
        if (windowlessWindowManager == null) {
            windowlessWindowManager = null;
        }
        ExecutorImpl executorImpl = this.bgExecutor;
        if (executorImpl == null) {
            executorImpl = null;
        }
        Context context = this.context;
        SurfaceControlViewHost surfaceControlViewHost = new SurfaceControlViewHost(context, context.getDisplay(), windowlessWindowManager, "FullscreenLightRevealAnimationController");
        WindowManager.LayoutParams layoutParams = getLayoutParams();
        LightRevealScrim lightRevealScrim = new LightRevealScrim(this.context, null, Integer.valueOf(layoutParams.width), Integer.valueOf(layoutParams.height));
        lightRevealScrim.setRevealEffect((LightRevealEffect) this.lightRevealEffectFactory.invoke(Integer.valueOf(this.currentRotation)));
        lightRevealScrim.setRevealAmount(f);
        surfaceControlViewHost.setView(lightRevealScrim, layoutParams);
        if (runnable != null) {
            Trace.beginAsyncSection("FullscreenLightRevealAnimation#relayout", 0);
            FullscreenLightRevealAnimationController$prepareOverlay$1 fullscreenLightRevealAnimationController$prepareOverlay$1 = new FullscreenLightRevealAnimationController$prepareOverlay$1();
            fullscreenLightRevealAnimationController$prepareOverlay$1.$bgExecutor = executorImpl;
            fullscreenLightRevealAnimationController$prepareOverlay$1.$onOverlayReady = runnable;
            VarHandle.storeStoreFence();
            surfaceControlViewHost.relayout(layoutParams, fullscreenLightRevealAnimationController$prepareOverlay$1);
        }
        this.root = surfaceControlViewHost;
        this.scrimView = lightRevealScrim;
    }

    public final void ensureInBackground() {
        if (Intrinsics.areEqual(Looper.myLooper(), this.bgHandler.getLooper())) {
            return;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("Not being executed in the background!");
    }

    public final void ensureOverlayRemoved() {
        ensureInBackground();
        String str = Trace.isTagEnabled(4096L) ? "ensureOverlayRemoved" : null;
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            SurfaceControlViewHost surfaceControlViewHost = this.root;
            if (surfaceControlViewHost != null) {
                surfaceControlViewHost.release();
            }
            this.root = null;
            this.scrimView = null;
            if (z) {
                Trace.traceEnd(4096L);
            }
        } catch (Throwable th) {
            if (z) {
                Trace.traceEnd(4096L);
            }
            throw th;
        }
    }

    public final LightRevealScrim getScrimView() {
        return this.scrimView;
    }

    public final void init() {
        ThreadFactory threadFactory = this.threadFactory;
        Handler handler = this.bgHandler;
        ((ThreadFactoryImpl) threadFactory).getClass();
        this.bgExecutor = new ExecutorImpl(handler.getLooper());
        this.rotationChangeProvider.addCallback((RotationChangeProvider.RotationListener) this.rotationWatcher);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.displayAreaHelper.get().attachToRootDisplayArea(this.displayTracker.getDefaultDisplayId(), new SurfaceControl.Builder(new SurfaceSession()).setContainerLayer().setName("FoldUnfoldAnimationContainer"), anonymousClass1);
    }

    public final boolean isOverlayVisible() {
        return this.scrimView == null;
    }

    public final void setTouchBlocked(boolean z) {
        if (z != this.isTouchBlocked) {
            String str = Trace.isTagEnabled(4096L) ? "FullscreenLightRevealAnimation#relayoutToUpdateTouch" : null;
            boolean z2 = str != null;
            if (z2) {
                TraceUtilsKt.beginSlice(4096L, str);
            }
            try {
                SurfaceControlViewHost surfaceControlViewHost = this.root;
                if (surfaceControlViewHost != null) {
                    surfaceControlViewHost.relayout(getLayoutParams());
                }
                this.isTouchBlocked = z;
            } finally {
                if (z2) {
                    Trace.traceEnd(4096L);
                }
            }
        }
    }

    public final void updateRevealAmount(float f) {
        LightRevealScrim lightRevealScrim = this.scrimView;
        if (lightRevealScrim != null) {
            lightRevealScrim.setRevealAmount(f);
        }
    }
}
