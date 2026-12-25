package com.android.systemui.inputdevice.tutorial.ui.view;

import androidx.activity.ComponentActivity;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.lifecycle.ViewModelLazy;
import com.android.systemui.inputdevice.tutorial.InputDeviceTutorialLogger;
import com.android.systemui.inputdevice.tutorial.KeyboardTouchpadTutorialMetricsLogger;
import com.android.systemui.inputdevice.tutorial.TouchpadTutorialScreensProvider;
import com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor;
import com.android.systemui.inputdevice.tutorial.ui.viewmodel.KeyboardTouchpadTutorialViewModel;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Reflection;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyboardTouchpadTutorialActivity extends ComponentActivity {
    public static final Companion Companion = new Companion();
    public static final String INTENT_TUTORIAL_ENTRY_POINT_CONTEXTUAL_EDU = "contextual_edu";
    public static final String INTENT_TUTORIAL_ENTRY_POINT_KEY = "entry_point";
    public static final String INTENT_TUTORIAL_ENTRY_POINT_SCHEDULER = "scheduler";
    public static final String INTENT_TUTORIAL_SCOPE_ALL = "all";
    public static final String INTENT_TUTORIAL_SCOPE_KEY = "tutorial_scope";
    public static final String INTENT_TUTORIAL_SCOPE_KEYBOARD = "keyboard";
    public static final String INTENT_TUTORIAL_SCOPE_TOUCHPAD = "touchpad";
    public static final String INTENT_TUTORIAL_SCOPE_TOUCHPAD_BACK = "touchpad_back";
    public static final String INTENT_TUTORIAL_SCOPE_TOUCHPAD_HOME = "touchpad_home";
    private final InputDeviceTutorialLogger logger;
    private final KeyboardTouchpadTutorialMetricsLogger metricsLogger;
    private final TutorialSchedulerInteractor schedulerInteractor;
    private final Optional<TouchpadTutorialScreensProvider> touchpadTutorialScreensProvider;
    private final KeyboardTouchpadTutorialViewModel.Factory.ViewModelFactoryAssistedProvider viewModelFactoryAssistedProvider;
    private final Lazy vm$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.inputdevice.tutorial.ui.view.KeyboardTouchpadTutorialActivity$onCreate$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.inputdevice.tutorial.ui.view.KeyboardTouchpadTutorialActivity$onCreate$1$1, reason: invalid class name and collision with other inner class name */
        public final class C01961 implements FlowCollector {
            public /* synthetic */ KeyboardTouchpadTutorialActivity this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                KeyboardTouchpadTutorialActivity keyboardTouchpadTutorialActivity = this.this$0;
                if (zBooleanValue) {
                    keyboardTouchpadTutorialActivity.logger.logCloseTutorial(InputDeviceTutorialLogger.TutorialContext.KEYBOARD_TOUCHPAD_TUTORIAL);
                    keyboardTouchpadTutorialActivity.finish();
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyboardTouchpadTutorialActivity.this.new AnonymousClass1(continuation);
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
                StateFlow closeActivity = KeyboardTouchpadTutorialActivity.this.getVm().getCloseActivity();
                KeyboardTouchpadTutorialActivity keyboardTouchpadTutorialActivity = KeyboardTouchpadTutorialActivity.this;
                C01961 c01961 = new C01961();
                c01961.this$0 = keyboardTouchpadTutorialActivity;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (closeActivity.collect(c01961, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            Regex$$ExternalSyntheticBUOutline0.m$1();
            return null;
        }
    }

    public static Unit $r8$lambda$ysRVQlqP79W_TPQ9fYT2ZEleQtQ(KeyboardTouchpadTutorialActivity keyboardTouchpadTutorialActivity, boolean z, boolean z2, Composer composer, int i) {
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-93451470, i, -1, "com.android.systemui.inputdevice.tutorial.ui.view.KeyboardTouchpadTutorialActivity.onCreate.<anonymous>.<anonymous> (KeyboardTouchpadTutorialActivity.kt:103)");
            }
            KeyboardTouchpadTutorialActivityKt.KeyboardTouchpadTutorialContainer(keyboardTouchpadTutorialActivity.getVm(), keyboardTouchpadTutorialActivity.touchpadTutorialScreensProvider, z, z2, composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    public KeyboardTouchpadTutorialActivity(KeyboardTouchpadTutorialViewModel.Factory.ViewModelFactoryAssistedProvider viewModelFactoryAssistedProvider, Optional<TouchpadTutorialScreensProvider> optional, TutorialSchedulerInteractor tutorialSchedulerInteractor, InputDeviceTutorialLogger inputDeviceTutorialLogger, KeyboardTouchpadTutorialMetricsLogger keyboardTouchpadTutorialMetricsLogger) {
        this.viewModelFactoryAssistedProvider = viewModelFactoryAssistedProvider;
        this.touchpadTutorialScreensProvider = optional;
        this.schedulerInteractor = tutorialSchedulerInteractor;
        this.logger = inputDeviceTutorialLogger;
        this.metricsLogger = keyboardTouchpadTutorialMetricsLogger;
        KeyboardTouchpadTutorialActivity$$ExternalSyntheticLambda0 keyboardTouchpadTutorialActivity$$ExternalSyntheticLambda0 = new KeyboardTouchpadTutorialActivity$$ExternalSyntheticLambda0();
        keyboardTouchpadTutorialActivity$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        ClassReference orCreateKotlinClass = Reflection.getOrCreateKotlinClass(KeyboardTouchpadTutorialViewModel.class);
        KeyboardTouchpadTutorialActivity$special$$inlined$viewModels$default$2 keyboardTouchpadTutorialActivity$special$$inlined$viewModels$default$2 = new KeyboardTouchpadTutorialActivity$special$$inlined$viewModels$default$2(0);
        keyboardTouchpadTutorialActivity$special$$inlined$viewModels$default$2.$this_viewModels = this;
        VarHandle.storeStoreFence();
        KeyboardTouchpadTutorialActivity$special$$inlined$viewModels$default$2 keyboardTouchpadTutorialActivity$special$$inlined$viewModels$default$22 = new KeyboardTouchpadTutorialActivity$special$$inlined$viewModels$default$2(1);
        keyboardTouchpadTutorialActivity$special$$inlined$viewModels$default$22.$this_viewModels = this;
        VarHandle.storeStoreFence();
        this.vm$delegate = new ViewModelLazy(orCreateKotlinClass, keyboardTouchpadTutorialActivity$special$$inlined$viewModels$default$2, keyboardTouchpadTutorialActivity$$ExternalSyntheticLambda0, keyboardTouchpadTutorialActivity$special$$inlined$viewModels$default$22);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final KeyboardTouchpadTutorialViewModel getVm() {
        return (KeyboardTouchpadTutorialViewModel) this.vm$delegate.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00ca  */
    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onCreate(android.os.Bundle r11) {
        /*
            r10 = this;
            super.onCreate(r11)
            r0 = 3
            r1 = 0
            androidx.activity.EdgeToEdge.enable$default(r10, r1, r0)
            android.view.Window r0 = r10.getWindow()
            r2 = 536870912(0x20000000, float:1.0842022E-19)
            r0.addPrivateFlags(r2)
            android.view.Window r0 = r10.getWindow()
            r2 = 8388608(0x800000, float:1.1754944E-38)
            r0.addPrivateFlags(r2)
            androidx.lifecycle.Lifecycle r0 = r10.getLifecycle()
            com.android.systemui.inputdevice.tutorial.ui.viewmodel.KeyboardTouchpadTutorialViewModel r2 = r10.getVm()
            r0.addObserver(r2)
            androidx.lifecycle.LifecycleCoroutineScope r3 = androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(r10)
            com.android.systemui.inputdevice.tutorial.ui.view.KeyboardTouchpadTutorialActivity$onCreate$1 r7 = new com.android.systemui.inputdevice.tutorial.ui.view.KeyboardTouchpadTutorialActivity$onCreate$1
            r7.<init>(r1)
            r8 = 7
            r4 = 0
            r5 = 0
            r6 = 0
            com.android.app.tracing.coroutines.CoroutineTracingKt.launchTraced$default(r3, r4, r5, r6, r7, r8)
            android.content.Intent r0 = r10.getIntent()
            java.lang.String r2 = "entry_point"
            java.lang.String r0 = r0.getStringExtra(r2)
            java.lang.String r2 = "scheduler"
            r3 = 1
            if (r0 != 0) goto L47
            r4 = r3
            goto L4b
        L47:
            boolean r4 = r0.equals(r2)
        L4b:
            android.content.Intent r5 = r10.getIntent()
            java.lang.String r6 = "tutorial_scope"
            java.lang.String r5 = r5.getStringExtra(r6)
            java.lang.String r7 = "all"
            boolean r5 = r7.equals(r5)
            com.android.systemui.inputdevice.tutorial.ui.view.KeyboardTouchpadTutorialActivity$$ExternalSyntheticLambda1 r8 = new com.android.systemui.inputdevice.tutorial.ui.view.KeyboardTouchpadTutorialActivity$$ExternalSyntheticLambda1
            r9 = 0
            r8.<init>(r9)
            r8.f$0 = r10
            r8.f$1 = r4
            r8.f$2 = r5
            java.lang.invoke.VarHandle.storeStoreFence()
            r4 = 1102336700(0x41b452bc, float:22.540398)
            androidx.compose.runtime.internal.ComposableLambda r3 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(r4, r3, r8)
            androidx.activity.compose.ComponentActivityKt.setContent(r10, r1, r3)
            if (r11 != 0) goto Ld1
            com.android.systemui.inputdevice.tutorial.InputDeviceTutorialLogger r11 = r10.logger
            com.android.systemui.inputdevice.tutorial.InputDeviceTutorialLogger$TutorialContext r1 = com.android.systemui.inputdevice.tutorial.InputDeviceTutorialLogger.TutorialContext.KEYBOARD_TOUCHPAD_TUTORIAL
            r11.logOpenTutorial(r1)
            android.content.Intent r11 = r10.getIntent()
            java.lang.String r11 = r11.getStringExtra(r6)
            com.android.systemui.inputdevice.tutorial.KeyboardTouchpadTutorialMetricsLogger r1 = r10.metricsLogger
            r1.logPeripheralTutorialLaunched(r0, r11)
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Ld1
            if (r11 == 0) goto Lca
            int r0 = r11.hashCode()
            r1 = -819522316(0xffffffffcf2714f4, float:-2.8031683E9)
            if (r0 == r1) goto Lbd
            r1 = 96673(0x179a1, float:1.35468E-40)
            if (r0 == r1) goto Lb3
            r1 = 503739367(0x1e0673e7, float:7.117869E-21)
            if (r0 == r1) goto La7
            goto Lca
        La7:
            java.lang.String r0 = "keyboard"
            boolean r11 = r11.equals(r0)
            if (r11 != 0) goto Lb0
            goto Lca
        Lb0:
            com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor$TutorialType r11 = com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor.TutorialType.KEYBOARD
            goto Lcc
        Lb3:
            boolean r11 = r11.equals(r7)
            if (r11 != 0) goto Lba
            goto Lca
        Lba:
            com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor$TutorialType r11 = com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor.TutorialType.BOTH
            goto Lcc
        Lbd:
            java.lang.String r0 = "touchpad"
            boolean r11 = r11.equals(r0)
            if (r11 != 0) goto Lc7
            goto Lca
        Lc7:
            com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor$TutorialType r11 = com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor.TutorialType.TOUCHPAD
            goto Lcc
        Lca:
            com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor$TutorialType r11 = com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor.TutorialType.NONE
        Lcc:
            com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor r10 = r10.schedulerInteractor
            r10.updateLaunchInfo(r11)
        Ld1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.inputdevice.tutorial.ui.view.KeyboardTouchpadTutorialActivity.onCreate(android.os.Bundle):void");
    }
}
