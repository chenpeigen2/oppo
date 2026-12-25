package com.android.systemui.inputdevice.tutorial.ui.viewmodel;

import androidx.lifecycle.AbstractSavedStateViewModelFactory;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.android.systemui.inputdevice.tutorial.InputDeviceTutorialLogger;
import com.android.systemui.inputdevice.tutorial.domain.interactor.ConnectionState;
import com.android.systemui.inputdevice.tutorial.domain.interactor.KeyboardTouchpadConnectionInteractor;
import com.android.systemui.touchpad.tutorial.domain.interactor.TouchpadGesturesInteractor;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.reflect.KClass;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyboardTouchpadTutorialViewModel extends ViewModel implements DefaultLifecycleObserver {
    public static final long AUTO_PROCEED_DELAY;
    public static final Companion Companion = new Companion();
    private final MutableStateFlow _closeActivity;
    private final MutableStateFlow _screen;
    private final StateFlow closeActivity;
    private ConnectionState connectionState;
    private final Optional<TouchpadGesturesInteractor> gesturesInteractor;
    public final boolean hasTouchpadTutorialScreens;
    private final KeyboardTouchpadConnectionInteractor keyboardTouchpadConnectionInteractor;
    private final InputDeviceTutorialLogger logger;
    private final Flow screen;
    private final ScreenSequence screenSequence;
    private final ArrayDeque screensBackStack;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.inputdevice.tutorial.ui.viewmodel.KeyboardTouchpadTutorialViewModel$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.inputdevice.tutorial.ui.viewmodel.KeyboardTouchpadTutorialViewModel$1$1, reason: invalid class name and collision with other inner class name */
        public final class C01971 implements FlowCollector {
            public final /* synthetic */ int $r8$classId;
            public /* synthetic */ KeyboardTouchpadTutorialViewModel this$0;

            public /* synthetic */ C01971(int i) {
                this.$r8$classId = i;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                switch (this.$r8$classId) {
                    case 0:
                        KeyboardTouchpadTutorialViewModel keyboardTouchpadTutorialViewModel = this.this$0;
                        keyboardTouchpadTutorialViewModel.logger.logNewConnectionState(keyboardTouchpadTutorialViewModel.connectionState);
                        keyboardTouchpadTutorialViewModel.connectionState = (ConnectionState) obj;
                        break;
                    case 1:
                        Pair pair = (Pair) obj;
                        Screen screen = (Screen) pair.component1();
                        Screen screen2 = (Screen) pair.component2();
                        if (screen2 != null) {
                            KeyboardTouchpadTutorialViewModel keyboardTouchpadTutorialViewModel2 = this.this$0;
                            Companion companion = KeyboardTouchpadTutorialViewModel.Companion;
                            keyboardTouchpadTutorialViewModel2.setupDeviceState(screen, screen2);
                        }
                        break;
                    default:
                        KeyboardTouchpadTutorialViewModel keyboardTouchpadTutorialViewModel3 = this.this$0;
                        keyboardTouchpadTutorialViewModel3.logger.e("Touchpad is connected but touchpad module is missing, something went wrong");
                        keyboardTouchpadTutorialViewModel3._closeActivity.setValue(Boxing.boxBoolean(true));
                        break;
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyboardTouchpadTutorialViewModel.this.new AnonymousClass1(continuation);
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
                Flow connectionState = KeyboardTouchpadTutorialViewModel.this.keyboardTouchpadConnectionInteractor.getConnectionState();
                KeyboardTouchpadTutorialViewModel keyboardTouchpadTutorialViewModel = KeyboardTouchpadTutorialViewModel.this;
                C01971 c01971 = new C01971(0);
                c01971.this$0 = keyboardTouchpadTutorialViewModel;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (connectionState.collect(c01971, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.inputdevice.tutorial.ui.viewmodel.KeyboardTouchpadTutorialViewModel$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.inputdevice.tutorial.ui.viewmodel.KeyboardTouchpadTutorialViewModel$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function3 {
            /* synthetic */ Object L$0;
            /* synthetic */ Object L$1;
            int label;

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(3, (Continuation) obj3);
                anonymousClass1.L$0 = (Pair) obj;
                anonymousClass1.L$1 = (Screen) obj2;
                return anonymousClass1.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Pair pair = (Pair) this.L$0;
                Screen screen = (Screen) this.L$1;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    return TuplesKt.to(pair.getSecond(), screen);
                }
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        }

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyboardTouchpadTutorialViewModel.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            int i2 = 1;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flowRunningFold = FlowKt.runningFold(KeyboardTouchpadTutorialViewModel.this.getScreen(), TuplesKt.to(null, null), new AnonymousClass1(3, null));
                KeyboardTouchpadTutorialViewModel keyboardTouchpadTutorialViewModel = KeyboardTouchpadTutorialViewModel.this;
                AnonymousClass1.C01971 c01971 = new AnonymousClass1.C01971(i2);
                c01971.this$0 = keyboardTouchpadTutorialViewModel;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flowRunningFold.collect(c01971, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.inputdevice.tutorial.ui.viewmodel.KeyboardTouchpadTutorialViewModel$3, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass3(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyboardTouchpadTutorialViewModel.this.new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableStateFlow mutableStateFlow = KeyboardTouchpadTutorialViewModel.this._screen;
                KeyboardTouchpadTutorialViewModel keyboardTouchpadTutorialViewModel = KeyboardTouchpadTutorialViewModel.this;
                AnonymousClass1.C01971 c01971 = new AnonymousClass1.C01971(2);
                c01971.this$0 = keyboardTouchpadTutorialViewModel;
                VarHandle.storeStoreFence();
                this.label = 1;
                KeyboardTouchpadTutorialViewModel$3$invokeSuspend$$inlined$filterNot$1$2 keyboardTouchpadTutorialViewModel$3$invokeSuspend$$inlined$filterNot$1$2 = new KeyboardTouchpadTutorialViewModel$3$invokeSuspend$$inlined$filterNot$1$2();
                keyboardTouchpadTutorialViewModel$3$invokeSuspend$$inlined$filterNot$1$2.$this_unsafeFlow = c01971;
                keyboardTouchpadTutorialViewModel$3$invokeSuspend$$inlined$filterNot$1$2.this$0 = keyboardTouchpadTutorialViewModel;
                VarHandle.storeStoreFence();
                Object objCollect = mutableStateFlow.collect(keyboardTouchpadTutorialViewModel$3$invokeSuspend$$inlined$filterNot$1$2, this);
                if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objCollect = Unit.INSTANCE;
                }
                if (objCollect == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class AllSupportedScreens implements ScreenSequence {
        public static final AllSupportedScreens INSTANCE = new AllSupportedScreens();

        @Override // com.android.systemui.inputdevice.tutorial.ui.viewmodel.KeyboardTouchpadTutorialViewModel.ScreenSequence
        public Screen nextScreen(Screen screen) {
            int iOrdinal = screen.ordinal();
            if (iOrdinal == 0) {
                return Screen.HOME_GESTURE;
            }
            if (iOrdinal == 1) {
                return Screen.ACTION_KEY;
            }
            if (iOrdinal == 2) {
                return null;
            }
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public interface ScreenSequence {
        Screen nextScreen(Screen screen);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class SingleScreenOnly implements ScreenSequence {
        public static final SingleScreenOnly INSTANCE = new SingleScreenOnly();

        @Override // com.android.systemui.inputdevice.tutorial.ui.viewmodel.KeyboardTouchpadTutorialViewModel.ScreenSequence
        public Screen nextScreen(Screen screen) {
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.inputdevice.tutorial.ui.viewmodel.KeyboardTouchpadTutorialViewModel$onAutoProceed$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C13441 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C13441(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return KeyboardTouchpadTutorialViewModel.this.onAutoProceed(this);
        }
    }

    static {
        Duration.Companion companion = Duration.Companion;
        AUTO_PROCEED_DELAY = DurationKt.toDuration(3, DurationUnit.SECONDS);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public KeyboardTouchpadTutorialViewModel(java.util.Optional<com.android.systemui.touchpad.tutorial.domain.interactor.TouchpadGesturesInteractor> r15, com.android.systemui.inputdevice.tutorial.domain.interactor.KeyboardTouchpadConnectionInteractor r16, boolean r17, com.android.systemui.inputdevice.tutorial.InputDeviceTutorialLogger r18, androidx.lifecycle.SavedStateHandle r19) {
        /*
            Method dump skipped, instructions count: 262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.inputdevice.tutorial.ui.viewmodel.KeyboardTouchpadTutorialViewModel.<init>(java.util.Optional, com.android.systemui.inputdevice.tutorial.domain.interactor.KeyboardTouchpadConnectionInteractor, boolean, com.android.systemui.inputdevice.tutorial.InputDeviceTutorialLogger, androidx.lifecycle.SavedStateHandle):void");
    }

    public final void clearDeviceStateForScreen(Screen screen) {
        int iOrdinal = screen.getRequiredHardware().ordinal();
        if (iOrdinal == 0) {
            this.gesturesInteractor.get().enableGestures();
        } else {
            if (iOrdinal == 1) {
                return;
            }
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        }
    }

    public final StateFlow getCloseActivity() {
        return this.closeActivity;
    }

    public final Flow getScreen() {
        return this.screen;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object onAutoProceed(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.android.systemui.inputdevice.tutorial.ui.viewmodel.KeyboardTouchpadTutorialViewModel.C13441
            if (r0 == 0) goto L13
            r0 = r5
            com.android.systemui.inputdevice.tutorial.ui.viewmodel.KeyboardTouchpadTutorialViewModel$onAutoProceed$1 r0 = (com.android.systemui.inputdevice.tutorial.ui.viewmodel.KeyboardTouchpadTutorialViewModel.C13441) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.inputdevice.tutorial.ui.viewmodel.KeyboardTouchpadTutorialViewModel$onAutoProceed$1 r0 = new com.android.systemui.inputdevice.tutorial.ui.viewmodel.KeyboardTouchpadTutorialViewModel$onAutoProceed$1
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L30
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r5)
            goto L3e
        L29:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            r4 = 0
            return r4
        L30:
            kotlin.ResultKt.throwOnFailure(r5)
            r0.label = r3
            long r2 = com.android.systemui.inputdevice.tutorial.ui.viewmodel.KeyboardTouchpadTutorialViewModel.AUTO_PROCEED_DELAY
            java.lang.Object r5 = kotlinx.coroutines.DelayKt.m11125delayVtjQ1oo(r2, r0)
            if (r5 != r1) goto L3e
            return r1
        L3e:
            r4.progressToNextScreen()
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.inputdevice.tutorial.ui.viewmodel.KeyboardTouchpadTutorialViewModel.onAutoProceed(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void onBack() {
        if (this.screensBackStack.getSize() <= 1) {
            this._closeActivity.setValue(Boolean.TRUE);
            return;
        }
        this.screensBackStack.removeLast();
        this.logger.logGoingBack((Screen) this.screensBackStack.last());
        this._screen.setValue(this.screensBackStack.last());
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        clearDeviceStateForScreen((Screen) this._screen.getValue());
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
        super.onCreate(lifecycleOwner);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ /* synthetic */ void onDestroy(LifecycleOwner lifecycleOwner) {
        super.onDestroy(lifecycleOwner);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ /* synthetic */ void onPause(LifecycleOwner lifecycleOwner) {
        super.onPause(lifecycleOwner);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ /* synthetic */ void onResume(LifecycleOwner lifecycleOwner) {
        super.onResume(lifecycleOwner);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onStart(LifecycleOwner lifecycleOwner) {
        setupDeviceState(null, (Screen) this._screen.getValue());
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onStop(LifecycleOwner lifecycleOwner) {
        clearDeviceStateForScreen((Screen) this._screen.getValue());
    }

    public final void progressToNextScreen() {
        boolean touchpadConnected;
        Screen screenNextScreen = this.screenSequence.nextScreen((Screen) this._screen.getValue());
        while (screenNextScreen != null) {
            int iOrdinal = screenNextScreen.getRequiredHardware().ordinal();
            if (iOrdinal == 0) {
                touchpadConnected = this.connectionState.getTouchpadConnected();
            } else {
                if (iOrdinal != 1) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return;
                }
                touchpadConnected = this.connectionState.getKeyboardConnected();
            }
            if (touchpadConnected) {
                break;
            }
            this.logger.logNextScreenMissingHardware(screenNextScreen);
            screenNextScreen = this.screenSequence.nextScreen(screenNextScreen);
        }
        InputDeviceTutorialLogger inputDeviceTutorialLogger = this.logger;
        if (screenNextScreen == null) {
            inputDeviceTutorialLogger.d("Final screen reached, closing tutorial");
            this._closeActivity.setValue(Boolean.TRUE);
        } else {
            inputDeviceTutorialLogger.logNextScreen(screenNextScreen);
            this._screen.setValue(screenNextScreen);
            this.screensBackStack.addLast(screenNextScreen);
        }
    }

    public final void setupDeviceState(Screen screen, Screen screen2) {
        this.logger.logMovingBetweenScreens(screen, screen2);
        if ((screen != null ? screen.getRequiredHardware() : null) == screen2.getRequiredHardware()) {
            return;
        }
        if (screen != null) {
            clearDeviceStateForScreen(screen);
        }
        int iOrdinal = screen2.getRequiredHardware().ordinal();
        if (iOrdinal == 0) {
            this.gesturesInteractor.get().disableGestures();
        } else {
            if (iOrdinal == 1) {
                return;
            }
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Factory extends AbstractSavedStateViewModelFactory {
        private final Optional<TouchpadGesturesInteractor> gesturesInteractor;
        public final boolean hasTouchpadTutorialScreens;
        private final KeyboardTouchpadConnectionInteractor keyboardTouchpadConnected;
        private final InputDeviceTutorialLogger logger;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public interface ViewModelFactoryAssistedProvider {
            Factory create(boolean z);
        }

        public Factory(Optional<TouchpadGesturesInteractor> optional, KeyboardTouchpadConnectionInteractor keyboardTouchpadConnectionInteractor, InputDeviceTutorialLogger inputDeviceTutorialLogger, boolean z) {
            this.gesturesInteractor = optional;
            this.keyboardTouchpadConnected = keyboardTouchpadConnectionInteractor;
            this.logger = inputDeviceTutorialLogger;
            this.hasTouchpadTutorialScreens = z;
        }

        @Override // androidx.lifecycle.AbstractSavedStateViewModelFactory
        public <T extends ViewModel> T create(String str, Class<T> cls, SavedStateHandle savedStateHandle) {
            return new KeyboardTouchpadTutorialViewModel(this.gesturesInteractor, this.keyboardTouchpadConnected, this.hasTouchpadTutorialScreens, this.logger, savedStateHandle);
        }

        @Override // androidx.lifecycle.AbstractSavedStateViewModelFactory, androidx.lifecycle.ViewModelProvider.Factory
        public /* bridge */ /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
            return super.create(kClass, creationExtras);
        }
    }
}
