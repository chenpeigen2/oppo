package com.oplus.systemui.keyguard.ui.binder;

import android.os.Handler;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplus.systemui.keyguard.ui.viewmodel.OplusKgdMaskViewModel;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class OplusKgdMaskViewBinder$bind$1$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ OplusKgdMaskViewModel $backgroundMaskViewModel;
    final /* synthetic */ View $this_apply;
    private /* synthetic */ Object L$0;
    int label;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.ui.binder.OplusKgdMaskViewBinder$bind$1$1$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ OplusKgdMaskViewModel $backgroundMaskViewModel;
        final /* synthetic */ View $this_apply;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.keyguard.ui.binder.OplusKgdMaskViewBinder$bind$1$1$1$1, reason: invalid class name and collision with other inner class name */
        final class C07321 extends SuspendLambda implements Function2 {
            final /* synthetic */ OplusKgdMaskViewModel $backgroundMaskViewModel;
            final /* synthetic */ View $this_apply;
            Object L$0;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.keyguard.ui.binder.OplusKgdMaskViewBinder$bind$1$1$1$1$1, reason: invalid class name and collision with other inner class name */
            public final class C07331 implements FlowCollector {
                public /* synthetic */ Object $alphaUpdateToken;
                public /* synthetic */ View $this_apply;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.oplus.systemui.keyguard.ui.binder.OplusKgdMaskViewBinder$bind$1$1$1$1$1$1, reason: invalid class name and collision with other inner class name */
                public final class RunnableC07341 implements Runnable {
                    public /* synthetic */ float $it;
                    public /* synthetic */ View $this_apply;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.$this_apply.setAlpha(this.$it);
                    }
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    float fFloatValue = ((Number) obj).floatValue();
                    Object obj2 = this.$alphaUpdateToken;
                    boolean z = fFloatValue == 0.0f && SmoothTransitionController.Companion.getInstance(this.$this_apply.getContext()).isKeyguardOccluded();
                    if (!SmoothTransitionController.Companion.isWorkShopAodEnable(this.$this_apply.getContext()) || z) {
                        SystemUIThreadUtil.getMainHandler().removeCallbacksAndMessages(obj2);
                        this.$this_apply.setAlpha(fFloatValue);
                    } else {
                        Handler mainHandler = SystemUIThreadUtil.getMainHandler();
                        View view = this.$this_apply;
                        RunnableC07341 runnableC07341 = new RunnableC07341();
                        runnableC07341.$this_apply = view;
                        runnableC07341.$it = fFloatValue;
                        VarHandle.storeStoreFence();
                        Boxing.boxBoolean(mainHandler.postDelayed(runnableC07341, obj2, 0L));
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C07321(OplusKgdMaskViewModel oplusKgdMaskViewModel, View view, Continuation continuation) {
                super(2, continuation);
                this.$backgroundMaskViewModel = oplusKgdMaskViewModel;
                this.$this_apply = view;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C07321(this.$backgroundMaskViewModel, this.$this_apply, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C07321) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Object obj2 = new Object();
                    Flow backgroundMaskAlpha = this.$backgroundMaskViewModel.getBackgroundMaskAlpha();
                    View view = this.$this_apply;
                    C07331 c07331 = new C07331();
                    c07331.$this_apply = view;
                    c07331.$alphaUpdateToken = obj2;
                    VarHandle.storeStoreFence();
                    this.L$0 = SpillingKt.nullOutSpilledVariable(obj2);
                    this.label = 1;
                    if (backgroundMaskAlpha.collect(c07331, this) == coroutine_suspended) {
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
        public AnonymousClass1(OplusKgdMaskViewModel oplusKgdMaskViewModel, View view, Continuation continuation) {
            super(2, continuation);
            this.$backgroundMaskViewModel = oplusKgdMaskViewModel;
            this.$this_apply = view;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$backgroundMaskViewModel, this.$this_apply, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
            BuildersKt.launch$default(coroutineScope, null, null, new C07321(this.$backgroundMaskViewModel, this.$this_apply, null), 3);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusKgdMaskViewBinder$bind$1$1(OplusKgdMaskViewModel oplusKgdMaskViewModel, View view, Continuation continuation) {
        super(3, continuation);
        this.$backgroundMaskViewModel = oplusKgdMaskViewModel;
        this.$this_apply = view;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        OplusKgdMaskViewBinder$bind$1$1 oplusKgdMaskViewBinder$bind$1$1 = new OplusKgdMaskViewBinder$bind$1$1(this.$backgroundMaskViewModel, this.$this_apply, (Continuation) obj3);
        oplusKgdMaskViewBinder$bind$1$1.L$0 = (LifecycleOwner) obj;
        return oplusKgdMaskViewBinder$bind$1$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Lifecycle.State state = Lifecycle.State.CREATED;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$backgroundMaskViewModel, this.$this_apply, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycleOwner);
            this.label = 1;
            if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, anonymousClass1, this) == coroutine_suspended) {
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
