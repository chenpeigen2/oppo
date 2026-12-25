package com.android.systemui.statusbar.notification.domain.interactor;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ActiveNotificationsInteractor$special$$inlined$map$1 implements Flow {
    public /* synthetic */ MutableStateFlow $this_unsafeTransform$inlined;
    public /* synthetic */ ActiveNotificationsInteractor this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.domain.interactor.ActiveNotificationsInteractor$special$$inlined$map$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ ActiveNotificationsInteractor this$0;

        /* renamed from: com.android.systemui.statusbar.notification.domain.interactor.ActiveNotificationsInteractor$special$$inlined$map$1$2$1, reason: invalid class name */
        /* loaded from: classes.dex */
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
        public final java.lang.Object emit(java.lang.Object r9, kotlin.coroutines.Continuation r10) {
            /*
                r8 = this;
                boolean r0 = r10 instanceof com.android.systemui.statusbar.notification.domain.interactor.ActiveNotificationsInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r10
                com.android.systemui.statusbar.notification.domain.interactor.ActiveNotificationsInteractor$special$$inlined$map$1$2$1 r0 = (com.android.systemui.statusbar.notification.domain.interactor.ActiveNotificationsInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.statusbar.notification.domain.interactor.ActiveNotificationsInteractor$special$$inlined$map$1$2$1 r0 = new com.android.systemui.statusbar.notification.domain.interactor.ActiveNotificationsInteractor$special$$inlined$map$1$2$1
                r0.<init>(r10)
            L18:
                java.lang.Object r10 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 0
                r4 = 1
                if (r2 == 0) goto L39
                if (r2 != r4) goto L33
                java.lang.Object r8 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r8 = (kotlinx.coroutines.flow.FlowCollector) r8
                java.lang.Object r8 = r0.L$1
                com.android.systemui.statusbar.notification.domain.interactor.ActiveNotificationsInteractor$special$$inlined$map$1$2$1 r8 = (com.android.systemui.statusbar.notification.domain.interactor.ActiveNotificationsInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r8
                kotlin.ResultKt.throwOnFailure(r10)
                goto Lb0
            L33:
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
                return r3
            L39:
                kotlin.ResultKt.throwOnFailure(r10)
                kotlinx.coroutines.flow.FlowCollector r8 = r8.$this_unsafeFlow
                r10 = r9
                com.android.systemui.statusbar.notification.data.repository.ActiveNotificationsStore r10 = (com.android.systemui.statusbar.notification.data.repository.ActiveNotificationsStore) r10
                java.util.List r2 = r10.getRenderList()
                java.lang.Iterable r2 = (java.lang.Iterable) r2
                java.util.ArrayList r5 = new java.util.ArrayList
                r5.<init>()
                java.util.Iterator r2 = r2.iterator()
            L50:
                boolean r6 = r2.hasNext()
                if (r6 == 0) goto L8c
                java.lang.Object r6 = r2.next()
                com.android.systemui.statusbar.notification.data.repository.ActiveNotificationsStore$Key r6 = (com.android.systemui.statusbar.notification.data.repository.ActiveNotificationsStore.Key) r6
                com.android.systemui.statusbar.notification.shared.ActivePipelineEntryModel r7 = r10.get(r6)
                if (r7 == 0) goto L84
                boolean r6 = r7 instanceof com.android.systemui.statusbar.notification.shared.ActiveNotificationGroupModel
                if (r6 == 0) goto L6d
                com.android.systemui.statusbar.notification.shared.ActiveNotificationGroupModel r7 = (com.android.systemui.statusbar.notification.shared.ActiveNotificationGroupModel) r7
                com.android.systemui.statusbar.notification.shared.ActiveNotificationModel r6 = r7.getSummary()
                goto L7a
            L6d:
                boolean r6 = r7 instanceof com.android.systemui.statusbar.notification.shared.ActiveNotificationModel
                if (r6 == 0) goto L75
                r6 = r7
                com.android.systemui.statusbar.notification.shared.ActiveNotificationModel r6 = (com.android.systemui.statusbar.notification.shared.ActiveNotificationModel) r6
                goto L7a
            L75:
                boolean r6 = r7 instanceof com.android.systemui.statusbar.notification.shared.ActiveBundleModel
                if (r6 == 0) goto L80
                r6 = r3
            L7a:
                if (r6 == 0) goto L50
                r5.add(r6)
                goto L50
            L80:
                kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m()
                return r3
            L84:
                java.lang.String r8 = "Could not find entry with key="
                java.lang.String r9 = " in active notif store."
                com.android.systemui.compose.ComposeInitializer$$ExternalSyntheticBUOutline0.m(r8, r6, r9)
                return r3
            L8c:
                java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
                r0.L$0 = r10
                java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r0.L$1 = r10
                java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
                r0.L$2 = r9
                java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                r0.L$3 = r9
                r9 = 0
                r0.I$0 = r9
                r0.label = r4
                java.lang.Object r8 = r8.emit(r5, r0)
                if (r8 != r1) goto Lb0
                return r1
            Lb0:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.domain.interactor.ActiveNotificationsInteractor$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        MutableStateFlow mutableStateFlow = this.$this_unsafeTransform$inlined;
        ActiveNotificationsInteractor activeNotificationsInteractor = this.this$0;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.this$0 = activeNotificationsInteractor;
        VarHandle.storeStoreFence();
        Object objCollect = mutableStateFlow.collect(anonymousClass2, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
