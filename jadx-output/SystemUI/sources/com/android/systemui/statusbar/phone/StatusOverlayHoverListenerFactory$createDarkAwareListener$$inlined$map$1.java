package com.android.systemui.statusbar.phone;

import android.view.View;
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
public final class StatusOverlayHoverListenerFactory$createDarkAwareListener$$inlined$map$1 implements Flow {
    public /* synthetic */ StateFlow $this_unsafeTransform$inlined;
    public /* synthetic */ View $view$inlined;
    public /* synthetic */ StatusOverlayHoverListenerFactory this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.StatusOverlayHoverListenerFactory$createDarkAwareListener$$inlined$map$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ View $view$inlined;
        public /* synthetic */ StatusOverlayHoverListenerFactory this$0;

        /* renamed from: com.android.systemui.statusbar.phone.StatusOverlayHoverListenerFactory$createDarkAwareListener$$inlined$map$1$2$1, reason: invalid class name */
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
        public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
            /*
                r5 = this;
                boolean r0 = r7 instanceof com.android.systemui.statusbar.phone.StatusOverlayHoverListenerFactory$createDarkAwareListener$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r7
                com.android.systemui.statusbar.phone.StatusOverlayHoverListenerFactory$createDarkAwareListener$$inlined$map$1$2$1 r0 = (com.android.systemui.statusbar.phone.StatusOverlayHoverListenerFactory$createDarkAwareListener$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.statusbar.phone.StatusOverlayHoverListenerFactory$createDarkAwareListener$$inlined$map$1$2$1 r0 = new com.android.systemui.statusbar.phone.StatusOverlayHoverListenerFactory$createDarkAwareListener$$inlined$map$1$2$1
                r0.<init>(r7)
            L18:
                java.lang.Object r7 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L38
                if (r2 != r3) goto L31
                java.lang.Object r5 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r5 = (kotlinx.coroutines.flow.FlowCollector) r5
                java.lang.Object r5 = r0.L$1
                com.android.systemui.statusbar.phone.StatusOverlayHoverListenerFactory$createDarkAwareListener$$inlined$map$1$2$1 r5 = (com.android.systemui.statusbar.phone.StatusOverlayHoverListenerFactory$createDarkAwareListener$$inlined$map$1.AnonymousClass2.AnonymousClass1) r5
                kotlin.ResultKt.throwOnFailure(r7)
                goto L76
            L31:
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
                r5 = 0
                return r5
            L38:
                kotlin.ResultKt.throwOnFailure(r7)
                kotlinx.coroutines.flow.FlowCollector r7 = r5.$this_unsafeFlow
                r2 = r6
                com.android.systemui.statusbar.phone.SysuiDarkIconDispatcher$DarkChange r2 = (com.android.systemui.statusbar.phone.SysuiDarkIconDispatcher.DarkChange) r2
                android.view.View r5 = r5.$view$inlined
                java.util.Collection r4 = r2.areas
                int r2 = r2.tint
                int r5 = com.android.systemui.plugins.DarkIconDispatcher.getTint(r4, r5, r2)
                r2 = -1
                if (r5 != r2) goto L50
                com.android.systemui.statusbar.phone.HoverTheme r5 = com.android.systemui.statusbar.phone.HoverTheme.LIGHT
                goto L52
            L50:
                com.android.systemui.statusbar.phone.HoverTheme r5 = com.android.systemui.statusbar.phone.HoverTheme.DARK
            L52:
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
                r0.L$0 = r2
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r0.L$1 = r2
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
                r0.L$2 = r6
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                r0.L$3 = r6
                r6 = 0
                r0.I$0 = r6
                r0.label = r3
                java.lang.Object r5 = r7.emit(r5, r0)
                if (r5 != r1) goto L76
                return r1
            L76:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.phone.StatusOverlayHoverListenerFactory$createDarkAwareListener$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        StateFlow stateFlow = this.$this_unsafeTransform$inlined;
        StatusOverlayHoverListenerFactory statusOverlayHoverListenerFactory = this.this$0;
        View view = this.$view$inlined;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.this$0 = statusOverlayHoverListenerFactory;
        anonymousClass2.$view$inlined = view;
        VarHandle.storeStoreFence();
        Object objCollect = stateFlow.collect(anonymousClass2, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
