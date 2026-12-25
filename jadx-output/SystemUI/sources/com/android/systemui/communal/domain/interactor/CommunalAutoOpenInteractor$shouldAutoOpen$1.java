package com.android.systemui.communal.domain.interactor;

import com.android.systemui.communal.shared.model.WhenToStartHub;
import com.android.systemui.dock.DockManagerExtensionsKt;
import com.android.systemui.util.kotlin.BooleanFlowOperators;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class CommunalAutoOpenInteractor$shouldAutoOpen$1 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ CommunalAutoOpenInteractor this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.domain.interactor.CommunalAutoOpenInteractor$shouldAutoOpen$1$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        /* synthetic */ boolean Z$0;
        int label;
        final /* synthetic */ CommunalAutoOpenInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(CommunalAutoOpenInteractor communalAutoOpenInteractor, Continuation continuation) {
            super(2, continuation);
            this.this$0 = communalAutoOpenInteractor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
            anonymousClass1.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((AnonymousClass1) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return z ? this.this$0.posturingInteractor.getPostured() : FlowKt.flowOf(Boxing.boxBoolean(false));
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommunalAutoOpenInteractor$shouldAutoOpen$1(CommunalAutoOpenInteractor communalAutoOpenInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = communalAutoOpenInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        CommunalAutoOpenInteractor$shouldAutoOpen$1 communalAutoOpenInteractor$shouldAutoOpen$1 = new CommunalAutoOpenInteractor$shouldAutoOpen$1(this.this$0, continuation);
        communalAutoOpenInteractor$shouldAutoOpen$1.L$0 = obj;
        return communalAutoOpenInteractor$shouldAutoOpen$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CommunalAutoOpenInteractor$shouldAutoOpen$1) create((WhenToStartHub) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        WhenToStartHub whenToStartHub = (WhenToStartHub) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        int iOrdinal = whenToStartHub.ordinal();
        if (iOrdinal == 0) {
            return FlowKt.flowOf(Boxing.boxBoolean(false));
        }
        if (iOrdinal == 1) {
            return this.this$0.isDevicePluggedIn;
        }
        if (iOrdinal == 2) {
            return LatestConflatedKt.flatMapLatestConflated(this.this$0.isDevicePluggedIn, new AnonymousClass1(this.this$0, null));
        }
        if (iOrdinal == 3) {
            return BooleanFlowOperators.allOf(this.this$0.isDevicePluggedIn, DockManagerExtensionsKt.retrieveIsDocked(this.this$0.dockManager));
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }
}
