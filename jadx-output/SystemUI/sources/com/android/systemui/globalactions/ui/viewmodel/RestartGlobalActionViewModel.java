package com.android.systemui.globalactions.ui.viewmodel;

import com.android.internal.logging.UiEventLogger;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.globalactions.domain.interactor.GlobalActionsInteractor;
import com.android.systemui.globalactions.shared.model.GlobalActionType;
import com.android.systemui.globalactions.shared.model.GlobalActionsEvent;
import com.android.systemui.globalactions.ui.viewmodel.GlobalActionUiState;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RestartGlobalActionViewModel extends GlobalActionViewModel {
    private final GlobalActionsInteractor interactor;
    private final GlobalActionUiState.Visible state;
    private final UiEventLogger uiEventLogger;
    private final GlobalActionType key = GlobalActionType.RESTART;
    private final Channel intents = ChannelKt.Channel$default(-2, 6, null);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        RestartGlobalActionViewModel create();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.globalactions.ui.viewmodel.RestartGlobalActionViewModel$onActivated$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.globalactions.ui.viewmodel.RestartGlobalActionViewModel$onActivated$2$1, reason: invalid class name */
        public final class AnonymousClass1 implements FlowCollector {
            public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                Object objInvoke = ((Function1) obj).invoke(continuation);
                return objInvoke == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInvoke : Unit.INSTANCE;
            }
        }

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return RestartGlobalActionViewModel.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flowReceiveAsFlow = FlowKt.receiveAsFlow(RestartGlobalActionViewModel.this.intents);
                this.label = 1;
                if (flowReceiveAsFlow.collect(AnonymousClass1.INSTANCE, this) == coroutine_suspended) {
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

    /* renamed from: $r8$lambda$Jqqy-pOHSX8fuepyhpqGrYOa0A0, reason: not valid java name */
    public static Unit m5783$r8$lambda$JqqypOHSX8fuepyhpqGrYOa0A0(RestartGlobalActionViewModel restartGlobalActionViewModel) {
        restartGlobalActionViewModel.uiEventLogger.log(GlobalActionsEvent.GA_REBOOT_PRESS);
        restartGlobalActionViewModel.intents.mo11133trySendJP2dKIU(new RestartGlobalActionViewModel$state$1$1(restartGlobalActionViewModel, null));
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$ngcCQ6RRQ8dw75GLiI9E6e56lr0(RestartGlobalActionViewModel restartGlobalActionViewModel) {
        restartGlobalActionViewModel.uiEventLogger.log(GlobalActionsEvent.GA_REBOOT_LONG_PRESS);
        restartGlobalActionViewModel.intents.mo11133trySendJP2dKIU(new RestartGlobalActionViewModel$state$2$1(restartGlobalActionViewModel, null));
        return Unit.INSTANCE;
    }

    public RestartGlobalActionViewModel(GlobalActionsInteractor globalActionsInteractor, UiEventLogger uiEventLogger) {
        this.interactor = globalActionsInteractor;
        this.uiEventLogger = uiEventLogger;
        GlobalActionType key = getKey();
        Icon.Resource resource = new Icon.Resource(R.drawable.ic_global_actions_restart, null);
        RestartGlobalActionViewModel$$ExternalSyntheticLambda0 restartGlobalActionViewModel$$ExternalSyntheticLambda0 = new RestartGlobalActionViewModel$$ExternalSyntheticLambda0(0);
        restartGlobalActionViewModel$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        RestartGlobalActionViewModel$$ExternalSyntheticLambda0 restartGlobalActionViewModel$$ExternalSyntheticLambda02 = new RestartGlobalActionViewModel$$ExternalSyntheticLambda0(1);
        restartGlobalActionViewModel$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.state = new GlobalActionUiState.Visible(key, resource, android.R.string.keyguard_accessibility_widget, restartGlobalActionViewModel$$ExternalSyntheticLambda0, restartGlobalActionViewModel$$ExternalSyntheticLambda02);
    }

    @Override // com.android.systemui.globalactions.ui.viewmodel.GlobalActionViewModel
    public GlobalActionType getKey() {
        return this.key;
    }

    @Override // com.android.systemui.lifecycle.HydratedActivatable
    public Object onActivated(Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass2(null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    @Override // com.android.systemui.globalactions.ui.viewmodel.GlobalActionViewModel
    public GlobalActionUiState.Visible getState() {
        return this.state;
    }
}
