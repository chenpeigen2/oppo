package com.android.systemui.statusbar.policy.domain.interactor.impl;

import android.content.IntentFilter;
import android.os.UserHandle;
import android.telecom.TelecomManager;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.statusbar.policy.domain.interactor.TtyStatusInteractor;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class TtyStatusInteractorImpl implements TtyStatusInteractor {
    private final StateFlow isEnabled;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.policy.domain.interactor.impl.TtyStatusInteractorImpl$isEnabled$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ TelecomManager $telecomManager;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(TelecomManager telecomManager, Continuation continuation) {
            super(2, continuation);
            this.$telecomManager = telecomManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return TtyStatusInteractorImpl.this.new AnonymousClass2(this.$telecomManager, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            TtyStatusInteractorImpl ttyStatusInteractorImpl = TtyStatusInteractorImpl.this;
            this.$telecomManager.getCurrentTtyMode();
            ttyStatusInteractorImpl.getClass();
            return Unit.INSTANCE;
        }
    }

    public TtyStatusInteractorImpl(CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, BroadcastDispatcher broadcastDispatcher, TelecomManager telecomManager) {
        StateFlow stateFlowStateIn;
        if (telecomManager == null) {
            stateFlowStateIn = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        } else {
            IntentFilter intentFilter = new IntentFilter("android.telecom.action.CURRENT_TTY_MODE_CHANGED");
            TtyStatusInteractorImpl$$ExternalSyntheticLambda0 ttyStatusInteractorImpl$$ExternalSyntheticLambda0 = new TtyStatusInteractorImpl$$ExternalSyntheticLambda0();
            ttyStatusInteractorImpl$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            stateFlowStateIn = FlowKt.stateIn(FlowKt.onStart(FlowKt.flowOn(BroadcastDispatcher.broadcastFlow$default(broadcastDispatcher, intentFilter, (UserHandle) null, 0, ttyStatusInteractorImpl$$ExternalSyntheticLambda0, 14), coroutineDispatcher), new AnonymousClass2(telecomManager, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), Boolean.FALSE);
        }
        this.isEnabled = stateFlowStateIn;
    }

    @Override // com.android.systemui.statusbar.policy.domain.interactor.TtyStatusInteractor
    public StateFlow isEnabled() {
        return this.isEnabled;
    }
}
