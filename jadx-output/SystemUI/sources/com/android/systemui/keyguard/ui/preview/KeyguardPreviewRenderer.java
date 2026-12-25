package com.android.systemui.keyguard.ui.preview;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.IBinder;
import android.view.Display;
import android.view.DisplayInfo;
import android.view.LayoutInflater;
import android.view.SurfaceControlViewHost;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.window.InputTransferToken;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.keyguard.ClockEventController;
import com.android.systemui.R;
import com.android.systemui.animation.view.LaunchableImageView;
import com.android.systemui.biometrics.domain.interactor.UdfpsOverlayInteractor;
import com.android.systemui.biometrics.shared.model.UdfpsOverlayParams;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.keyguard.shared.model.ClockSizeSetting;
import com.android.systemui.keyguard.ui.binder.KeyguardPreviewClockViewBinder;
import com.android.systemui.keyguard.ui.binder.KeyguardQuickAffordanceViewBinder;
import com.android.systemui.keyguard.ui.view.KeyguardRootView;
import com.android.systemui.keyguard.ui.view.layout.sections.DefaultShortcutsSection;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardPreviewClockViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardPreviewSmartspaceViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardPreviewViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardQuickAffordancesCombinedViewModel;
import com.android.systemui.plugins.keyguard.data.model.WeatherData;
import com.android.systemui.statusbar.KeyguardIndicationController;
import com.android.systemui.statusbar.lockscreen.LockscreenSmartspaceController;
import com.android.systemui.util.kotlin.DisposableHandles;
import com.android.systemui.util.settings.SecureSettings;
import com.android.systemui.wallpapers.domain.interactor.WallpaperFocalAreaInteractor;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class KeyguardPreviewRenderer {
    public static final Companion Companion = new Companion();
    private static final String OVERLAY_CATEGORY_THEME_STYLE = "android.theme.customization.theme_style";
    private static final String TAG = "KeyguardPreviewRenderer";
    private SurfaceControlViewHost.SurfacePackage _surfacePackage;
    private final CoroutineDispatcher backgroundDispatcher;
    private final BroadcastDispatcher broadcastDispatcher;
    private final ClockEventController clockController;
    private final KeyguardPreviewClockViewModel clockViewModel;
    private final Context context;
    private final DefaultShortcutsSection defaultShortcutsSection;
    private final DisposableHandles disposables;
    public SurfaceControlViewHost host;
    private final KeyguardIndicationController indicationController;
    public boolean isDestroyed;
    private final KeyguardQuickAffordanceViewBinder keyguardQuickAffordanceViewBinder;
    private View largeDateView;
    private final LockscreenSmartspaceController lockscreenSmartspaceController;
    private final CoroutineDispatcher mainDispatcher;
    private final Handler mainHandler;
    private final KeyguardPreviewViewModel previewViewModel;
    private final KeyguardQuickAffordancesCombinedViewModel quickAffordancesCombinedViewModel;
    private final SecureSettings secureSettings;
    private final Set<KeyguardQuickAffordanceViewBinder.Binding> shortcutsBindings;
    private View smallDateView;
    private View smartSpaceView;
    private final KeyguardPreviewSmartspaceViewModel smartspaceViewModel;
    private Integer themeStyle;
    private final UdfpsOverlayInteractor udfpsOverlayInteractor;
    private final WallpaperFocalAreaInteractor wallpaperFocalAreaInteractor;
    private final WindowManager windowManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.ui.preview.KeyguardPreviewRenderer$1, reason: invalid class name */
    public final class AnonymousClass1 implements DisposableHandle {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ KeyguardPreviewRenderer this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // kotlinx.coroutines.DisposableHandle
        public final void dispose() {
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.clockController.unregisterListeners();
                    break;
                default:
                    KeyguardPreviewRenderer keyguardPreviewRenderer = this.this$0;
                    SurfaceControlViewHost.SurfacePackage surfacePackage = keyguardPreviewRenderer._surfacePackage;
                    if (surfacePackage != null) {
                        surfacePackage.release();
                    }
                    keyguardPreviewRenderer._surfacePackage = null;
                    SurfaceControlViewHost surfaceControlViewHost = keyguardPreviewRenderer.host;
                    if (surfaceControlViewHost == null) {
                        surfaceControlViewHost = null;
                    }
                    surfaceControlViewHost.release();
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.ui.preview.KeyguardPreviewRenderer$3, reason: invalid class name */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        final /* synthetic */ DisplayManager $displayManager;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(DisplayManager displayManager, Continuation continuation) {
            super(2, continuation);
            this.$displayManager = displayManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyguardPreviewRenderer.this.new AnonymousClass3(this.$displayManager, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            KeyguardPreviewRenderer.access$provideSurfaceControlViewHost(KeyguardPreviewRenderer.this, this.$displayManager);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.ui.preview.KeyguardPreviewRenderer$hideSmartspace$1, reason: invalid class name and case insensitive filesystem */
    public final class RunnableC14161 implements Runnable {
        public /* synthetic */ boolean $hide;
        public /* synthetic */ KeyguardPreviewRenderer this$0;

        @Override // java.lang.Runnable
        public final void run() {
            View view = this.this$0.smartSpaceView;
            if (view != null) {
                view.setVisibility(this.$hide ? 4 : 0);
            }
            this.this$0.clockViewModel.setShowClock(!this.$hide);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.ui.preview.KeyguardPreviewRenderer$render$1, reason: invalid class name and case insensitive filesystem */
    public final class RunnableC14171 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ KeyguardPreviewRenderer this$0;

        public /* synthetic */ RunnableC14171(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            DisplayInfo displayInfo;
            switch (this.$r8$classId) {
                case 0:
                    Context previewContext = this.this$0.previewViewModel.getPreviewContext();
                    ConstraintLayout constraintLayout = new ConstraintLayout(previewContext);
                    KeyguardPreviewRenderer.access$setupKeyguardRootView(this.this$0, previewContext, constraintLayout);
                    Display display = this.this$0.previewViewModel.getDisplay();
                    if (display != null) {
                        displayInfo = new DisplayInfo();
                        display.getDisplayInfo(displayInfo);
                    } else {
                        displayInfo = null;
                    }
                    constraintLayout.measure(View.MeasureSpec.makeMeasureSpec(displayInfo != null ? displayInfo.logicalWidth : this.this$0.windowManager.getCurrentWindowMetrics().getBounds().width(), 1073741824), View.MeasureSpec.makeMeasureSpec(displayInfo != null ? displayInfo.logicalHeight : this.this$0.windowManager.getCurrentWindowMetrics().getBounds().height(), 1073741824));
                    constraintLayout.layout(0, 0, constraintLayout.getMeasuredWidth(), constraintLayout.getMeasuredHeight());
                    float targetWidth = this.this$0.previewViewModel.getTargetWidth() / constraintLayout.getMeasuredWidth();
                    float targetHeight = this.this$0.previewViewModel.getTargetHeight() / constraintLayout.getMeasuredHeight();
                    if (targetWidth > targetHeight) {
                        targetWidth = targetHeight;
                    }
                    constraintLayout.setScaleX(targetWidth);
                    constraintLayout.setScaleY(targetWidth);
                    constraintLayout.setPivotX(0.0f);
                    constraintLayout.setPivotY(0.0f);
                    constraintLayout.setTranslationX((this.this$0.previewViewModel.getTargetWidth() - (constraintLayout.getWidth() * targetWidth)) / 2.0f);
                    constraintLayout.setTranslationY((this.this$0.previewViewModel.getTargetHeight() - (targetWidth * constraintLayout.getHeight())) / 2.0f);
                    KeyguardPreviewRenderer keyguardPreviewRenderer = this.this$0;
                    if (!keyguardPreviewRenderer.isDestroyed) {
                        SurfaceControlViewHost surfaceControlViewHost = keyguardPreviewRenderer.host;
                        (surfaceControlViewHost != null ? surfaceControlViewHost : null).setView(constraintLayout, constraintLayout.getMeasuredWidth(), constraintLayout.getMeasuredHeight());
                        break;
                    }
                    break;
                case 1:
                    View view = this.this$0.smallDateView;
                    if (view != null) {
                        view.setVisibility(8);
                    }
                    View view2 = this.this$0.largeDateView;
                    if (view2 != null) {
                        view2.setVisibility(0);
                        break;
                    }
                    break;
                case 2:
                    View view3 = this.this$0.smallDateView;
                    if (view3 != null) {
                        view3.setVisibility(0);
                    }
                    View view4 = this.this$0.largeDateView;
                    if (view4 != null) {
                        view4.setVisibility(8);
                        break;
                    }
                    break;
                case 3:
                    View view5 = this.this$0.smallDateView;
                    if (view5 != null) {
                        view5.setVisibility(0);
                    }
                    View view6 = this.this$0.largeDateView;
                    if (view6 != null) {
                        view6.setVisibility(8);
                        break;
                    }
                    break;
                default:
                    View view7 = this.this$0.smartSpaceView;
                    if (view7 != null) {
                        view7.setVisibility(8);
                        break;
                    }
                    break;
            }
        }
    }

    public static Unit $r8$lambda$8qaTDmP5_Lv0r08n3BnsCiT4EoM(KeyguardPreviewRenderer keyguardPreviewRenderer, int i) throws Resources.NotFoundException {
        keyguardPreviewRenderer.indicationController.showTransientIndication(i);
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$HWjWu4mHN_UXxlIFxsH8HoSFaJY(KeyguardPreviewRenderer keyguardPreviewRenderer, int i) throws Resources.NotFoundException {
        keyguardPreviewRenderer.indicationController.showTransientIndication(i);
        return Unit.INSTANCE;
    }

    public KeyguardPreviewRenderer(Context context, CoroutineDispatcher coroutineDispatcher, Handler handler, CoroutineDispatcher coroutineDispatcher2, KeyguardPreviewViewModel keyguardPreviewViewModel, KeyguardPreviewClockViewModel keyguardPreviewClockViewModel, KeyguardPreviewSmartspaceViewModel keyguardPreviewSmartspaceViewModel, KeyguardQuickAffordancesCombinedViewModel keyguardQuickAffordancesCombinedViewModel, DisplayManager displayManager, WindowManager windowManager, ClockEventController clockEventController, BroadcastDispatcher broadcastDispatcher, LockscreenSmartspaceController lockscreenSmartspaceController, UdfpsOverlayInteractor udfpsOverlayInteractor, KeyguardIndicationController keyguardIndicationController, SecureSettings secureSettings, DefaultShortcutsSection defaultShortcutsSection, KeyguardQuickAffordanceViewBinder keyguardQuickAffordanceViewBinder, WallpaperFocalAreaInteractor wallpaperFocalAreaInteractor) {
        this.context = context;
        this.mainDispatcher = coroutineDispatcher;
        this.mainHandler = handler;
        this.backgroundDispatcher = coroutineDispatcher2;
        this.previewViewModel = keyguardPreviewViewModel;
        this.clockViewModel = keyguardPreviewClockViewModel;
        this.smartspaceViewModel = keyguardPreviewSmartspaceViewModel;
        this.quickAffordancesCombinedViewModel = keyguardQuickAffordancesCombinedViewModel;
        this.windowManager = windowManager;
        this.clockController = clockEventController;
        this.broadcastDispatcher = broadcastDispatcher;
        this.lockscreenSmartspaceController = lockscreenSmartspaceController;
        this.udfpsOverlayInteractor = udfpsOverlayInteractor;
        this.indicationController = keyguardIndicationController;
        this.secureSettings = secureSettings;
        this.defaultShortcutsSection = defaultShortcutsSection;
        this.keyguardQuickAffordanceViewBinder = keyguardQuickAffordanceViewBinder;
        this.wallpaperFocalAreaInteractor = wallpaperFocalAreaInteractor;
        DisposableHandles disposableHandles = new DisposableHandles();
        this.disposables = disposableHandles;
        this.shortcutsBindings = new LinkedHashSet();
        clockEventController.setPreview(true);
        clockEventController.registerListeners();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        disposableHandles.plusAssign(anonymousClass1);
        clockEventController.setFallbackWeatherData(WeatherData.Companion.getPlaceholderWeatherData());
        String string = keyguardPreviewViewModel.getRequest().getString("initially_selected_slot_id");
        keyguardQuickAffordancesCombinedViewModel.enablePreviewMode(string == null ? "bottom_start" : string, keyguardPreviewViewModel.getShouldHighlightSelectedAffordance());
        CoroutineTracingKt.runBlockingTraced$default(coroutineDispatcher, new AnonymousClass3(displayManager, null), 1);
    }

    public static final void access$provideSurfaceControlViewHost(KeyguardPreviewRenderer keyguardPreviewRenderer, DisplayManager displayManager) {
        Context context = keyguardPreviewRenderer.context;
        Display display = displayManager.getDisplay(0);
        IBinder hostToken = keyguardPreviewRenderer.previewViewModel.getHostToken();
        keyguardPreviewRenderer.host = new SurfaceControlViewHost(context, display, hostToken != null ? new InputTransferToken(hostToken) : null, TAG);
        DisposableHandles disposableHandles = keyguardPreviewRenderer.disposables;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(1);
        anonymousClass1.this$0 = keyguardPreviewRenderer;
        VarHandle.storeStoreFence();
        disposableHandles.plusAssign(anonymousClass1);
    }

    public static final void access$setupKeyguardRootView(KeyguardPreviewRenderer keyguardPreviewRenderer, Context context, ConstraintLayout constraintLayout) {
        KeyguardRootView keyguardRootView = new KeyguardRootView(context, null);
        constraintLayout.addView(keyguardRootView, new FrameLayout.LayoutParams(-1, -1));
        Rect sensorBounds = ((UdfpsOverlayParams) keyguardPreviewRenderer.udfpsOverlayInteractor.getUdfpsOverlayParams().getValue()).getSensorBounds();
        if (!Intrinsics.areEqual(sensorBounds, new Rect())) {
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.udfps_keyguard_preview, (ViewGroup) keyguardRootView, false);
            int lockViewId = KeyguardPreviewClockViewBinder.INSTANCE.getLockViewId();
            viewInflate.setId(lockViewId);
            keyguardRootView.addView(viewInflate);
            ConstraintSet constraintSet = new ConstraintSet();
            constraintSet.clone(keyguardRootView);
            constraintSet.constrainWidth(lockViewId, sensorBounds.width());
            constraintSet.constrainHeight(lockViewId, sensorBounds.height());
            constraintSet.connect(lockViewId, 3, 0, 3, sensorBounds.top);
            constraintSet.connect(lockViewId, 6, 0, 6, sensorBounds.left);
            constraintSet.applyTo(keyguardRootView);
        }
        keyguardPreviewRenderer.setupShortcuts(keyguardRootView);
    }

    private final void setupShortcuts(ConstraintLayout constraintLayout) {
        Float fValueOf = Float.valueOf(1.0f);
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.clone(constraintLayout);
        this.defaultShortcutsSection.addViews(constraintLayout);
        this.defaultShortcutsSection.applyConstraints(constraintSet);
        constraintSet.applyTo(constraintLayout);
        LaunchableImageView launchableImageView = (LaunchableImageView) constraintLayout.findViewById(R.id.start_button);
        if (launchableImageView != null) {
            Set<KeyguardQuickAffordanceViewBinder.Binding> set = this.shortcutsBindings;
            KeyguardQuickAffordanceViewBinder keyguardQuickAffordanceViewBinder = this.keyguardQuickAffordanceViewBinder;
            Flow startButton = this.quickAffordancesCombinedViewModel.getStartButton();
            Flow flowFlowOf = FlowKt.flowOf(fValueOf);
            KeyguardPreviewRenderer$$ExternalSyntheticLambda0 keyguardPreviewRenderer$$ExternalSyntheticLambda0 = new KeyguardPreviewRenderer$$ExternalSyntheticLambda0(0);
            keyguardPreviewRenderer$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            set.add(keyguardQuickAffordanceViewBinder.bind(launchableImageView, startButton, flowFlowOf, keyguardPreviewRenderer$$ExternalSyntheticLambda0));
        }
        LaunchableImageView launchableImageView2 = (LaunchableImageView) constraintLayout.findViewById(R.id.end_button);
        if (launchableImageView2 != null) {
            Set<KeyguardQuickAffordanceViewBinder.Binding> set2 = this.shortcutsBindings;
            KeyguardQuickAffordanceViewBinder keyguardQuickAffordanceViewBinder2 = this.keyguardQuickAffordanceViewBinder;
            Flow endButton = this.quickAffordancesCombinedViewModel.getEndButton();
            Flow flowFlowOf2 = FlowKt.flowOf(fValueOf);
            KeyguardPreviewRenderer$$ExternalSyntheticLambda0 keyguardPreviewRenderer$$ExternalSyntheticLambda02 = new KeyguardPreviewRenderer$$ExternalSyntheticLambda0(1);
            keyguardPreviewRenderer$$ExternalSyntheticLambda02.f$0 = this;
            VarHandle.storeStoreFence();
            set2.add(keyguardQuickAffordanceViewBinder2.bind(launchableImageView2, endButton, flowFlowOf2, keyguardPreviewRenderer$$ExternalSyntheticLambda02));
        }
    }

    public final void destroy() {
        this.isDestroyed = true;
        this.lockscreenSmartspaceController.disconnect();
        this.disposables.dispose();
        Iterator<T> it = this.shortcutsBindings.iterator();
        while (it.hasNext()) {
            ((KeyguardQuickAffordanceViewBinder.AnonymousClass1) ((KeyguardQuickAffordanceViewBinder.Binding) it.next())).destroy();
        }
    }

    public final SurfaceControlViewHost.SurfacePackage getSurfacePackage() {
        SurfaceControlViewHost.SurfacePackage surfacePackage = this._surfacePackage;
        if (surfacePackage != null) {
            return surfacePackage;
        }
        SurfaceControlViewHost surfaceControlViewHost = this.host;
        if (surfaceControlViewHost == null) {
            surfaceControlViewHost = null;
        }
        SurfaceControlViewHost.SurfacePackage surfacePackage2 = surfaceControlViewHost.getSurfacePackage();
        if (surfacePackage2 != null) {
            this._surfacePackage = surfacePackage2;
            return surfacePackage2;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("Required value was null.");
        return null;
    }

    public final void hideSmartspace(boolean z) {
        Handler handler = this.mainHandler;
        RunnableC14161 runnableC14161 = new RunnableC14161();
        runnableC14161.this$0 = this;
        runnableC14161.$hide = z;
        VarHandle.storeStoreFence();
        handler.post(runnableC14161);
    }

    public final void onClockSizeSelected(ClockSizeSetting clockSizeSetting) {
        int iOrdinal = clockSizeSetting.ordinal();
        int i = 1;
        if (iOrdinal == 0) {
            boolean zShouldSmallDateWeatherBeBelowLargeClock = this.clockViewModel.shouldSmallDateWeatherBeBelowLargeClock();
            View view = this.largeDateView;
            if (zShouldSmallDateWeatherBeBelowLargeClock) {
                if (view != null) {
                    RunnableC14171 runnableC14171 = new RunnableC14171(i);
                    runnableC14171.this$0 = this;
                    VarHandle.storeStoreFence();
                    view.post(runnableC14171);
                }
            } else if (view != null) {
                RunnableC14171 runnableC141712 = new RunnableC14171(2);
                runnableC141712.this$0 = this;
                VarHandle.storeStoreFence();
                view.post(runnableC141712);
            }
        } else {
            if (iOrdinal != 1) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return;
            }
            View view2 = this.largeDateView;
            if (view2 != null) {
                RunnableC14171 runnableC141713 = new RunnableC14171(3);
                runnableC141713.this$0 = this;
                VarHandle.storeStoreFence();
                view2.post(runnableC141713);
            }
        }
        View view3 = this.smartSpaceView;
        if (view3 != null) {
            RunnableC14171 runnableC141714 = new RunnableC14171(4);
            runnableC141714.this$0 = this;
            VarHandle.storeStoreFence();
            view3.post(runnableC141714);
        }
    }

    public final void onDefaultPreview() {
        this.quickAffordancesCombinedViewModel.onClearPreviewQuickAffordances();
        this.quickAffordancesCombinedViewModel.enablePreviewMode(null, false);
    }

    public final void onPreviewQuickAffordanceSelected(String str, String str2) {
        this.quickAffordancesCombinedViewModel.onPreviewQuickAffordanceSelected(str, str2);
    }

    public final void onSlotSelected(String str) {
        this.quickAffordancesCombinedViewModel.onPreviewSlotSelected(str);
    }

    public final void onStartCustomizingQuickAffordances(String str) {
        this.quickAffordancesCombinedViewModel.enablePreviewMode(str, true);
    }

    public final void render() {
        Handler handler = this.mainHandler;
        RunnableC14171 runnableC14171 = new RunnableC14171(0);
        runnableC14171.this$0 = this;
        VarHandle.storeStoreFence();
        handler.post(runnableC14171);
    }
}
