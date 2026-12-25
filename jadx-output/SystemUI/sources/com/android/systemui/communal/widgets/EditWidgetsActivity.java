package com.android.systemui.communal.widgets;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentName;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.UserHandle;
import android.util.Log;
import android.view.IWindowManager;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import androidx.activity.ComponentActivity;
import androidx.activity.compose.ComponentActivityKt;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.input.internal.RecordingInputConnection$$ExternalSyntheticOutline0;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.lifecycle.LifecycleOwnerKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.communal.shared.log.CommunalUiEvent;
import com.android.systemui.communal.shared.model.EditModeState;
import com.android.systemui.communal.ui.compose.CommunalHubKt;
import com.android.systemui.communal.ui.view.layout.sections.CommunalAppWidgetSection;
import com.android.systemui.communal.ui.viewmodel.CommunalEditModeViewModel;
import com.android.systemui.communal.util.WidgetPickerIntentUtils;
import com.android.systemui.communal.widgets.WidgetConfigurationController;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.Logger;
import com.android.systemui.settings.UserTracker;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.KFunction;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredImpl;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class EditWidgetsActivity extends ComponentActivity {
    public static final Companion Companion = new Companion();
    private static final String EXTRA_IS_PENDING_WIDGET_DRAG = "is_pending_widget_drag";
    public static final String EXTRA_OPEN_WIDGET_PICKER_ON_START = "open_widget_picker_on_start";
    private static final String TAG = "EditWidgetsActivity";
    private final ActivityController activityController;
    private final CoroutineScope applicationScope;
    private final CommunalEditModeViewModel communalViewModel;
    private final KeyguardInteractor keyguardInteractor;
    private final CompletableDeferred lockscreenReadyDeferred;
    private final Logger logger;
    private final CompletableDeferred readyDeferred;
    public boolean shouldOpenWidgetPickerOnStart;
    private final UiEventLogger uiEventLogger;
    private final UserTracker userTracker;
    private final Lazy widgetConfigurator$delegate;
    private final WidgetConfigurationController.Factory widgetConfiguratorFactory;
    private final CommunalAppWidgetSection widgetSection;
    private IWindowManager windowManagerService;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public interface ActivityController {
        default void setActivityFullyVisible(boolean z) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class ActivityControllerImpl implements ActivityController {
        public static final Companion Companion = new Companion();
        private static final String STATE_EXTRA_IS_WAITING_FOR_RESULT = "extra_is_waiting_for_result";
        public boolean activityFullyVisible;
        public boolean waitingForResult;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.communal.widgets.EditWidgetsActivity$ActivityControllerImpl$1, reason: invalid class name */
        public final class AnonymousClass1 implements Application.ActivityLifecycleCallbacks {
            public /* synthetic */ ActivityControllerImpl this$0;

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityCreated(Activity activity, Bundle bundle) {
                this.this$0.waitingForResult = bundle != null ? bundle.getBoolean(ActivityControllerImpl.STATE_EXTRA_IS_WAITING_FOR_RESULT) : false;
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityDestroyed(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityPaused(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityResumed(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                bundle.putBoolean(ActivityControllerImpl.STATE_EXTRA_IS_WAITING_FOR_RESULT, this.this$0.waitingForResult);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStarted(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStopped(Activity activity) {
                ActivityControllerImpl activityControllerImpl = this.this$0;
                if (activityControllerImpl.waitingForResult || !activityControllerImpl.activityFullyVisible || activity.isChangingConfigurations()) {
                    return;
                }
                activity.finish();
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
        }

        public ActivityControllerImpl(Activity activity) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            activity.registerActivityLifecycleCallbacks(anonymousClass1);
        }

        @Override // com.android.systemui.communal.widgets.EditWidgetsActivity.ActivityController
        public void setActivityFullyVisible(boolean z) {
            this.activityFullyVisible = z;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.widgets.EditWidgetsActivity$onCreate$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return EditWidgetsActivity.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Duration.Companion companion = Duration.Companion;
                long duration = DurationKt.toDuration(300, DurationUnit.MILLISECONDS);
                this.label = 1;
                if (DelayKt.m11125delayVtjQ1oo(duration, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            CompletableDeferred completableDeferred = EditWidgetsActivity.this.lockscreenReadyDeferred;
            Unit unit = Unit.INSTANCE;
            ((CompletableDeferredImpl) completableDeferred).makeCompleting$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(unit);
            return unit;
        }
    }

    public static Unit $r8$lambda$xAnaoiCVzAS9WvB3_191nhqagNM(EditWidgetsActivity editWidgetsActivity, Composer composer, int i) {
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-700058190, i, -1, "com.android.systemui.communal.widgets.EditWidgetsActivity.onCreate.<anonymous>.<anonymous> (EditWidgetsActivity.kt:208)");
            }
            Modifier modifierM138backgroundbw27NRU = BackgroundKt.m138backgroundbw27NRU(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, null), MaterialTheme.INSTANCE.getColorScheme(composer, 0).m1196getSurfaceDim0d7_KjU(), RectangleShapeKt.getRectangleShape());
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM138backgroundbw27NRU);
            ComposeUiNode.Companion companion = ComposeUiNode.Companion;
            Function0 constructor = companion.getConstructor();
            if (composer.getApplier() == null) {
                ComposablesKt.invalidApplier();
                throw null;
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer composerM2598constructorimpl = Updater.m2598constructorimpl(composer);
            ChangeSize$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            CommunalEditModeViewModel communalEditModeViewModel = editWidgetsActivity.communalViewModel;
            boolean zChangedInstance = composer.changedInstance(editWidgetsActivity);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
                EditWidgetsActivity$onCreate$2$1$1$1$1 editWidgetsActivity$onCreate$2$1$1$1$1 = new EditWidgetsActivity$onCreate$2$1$1$1$1(0, editWidgetsActivity, EditWidgetsActivity.class, "onOpenWidgetPicker", "onOpenWidgetPicker()V", 0);
                composer.updateRememberedValue(editWidgetsActivity$onCreate$2$1$1$1$1);
                objRememberedValue = editWidgetsActivity$onCreate$2$1$1$1$1;
            }
            KFunction kFunction = (KFunction) objRememberedValue;
            WidgetConfigurationController widgetConfigurator = editWidgetsActivity.getWidgetConfigurator();
            boolean zChangedInstance2 = composer.changedInstance(editWidgetsActivity);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.Companion.getEmpty()) {
                EditWidgetsActivity$onCreate$2$1$1$2$1 editWidgetsActivity$onCreate$2$1$1$2$1 = new EditWidgetsActivity$onCreate$2$1$1$2$1(0, editWidgetsActivity, EditWidgetsActivity.class, "onEditDone", "onEditDone()V", 0);
                composer.updateRememberedValue(editWidgetsActivity$onCreate$2$1$1$2$1);
                objRememberedValue2 = editWidgetsActivity$onCreate$2$1$1$2$1;
            }
            CommunalHubKt.CommunalHub(null, communalEditModeViewModel, editWidgetsActivity.widgetSection, null, null, widgetConfigurator, (Function0) kFunction, (Function0) ((KFunction) objRememberedValue2), null, composer, 0, 281);
            composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    public EditWidgetsActivity(CoroutineScope coroutineScope, CommunalEditModeViewModel communalEditModeViewModel, KeyguardInteractor keyguardInteractor, IWindowManager iWindowManager, UiEventLogger uiEventLogger, WidgetConfigurationController.Factory factory, CommunalAppWidgetSection communalAppWidgetSection, UserTracker userTracker, LogBuffer logBuffer) {
        this.applicationScope = coroutineScope;
        this.communalViewModel = communalEditModeViewModel;
        this.keyguardInteractor = keyguardInteractor;
        this.windowManagerService = iWindowManager;
        this.uiEventLogger = uiEventLogger;
        this.widgetConfiguratorFactory = factory;
        this.widgetSection = communalAppWidgetSection;
        this.userTracker = userTracker;
        this.logger = new Logger(logBuffer, TAG);
        EditWidgetsActivity$$ExternalSyntheticLambda0 editWidgetsActivity$$ExternalSyntheticLambda0 = new EditWidgetsActivity$$ExternalSyntheticLambda0();
        editWidgetsActivity$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.widgetConfigurator$delegate = LazyKt__LazyJVMKt.lazy(editWidgetsActivity$$ExternalSyntheticLambda0);
        this.activityController = new ActivityControllerImpl(this);
        this.readyDeferred = CompletableDeferredKt.CompletableDeferred((Job) null);
        this.lockscreenReadyDeferred = CompletableDeferredKt.CompletableDeferred((Job) null);
    }

    public static final void access$lockNow(EditWidgetsActivity editWidgetsActivity) {
        editWidgetsActivity.getClass();
        try {
            IWindowManager iWindowManager = editWidgetsActivity.windowManagerService;
            if (iWindowManager == null) {
                throw new IllegalStateException("Required value was null.");
            }
            iWindowManager.lockNow((Bundle) null);
        } catch (RemoteException unused) {
            Log.e(TAG, "Couldn't lock the device as WindowManager is dead.");
        }
    }

    private final WidgetConfigurationController getWidgetConfigurator() {
        return (WidgetConfigurationController) this.widgetConfigurator$delegate.getValue();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        ((ActivityControllerImpl) this.activityController).waitingForResult = false;
        super.onActivityResult(i, i2, intent);
        if (i == 100) {
            getWidgetConfigurator().setConfigurationResult(i2);
            return;
        }
        if (i != 200) {
            return;
        }
        if (i2 != -1) {
            RecordingInputConnection$$ExternalSyntheticOutline0.m(i2, "Failed to receive result from widget picker, code=", TAG);
            return;
        }
        this.uiEventLogger.log(CommunalUiEvent.COMMUNAL_HUB_WIDGET_PICKER_SHOWN);
        if (intent == null) {
            Log.w(TAG, "No data in result.");
            return;
        }
        if (intent.getBooleanExtra(EXTRA_IS_PENDING_WIDGET_DRAG, false)) {
            return;
        }
        WidgetPickerIntentUtils.WidgetExtra widgetExtraFromIntent = WidgetPickerIntentUtils.INSTANCE.getWidgetExtraFromIntent(intent);
        ComponentName componentNameComponent1 = widgetExtraFromIntent.component1();
        UserHandle userHandleComponent2 = widgetExtraFromIntent.component2();
        if (componentNameComponent1 == null || userHandleComponent2 == null) {
            Log.w(TAG, "No AppWidgetProviderInfo found in result.");
        } else {
            this.communalViewModel.onAddWidget(componentNameComponent1, userHandleComponent2, null, getWidgetConfigurator());
        }
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    @SuppressLint({"SourceLockedOrientationActivity"})
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!this.communalViewModel.isScreenRotationAllowed()) {
            setRequestedOrientation(1);
        }
        this.communalViewModel.setEditModeState(EditModeState.CREATED);
        CoroutineTracingKt.launchTraced$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, null, new AnonymousClass1(null), 7);
        CoroutineTracingKt.launchTraced$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, null, new EditWidgetsActivity$listenForTransitionAndChangeScene$1(this, null), 7);
        int i = 0;
        this.activityController.setActivityFullyVisible(false);
        this.communalViewModel.setEditModeOpen(true);
        WindowInsetsController windowInsetsController = getWindow().getDecorView().getWindowInsetsController();
        if (windowInsetsController != null) {
            windowInsetsController.hide(WindowInsets.Type.systemBars());
        }
        getWindow().setDecorFitsSystemWindows(false);
        this.shouldOpenWidgetPickerOnStart = getIntent().getBooleanExtra(EXTRA_OPEN_WIDGET_PICKER_ON_START, false);
        EditWidgetsActivity$$ExternalSyntheticLambda1 editWidgetsActivity$$ExternalSyntheticLambda1 = new EditWidgetsActivity$$ExternalSyntheticLambda1(i);
        editWidgetsActivity$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        ComponentActivityKt.setContent(this, null, ComposableLambdaKt.composableLambdaInstance(-664677188, true, editWidgetsActivity$$ExternalSyntheticLambda1));
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        this.communalViewModel.getCommunalSceneInteractor().setEditModeState(null);
        if (isChangingConfigurations()) {
            return;
        }
        this.communalViewModel.setEditModeOpen(false);
    }

    @Override // android.app.Activity
    public final void onEnterAnimationComplete() {
        super.onEnterAnimationComplete();
        ((CompletableDeferredImpl) this.readyDeferred).makeCompleting$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(Unit.INSTANCE);
    }

    @Override // android.app.Activity
    public final void onStart() {
        super.onStart();
        this.communalViewModel.setEditActivityShowing(true);
        Logger.i$default(this.logger, "Starting the communal widget editor activity", null, 2, null);
        this.uiEventLogger.log(CommunalUiEvent.COMMUNAL_HUB_EDIT_MODE_SHOWN);
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        this.communalViewModel.setEditActivityShowing(false);
        Logger.i$default(this.logger, "Stopping the communal widget editor activity", null, 2, null);
        this.uiEventLogger.log(CommunalUiEvent.COMMUNAL_HUB_EDIT_MODE_GONE);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void startActivityForResult(Intent intent, int i, Bundle bundle) {
        ((ActivityControllerImpl) this.activityController).waitingForResult = true;
        super.startActivityForResult(intent, i, bundle);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) throws IntentSender.SendIntentException {
        ((ActivityControllerImpl) this.activityController).waitingForResult = true;
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
    }

    public /* synthetic */ EditWidgetsActivity(CoroutineScope coroutineScope, CommunalEditModeViewModel communalEditModeViewModel, KeyguardInteractor keyguardInteractor, IWindowManager iWindowManager, UiEventLogger uiEventLogger, WidgetConfigurationController.Factory factory, CommunalAppWidgetSection communalAppWidgetSection, UserTracker userTracker, LogBuffer logBuffer, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(coroutineScope, communalEditModeViewModel, keyguardInteractor, (i & 8) != 0 ? null : iWindowManager, uiEventLogger, factory, communalAppWidgetSection, userTracker, logBuffer);
    }
}
