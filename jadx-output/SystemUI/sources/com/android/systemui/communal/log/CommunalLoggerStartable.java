package com.android.systemui.communal.log;

import com.android.compose.animation.scene.ObservableTransitionState;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.CoreStartable;
import com.android.systemui.communal.domain.interactor.CommunalInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.communal.shared.log.CommunalUiEvent;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.log.table.DiffableExtensionsKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.util.kotlin.WithPrev;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CommunalLoggerStartable implements CoreStartable {
    private final CoroutineScope applicationScope;
    private final CoroutineScope backgroundScope;
    private final CommunalInteractor communalInteractor;
    private final CommunalSceneInteractor communalSceneInteractor;
    private final KeyguardInteractor keyguardInteractor;
    private final TableLogBuffer tableLogBuffer;
    private final UiEventLogger uiEventLogger;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.log.CommunalLoggerStartable$start$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = CommunalLoggerStartable.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CommunalUiEvent) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CommunalUiEvent communalUiEvent = (CommunalUiEvent) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            CommunalLoggerStartable.this.uiEventLogger.log(communalUiEvent);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.log.CommunalLoggerStartable$start$3, reason: invalid class name */
    final class AnonymousClass3 extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        /* synthetic */ boolean Z$0;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj2).booleanValue();
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(3, (Continuation) obj3);
            anonymousClass3.L$0 = (WithPrev) obj;
            anonymousClass3.Z$0 = zBooleanValue;
            return anonymousClass3.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            WithPrev withPrev = (WithPrev) this.L$0;
            boolean z = this.Z$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            ObservableTransitionState observableTransitionState = (ObservableTransitionState) withPrev.previousValue;
            ObservableTransitionState observableTransitionState2 = (ObservableTransitionState) withPrev.newValue;
            if (CommunalLoggerStartableKt.access$isOnCommunal(observableTransitionState2) && CommunalLoggerStartableKt.access$isSwipingToCommunal(observableTransitionState)) {
                return z ? CommunalUiEvent.DREAM_TO_COMMUNAL_HUB_SWIPE_FINISH : CommunalUiEvent.COMMUNAL_HUB_SWIPE_TO_ENTER_FINISH;
            }
            if (CommunalLoggerStartableKt.access$isOnCommunal(observableTransitionState2) && CommunalLoggerStartableKt.access$isSwipingFromCommunal(observableTransitionState)) {
                return z ? CommunalUiEvent.COMMUNAL_HUB_TO_DREAM_SWIPE_CANCEL : CommunalUiEvent.COMMUNAL_HUB_SWIPE_TO_EXIT_CANCEL;
            }
            if (CommunalLoggerStartableKt.access$isNotOnCommunal(observableTransitionState2) && CommunalLoggerStartableKt.access$isSwipingFromCommunal(observableTransitionState)) {
                return z ? CommunalUiEvent.COMMUNAL_HUB_TO_DREAM_SWIPE_FINISH : CommunalUiEvent.COMMUNAL_HUB_SWIPE_TO_EXIT_FINISH;
            }
            if (CommunalLoggerStartableKt.access$isNotOnCommunal(observableTransitionState2) && CommunalLoggerStartableKt.access$isSwipingToCommunal(observableTransitionState)) {
                return z ? CommunalUiEvent.DREAM_TO_COMMUNAL_HUB_SWIPE_CANCEL : CommunalUiEvent.COMMUNAL_HUB_SWIPE_TO_ENTER_CANCEL;
            }
            if (CommunalLoggerStartableKt.access$isSwipingToCommunal(observableTransitionState2) && CommunalLoggerStartableKt.access$isNotOnCommunal(observableTransitionState)) {
                return z ? CommunalUiEvent.DREAM_TO_COMMUNAL_HUB_SWIPE_START : CommunalUiEvent.COMMUNAL_HUB_SWIPE_TO_ENTER_START;
            }
            if (CommunalLoggerStartableKt.access$isSwipingFromCommunal(observableTransitionState2) && CommunalLoggerStartableKt.access$isOnCommunal(observableTransitionState)) {
                return z ? CommunalUiEvent.COMMUNAL_HUB_TO_DREAM_SWIPE_START : CommunalUiEvent.COMMUNAL_HUB_SWIPE_TO_EXIT_START;
            }
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.log.CommunalLoggerStartable$start$4, reason: invalid class name */
    final class AnonymousClass4 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass4(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass4 anonymousClass4 = CommunalLoggerStartable.this.new AnonymousClass4(continuation);
            anonymousClass4.L$0 = obj;
            return anonymousClass4;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass4) create((CommunalUiEvent) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CommunalUiEvent communalUiEvent = (CommunalUiEvent) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            CommunalLoggerStartable.this.uiEventLogger.log(communalUiEvent);
            return Unit.INSTANCE;
        }
    }

    public CommunalLoggerStartable(CoroutineScope coroutineScope, CoroutineScope coroutineScope2, CommunalSceneInteractor communalSceneInteractor, KeyguardInteractor keyguardInteractor, UiEventLogger uiEventLogger, CommunalInteractor communalInteractor, TableLogBuffer tableLogBuffer) {
        this.applicationScope = coroutineScope;
        this.backgroundScope = coroutineScope2;
        this.communalSceneInteractor = communalSceneInteractor;
        this.keyguardInteractor = keyguardInteractor;
        this.uiEventLogger = uiEventLogger;
        this.communalInteractor = communalInteractor;
        this.tableLogBuffer = tableLogBuffer;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        StateFlow transitionStateFlow = this.communalSceneInteractor.getTransitionStateFlow();
        CommunalLoggerStartable$start$$inlined$map$1 communalLoggerStartable$start$$inlined$map$1 = new CommunalLoggerStartable$start$$inlined$map$1();
        communalLoggerStartable$start$$inlined$map$1.$this_unsafeTransform$inlined = transitionStateFlow;
        VarHandle.storeStoreFence();
        FlowKt.launchIn(FlowKt.onEach(FlowKt.drop(FlowKt.distinctUntilChanged(FlowKt.filterNotNull(communalLoggerStartable$start$$inlined$map$1)), 1), new AnonymousClass2(null)), this.backgroundScope);
        FlowKt.launchIn(FlowKt.onEach(FlowKt.distinctUntilChanged(FlowKt.filterNotNull(FlowKt.flowCombine(com.android.systemui.util.kotlin.FlowKt.pairwise(this.communalSceneInteractor.getTransitionStateFlow()), this.keyguardInteractor.isDreamingWithOverlay(), new AnonymousClass3(3, null)))), new AnonymousClass4(null)), this.backgroundScope);
        FlowKt.launchIn(DiffableExtensionsKt.logDiffsForTable((Flow) this.communalInteractor.isCommunalBlurring(), this.tableLogBuffer, "", "isCommunalBlurring", false), this.applicationScope);
    }
}
