package com.android.systemui.statusbar.notification.stack.domain.interactor;

import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SharedNotificationContainerInteractor$special$$inlined$map$1 implements Flow {
    public /* synthetic */ Lazy $largeScreenHeaderHelperLazy$inlined;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;
    public /* synthetic */ SharedNotificationContainerInteractor this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.domain.interactor.SharedNotificationContainerInteractor$special$$inlined$map$1$2, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ Lazy $largeScreenHeaderHelperLazy$inlined;
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ SharedNotificationContainerInteractor this$0;

        /* renamed from: com.android.systemui.statusbar.notification.stack.domain.interactor.SharedNotificationContainerInteractor$special$$inlined$map$1$2$1, reason: invalid class name */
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

        /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(java.lang.Object r17, kotlin.coroutines.Continuation r18) throws android.content.res.Resources.NotFoundException {
            /*
                r16 = this;
                r0 = r16
                r1 = r18
                com.android.systemui.statusbar.notification.stack.domain.interactor.SharedNotificationContainerInteractor r2 = r0.this$0
                boolean r3 = r1 instanceof com.android.systemui.statusbar.notification.stack.domain.interactor.SharedNotificationContainerInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r3 == 0) goto L19
                r3 = r1
                com.android.systemui.statusbar.notification.stack.domain.interactor.SharedNotificationContainerInteractor$special$$inlined$map$1$2$1 r3 = (com.android.systemui.statusbar.notification.stack.domain.interactor.SharedNotificationContainerInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r3
                int r4 = r3.label
                r5 = -2147483648(0xffffffff80000000, float:-0.0)
                r6 = r4 & r5
                if (r6 == 0) goto L19
                int r4 = r4 - r5
                r3.label = r4
                goto L1e
            L19:
                com.android.systemui.statusbar.notification.stack.domain.interactor.SharedNotificationContainerInteractor$special$$inlined$map$1$2$1 r3 = new com.android.systemui.statusbar.notification.stack.domain.interactor.SharedNotificationContainerInteractor$special$$inlined$map$1$2$1
                r3.<init>(r1)
            L1e:
                java.lang.Object r1 = r3.result
                java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r5 = r3.label
                r6 = 1
                if (r5 == 0) goto L3f
                if (r5 != r6) goto L38
                java.lang.Object r0 = r3.L$3
                kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
                java.lang.Object r0 = r3.L$1
                com.android.systemui.statusbar.notification.stack.domain.interactor.SharedNotificationContainerInteractor$special$$inlined$map$1$2$1 r0 = (com.android.systemui.statusbar.notification.stack.domain.interactor.SharedNotificationContainerInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                kotlin.ResultKt.throwOnFailure(r1)
                goto Ld0
            L38:
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r0)
                r0 = 0
                return r0
            L3f:
                kotlin.ResultKt.throwOnFailure(r1)
                kotlinx.coroutines.flow.FlowCollector r1 = r0.$this_unsafeFlow
                r5 = r17
                kotlin.Unit r5 = (kotlin.Unit) r5
                dagger.Lazy r5 = com.android.systemui.statusbar.notification.stack.domain.interactor.SharedNotificationContainerInteractor.access$getSplitShadeStateController$p(r2)
                java.lang.Object r5 = r5.get()
                com.android.systemui.statusbar.policy.SplitShadeStateController r5 = (com.android.systemui.statusbar.policy.SplitShadeStateController) r5
                android.content.Context r7 = com.android.systemui.statusbar.notification.stack.domain.interactor.SharedNotificationContainerInteractor.access$getContext$p(r2)
                android.content.res.Resources r7 = r7.getResources()
                boolean r14 = r5.shouldUseSplitNotificationShade(r7)
                android.content.Context r5 = com.android.systemui.statusbar.notification.stack.domain.interactor.SharedNotificationContainerInteractor.access$getContext$p(r2)
                android.content.res.Resources r5 = r5.getResources()
                com.android.systemui.statusbar.notification.stack.domain.interactor.SharedNotificationContainerInteractor$ConfigurationBasedDimensions r8 = new com.android.systemui.statusbar.notification.stack.domain.interactor.SharedNotificationContainerInteractor$ConfigurationBasedDimensions
                r7 = 2131034255(0x7f05008f, float:1.7679022E38)
                boolean r15 = r5.getBoolean(r7)
                r7 = 2131170775(0x7f0715d7, float:1.7955918E38)
                int r9 = r5.getDimensionPixelSize(r7)
                r7 = 2131170774(0x7f0715d6, float:1.7955916E38)
                int r10 = r5.getDimensionPixelSize(r7)
                r7 = 2131170776(0x7f0715d8, float:1.795592E38)
                int r11 = r5.getDimensionPixelSize(r7)
                dagger.Lazy r0 = r0.$largeScreenHeaderHelperLazy$inlined
                java.lang.Object r0 = r0.get()
                com.android.systemui.shade.LargeScreenHeaderHelper r0 = (com.android.systemui.shade.LargeScreenHeaderHelper) r0
                int r12 = r0.getLargeScreenHeaderHeight()
                r0 = 2131168721(0x7f070dd1, float:1.7951752E38)
                int r13 = r5.getDimensionPixelSize(r0)
                r8.<init>(r9, r10, r11, r12, r13, r14, r15)
                dagger.Lazy r0 = com.android.systemui.statusbar.notification.stack.domain.interactor.SharedNotificationContainerInteractor.access$getOplusNotificationContainerEx$p(r2)
                java.lang.Object r0 = r0.get()
                com.oplus.systemui.notification.container.OplusNotificationContainerEx r0 = (com.oplus.systemui.notification.container.OplusNotificationContainerEx) r0
                android.content.Context r2 = com.android.systemui.statusbar.notification.stack.domain.interactor.SharedNotificationContainerInteractor.access$getContext$p(r2)
                com.android.systemui.statusbar.notification.stack.domain.interactor.SharedNotificationContainerInteractor$ConfigurationBasedDimensions r0 = r0.onConfigurationBasedDimensions(r2, r8)
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r17)
                r3.L$0 = r2
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r3)
                r3.L$1 = r2
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r17)
                r3.L$2 = r2
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
                r3.L$3 = r2
                r2 = 0
                r3.I$0 = r2
                r3.label = r6
                java.lang.Object r0 = r1.emit(r0, r3)
                if (r0 != r4) goto Ld0
                return r4
            Ld0:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.stack.domain.interactor.SharedNotificationContainerInteractor$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        Flow flow = this.$this_unsafeTransform$inlined;
        SharedNotificationContainerInteractor sharedNotificationContainerInteractor = this.this$0;
        Lazy lazy = this.$largeScreenHeaderHelperLazy$inlined;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.this$0 = sharedNotificationContainerInteractor;
        anonymousClass2.$largeScreenHeaderHelperLazy$inlined = lazy;
        VarHandle.storeStoreFence();
        Object objCollect = flow.collect(anonymousClass2, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
