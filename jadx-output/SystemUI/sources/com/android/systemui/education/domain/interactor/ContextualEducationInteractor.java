package com.android.systemui.education.domain.interactor;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.CoreStartable;
import com.android.systemui.contextualeducation.GestureType;
import com.android.systemui.education.data.repository.ContextualEducationRepository;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import java.lang.invoke.VarHandle;
import java.time.Clock;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ContextualEducationInteractor implements CoreStartable {
    private final CoroutineDispatcher backgroundDispatcher;
    private final CoroutineScope backgroundScope;
    private final Clock clock;
    private final Flow eduDeviceConnectionTimeFlow;
    private final Flow keyboardShortcutTriggered;
    private final ContextualEducationRepository repository;
    private final SelectedUserInteractor selectedUserInteractor;
    private final Flow backGestureModelFlow = readEduModelsOnSignalCountChanged(GestureType.BACK);
    private final Flow homeGestureModelFlow = readEduModelsOnSignalCountChanged(GestureType.HOME);
    private final Flow overviewGestureModelFlow = readEduModelsOnSignalCountChanged(GestureType.OVERVIEW);
    private final Flow allAppsGestureModelFlow = readEduModelsOnSignalCountChanged(GestureType.ALL_APPS);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.education.domain.interactor.ContextualEducationInteractor$start$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.education.domain.interactor.ContextualEducationInteractor$start$1$1, reason: invalid class name and collision with other inner class name */
        final class C01891 extends SuspendLambda implements Function2 {
            /* synthetic */ int I$0;
            int label;
            final /* synthetic */ ContextualEducationInteractor this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C01891(ContextualEducationInteractor contextualEducationInteractor, Continuation continuation) {
                super(2, continuation);
                this.this$0 = contextualEducationInteractor;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C01891 c01891 = new C01891(this.this$0, continuation);
                c01891.I$0 = ((Number) obj).intValue();
                return c01891;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C01891) create(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                int i = this.I$0;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.repository.setUser(i);
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ContextualEducationInteractor.this.new AnonymousClass1(continuation);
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
                Flow selectedUser = ContextualEducationInteractor.this.selectedUserInteractor.getSelectedUser();
                C01891 c01891 = new C01891(ContextualEducationInteractor.this, null);
                this.label = 1;
                if (FlowKt.collectLatest(selectedUser, c01891, this) == coroutine_suspended) {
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

    public ContextualEducationInteractor(CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, Clock clock, SelectedUserInteractor selectedUserInteractor, ContextualEducationRepository contextualEducationRepository) {
        this.backgroundScope = coroutineScope;
        this.backgroundDispatcher = coroutineDispatcher;
        this.clock = clock;
        this.selectedUserInteractor = selectedUserInteractor;
        this.repository = contextualEducationRepository;
        this.eduDeviceConnectionTimeFlow = FlowKt.distinctUntilChanged(contextualEducationRepository.readEduDeviceConnectionTime());
        this.keyboardShortcutTriggered = contextualEducationRepository.getKeyboardShortcutTriggered();
    }

    public final Flow getAllAppsGestureModelFlow() {
        return this.allAppsGestureModelFlow;
    }

    public final Flow getBackGestureModelFlow() {
        return this.backGestureModelFlow;
    }

    public final Object getEduDeviceConnectionTime(Continuation continuation) {
        return FlowKt.first(this.repository.readEduDeviceConnectionTime(), continuation);
    }

    public final Flow getEduDeviceConnectionTimeFlow() {
        return this.eduDeviceConnectionTimeFlow;
    }

    public final Flow getHomeGestureModelFlow() {
        return this.homeGestureModelFlow;
    }

    public final Flow getKeyboardShortcutTriggered() {
        return this.keyboardShortcutTriggered;
    }

    public final Flow getOverviewGestureModelFlow() {
        return this.overviewGestureModelFlow;
    }

    public final Object incrementSignalCount(GestureType gestureType, Continuation continuation) {
        ContextualEducationRepository contextualEducationRepository = this.repository;
        ContextualEducationInteractor$$ExternalSyntheticLambda0 contextualEducationInteractor$$ExternalSyntheticLambda0 = new ContextualEducationInteractor$$ExternalSyntheticLambda0(5);
        contextualEducationInteractor$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        Object objUpdateGestureEduModel = contextualEducationRepository.updateGestureEduModel(gestureType, contextualEducationInteractor$$ExternalSyntheticLambda0, continuation);
        return objUpdateGestureEduModel == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateGestureEduModel : Unit.INSTANCE;
    }

    public final Flow readEduModelsOnSignalCountChanged(GestureType gestureType) {
        return FlowKt.flowOn(FlowKt.distinctUntilChanged(this.repository.readGestureEduModelFlow(gestureType), new ContextualEducationInteractor$$ExternalSyntheticLambda5()), this.backgroundDispatcher);
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        CoroutineTracingKt.launchTraced$default(this.backgroundScope, null, null, null, new AnonymousClass1(null), 7);
    }

    public final Object startNewUsageSession(GestureType gestureType, Continuation continuation) {
        ContextualEducationRepository contextualEducationRepository = this.repository;
        ContextualEducationInteractor$$ExternalSyntheticLambda0 contextualEducationInteractor$$ExternalSyntheticLambda0 = new ContextualEducationInteractor$$ExternalSyntheticLambda0(4);
        contextualEducationInteractor$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        Object objUpdateGestureEduModel = contextualEducationRepository.updateGestureEduModel(gestureType, contextualEducationInteractor$$ExternalSyntheticLambda0, continuation);
        return objUpdateGestureEduModel == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateGestureEduModel : Unit.INSTANCE;
    }

    public final Object updateKeyboardFirstConnectionTime(Continuation continuation) {
        ContextualEducationRepository contextualEducationRepository = this.repository;
        ContextualEducationInteractor$$ExternalSyntheticLambda0 contextualEducationInteractor$$ExternalSyntheticLambda0 = new ContextualEducationInteractor$$ExternalSyntheticLambda0(1);
        contextualEducationInteractor$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        Object objUpdateEduDeviceConnectionTime = contextualEducationRepository.updateEduDeviceConnectionTime(contextualEducationInteractor$$ExternalSyntheticLambda0, continuation);
        return objUpdateEduDeviceConnectionTime == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateEduDeviceConnectionTime : Unit.INSTANCE;
    }

    public final Object updateOnEduTriggered(GestureType gestureType, Continuation continuation) {
        ContextualEducationRepository contextualEducationRepository = this.repository;
        ContextualEducationInteractor$$ExternalSyntheticLambda0 contextualEducationInteractor$$ExternalSyntheticLambda0 = new ContextualEducationInteractor$$ExternalSyntheticLambda0(2);
        contextualEducationInteractor$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        Object objUpdateGestureEduModel = contextualEducationRepository.updateGestureEduModel(gestureType, contextualEducationInteractor$$ExternalSyntheticLambda0, continuation);
        return objUpdateGestureEduModel == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateGestureEduModel : Unit.INSTANCE;
    }

    public final Object updateShortcutTriggerTime(GestureType gestureType, Continuation continuation) {
        ContextualEducationRepository contextualEducationRepository = this.repository;
        ContextualEducationInteractor$$ExternalSyntheticLambda0 contextualEducationInteractor$$ExternalSyntheticLambda0 = new ContextualEducationInteractor$$ExternalSyntheticLambda0(3);
        contextualEducationInteractor$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        Object objUpdateGestureEduModel = contextualEducationRepository.updateGestureEduModel(gestureType, contextualEducationInteractor$$ExternalSyntheticLambda0, continuation);
        return objUpdateGestureEduModel == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateGestureEduModel : Unit.INSTANCE;
    }

    public final Object updateTouchpadFirstConnectionTime(Continuation continuation) {
        ContextualEducationRepository contextualEducationRepository = this.repository;
        ContextualEducationInteractor$$ExternalSyntheticLambda0 contextualEducationInteractor$$ExternalSyntheticLambda0 = new ContextualEducationInteractor$$ExternalSyntheticLambda0(0);
        contextualEducationInteractor$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        Object objUpdateEduDeviceConnectionTime = contextualEducationRepository.updateEduDeviceConnectionTime(contextualEducationInteractor$$ExternalSyntheticLambda0, continuation);
        return objUpdateEduDeviceConnectionTime == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateEduDeviceConnectionTime : Unit.INSTANCE;
    }
}
