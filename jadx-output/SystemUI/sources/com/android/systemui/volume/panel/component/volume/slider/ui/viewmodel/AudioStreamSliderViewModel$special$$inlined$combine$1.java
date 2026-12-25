package com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.internal.CombineKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class AudioStreamSliderViewModel$special$$inlined$combine$1 implements Flow {
    public /* synthetic */ Object $flows$inlined;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AudioStreamSliderViewModel this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.AudioStreamSliderViewModel$special$$inlined$combine$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements Function0 {
        public /* synthetic */ Flow[] $flows;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return new Object[this.$flows.length];
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.AudioStreamSliderViewModel$special$$inlined$combine$1$3, reason: invalid class name */
    public final class AnonymousClass3 extends SuspendLambda implements Function3 {
        int I$0;
        int I$1;
        int I$2;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        boolean Z$0;
        boolean Z$1;
        int label;
        final /* synthetic */ AudioStreamSliderViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(AudioStreamSliderViewModel audioStreamSliderViewModel, Continuation continuation) {
            super(3, continuation);
            this.this$0 = audioStreamSliderViewModel;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.this$0, (Continuation) obj3);
            anonymousClass3.L$0 = (FlowCollector) obj;
            anonymousClass3.L$1 = (Object[]) obj2;
            return anonymousClass3.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x00f4, code lost:
        
            if (r1.emit(r0, r16) == r10) goto L16;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r17) {
            /*
                Method dump skipped, instructions count: 250
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.AudioStreamSliderViewModel$special$$inlined$combine$1.AnonymousClass3.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public /* synthetic */ AudioStreamSliderViewModel$special$$inlined$combine$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                Flow[] flowArr = (Flow[]) this.$flows$inlined;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$flows = flowArr;
                VarHandle.storeStoreFence();
                Object objCombineInternal = CombineKt.combineInternal(flowCollector, flowArr, anonymousClass2, new AnonymousClass3(this.this$0, null), continuation);
                if (objCombineInternal != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            default:
                Flow flow = (Flow) this.$flows$inlined;
                AudioStreamSliderViewModel audioStreamSliderViewModel = this.this$0;
                AudioStreamSliderViewModel$streamDisabledMessage$$inlined$map$1$2 audioStreamSliderViewModel$streamDisabledMessage$$inlined$map$1$2 = new AudioStreamSliderViewModel$streamDisabledMessage$$inlined$map$1$2();
                audioStreamSliderViewModel$streamDisabledMessage$$inlined$map$1$2.$this_unsafeFlow = flowCollector;
                audioStreamSliderViewModel$streamDisabledMessage$$inlined$map$1$2.this$0 = audioStreamSliderViewModel;
                VarHandle.storeStoreFence();
                Object objCollect = flow.collect(audioStreamSliderViewModel$streamDisabledMessage$$inlined$map$1$2, continuation);
                if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
