package com.android.systemui;

import com.android.systemui.kairos.CoalescingPolicy;
import com.android.systemui.kairos.KairosNetwork;
import com.android.systemui.kairos.KairosNetworkKt;
import com.android.systemui.kairos.RootKairosNetwork;
import com.android.systemui.kairos.util.NameTag;
import com.android.systemui.kairos.util.TaggingKt;
import java.lang.invoke.VarHandle;
import java.util.Set;
import javax.inject.Provider;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KairosCoreStartable implements CoreStartable, KairosNetwork {
    private final Provider activatables;
    private final CoroutineScope appScope;
    private final CompletableDeferred started;
    private final RootKairosNetwork unwrappedNetwork;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.KairosCoreStartable$activateSpec$1, reason: invalid class name */
    /* loaded from: classes5.dex */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return KairosCoreStartable.this.activateSpec(null, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.KairosCoreStartable$start$1, reason: invalid class name and case insensitive filesystem */
    final class C11751 extends SuspendLambda implements Function2 {
        Object L$0;
        int label;

        public C11751(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KairosCoreStartable.this.new C11751(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C11751) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Set set = (Set) KairosCoreStartable.this.activatables.get();
                RootKairosNetwork rootKairosNetwork = KairosCoreStartable.this.unwrappedNetwork;
                NameTag nameTag = TaggingKt.nameTag("KairosCoreStartable");
                KairosCoreStartable kairosCoreStartable = KairosCoreStartable.this;
                KairosCoreStartable$start$1$$ExternalSyntheticLambda0 kairosCoreStartable$start$1$$ExternalSyntheticLambda0 = new KairosCoreStartable$start$1$$ExternalSyntheticLambda0();
                kairosCoreStartable$start$1$$ExternalSyntheticLambda0.f$0 = set;
                kairosCoreStartable$start$1$$ExternalSyntheticLambda0.f$1 = kairosCoreStartable;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(set);
                this.label = 1;
                if (rootKairosNetwork.activateSpec(nameTag, kairosCoreStartable$start$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.KairosCoreStartable$transact$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes5.dex */
    final class C11761<R> extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C11761(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return KairosCoreStartable.this.transact(null, this);
        }
    }

    public KairosCoreStartable(CoroutineScope coroutineScope, Provider provider, CoroutineDispatcher coroutineDispatcher) {
        RootKairosNetwork rootKairosNetworkLaunchKairosNetwork = KairosNetworkKt.launchKairosNetwork(coroutineScope, coroutineDispatcher, CoalescingPolicy.Eager);
        this.appScope = coroutineScope;
        this.activatables = provider;
        this.unwrappedNetwork = rootKairosNetworkLaunchKairosNetwork;
        this.started = CompletableDeferredKt.CompletableDeferred((Job) null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x006e, code lost:
    
        if (r5.activateSpec(r6, r7, r0) == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.kairos.KairosNetwork
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object activateSpec(com.android.systemui.kairos.util.NameTag r6, kotlin.jvm.functions.Function1 r7, kotlin.coroutines.Continuation r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.android.systemui.KairosCoreStartable.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r8
            com.android.systemui.KairosCoreStartable$activateSpec$1 r0 = (com.android.systemui.KairosCoreStartable.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.KairosCoreStartable$activateSpec$1 r0 = new com.android.systemui.KairosCoreStartable$activateSpec$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L48
            if (r2 == r4) goto L3b
            if (r2 != r3) goto L34
            java.lang.Object r5 = r0.L$1
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            java.lang.Object r5 = r0.L$0
            com.android.systemui.kairos.util.NameTag r5 = (com.android.systemui.kairos.util.NameTag) r5
            kotlin.ResultKt.throwOnFailure(r8)
            goto L71
        L34:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            r5 = 0
            return r5
        L3b:
            java.lang.Object r6 = r0.L$1
            r7 = r6
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            java.lang.Object r6 = r0.L$0
            com.android.systemui.kairos.util.NameTag r6 = (com.android.systemui.kairos.util.NameTag) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5a
        L48:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.CompletableDeferred r8 = r5.started
            r0.L$0 = r6
            r0.L$1 = r7
            r0.label = r4
            java.lang.Object r8 = r8.await(r0)
            if (r8 != r1) goto L5a
            goto L70
        L5a:
            com.android.systemui.kairos.RootKairosNetwork r5 = r5.unwrappedNetwork
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$0 = r8
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$1 = r8
            r0.label = r3
            java.lang.Object r5 = r5.activateSpec(r6, r7, r0)
            if (r5 != r1) goto L71
        L70:
            return r1
        L71:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.KairosCoreStartable.activateSpec(com.android.systemui.kairos.util.NameTag, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        BuildersKt.launch$default(this.appScope, null, null, new C11751(null), 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.kairos.KairosNetwork
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <R> java.lang.Object transact(kotlin.jvm.functions.Function1 r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.android.systemui.KairosCoreStartable.C11761
            if (r0 == 0) goto L13
            r0 = r7
            com.android.systemui.KairosCoreStartable$transact$1 r0 = (com.android.systemui.KairosCoreStartable.C11761) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.KairosCoreStartable$transact$1 r0 = new com.android.systemui.KairosCoreStartable$transact$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3f
            if (r2 == r4) goto L37
            if (r2 != r3) goto L30
            java.lang.Object r5 = r0.L$0
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            kotlin.ResultKt.throwOnFailure(r7)
            return r7
        L30:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            r5 = 0
            return r5
        L37:
            java.lang.Object r6 = r0.L$0
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L4f
        L3f:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlinx.coroutines.CompletableDeferred r7 = r5.started
            r0.L$0 = r6
            r0.label = r4
            java.lang.Object r7 = r7.await(r0)
            if (r7 != r1) goto L4f
            goto L5f
        L4f:
            com.android.systemui.kairos.RootKairosNetwork r5 = r5.unwrappedNetwork
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$0 = r7
            r0.label = r3
            java.lang.Object r5 = r5.transact(r6, r0)
            if (r5 != r1) goto L60
        L5f:
            return r1
        L60:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.KairosCoreStartable.transact(kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
