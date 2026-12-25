package com.android.wm.shell.windowdecor;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Trace;
import android.view.Choreographer;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.SurfaceControl;
import android.view.SurfaceControlViewHost;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.WindowlessWindowManager;
import android.widget.ImageView;
import android.window.InputTransferToken;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.DynamicTonalPaletteKt;
import androidx.compose.ui.graphics.ColorKt;
import com.android.internal.annotations.VisibleForTesting;
import com.android.wm.shell.R;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.shared.annotations.ShellMainThreadImmediate;
import com.android.wm.shell.windowdecor.WindowDecoration;
import com.android.wm.shell.windowdecor.common.DecorThemeUtil;
import com.android.wm.shell.windowdecor.common.Theme;
import com.android.wm.shell.windowdecor.common.WindowDecorTaskResourceLoader;
import java.util.function.Supplier;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ResizeVeil {
    public static final Companion Companion = new Companion(null);
    private static final long ICON_ALPHA_ANIMATION_DURATION = 50;
    private static final long ICON_ENTRY_DELAY = 33;
    private static final String TAG = "ResizeVeil";
    private static final int VEIL_BACKGROUND_LAYER = 0;
    private static final int VEIL_CONTAINER_LAYER = 70000;
    private static final long VEIL_ENTRY_ALPHA_ANIMATION_DURATION = 50;
    private static final long VEIL_EXIT_ALPHA_ANIMATION_DURATION = 200;
    private static final long VEIL_EXIT_DELAY = 33;
    private static final int VEIL_ICON_LAYER = 1;
    private SurfaceControl backgroundSurface;
    private final Context context;
    private final ColorScheme darkColors;
    private final DecorThemeUtil decorThemeUtil;
    private Display display;
    private final DisplayController displayController;
    private ValueAnimator iconAnimator;
    private int iconSize;
    private SurfaceControl iconSurface;
    public ImageView iconView;
    private boolean isVisible;
    private final ColorScheme lightColors;
    private Job loadAppInfoJob;
    private final CoroutineDispatcher mainDispatcher;
    private final CoroutineScope mainImmediateScope;
    private final DisplayController.OnDisplaysChangedListener onDisplaysChangedListener;
    private SurfaceControl parentSurface;
    public View rootView;
    private final SurfaceControlBuilderFactory surfaceControlBuilderFactory;
    private final Supplier<SurfaceControl.Transaction> surfaceControlTransactionSupplier;
    private final WindowDecoration.SurfaceControlViewHostFactory surfaceControlViewHostFactory;
    private final WindowDecorTaskResourceLoader taskResourceLoader;
    private ValueAnimator veilAnimator;
    private SurfaceControl veilSurface;
    private SurfaceControlViewHost viewHost;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface SurfaceControlBuilderFactory {
        default SurfaceControl.Builder create(String str) {
            return new SurfaceControl.Builder().setName(str);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Theme.values().length];
            try {
                iArr[Theme.LIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Theme.DARK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.windowdecor.ResizeVeil$setupResizeVeil$1, reason: invalid class name and case insensitive filesystem */
    final class C19051 extends SuspendLambda implements Function2 {
        final /* synthetic */ ActivityManager.RunningTaskInfo $taskInfo;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C19051(ActivityManager.RunningTaskInfo runningTaskInfo, Continuation continuation) {
            super(2, continuation);
            this.$taskInfo = runningTaskInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C19051 c19051 = ResizeVeil.this.new C19051(this.$taskInfo, continuation);
            c19051.L$0 = obj;
            return c19051;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C19051) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
                WindowDecorTaskResourceLoader windowDecorTaskResourceLoader = ResizeVeil.this.taskResourceLoader;
                ActivityManager.RunningTaskInfo runningTaskInfo = this.$taskInfo;
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.label = 1;
                obj = windowDecorTaskResourceLoader.getVeilIcon(runningTaskInfo, this);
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
            ResizeVeil.this.getIconView().setImageBitmap((Bitmap) obj);
            return Unit.INSTANCE;
        }
    }

    public ResizeVeil(Context context, DisplayController displayController, WindowDecorTaskResourceLoader windowDecorTaskResourceLoader, @ShellMainThread CoroutineDispatcher coroutineDispatcher, @ShellMainThreadImmediate CoroutineScope coroutineScope, SurfaceControl surfaceControl, Supplier<SurfaceControl.Transaction> supplier, SurfaceControlBuilderFactory surfaceControlBuilderFactory, WindowDecoration.SurfaceControlViewHostFactory surfaceControlViewHostFactory, final ActivityManager.RunningTaskInfo runningTaskInfo) {
        this.context = context;
        this.displayController = displayController;
        this.taskResourceLoader = windowDecorTaskResourceLoader;
        this.mainDispatcher = coroutineDispatcher;
        this.mainImmediateScope = coroutineScope;
        this.parentSurface = surfaceControl;
        this.surfaceControlTransactionSupplier = supplier;
        this.surfaceControlBuilderFactory = surfaceControlBuilderFactory;
        this.surfaceControlViewHostFactory = surfaceControlViewHostFactory;
        this.decorThemeUtil = new DecorThemeUtil(context);
        this.lightColors = DynamicTonalPaletteKt.dynamicLightColorScheme(context);
        this.darkColors = DynamicTonalPaletteKt.dynamicDarkColorScheme(context);
        this.onDisplaysChangedListener = new DisplayController.OnDisplaysChangedListener() { // from class: com.android.wm.shell.windowdecor.ResizeVeil$onDisplaysChangedListener$1
            @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
            public void onDisplayAdded(int i) {
                if (runningTaskInfo.displayId != i) {
                    return;
                }
                this.displayController.removeDisplayWindowListener(this);
                this.setupResizeVeil(runningTaskInfo);
            }
        };
        setupResizeVeil(runningTaskInfo);
    }

    private final PointF calculateAppIconPosition(Rect rect) {
        return new PointF((rect.width() / 2.0f) - (this.iconSize / 2.0f), (rect.height() / 2.0f) - (this.iconSize / 2.0f));
    }

    private final void cancelAnimation() {
        ValueAnimator valueAnimator = this.veilAnimator;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimator2 = this.veilAnimator;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        this.veilAnimator = null;
        ValueAnimator valueAnimator3 = this.iconAnimator;
        if (valueAnimator3 != null) {
            valueAnimator3.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimator4 = this.iconAnimator;
        if (valueAnimator4 != null) {
            valueAnimator4.cancel();
        }
        this.iconAnimator = null;
    }

    @VisibleForTesting
    public static /* synthetic */ void getIconView$annotations() {
    }

    private final boolean isReady() {
        return this.viewHost != null;
    }

    private final boolean obtainDisplayOrRegisterListener(int i) {
        Display display = this.displayController.getDisplay(i);
        this.display = display;
        if (display != null) {
            return true;
        }
        this.displayController.addDisplayWindowListener(this.onDisplaysChangedListener);
        return false;
    }

    private final void relayout(Rect rect, SurfaceControl.Transaction transaction, boolean z) {
        PointF pointFCalculateAppIconPosition = calculateAppIconPosition(rect);
        SurfaceControl surfaceControl = this.veilSurface;
        SurfaceControl surfaceControl2 = this.iconSurface;
        if (surfaceControl == null || surfaceControl2 == null) {
            return;
        }
        transaction.setWindowCrop(surfaceControl, rect.width(), rect.height()).setPosition(surfaceControl2, pointFCalculateAppIconPosition.x, pointFCalculateAppIconPosition.y).setPosition(this.parentSurface, rect.left, rect.top).setWindowCrop(this.parentSurface, rect.width(), rect.height());
        if (z) {
            transaction.setFrameTimeline(Choreographer.getInstance().getVsyncId());
        }
    }

    public static /* synthetic */ void relayout$default(ResizeVeil resizeVeil, Rect rect, SurfaceControl.Transaction transaction, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        resizeVeil.relayout(rect, transaction, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setupResizeVeil(ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (obtainDisplayOrRegisterListener(runningTaskInfo.displayId)) {
            Trace.beginSection("ResizeVeil#setupResizeVeil");
            this.veilSurface = this.surfaceControlBuilderFactory.create("Resize veil of Task=" + runningTaskInfo.taskId).setContainerLayer().setHidden(true).setParent(this.parentSurface).setCallsite("ResizeVeil#setupResizeVeil").build();
            this.backgroundSurface = this.surfaceControlBuilderFactory.create("Resize veil background of Task=" + runningTaskInfo.taskId).setColorLayer().setHidden(true).setParent(this.veilSurface).setCallsite("ResizeVeil#setupResizeVeil").build();
            this.iconSurface = this.surfaceControlBuilderFactory.create("Resize veil icon of Task=" + runningTaskInfo.taskId).setContainerLayer().setHidden(true).setParent(this.veilSurface).setCallsite("ResizeVeil#setupResizeVeil").build();
            this.iconSize = this.context.getResources().getDimensionPixelSize(R.dimen.desktop_mode_resize_veil_icon_size);
            setRootView(LayoutInflater.from(this.context).inflate(R.layout.desktop_mode_resize_veil, (ViewGroup) null));
            setIconView((ImageView) getRootView().requireViewById(R.id.veil_application_icon));
            int i = this.iconSize;
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(i, i, 2, 8, -2);
            layoutParams.setTitle("Resize veil icon window of Task=" + runningTaskInfo.taskId);
            layoutParams.inputFeatures = 1;
            layoutParams.setTrustedOverlay();
            SurfaceControlViewHost surfaceControlViewHostCreate = this.surfaceControlViewHostFactory.create(this.context, this.display, new WindowlessWindowManager(runningTaskInfo.configuration, this.iconSurface, (InputTransferToken) null), TAG);
            this.viewHost = surfaceControlViewHostCreate;
            if (surfaceControlViewHostCreate != null) {
                surfaceControlViewHostCreate.setView(getRootView(), layoutParams);
            }
            this.loadAppInfoJob = BuildersKt.launch$default(this.mainImmediateScope, null, null, new C19051(runningTaskInfo, null), 3);
            Trace.endSection();
        }
    }

    public static /* synthetic */ void updateTransactionWithShowVeil$default(ResizeVeil resizeVeil, SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, Rect rect, ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, int i, Object obj) {
        if ((i & 16) != 0) {
            z = false;
        }
        resizeVeil.updateTransactionWithShowVeil(transaction, surfaceControl, rect, runningTaskInfo, z);
    }

    public final void dispose() {
        cancelAnimation();
        this.isVisible = false;
        Job job = this.loadAppInfoJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        SurfaceControlViewHost surfaceControlViewHost = this.viewHost;
        if (surfaceControlViewHost != null) {
            surfaceControlViewHost.release();
        }
        this.viewHost = null;
        SurfaceControl.Transaction transaction = this.surfaceControlTransactionSupplier.get();
        SurfaceControl surfaceControl = this.backgroundSurface;
        if (surfaceControl != null) {
            transaction.remove(surfaceControl);
        }
        this.backgroundSurface = null;
        SurfaceControl surfaceControl2 = this.iconSurface;
        if (surfaceControl2 != null) {
            transaction.remove(surfaceControl2);
        }
        this.iconSurface = null;
        SurfaceControl surfaceControl3 = this.veilSurface;
        if (surfaceControl3 != null) {
            transaction.remove(surfaceControl3);
        }
        this.veilSurface = null;
        transaction.apply();
        this.displayController.removeDisplayWindowListener(this.onDisplaysChangedListener);
    }

    public final ImageView getIconView() {
        ImageView imageView = this.iconView;
        if (imageView != null) {
            return imageView;
        }
        return null;
    }

    public final View getRootView() {
        View view = this.rootView;
        if (view != null) {
            return view;
        }
        return null;
    }

    public final void hideVeil() {
        if (this.isVisible) {
            cancelAnimation();
            final SurfaceControl surfaceControl = this.backgroundSurface;
            final SurfaceControl surfaceControl2 = this.iconSurface;
            if (surfaceControl == null || surfaceControl2 == null) {
                return;
            }
            final ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat.setDuration(200L);
            valueAnimatorOfFloat.setStartDelay(33L);
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.wm.shell.windowdecor.ResizeVeil$hideVeil$1$1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    ((SurfaceControl.Transaction) this.this$0.surfaceControlTransactionSupplier.get()).setAlpha(surfaceControl, ((Float) valueAnimatorOfFloat.getAnimatedValue()).floatValue()).apply();
                }
            });
            valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.windowdecor.ResizeVeil$hideVeil$1$2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                    onAnimationEnd(animator);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    ((SurfaceControl.Transaction) this.this$0.surfaceControlTransactionSupplier.get()).hide(surfaceControl).apply();
                }
            });
            this.veilAnimator = valueAnimatorOfFloat;
            final ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat2.setDuration(50L);
            valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.wm.shell.windowdecor.ResizeVeil$hideVeil$2$1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    ((SurfaceControl.Transaction) this.this$0.surfaceControlTransactionSupplier.get()).setAlpha(surfaceControl2, ((Float) valueAnimatorOfFloat2.getAnimatedValue()).floatValue()).apply();
                }
            });
            valueAnimatorOfFloat2.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.windowdecor.ResizeVeil$hideVeil$2$2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                    onAnimationEnd(animator);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    ((SurfaceControl.Transaction) this.this$0.surfaceControlTransactionSupplier.get()).hide(surfaceControl2).apply();
                }
            });
            this.iconAnimator = valueAnimatorOfFloat2;
            ValueAnimator valueAnimator = this.veilAnimator;
            if (valueAnimator != null) {
                valueAnimator.start();
            }
            ValueAnimator valueAnimator2 = this.iconAnimator;
            if (valueAnimator2 != null) {
                valueAnimator2.start();
            }
            this.isVisible = false;
        }
    }

    public final void setIconView(ImageView imageView) {
        this.iconView = imageView;
    }

    public final void setRootView(View view) {
        this.rootView = view;
    }

    public final void showVeil(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, Rect rect, ActivityManager.RunningTaskInfo runningTaskInfo, boolean z) {
        if (!isReady() || this.isVisible) {
            transaction.apply();
            return;
        }
        final SurfaceControl surfaceControl2 = this.backgroundSurface;
        final SurfaceControl surfaceControl3 = this.iconSurface;
        if (surfaceControl2 == null || surfaceControl3 == null) {
            return;
        }
        updateTransactionWithShowVeil(transaction, surfaceControl, rect, runningTaskInfo, z);
        getRootView().post(new Runnable() { // from class: com.android.wm.shell.windowdecor.ResizeVeil.showVeil.1
            @Override // java.lang.Runnable
            public final void run() {
                ResizeVeil.this.getRootView().requestAccessibilityFocus();
            }
        });
        if (!z) {
            transaction.apply();
            return;
        }
        cancelAnimation();
        final SurfaceControl.Transaction transaction2 = this.surfaceControlTransactionSupplier.get();
        final SurfaceControl.Transaction transaction3 = this.surfaceControlTransactionSupplier.get();
        final ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(50L);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.wm.shell.windowdecor.ResizeVeil$showVeil$2$1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                transaction2.setAlpha(surfaceControl2, ((Float) valueAnimatorOfFloat.getAnimatedValue()).floatValue()).apply();
            }
        });
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.windowdecor.ResizeVeil$showVeil$2$2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                onAnimationEnd(animator);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                transaction2.setAlpha(surfaceControl2, 1.0f).apply();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                transaction2.show(surfaceControl2).setAlpha(surfaceControl2, 0.0f).apply();
            }
        });
        this.veilAnimator = valueAnimatorOfFloat;
        final ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.setDuration(50L);
        valueAnimatorOfFloat2.setStartDelay(33L);
        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.wm.shell.windowdecor.ResizeVeil$showVeil$3$1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                transaction3.setAlpha(surfaceControl3, ((Float) valueAnimatorOfFloat2.getAnimatedValue()).floatValue()).apply();
            }
        });
        valueAnimatorOfFloat2.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.windowdecor.ResizeVeil$showVeil$3$2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                onAnimationEnd(animator);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                transaction3.setAlpha(surfaceControl3, 1.0f).apply();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                transaction3.show(surfaceControl3).setAlpha(surfaceControl3, 0.0f).apply();
            }
        });
        this.iconAnimator = valueAnimatorOfFloat2;
        transaction.hide(surfaceControl3).hide(surfaceControl2).apply();
        ValueAnimator valueAnimator = this.veilAnimator;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
        ValueAnimator valueAnimator2 = this.iconAnimator;
        if (valueAnimator2 != null) {
            valueAnimator2.start();
        }
    }

    public final void updateResizeVeil(Rect rect) {
        if (this.isVisible) {
            updateResizeVeil(this.surfaceControlTransactionSupplier.get(), rect);
        }
    }

    public final void updateTransactionWithResizeVeil(SurfaceControl.Transaction transaction, Rect rect) {
        if (this.isVisible) {
            ValueAnimator valueAnimator = this.veilAnimator;
            if (valueAnimator != null && valueAnimator.isStarted()) {
                valueAnimator.removeAllUpdateListeners();
                valueAnimator.end();
            }
            relayout$default(this, rect, transaction, false, 4, null);
        }
    }

    public final void updateTransactionWithShowVeil(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, Rect rect, ActivityManager.RunningTaskInfo runningTaskInfo, boolean z) {
        long jM1191getSurfaceContainer0d7_KjU;
        if (!isReady() || this.isVisible) {
            return;
        }
        this.isVisible = true;
        SurfaceControl surfaceControl2 = this.backgroundSurface;
        SurfaceControl surfaceControl3 = this.iconSurface;
        SurfaceControl surfaceControl4 = this.veilSurface;
        if (surfaceControl2 == null || surfaceControl3 == null || surfaceControl4 == null) {
            return;
        }
        if (!Intrinsics.areEqual(surfaceControl, this.parentSurface)) {
            transaction.reparent(surfaceControl4, surfaceControl);
            this.parentSurface = surfaceControl;
        }
        cancelAnimation();
        int i = WhenMappings.$EnumSwitchMapping$0[this.decorThemeUtil.getAppTheme(runningTaskInfo).ordinal()];
        if (i == 1) {
            jM1191getSurfaceContainer0d7_KjU = this.lightColors.m1191getSurfaceContainer0d7_KjU();
        } else {
            if (i != 2) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return;
            }
            jM1191getSurfaceContainer0d7_KjU = this.darkColors.m1191getSurfaceContainer0d7_KjU();
        }
        transaction.show(surfaceControl4).setLayer(surfaceControl4, VEIL_CONTAINER_LAYER).setLayer(surfaceControl3, 1).setLayer(surfaceControl2, 0).setColor(surfaceControl2, Color.valueOf(ColorKt.m3041toArgb8_81llA(jM1191getSurfaceContainer0d7_KjU)).getComponents());
        relayout(rect, transaction, z);
        if (z) {
            return;
        }
        transaction.show(surfaceControl3).show(surfaceControl2).setAlpha(surfaceControl3, 1.0f).setAlpha(surfaceControl2, 1.0f);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public final void updateResizeVeil(SurfaceControl.Transaction transaction, Rect rect) {
        updateTransactionWithResizeVeil(transaction, rect);
        transaction.apply();
    }

    public ResizeVeil(Context context, DisplayController displayController, WindowDecorTaskResourceLoader windowDecorTaskResourceLoader, @ShellMainThread CoroutineDispatcher coroutineDispatcher, @ShellMainThreadImmediate CoroutineScope coroutineScope, SurfaceControl surfaceControl, Supplier<SurfaceControl.Transaction> supplier, SurfaceControlBuilderFactory surfaceControlBuilderFactory, ActivityManager.RunningTaskInfo runningTaskInfo) {
        this(context, displayController, windowDecorTaskResourceLoader, coroutineDispatcher, coroutineScope, surfaceControl, supplier, surfaceControlBuilderFactory, null, runningTaskInfo, 256, null);
    }

    public ResizeVeil(Context context, DisplayController displayController, WindowDecorTaskResourceLoader windowDecorTaskResourceLoader, @ShellMainThread CoroutineDispatcher coroutineDispatcher, @ShellMainThreadImmediate CoroutineScope coroutineScope, SurfaceControl surfaceControl, Supplier<SurfaceControl.Transaction> supplier, ActivityManager.RunningTaskInfo runningTaskInfo) {
        this(context, displayController, windowDecorTaskResourceLoader, coroutineDispatcher, coroutineScope, surfaceControl, supplier, null, null, runningTaskInfo, 384, null);
    }

    public /* synthetic */ ResizeVeil(Context context, DisplayController displayController, WindowDecorTaskResourceLoader windowDecorTaskResourceLoader, CoroutineDispatcher coroutineDispatcher, CoroutineScope coroutineScope, SurfaceControl surfaceControl, Supplier supplier, SurfaceControlBuilderFactory surfaceControlBuilderFactory, WindowDecoration.SurfaceControlViewHostFactory surfaceControlViewHostFactory, ActivityManager.RunningTaskInfo runningTaskInfo, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, displayController, windowDecorTaskResourceLoader, coroutineDispatcher, coroutineScope, surfaceControl, supplier, (i & 128) != 0 ? new SurfaceControlBuilderFactory() { // from class: com.android.wm.shell.windowdecor.ResizeVeil.1
        } : surfaceControlBuilderFactory, (i & 256) != 0 ? new WindowDecoration.SurfaceControlViewHostFactory() { // from class: com.android.wm.shell.windowdecor.ResizeVeil.2
        } : surfaceControlViewHostFactory, runningTaskInfo);
    }

    public final void showVeil(SurfaceControl surfaceControl, Rect rect, ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (!isReady() || this.isVisible) {
            return;
        }
        showVeil(this.surfaceControlTransactionSupplier.get(), surfaceControl, rect, runningTaskInfo, true);
    }
}
