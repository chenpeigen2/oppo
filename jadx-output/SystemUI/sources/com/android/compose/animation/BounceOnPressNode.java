package com.android.compose.animation;

import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.foundation.interaction.PressInteraction;
import androidx.compose.ui.Modifier;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class BounceOnPressNode extends Modifier.Node {
    private Bounceable bounceable;
    private Job collectionJob;
    private InteractionSource interactionSource;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.compose.animation.BounceOnPressNode$launchCollectionJob$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.compose.animation.BounceOnPressNode$launchCollectionJob$1$1, reason: invalid class name and collision with other inner class name */
        final class C00571 extends SuspendLambda implements Function2 {
            final /* synthetic */ List<PressInteraction.Press> $pressInteractions;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ BounceOnPressNode this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.compose.animation.BounceOnPressNode$launchCollectionJob$1$1$2, reason: invalid class name */
            final class AnonymousClass2 extends SuspendLambda implements Function2 {
                final /* synthetic */ CoroutineScope $$this$launch;
                /* synthetic */ boolean Z$0;
                int label;
                final /* synthetic */ BounceOnPressNode this$0;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.compose.animation.BounceOnPressNode$launchCollectionJob$1$1$2$1, reason: invalid class name and collision with other inner class name */
                final class C00581 extends SuspendLambda implements Function2 {
                    int label;
                    final /* synthetic */ BounceOnPressNode this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C00581(BounceOnPressNode bounceOnPressNode, Continuation continuation) {
                        super(2, continuation);
                        this.this$0 = bounceOnPressNode;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new C00581(this.this$0, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((C00581) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            Bounceable bounceable = this.this$0.getBounceable();
                            this.label = 1;
                            if (bounceable.animateExpansion(this) == coroutine_suspended) {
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
                public AnonymousClass2(CoroutineScope coroutineScope, BounceOnPressNode bounceOnPressNode, Continuation continuation) {
                    super(2, continuation);
                    this.$$this$launch = coroutineScope;
                    this.this$0 = bounceOnPressNode;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$$this$launch, this.this$0, continuation);
                    anonymousClass2.Z$0 = ((Boolean) obj).booleanValue();
                    return anonymousClass2;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Boolean bool = (Boolean) obj;
                    bool.booleanValue();
                    return ((AnonymousClass2) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    boolean z = this.Z$0;
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        if (z) {
                            BuildersKt.launch$default(this.$$this$launch, null, null, new C00581(this.this$0, null), 3);
                        } else {
                            Bounceable bounceable = this.this$0.getBounceable();
                            this.Z$0 = z;
                            this.label = 1;
                            if (bounceable.animateToRest(this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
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
            public C00571(BounceOnPressNode bounceOnPressNode, List list, Continuation continuation) {
                super(2, continuation);
                this.this$0 = bounceOnPressNode;
                this.$pressInteractions = list;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C00571 c00571 = new C00571(this.this$0, this.$pressInteractions, continuation);
                c00571.L$0 = obj;
                return c00571;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00571) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow interactions = ((MutableInteractionSourceImpl) this.this$0.getInteractionSource()).getInteractions();
                    List<PressInteraction.Press> list = this.$pressInteractions;
                    BounceOnPressNode$launchCollectionJob$1$1$invokeSuspend$$inlined$map$1 bounceOnPressNode$launchCollectionJob$1$1$invokeSuspend$$inlined$map$1 = new BounceOnPressNode$launchCollectionJob$1$1$invokeSuspend$$inlined$map$1();
                    bounceOnPressNode$launchCollectionJob$1$1$invokeSuspend$$inlined$map$1.$this_unsafeTransform$inlined = interactions;
                    bounceOnPressNode$launchCollectionJob$1$1$invokeSuspend$$inlined$map$1.$pressInteractions$inlined = list;
                    VarHandle.storeStoreFence();
                    Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(bounceOnPressNode$launchCollectionJob$1$1$invokeSuspend$$inlined$map$1);
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(coroutineScope, this.this$0, null);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.label = 1;
                    if (FlowKt.collectLatest(flowDistinctUntilChanged, anonymousClass2, this) == coroutine_suspended) {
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

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = BounceOnPressNode.this.new AnonymousClass1(continuation);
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
            BuildersKt.launch$default(coroutineScope, null, null, new C00571(BounceOnPressNode.this, new ArrayList(), null), 3);
            return Unit.INSTANCE;
        }
    }

    public BounceOnPressNode(Bounceable bounceable, InteractionSource interactionSource) {
        this.bounceable = bounceable;
        this.interactionSource = interactionSource;
    }

    public final Bounceable getBounceable() {
        return this.bounceable;
    }

    public final InteractionSource getInteractionSource() {
        return this.interactionSource;
    }

    public final void launchCollectionJob() {
        Job job = this.collectionJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        this.collectionJob = BuildersKt.launch$default(getCoroutineScope(), null, null, new AnonymousClass1(null), 3);
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onAttach() {
        launchCollectionJob();
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onDetach() {
        Job job = this.collectionJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        this.collectionJob = null;
    }

    public final void setBounceable(Bounceable bounceable) {
        this.bounceable = bounceable;
    }

    public final void setInteractionSource(InteractionSource interactionSource) {
        this.interactionSource = interactionSource;
    }
}
