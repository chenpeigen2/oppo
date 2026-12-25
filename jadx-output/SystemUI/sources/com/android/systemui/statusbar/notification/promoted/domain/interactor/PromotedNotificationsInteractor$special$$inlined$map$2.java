package com.android.systemui.statusbar.notification.promoted.domain.interactor;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class PromotedNotificationsInteractor$special$$inlined$map$2 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.promoted.domain.interactor.PromotedNotificationsInteractor$special$$inlined$map$2$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;

        /* renamed from: com.android.systemui.statusbar.notification.promoted.domain.interactor.PromotedNotificationsInteractor$special$$inlined$map$2$2$1, reason: invalid class name */
        public final class AnonymousClass1 extends ContinuationImpl {
            int I$0;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            int label;
            /* synthetic */ Object result;

            public AnonymousClass1(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return AnonymousClass2.this.emit(null, this);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
            /*
                r7 = this;
                boolean r0 = r9 instanceof com.android.systemui.statusbar.notification.promoted.domain.interactor.PromotedNotificationsInteractor$special$$inlined$map$2.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r9
                com.android.systemui.statusbar.notification.promoted.domain.interactor.PromotedNotificationsInteractor$special$$inlined$map$2$2$1 r0 = (com.android.systemui.statusbar.notification.promoted.domain.interactor.PromotedNotificationsInteractor$special$$inlined$map$2.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.statusbar.notification.promoted.domain.interactor.PromotedNotificationsInteractor$special$$inlined$map$2$2$1 r0 = new com.android.systemui.statusbar.notification.promoted.domain.interactor.PromotedNotificationsInteractor$special$$inlined$map$2$2$1
                r0.<init>(r9)
            L18:
                java.lang.Object r9 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L38
                if (r2 != r3) goto L31
                java.lang.Object r7 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r7 = (kotlinx.coroutines.flow.FlowCollector) r7
                java.lang.Object r7 = r0.L$1
                com.android.systemui.statusbar.notification.promoted.domain.interactor.PromotedNotificationsInteractor$special$$inlined$map$2$2$1 r7 = (com.android.systemui.statusbar.notification.promoted.domain.interactor.PromotedNotificationsInteractor$special$$inlined$map$2.AnonymousClass2.AnonymousClass1) r7
                kotlin.ResultKt.throwOnFailure(r9)
                goto L92
            L31:
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
                r7 = 0
                return r7
            L38:
                kotlin.ResultKt.throwOnFailure(r9)
                kotlinx.coroutines.flow.FlowCollector r7 = r7.$this_unsafeFlow
                r9 = r8
                java.util.List r9 = (java.util.List) r9
                java.lang.Iterable r9 = (java.lang.Iterable) r9
                java.util.ArrayList r2 = new java.util.ArrayList
                r4 = 10
                int r4 = kotlin.collections.CollectionsKt__IterablesKt.collectionSizeOrDefault(r9, r4)
                r2.<init>(r4)
                java.util.Iterator r9 = r9.iterator()
            L51:
                boolean r4 = r9.hasNext()
                if (r4 == 0) goto L6e
                java.lang.Object r4 = r9.next()
                com.android.systemui.statusbar.chips.notification.domain.model.NotificationChipModel r4 = (com.android.systemui.statusbar.chips.notification.domain.model.NotificationChipModel) r4
                com.android.systemui.statusbar.notification.promoted.domain.interactor.PromotedNotificationsInteractor$NotifAndPromotedContent r5 = new com.android.systemui.statusbar.notification.promoted.domain.interactor.PromotedNotificationsInteractor$NotifAndPromotedContent
                java.lang.String r6 = r4.getKey()
                com.android.systemui.statusbar.notification.promoted.shared.model.PromotedNotificationContentModels r4 = r4.getPromotedContent()
                r5.<init>(r6, r4)
                r2.add(r5)
                goto L51
            L6e:
                java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                r0.L$0 = r9
                java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r0.L$1 = r9
                java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                r0.L$2 = r8
                java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                r0.L$3 = r8
                r8 = 0
                r0.I$0 = r8
                r0.label = r3
                java.lang.Object r7 = r7.emit(r2, r0)
                if (r7 != r1) goto L92
                return r1
            L92:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.promoted.domain.interactor.PromotedNotificationsInteractor$special$$inlined$map$2.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ PromotedNotificationsInteractor$special$$inlined$map$2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                Flow flow = this.$this_unsafeTransform$inlined;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect = flow.collect(anonymousClass2, continuation);
                if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 1:
                Flow flow2 = this.$this_unsafeTransform$inlined;
                PromotedNotificationsInteractor$special$$inlined$map$3$2 promotedNotificationsInteractor$special$$inlined$map$3$2 = new PromotedNotificationsInteractor$special$$inlined$map$3$2();
                promotedNotificationsInteractor$special$$inlined$map$3$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect2 = flow2.collect(promotedNotificationsInteractor$special$$inlined$map$3$2, continuation);
                if (objCollect2 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 2:
                Flow flow3 = this.$this_unsafeTransform$inlined;
                PromotedNotificationsInteractor$special$$inlined$map$4$2 promotedNotificationsInteractor$special$$inlined$map$4$2 = new PromotedNotificationsInteractor$special$$inlined$map$4$2();
                promotedNotificationsInteractor$special$$inlined$map$4$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect3 = flow3.collect(promotedNotificationsInteractor$special$$inlined$map$4$2, continuation);
                if (objCollect3 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            default:
                StateFlow stateFlow = (StateFlow) this.$this_unsafeTransform$inlined;
                PromotedNotificationsInteractor$special$$inlined$map$1$2 promotedNotificationsInteractor$special$$inlined$map$1$2 = new PromotedNotificationsInteractor$special$$inlined$map$1$2();
                promotedNotificationsInteractor$special$$inlined$map$1$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect4 = stateFlow.collect(promotedNotificationsInteractor$special$$inlined$map$1$2, continuation);
                if (objCollect4 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
