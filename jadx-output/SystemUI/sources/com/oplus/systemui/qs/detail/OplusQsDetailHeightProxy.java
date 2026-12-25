package com.oplus.systemui.qs.detail;

import android.content.res.Resources;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.plugins.qs.DetailAdapter;
import com.oplus.systemui.common.dialog.OplusQSDetailDialogProvider;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQsDetailHeightProxy {
    private final DetailAdapter detailAdapter;
    private final OplusQSDetail qsDetail;
    private final OplusQSDetailDialogProvider.DialogHeight tileType;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.detail.OplusQsDetailHeightProxy$collectQsDetailHeight$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ Flow $height;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ OplusQsDetailHeightProxy this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.qs.detail.OplusQsDetailHeightProxy$collectQsDetailHeight$1$1, reason: invalid class name and collision with other inner class name */
        final class C08291 extends SuspendLambda implements Function2 {
            final /* synthetic */ Flow $height;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ OplusQsDetailHeightProxy this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.qs.detail.OplusQsDetailHeightProxy$collectQsDetailHeight$1$1$1, reason: invalid class name and collision with other inner class name */
            final class C08301 extends SuspendLambda implements Function2 {
                final /* synthetic */ Flow $height;
                int label;
                final /* synthetic */ OplusQsDetailHeightProxy this$0;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.oplus.systemui.qs.detail.OplusQsDetailHeightProxy$collectQsDetailHeight$1$1$1$1, reason: invalid class name and collision with other inner class name */
                public final class C08311 implements FlowCollector {
                    public /* synthetic */ OplusQsDetailHeightProxy this$0;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) throws Resources.NotFoundException {
                        OplusQsDetailHeightProxy oplusQsDetailHeightProxy = this.this$0;
                        oplusQsDetailHeightProxy.qsDetail.updateLayoutFrame(oplusQsDetailHeightProxy.tileType);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C08301(Flow flow, OplusQsDetailHeightProxy oplusQsDetailHeightProxy, Continuation continuation) {
                    super(2, continuation);
                    this.$height = flow;
                    this.this$0 = oplusQsDetailHeightProxy;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C08301(this.$height, this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C08301) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow flow = this.$height;
                        OplusQsDetailHeightProxy oplusQsDetailHeightProxy = this.this$0;
                        C08311 c08311 = new C08311();
                        c08311.this$0 = oplusQsDetailHeightProxy;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flow.collect(c08311, this) == coroutine_suspended) {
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C08291(Flow flow, OplusQsDetailHeightProxy oplusQsDetailHeightProxy, Continuation continuation) {
                super(2, continuation);
                this.$height = flow;
                this.this$0 = oplusQsDetailHeightProxy;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C08291 c08291 = new C08291(this.$height, this.this$0, continuation);
                c08291.L$0 = obj;
                return c08291;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C08291) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                BuildersKt.launch$default(coroutineScope, null, null, new C08301(this.$height, this.this$0, null), 3);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Flow flow, OplusQsDetailHeightProxy oplusQsDetailHeightProxy, Continuation continuation) {
            super(3, continuation);
            this.$height = flow;
            this.this$0 = oplusQsDetailHeightProxy;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$height, this.this$0, (Continuation) obj3);
            anonymousClass1.L$0 = (LifecycleOwner) obj;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Lifecycle.State state = Lifecycle.State.CREATED;
                C08291 c08291 = new C08291(this.$height, this.this$0, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycleOwner);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c08291, this) == coroutine_suspended) {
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

    public OplusQsDetailHeightProxy(OplusQSDetail oplusQSDetail, DetailAdapter detailAdapter, OplusQSDetailDialogProvider.DialogHeight dialogHeight) {
        this.qsDetail = oplusQSDetail;
        this.detailAdapter = detailAdapter;
        this.tileType = dialogHeight;
    }

    public final void collectQsDetailHeight() {
        Flow detailHeightFlow;
        DetailAdapter detailAdapter = this.detailAdapter;
        if (detailAdapter == null || (detailHeightFlow = detailAdapter.getDetailHeightFlow()) == null) {
            return;
        }
        RepeatWhenAttachedKt.repeatWhenAttached$default(this.qsDetail, Dispatchers.getMain().getImmediate(), new AnonymousClass1(detailHeightFlow, this, null), 2);
    }
}
