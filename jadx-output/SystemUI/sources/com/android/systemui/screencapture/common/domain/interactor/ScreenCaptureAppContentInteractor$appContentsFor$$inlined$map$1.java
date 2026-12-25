package com.android.systemui.screencapture.common.domain.interactor;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenCaptureAppContentInteractor$appContentsFor$$inlined$map$1 implements Flow {
    public /* synthetic */ String $packageName$inlined;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.common.domain.interactor.ScreenCaptureAppContentInteractor$appContentsFor$$inlined$map$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ String $packageName$inlined;
        public /* synthetic */ FlowCollector $this_unsafeFlow;

        /* renamed from: com.android.systemui.screencapture.common.domain.interactor.ScreenCaptureAppContentInteractor$appContentsFor$$inlined$map$1$2$1, reason: invalid class name */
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
        public final java.lang.Object emit(java.lang.Object r10, kotlin.coroutines.Continuation r11) {
            /*
                r9 = this;
                boolean r0 = r11 instanceof com.android.systemui.screencapture.common.domain.interactor.ScreenCaptureAppContentInteractor$appContentsFor$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r11
                com.android.systemui.screencapture.common.domain.interactor.ScreenCaptureAppContentInteractor$appContentsFor$$inlined$map$1$2$1 r0 = (com.android.systemui.screencapture.common.domain.interactor.ScreenCaptureAppContentInteractor$appContentsFor$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.screencapture.common.domain.interactor.ScreenCaptureAppContentInteractor$appContentsFor$$inlined$map$1$2$1 r0 = new com.android.systemui.screencapture.common.domain.interactor.ScreenCaptureAppContentInteractor$appContentsFor$$inlined$map$1$2$1
                r0.<init>(r11)
            L18:
                java.lang.Object r11 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L39
                if (r2 != r3) goto L32
                java.lang.Object r9 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r9 = (kotlinx.coroutines.flow.FlowCollector) r9
                java.lang.Object r9 = r0.L$1
                com.android.systemui.screencapture.common.domain.interactor.ScreenCaptureAppContentInteractor$appContentsFor$$inlined$map$1$2$1 r9 = (com.android.systemui.screencapture.common.domain.interactor.ScreenCaptureAppContentInteractor$appContentsFor$$inlined$map$1.AnonymousClass2.AnonymousClass1) r9
                kotlin.ResultKt.throwOnFailure(r11)
                goto Lad
            L32:
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r9)
                r9 = 0
                return r9
            L39:
                kotlin.ResultKt.throwOnFailure(r11)
                kotlinx.coroutines.flow.FlowCollector r11 = r9.$this_unsafeFlow
                r2 = r10
                kotlin.Result r2 = (kotlin.Result) r2
                java.lang.Object r2 = r2.m10820unboximpl()
                boolean r4 = r2 instanceof kotlin.Result.Failure
                if (r4 != 0) goto L80
                com.android.systemui.screencapture.common.data.repository.RawAppContent r2 = (com.android.systemui.screencapture.common.data.repository.RawAppContent) r2
                java.util.List r4 = r2.getContents()
                java.lang.Iterable r4 = (java.lang.Iterable) r4
                java.util.ArrayList r5 = new java.util.ArrayList
                r6 = 10
                int r6 = kotlin.collections.CollectionsKt__IterablesKt.collectionSizeOrDefault(r4, r6)
                r5.<init>(r6)
                java.util.Iterator r4 = r4.iterator()
            L60:
                boolean r6 = r4.hasNext()
                if (r6 == 0) goto L77
                java.lang.Object r6 = r4.next()
                android.media.projection.MediaProjectionAppContent r6 = (android.media.projection.MediaProjectionAppContent) r6
                com.android.systemui.screencapture.common.domain.model.ScreenCaptureAppContent r7 = new com.android.systemui.screencapture.common.domain.model.ScreenCaptureAppContent
                java.lang.String r8 = r9.$packageName$inlined
                r7.<init>(r8, r6)
                r5.add(r7)
                goto L60
            L77:
                java.lang.ref.WeakReference r9 = r2.getProjectionCallback()
                com.android.systemui.screencapture.common.domain.interactor.SingleAppContent r2 = new com.android.systemui.screencapture.common.domain.interactor.SingleAppContent
                r2.<init>(r5, r9)
            L80:
                java.lang.Object r9 = kotlin.Result.m10817constructorimpl(r2)
                kotlin.Result r2 = new kotlin.Result
                r2.<init>(r9)
                java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
                r0.L$0 = r9
                java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r0.L$1 = r9
                java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
                r0.L$2 = r9
                java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)
                r0.L$3 = r9
                r9 = 0
                r0.I$0 = r9
                r0.label = r3
                java.lang.Object r9 = r11.emit(r2, r0)
                if (r9 != r1) goto Lad
                return r1
            Lad:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.common.domain.interactor.ScreenCaptureAppContentInteractor$appContentsFor$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        Flow flow = this.$this_unsafeTransform$inlined;
        String str = this.$packageName$inlined;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.$packageName$inlined = str;
        VarHandle.storeStoreFence();
        Object objCollect = flow.collect(anonymousClass2, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
