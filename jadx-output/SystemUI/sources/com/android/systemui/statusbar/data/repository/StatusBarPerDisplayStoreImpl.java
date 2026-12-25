package com.android.systemui.statusbar.data.repository;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.display.data.repository.DisplayRepository;
import com.android.systemui.display.data.repository.PerDisplayStoreImpl;
import com.android.systemui.util.kotlin.FlowKt;
import java.lang.invoke.VarHandle;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class StatusBarPerDisplayStoreImpl extends PerDisplayStoreImpl {
    private final CoroutineScope backgroundApplicationScope;
    private final DisplayRepository displayRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.data.repository.StatusBarPerDisplayStoreImpl$start$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.data.repository.StatusBarPerDisplayStoreImpl$start$1$1, reason: invalid class name and collision with other inner class name */
        final class C04531 extends SuspendLambda implements Function3 {
            /* synthetic */ Object L$0;
            /* synthetic */ Object L$1;
            int label;

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                C04531 c04531 = new C04531(3, (Continuation) obj3);
                c04531.L$0 = (Set) obj;
                c04531.L$1 = (Set) obj2;
                return c04531.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Set set = (Set) this.L$0;
                Set set2 = (Set) this.L$1;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    return SetsKt___SetsKt.minus(set, (Iterable) set2);
                }
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.data.repository.StatusBarPerDisplayStoreImpl$start$1$2, reason: invalid class name */
        public final class AnonymousClass2 implements FlowCollector {
            public /* synthetic */ StatusBarPerDisplayStoreImpl this$0;

            /* JADX WARN: Removed duplicated region for block: B:17:0x005b  */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x00aa -> B:23:0x00ab). Please report as a decompilation issue!!! */
            @Override // kotlinx.coroutines.flow.FlowCollector
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.util.Set r11, kotlin.coroutines.Continuation r12) {
                /*
                    r10 = this;
                    boolean r0 = r12 instanceof com.android.systemui.statusbar.data.repository.StatusBarPerDisplayStoreImpl$start$1$2$emit$1
                    if (r0 == 0) goto L13
                    r0 = r12
                    com.android.systemui.statusbar.data.repository.StatusBarPerDisplayStoreImpl$start$1$2$emit$1 r0 = (com.android.systemui.statusbar.data.repository.StatusBarPerDisplayStoreImpl$start$1$2$emit$1) r0
                    int r1 = r0.label
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.label = r1
                    goto L18
                L13:
                    com.android.systemui.statusbar.data.repository.StatusBarPerDisplayStoreImpl$start$1$2$emit$1 r0 = new com.android.systemui.statusbar.data.repository.StatusBarPerDisplayStoreImpl$start$1$2$emit$1
                    r0.<init>(r10, r12)
                L18:
                    java.lang.Object r12 = r0.result
                    java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r2 = r0.label
                    r3 = 1
                    r4 = 0
                    if (r2 == 0) goto L44
                    if (r2 != r3) goto L3d
                    int r10 = r0.I$0
                    java.lang.Object r11 = r0.L$3
                    java.util.Iterator r11 = (java.util.Iterator) r11
                    java.lang.Object r2 = r0.L$2
                    com.android.systemui.statusbar.data.repository.StatusBarPerDisplayStoreImpl r2 = (com.android.systemui.statusbar.data.repository.StatusBarPerDisplayStoreImpl) r2
                    java.lang.Object r5 = r0.L$1
                    java.lang.Iterable r5 = (java.lang.Iterable) r5
                    java.lang.Object r6 = r0.L$0
                    java.util.Set r6 = (java.util.Set) r6
                    kotlin.ResultKt.throwOnFailure(r12)
                    goto Lab
                L3d:
                    java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                    okio.Path$$ExternalSyntheticBUOutline0.m$1(r10)
                    r10 = 0
                    return r10
                L44:
                    kotlin.ResultKt.throwOnFailure(r12)
                    r12 = r11
                    java.lang.Iterable r12 = (java.lang.Iterable) r12
                    com.android.systemui.statusbar.data.repository.StatusBarPerDisplayStoreImpl r10 = r10.this$0
                    java.util.Iterator r2 = r12.iterator()
                    r5 = r12
                    r12 = r11
                    r11 = r2
                    r2 = r10
                    r10 = r4
                L55:
                    boolean r6 = r11.hasNext()
                    if (r6 == 0) goto Lad
                    java.lang.Object r6 = r11.next()
                    r7 = r6
                    java.lang.Number r7 = (java.lang.Number) r7
                    int r7 = r7.intValue()
                    java.util.concurrent.ConcurrentHashMap r8 = r2.getPerDisplayInstances()
                    java.lang.Integer r9 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r7)
                    java.lang.Object r8 = r8.remove(r9)
                    if (r8 == 0) goto L55
                    r2.logRemovalAction(r7)
                    java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r12)
                    r0.L$0 = r9
                    java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
                    r0.L$1 = r9
                    r0.L$2 = r2
                    r0.L$3 = r11
                    java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
                    r0.L$4 = r6
                    java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                    r0.L$5 = r6
                    java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                    r0.L$6 = r6
                    r0.I$0 = r10
                    r0.I$1 = r7
                    r0.I$2 = r4
                    r0.I$3 = r4
                    r0.label = r3
                    java.lang.Object r6 = r2.onDisplayRemovalAction(r8, r0)
                    if (r6 != r1) goto Laa
                    return r1
                Laa:
                    r6 = r12
                Lab:
                    r12 = r6
                    goto L55
                Lad:
                    kotlin.Unit r10 = kotlin.Unit.INSTANCE
                    return r10
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.data.repository.StatusBarPerDisplayStoreImpl.AnonymousClass1.AnonymousClass2.emit(java.util.Set, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return StatusBarPerDisplayStoreImpl.this.new AnonymousClass1(continuation);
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
                Flow flowPairwiseBy = FlowKt.pairwiseBy(StatusBarPerDisplayStoreImpl.this.displayRepository.getDisplayIdsWithSystemDecorations(), new C04531(3, null));
                StatusBarPerDisplayStoreImpl statusBarPerDisplayStoreImpl = StatusBarPerDisplayStoreImpl.this;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.this$0 = statusBarPerDisplayStoreImpl;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flowPairwiseBy.collect(anonymousClass2, this) == coroutine_suspended) {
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

    public StatusBarPerDisplayStoreImpl(CoroutineScope coroutineScope, DisplayRepository displayRepository) {
        super(coroutineScope, displayRepository);
        this.backgroundApplicationScope = coroutineScope;
        this.displayRepository = displayRepository;
    }

    @Override // com.android.systemui.display.data.repository.PerDisplayStoreImpl, com.android.systemui.CoreStartable
    public final void start() {
        CoroutineTracingKt.launchTraced$default(this.backgroundApplicationScope, Bundler$$ExternalSyntheticOutline0.m("StatusBarPerDisplayStore#<", getInstanceClass().getSimpleName(), ">start"), null, null, new AnonymousClass1(null), 6);
    }
}
