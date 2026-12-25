package com.android.systemui.kairos;

import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTag;
import com.android.systemui.kairos.util.TaggingKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ToColdFlowKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.kairos.ToColdFlowKt$toColdConflatedFlow$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ NameData $nameData;
        final /* synthetic */ KairosNetwork $network;
        final /* synthetic */ Events $this_toColdConflatedFlow;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(KairosNetwork kairosNetwork, NameData nameData, Events events, Continuation continuation) {
            super(2, continuation);
            this.$network = kairosNetwork;
            this.$nameData = nameData;
            this.$this_toColdConflatedFlow = events;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$network, this.$nameData, this.$this_toColdConflatedFlow, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope = (ProducerScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                KairosNetwork kairosNetwork = this.$network;
                NameData nameData = this.$nameData;
                Events events = this.$this_toColdConflatedFlow;
                ToColdFlowKt$toColdConflatedFlow$1$$ExternalSyntheticLambda0 toColdFlowKt$toColdConflatedFlow$1$$ExternalSyntheticLambda0 = new ToColdFlowKt$toColdConflatedFlow$1$$ExternalSyntheticLambda0(0);
                toColdFlowKt$toColdConflatedFlow$1$$ExternalSyntheticLambda0.f$0 = events;
                toColdFlowKt$toColdConflatedFlow$1$$ExternalSyntheticLambda0.f$1 = nameData;
                toColdFlowKt$toColdConflatedFlow$1$$ExternalSyntheticLambda0.f$2 = producerScope;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.label = 1;
                if (kairosNetwork.activateSpec(nameData, toColdFlowKt$toColdConflatedFlow$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.kairos.ToColdFlowKt$toColdConflatedFlow$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ NameData $nameData;
        final /* synthetic */ KairosNetwork $network;
        final /* synthetic */ State $this_toColdConflatedFlow;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(KairosNetwork kairosNetwork, NameData nameData, State state, Continuation continuation) {
            super(2, continuation);
            this.$network = kairosNetwork;
            this.$nameData = nameData;
            this.$this_toColdConflatedFlow = state;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$network, this.$nameData, this.$this_toColdConflatedFlow, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope = (ProducerScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            int i2 = 1;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                KairosNetwork kairosNetwork = this.$network;
                NameData nameData = this.$nameData;
                State state = this.$this_toColdConflatedFlow;
                ToColdFlowKt$toColdConflatedFlow$1$$ExternalSyntheticLambda0 toColdFlowKt$toColdConflatedFlow$1$$ExternalSyntheticLambda0 = new ToColdFlowKt$toColdConflatedFlow$1$$ExternalSyntheticLambda0(i2);
                toColdFlowKt$toColdConflatedFlow$1$$ExternalSyntheticLambda0.f$1 = nameData;
                toColdFlowKt$toColdConflatedFlow$1$$ExternalSyntheticLambda0.f$0 = state;
                toColdFlowKt$toColdConflatedFlow$1$$ExternalSyntheticLambda0.f$2 = producerScope;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.label = 1;
                if (kairosNetwork.activateSpec(nameData, toColdFlowKt$toColdConflatedFlow$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.kairos.ToColdFlowKt$toColdConflatedFlow$3, reason: invalid class name */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        final /* synthetic */ NameData $nameData;
        final /* synthetic */ KairosNetwork $network;
        final /* synthetic */ Function1 $this_toColdConflatedFlow;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(KairosNetwork kairosNetwork, NameData nameData, Function1 function1, Continuation continuation) {
            super(2, continuation);
            this.$network = kairosNetwork;
            this.$nameData = nameData;
            this.$this_toColdConflatedFlow = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$network, this.$nameData, this.$this_toColdConflatedFlow, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope = (ProducerScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                KairosNetwork kairosNetwork = this.$network;
                NameData nameData = this.$nameData;
                Function1 function1 = this.$this_toColdConflatedFlow;
                ToColdFlowKt$toColdConflatedFlow$3$$ExternalSyntheticLambda0 toColdFlowKt$toColdConflatedFlow$3$$ExternalSyntheticLambda0 = new ToColdFlowKt$toColdConflatedFlow$3$$ExternalSyntheticLambda0(0);
                toColdFlowKt$toColdConflatedFlow$3$$ExternalSyntheticLambda0.f$0 = function1;
                toColdFlowKt$toColdConflatedFlow$3$$ExternalSyntheticLambda0.f$1 = nameData;
                toColdFlowKt$toColdConflatedFlow$3$$ExternalSyntheticLambda0.f$2 = producerScope;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.label = 1;
                if (kairosNetwork.activateSpec(nameData, toColdFlowKt$toColdConflatedFlow$3$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.kairos.ToColdFlowKt$toColdConflatedFlow$4, reason: invalid class name */
    final class AnonymousClass4 extends SuspendLambda implements Function2 {
        final /* synthetic */ NameData $nameData;
        final /* synthetic */ KairosNetwork $network;
        final /* synthetic */ Function1 $this_toColdConflatedFlow;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(KairosNetwork kairosNetwork, NameData nameData, Function1 function1, Continuation continuation) {
            super(2, continuation);
            this.$network = kairosNetwork;
            this.$nameData = nameData;
            this.$this_toColdConflatedFlow = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(this.$network, this.$nameData, this.$this_toColdConflatedFlow, continuation);
            anonymousClass4.L$0 = obj;
            return anonymousClass4;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass4) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope = (ProducerScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            int i2 = 1;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                KairosNetwork kairosNetwork = this.$network;
                NameData nameData = this.$nameData;
                Function1 function1 = this.$this_toColdConflatedFlow;
                ToColdFlowKt$toColdConflatedFlow$3$$ExternalSyntheticLambda0 toColdFlowKt$toColdConflatedFlow$3$$ExternalSyntheticLambda0 = new ToColdFlowKt$toColdConflatedFlow$3$$ExternalSyntheticLambda0(i2);
                toColdFlowKt$toColdConflatedFlow$3$$ExternalSyntheticLambda0.f$1 = nameData;
                toColdFlowKt$toColdConflatedFlow$3$$ExternalSyntheticLambda0.f$0 = function1;
                toColdFlowKt$toColdConflatedFlow$3$$ExternalSyntheticLambda0.f$2 = producerScope;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.label = 1;
                if (kairosNetwork.activateSpec(nameData, toColdFlowKt$toColdConflatedFlow$3$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.kairos.ToColdFlowKt$toColdConflatedFlow$5, reason: invalid class name */
    final class AnonymousClass5 extends SuspendLambda implements Function2 {
        final /* synthetic */ NameData $nameData;
        final /* synthetic */ KairosNetwork $network;
        final /* synthetic */ Transactional $this_toColdConflatedFlow;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(KairosNetwork kairosNetwork, NameData nameData, Transactional transactional, Continuation continuation) {
            super(2, continuation);
            this.$network = kairosNetwork;
            this.$nameData = nameData;
            this.$this_toColdConflatedFlow = transactional;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass5 anonymousClass5 = new AnonymousClass5(this.$network, this.$nameData, this.$this_toColdConflatedFlow, continuation);
            anonymousClass5.L$0 = obj;
            return anonymousClass5;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass5) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope = (ProducerScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                KairosNetwork kairosNetwork = this.$network;
                NameData nameData = this.$nameData;
                Transactional transactional = this.$this_toColdConflatedFlow;
                ToColdFlowKt$toColdConflatedFlow$5$$ExternalSyntheticLambda0 toColdFlowKt$toColdConflatedFlow$5$$ExternalSyntheticLambda0 = new ToColdFlowKt$toColdConflatedFlow$5$$ExternalSyntheticLambda0(0);
                toColdFlowKt$toColdConflatedFlow$5$$ExternalSyntheticLambda0.f$0 = transactional;
                toColdFlowKt$toColdConflatedFlow$5$$ExternalSyntheticLambda0.f$1 = nameData;
                toColdFlowKt$toColdConflatedFlow$5$$ExternalSyntheticLambda0.f$2 = producerScope;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.label = 1;
                if (kairosNetwork.activateSpec(nameData, toColdFlowKt$toColdConflatedFlow$5$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.kairos.ToColdFlowKt$toColdConflatedFlow$6, reason: invalid class name */
    final class AnonymousClass6 extends SuspendLambda implements Function2 {
        final /* synthetic */ NameData $nameData;
        final /* synthetic */ KairosNetwork $network;
        final /* synthetic */ Transactional $this_toColdConflatedFlow;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass6(KairosNetwork kairosNetwork, NameData nameData, Transactional transactional, Continuation continuation) {
            super(2, continuation);
            this.$network = kairosNetwork;
            this.$nameData = nameData;
            this.$this_toColdConflatedFlow = transactional;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass6 anonymousClass6 = new AnonymousClass6(this.$network, this.$nameData, this.$this_toColdConflatedFlow, continuation);
            anonymousClass6.L$0 = obj;
            return anonymousClass6;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass6) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope = (ProducerScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            int i2 = 1;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                KairosNetwork kairosNetwork = this.$network;
                NameData nameData = this.$nameData;
                Transactional transactional = this.$this_toColdConflatedFlow;
                ToColdFlowKt$toColdConflatedFlow$5$$ExternalSyntheticLambda0 toColdFlowKt$toColdConflatedFlow$5$$ExternalSyntheticLambda0 = new ToColdFlowKt$toColdConflatedFlow$5$$ExternalSyntheticLambda0(i2);
                toColdFlowKt$toColdConflatedFlow$5$$ExternalSyntheticLambda0.f$1 = nameData;
                toColdFlowKt$toColdConflatedFlow$5$$ExternalSyntheticLambda0.f$0 = transactional;
                toColdFlowKt$toColdConflatedFlow$5$$ExternalSyntheticLambda0.f$2 = producerScope;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.label = 1;
                if (kairosNetwork.activateSpec(nameData, toColdFlowKt$toColdConflatedFlow$5$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.kairos.ToColdFlowKt$toColdConflatedFlow$7, reason: invalid class name */
    final class AnonymousClass7 extends SuspendLambda implements Function2 {
        final /* synthetic */ NameData $nameData;
        final /* synthetic */ KairosNetwork $network;
        final /* synthetic */ Function1 $this_toColdConflatedFlow;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass7(KairosNetwork kairosNetwork, NameData nameData, Function1 function1, Continuation continuation) {
            super(2, continuation);
            this.$network = kairosNetwork;
            this.$nameData = nameData;
            this.$this_toColdConflatedFlow = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass7 anonymousClass7 = new AnonymousClass7(this.$network, this.$nameData, this.$this_toColdConflatedFlow, continuation);
            anonymousClass7.L$0 = obj;
            return anonymousClass7;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass7) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope = (ProducerScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                KairosNetwork kairosNetwork = this.$network;
                NameData nameData = this.$nameData;
                Function1 function1 = this.$this_toColdConflatedFlow;
                ToColdFlowKt$toColdConflatedFlow$3$$ExternalSyntheticLambda0 toColdFlowKt$toColdConflatedFlow$3$$ExternalSyntheticLambda0 = new ToColdFlowKt$toColdConflatedFlow$3$$ExternalSyntheticLambda0(2);
                toColdFlowKt$toColdConflatedFlow$3$$ExternalSyntheticLambda0.f$0 = function1;
                toColdFlowKt$toColdConflatedFlow$3$$ExternalSyntheticLambda0.f$1 = nameData;
                toColdFlowKt$toColdConflatedFlow$3$$ExternalSyntheticLambda0.f$2 = producerScope;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.label = 1;
                if (kairosNetwork.activateSpec(nameData, toColdFlowKt$toColdConflatedFlow$3$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.kairos.ToColdFlowKt$toColdConflatedFlow$8, reason: invalid class name */
    final class AnonymousClass8 extends SuspendLambda implements Function2 {
        final /* synthetic */ NameData $nameData;
        final /* synthetic */ KairosNetwork $network;
        final /* synthetic */ Function1 $this_toColdConflatedFlow;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass8(KairosNetwork kairosNetwork, NameData nameData, Function1 function1, Continuation continuation) {
            super(2, continuation);
            this.$network = kairosNetwork;
            this.$nameData = nameData;
            this.$this_toColdConflatedFlow = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass8 anonymousClass8 = new AnonymousClass8(this.$network, this.$nameData, this.$this_toColdConflatedFlow, continuation);
            anonymousClass8.L$0 = obj;
            return anonymousClass8;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass8) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope = (ProducerScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                KairosNetwork kairosNetwork = this.$network;
                NameData nameData = this.$nameData;
                Function1 function1 = this.$this_toColdConflatedFlow;
                ToColdFlowKt$toColdConflatedFlow$3$$ExternalSyntheticLambda0 toColdFlowKt$toColdConflatedFlow$3$$ExternalSyntheticLambda0 = new ToColdFlowKt$toColdConflatedFlow$3$$ExternalSyntheticLambda0(3);
                toColdFlowKt$toColdConflatedFlow$3$$ExternalSyntheticLambda0.f$1 = nameData;
                toColdFlowKt$toColdConflatedFlow$3$$ExternalSyntheticLambda0.f$0 = function1;
                toColdFlowKt$toColdConflatedFlow$3$$ExternalSyntheticLambda0.f$2 = producerScope;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.label = 1;
                if (kairosNetwork.activateSpec(nameData, toColdFlowKt$toColdConflatedFlow$3$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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

    public static final <A> Flow eventsSpecToColdConflatedFlow(Function1 function1, KairosNetwork kairosNetwork, NameTag nameTag) {
        return FlowKt.conflate(FlowKt.channelFlow(new AnonymousClass3(kairosNetwork, TaggingKt.toNameData(nameTag, "BuildSpec<Events>.toColdConflatedFlow"), function1, null)));
    }

    public static final <A> Flow stateSpecToColdConflatedFlow(Function1 function1, KairosNetwork kairosNetwork, NameTag nameTag) {
        return FlowKt.conflate(FlowKt.channelFlow(new AnonymousClass4(kairosNetwork, TaggingKt.toNameData(nameTag, "BuildSpec<State>.toColdConflatedFlow"), function1, null)));
    }

    public static final <A> Flow statefulFlowToColdConflatedFlow(Function1 function1, KairosNetwork kairosNetwork, NameTag nameTag) {
        return FlowKt.conflate(FlowKt.channelFlow(new AnonymousClass7(kairosNetwork, TaggingKt.toNameData(nameTag, "Stateful<Events>.toColdConflatedFlow"), function1, null)));
    }

    public static final <A> Flow statefulStateToColdConflatedFlow(Function1 function1, KairosNetwork kairosNetwork, NameTag nameTag) {
        return FlowKt.conflate(FlowKt.channelFlow(new AnonymousClass8(kairosNetwork, TaggingKt.toNameData(nameTag, "Stateful<State>.toColdConflatedFlow"), function1, null)));
    }

    public static final <A> Flow toColdConflatedFlow(Events events, KairosNetwork kairosNetwork, NameTag nameTag) {
        return FlowKt.conflate(FlowKt.channelFlow(new AnonymousClass1(kairosNetwork, TaggingKt.toNameData(nameTag, "Events.toColdConflatedFlow"), events, null)));
    }

    public static final <A> Flow transactionalFlowToColdConflatedFlow(Transactional transactional, KairosNetwork kairosNetwork, NameTag nameTag) {
        return FlowKt.conflate(FlowKt.channelFlow(new AnonymousClass5(kairosNetwork, TaggingKt.toNameData(nameTag, "Transactional<Events>.toColdConflatedFlow"), transactional, null)));
    }

    public static final <A> Flow transactionalStateToColdConflatedFlow(Transactional transactional, KairosNetwork kairosNetwork, NameTag nameTag) {
        return FlowKt.conflate(FlowKt.channelFlow(new AnonymousClass6(kairosNetwork, TaggingKt.toNameData(nameTag, "Transactional<State>.toColdConflatedFlow"), transactional, null)));
    }

    public static final <A> Flow toColdConflatedFlow(State state, KairosNetwork kairosNetwork, NameTag nameTag) {
        return FlowKt.conflate(FlowKt.channelFlow(new AnonymousClass2(kairosNetwork, TaggingKt.toNameData(nameTag, "State.toColdConflatedFlow"), state, null)));
    }
}
