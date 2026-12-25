package com.android.systemui.keyguard.ui.binder;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.keyguard.ui.view.InWindowLauncherUnlockAnimationManager;
import com.android.systemui.keyguard.ui.viewmodel.InWindowLauncherAnimationViewModel;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class InWindowLauncherAnimationViewBinder {
    public static final InWindowLauncherAnimationViewBinder INSTANCE = new InWindowLauncherAnimationViewBinder();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.ui.binder.InWindowLauncherAnimationViewBinder$bind$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ InWindowLauncherUnlockAnimationManager $inWindowLauncherUnlockAnimationManager;
        final /* synthetic */ InWindowLauncherAnimationViewModel $viewModel;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.keyguard.ui.binder.InWindowLauncherAnimationViewBinder$bind$1$1, reason: invalid class name and collision with other inner class name */
        public final class C02501 implements FlowCollector {
            public /* synthetic */ InWindowLauncherUnlockAnimationManager $inWindowLauncherUnlockAnimationManager;
            public final /* synthetic */ int $r8$classId;

            public /* synthetic */ C02501(int i) {
                this.$r8$classId = i;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                switch (this.$r8$classId) {
                    case 0:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        InWindowLauncherUnlockAnimationManager inWindowLauncherUnlockAnimationManager = this.$inWindowLauncherUnlockAnimationManager;
                        if (zBooleanValue) {
                            inWindowLauncherUnlockAnimationManager.prepareForUnlock();
                        } else {
                            inWindowLauncherUnlockAnimationManager.ensureUnlockedOrAnimatingUnlocked();
                        }
                        break;
                    default:
                        boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                        InWindowLauncherUnlockAnimationManager inWindowLauncherUnlockAnimationManager2 = this.$inWindowLauncherUnlockAnimationManager;
                        if (zBooleanValue2) {
                            InWindowLauncherUnlockAnimationManager.playUnlockAnimation$default(inWindowLauncherUnlockAnimationManager2, true, 0L, 0L, 6, null);
                        } else {
                            inWindowLauncherUnlockAnimationManager2.clearStartedUnlockAnimation();
                        }
                        break;
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(InWindowLauncherAnimationViewModel inWindowLauncherAnimationViewModel, InWindowLauncherUnlockAnimationManager inWindowLauncherUnlockAnimationManager, Continuation continuation) {
            super(2, continuation);
            this.$viewModel = inWindowLauncherAnimationViewModel;
            this.$inWindowLauncherUnlockAnimationManager = inWindowLauncherUnlockAnimationManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$viewModel, this.$inWindowLauncherUnlockAnimationManager, continuation);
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
                StateFlow shouldPrepareForInWindowAnimation = this.$viewModel.getShouldPrepareForInWindowAnimation();
                InWindowLauncherUnlockAnimationManager inWindowLauncherUnlockAnimationManager = this.$inWindowLauncherUnlockAnimationManager;
                C02501 c02501 = new C02501(0);
                c02501.$inWindowLauncherUnlockAnimationManager = inWindowLauncherUnlockAnimationManager;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (shouldPrepareForInWindowAnimation.collect(c02501, this) == coroutine_suspended) {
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

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.ui.binder.InWindowLauncherAnimationViewBinder$bind$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ InWindowLauncherUnlockAnimationManager $inWindowLauncherUnlockAnimationManager;
        final /* synthetic */ InWindowLauncherAnimationViewModel $viewModel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(InWindowLauncherAnimationViewModel inWindowLauncherAnimationViewModel, InWindowLauncherUnlockAnimationManager inWindowLauncherUnlockAnimationManager, Continuation continuation) {
            super(2, continuation);
            this.$viewModel = inWindowLauncherAnimationViewModel;
            this.$inWindowLauncherUnlockAnimationManager = inWindowLauncherUnlockAnimationManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$viewModel, this.$inWindowLauncherUnlockAnimationManager, continuation);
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
                StateFlow shouldStartInWindowAnimation = this.$viewModel.getShouldStartInWindowAnimation();
                InWindowLauncherUnlockAnimationManager inWindowLauncherUnlockAnimationManager = this.$inWindowLauncherUnlockAnimationManager;
                AnonymousClass1.C02501 c02501 = new AnonymousClass1.C02501(i2);
                c02501.$inWindowLauncherUnlockAnimationManager = inWindowLauncherUnlockAnimationManager;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (shouldStartInWindowAnimation.collect(c02501, this) == coroutine_suspended) {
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

    public static final void bind(InWindowLauncherAnimationViewModel inWindowLauncherAnimationViewModel, InWindowLauncherUnlockAnimationManager inWindowLauncherUnlockAnimationManager, CoroutineScope coroutineScope) {
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(inWindowLauncherAnimationViewModel, inWindowLauncherUnlockAnimationManager, null), 7);
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass2(inWindowLauncherAnimationViewModel, inWindowLauncherUnlockAnimationManager, null), 7);
    }
}
