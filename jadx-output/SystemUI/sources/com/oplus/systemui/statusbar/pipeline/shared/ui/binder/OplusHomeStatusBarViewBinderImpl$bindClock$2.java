package com.oplus.systemui.statusbar.pipeline.shared.ui.binder;

import com.oplus.systemui.statusbar.pipeline.shared.ui.binder.OplusHomeStatusBarViewBinderImpl;
import com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel.OplusHomeStatusBarViewModel;
import com.oplus.systemui.statusbar.widget.StatClock;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class OplusHomeStatusBarViewBinderImpl$bindClock$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ StatClock $clockView;
    final /* synthetic */ OplusHomeStatusBarViewModel $viewModel;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ OplusHomeStatusBarViewBinderImpl this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.pipeline.shared.ui.binder.OplusHomeStatusBarViewBinderImpl$bindClock$2$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ StatClock $clockView;
        final /* synthetic */ OplusHomeStatusBarViewModel $viewModel;
        int label;
        final /* synthetic */ OplusHomeStatusBarViewBinderImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(OplusHomeStatusBarViewBinderImpl oplusHomeStatusBarViewBinderImpl, OplusHomeStatusBarViewModel oplusHomeStatusBarViewModel, StatClock statClock, Continuation continuation) {
            super(2, continuation);
            this.$viewModel = oplusHomeStatusBarViewModel;
            this.this$0 = oplusHomeStatusBarViewBinderImpl;
            this.$clockView = statClock;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.this$0, this.$viewModel, this.$clockView, continuation);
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
                Flow flowIsClockVisibleWithSeedling = this.$viewModel.isClockVisibleWithSeedling();
                OplusHomeStatusBarViewBinderImpl oplusHomeStatusBarViewBinderImpl = this.this$0;
                StatClock statClock = this.$clockView;
                OplusHomeStatusBarViewBinderImpl.AnonymousClass1.C09651.AnonymousClass2.C09671 c09671 = new OplusHomeStatusBarViewBinderImpl.AnonymousClass1.C09651.AnonymousClass2.C09671(1);
                c09671.this$0 = oplusHomeStatusBarViewBinderImpl;
                c09671.$systemPromptView = statClock;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flowIsClockVisibleWithSeedling.collect(c09671, this) == coroutine_suspended) {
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
    /* renamed from: com.oplus.systemui.statusbar.pipeline.shared.ui.binder.OplusHomeStatusBarViewBinderImpl$bindClock$2$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ StatClock $clockView;
        final /* synthetic */ OplusHomeStatusBarViewModel $viewModel;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.statusbar.pipeline.shared.ui.binder.OplusHomeStatusBarViewBinderImpl$bindClock$2$2$1, reason: invalid class name */
        /* loaded from: classes8.dex */
        public final class AnonymousClass1 implements FlowCollector {
            public /* synthetic */ StatClock $clockView;
            public final /* synthetic */ int $r8$classId;

            public /* synthetic */ AnonymousClass1(int i) {
                this.$r8$classId = i;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                switch (this.$r8$classId) {
                    case 0:
                        this.$clockView.applyShowSecondsFromController(((Boolean) obj).booleanValue());
                        break;
                    default:
                        this.$clockView.setHideSecBySeeding(((Boolean) obj).booleanValue());
                        break;
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(OplusHomeStatusBarViewModel oplusHomeStatusBarViewModel, StatClock statClock, Continuation continuation) {
            super(2, continuation);
            this.$viewModel = oplusHomeStatusBarViewModel;
            this.$clockView = statClock;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$viewModel, this.$clockView, continuation);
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
                Flow statusBarClockShowSeconds = this.$viewModel.getStatusBarClockShowSeconds();
                StatClock statClock = this.$clockView;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
                anonymousClass1.$clockView = statClock;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (statusBarClockShowSeconds.collect(anonymousClass1, this) == coroutine_suspended) {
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
    /* renamed from: com.oplus.systemui.statusbar.pipeline.shared.ui.binder.OplusHomeStatusBarViewBinderImpl$bindClock$2$3, reason: invalid class name */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        final /* synthetic */ StatClock $clockView;
        final /* synthetic */ OplusHomeStatusBarViewModel $viewModel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(OplusHomeStatusBarViewModel oplusHomeStatusBarViewModel, StatClock statClock, Continuation continuation) {
            super(2, continuation);
            this.$viewModel = oplusHomeStatusBarViewModel;
            this.$clockView = statClock;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass3(this.$viewModel, this.$clockView, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            int i2 = 1;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow hideSecBySeeding = this.$viewModel.getHideSecBySeeding();
                StatClock statClock = this.$clockView;
                AnonymousClass2.AnonymousClass1 anonymousClass1 = new AnonymousClass2.AnonymousClass1(i2);
                anonymousClass1.$clockView = statClock;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (hideSecBySeeding.collect(anonymousClass1, this) == coroutine_suspended) {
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
    public OplusHomeStatusBarViewBinderImpl$bindClock$2(OplusHomeStatusBarViewBinderImpl oplusHomeStatusBarViewBinderImpl, OplusHomeStatusBarViewModel oplusHomeStatusBarViewModel, StatClock statClock, Continuation continuation) {
        super(2, continuation);
        this.$viewModel = oplusHomeStatusBarViewModel;
        this.this$0 = oplusHomeStatusBarViewBinderImpl;
        this.$clockView = statClock;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        OplusHomeStatusBarViewBinderImpl$bindClock$2 oplusHomeStatusBarViewBinderImpl$bindClock$2 = new OplusHomeStatusBarViewBinderImpl$bindClock$2(this.this$0, this.$viewModel, this.$clockView, continuation);
        oplusHomeStatusBarViewBinderImpl$bindClock$2.L$0 = obj;
        return oplusHomeStatusBarViewBinderImpl$bindClock$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OplusHomeStatusBarViewBinderImpl$bindClock$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
        BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(this.this$0, this.$viewModel, this.$clockView, null), 3);
        BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass2(this.$viewModel, this.$clockView, null), 3);
        return BuildersKt.launch$default(coroutineScope, Dispatchers.getMain().getImmediate(), null, new AnonymousClass3(this.$viewModel, this.$clockView, null), 2);
    }
}
