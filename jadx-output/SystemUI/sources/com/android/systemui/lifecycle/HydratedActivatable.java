package com.android.systemui.lifecycle;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.compose.runtime.State;
import com.android.systemui.lifecycle.Hydrator;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Reflection;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class HydratedActivatable implements Activatable {
    public final boolean enableEnqueuedActivations;
    private final Hydrator hydrator;
    private Channel requestChannel;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.lifecycle.HydratedActivatable$activate$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HydratedActivatable.this.activate(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.lifecycle.HydratedActivatable$activate$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.lifecycle.HydratedActivatable$activate$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ HydratedActivatable this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(HydratedActivatable hydratedActivatable, Continuation continuation) {
                super(2, continuation);
                this.this$0 = hydratedActivatable;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, continuation);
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
                    Hydrator hydrator = this.this$0.hydrator;
                    this.label = 1;
                    if (hydrator.activate(this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.lifecycle.HydratedActivatable$activate$2$2, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes3.dex */
        final class C03152 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ HydratedActivatable this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.lifecycle.HydratedActivatable$activate$2$2$1, reason: invalid class name */
            public final class AnonymousClass1 implements FlowCollector {
                public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    Object objInvoke = ((Function1) obj).invoke(continuation);
                    return objInvoke == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInvoke : Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03152(HydratedActivatable hydratedActivatable, Continuation continuation) {
                super(2, continuation);
                this.this$0 = hydratedActivatable;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C03152(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C03152) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.this$0.requestChannel = ChannelKt.Channel$default(-2, 6, null);
                    Channel channel = this.this$0.requestChannel;
                    channel.getClass();
                    Flow flowReceiveAsFlow = FlowKt.receiveAsFlow(channel);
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

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = HydratedActivatable.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
            } catch (Throwable th) {
                Channel channel = HydratedActivatable.this.requestChannel;
                if (channel != null) {
                    channel.cancel(null);
                }
                HydratedActivatable.this.requestChannel = null;
                HydratedActivatable hydratedActivatable = HydratedActivatable.this;
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$1 = th;
                this.label = 3;
                if (hydratedActivatable.onDeactivated(this) != coroutine_suspended) {
                    throw th;
                }
            }
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(HydratedActivatable.this, null), 3);
                if (HydratedActivatable.this.getEnableEnqueuedActivations()) {
                    BuildersKt.launch$default(coroutineScope, null, null, new C03152(HydratedActivatable.this, null), 3);
                }
                HydratedActivatable hydratedActivatable2 = HydratedActivatable.this;
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.label = 1;
                if (hydratedActivatable2.onActivated(this) == coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    throw new KotlinNothingValueException();
                }
                if (i != 3) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                Throwable th2 = (Throwable) this.L$1;
                ResultKt.throwOnFailure(obj);
                throw th2;
            }
            ResultKt.throwOnFailure(obj);
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.label = 2;
            if (DelayKt.awaitCancellation(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            throw new KotlinNothingValueException();
        }
    }

    public HydratedActivatable(boolean z, String str) {
        this.enableEnqueuedActivations = z;
        this.hydrator = new Hydrator(str == null ? Bundler$$ExternalSyntheticOutline0.m(Reflection.getOrCreateKotlinClass(getClass()).getSimpleName(), ".hydrator") : str, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.lifecycle.Activatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object activate(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.android.systemui.lifecycle.HydratedActivatable.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.lifecycle.HydratedActivatable$activate$1 r0 = (com.android.systemui.lifecycle.HydratedActivatable.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.lifecycle.HydratedActivatable$activate$1 r0 = new com.android.systemui.lifecycle.HydratedActivatable$activate$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L30
            if (r2 == r4) goto L2c
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L2c:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L41
        L30:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.systemui.lifecycle.HydratedActivatable$activate$2 r6 = new com.android.systemui.lifecycle.HydratedActivatable$activate$2
            r6.<init>(r3)
            r0.label = r4
            java.lang.Object r5 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r6, r0)
            if (r5 != r1) goto L41
            return r1
        L41:
            kotlin.text.Regex$$ExternalSyntheticBUOutline0.m$1()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.lifecycle.HydratedActivatable.activate(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: enqueueOnActivatedScope-hmvVkQg, reason: not valid java name */
    public final ChannelResult m6055enqueueOnActivatedScopehmvVkQg(Function1 function1) {
        if (!this.enableEnqueuedActivations) {
            Path$$ExternalSyntheticBUOutline0.m$1("enableEnqueuedActivations needs to be enabled.");
            return null;
        }
        Channel channel = this.requestChannel;
        if (channel != null) {
            return new ChannelResult(channel.mo11133trySendJP2dKIU(function1));
        }
        return null;
    }

    public final boolean getEnableEnqueuedActivations() {
        return this.enableEnqueuedActivations;
    }

    public final <T> State hydratedStateOf(StateFlow stateFlow, String str) {
        return this.hydrator.hydratedStateOf(str, stateFlow);
    }

    public Object onActivated(Continuation continuation) {
        return Unit.INSTANCE;
    }

    public Object onDeactivated(Continuation continuation) {
        return Unit.INSTANCE;
    }

    public final <T> State hydratedStateOf(Flow flow, String str, T t) {
        return this.hydrator.hydratedStateOf(str, t, flow);
    }

    public final <T> Hydrator.StateDelegateProvider hydratedStateOf(StateFlow stateFlow) {
        return this.hydrator.hydratedStateOf(stateFlow);
    }

    public final <T> Hydrator.StateDelegateProvider hydratedStateOf(Flow flow, T t) {
        return this.hydrator.hydratedStateOf((Hydrator) t, flow);
    }

    public /* synthetic */ HydratedActivatable(int i, String str, boolean z) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? null : str);
    }
}
