package com.android.systemui.qs.pipeline.data.repository;

import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.sync.Mutex;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class QSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$map$1 implements Flow {
    public /* synthetic */ Map $firstIntent$inlined;
    public /* synthetic */ Mutex $mutex$inlined;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ QSSettingsRestoredBroadcastRepository $this_run$inlined;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.pipeline.data.repository.QSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$map$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ Map $firstIntent$inlined;
        public /* synthetic */ Mutex $mutex$inlined;
        public /* synthetic */ QSSettingsRestoredBroadcastRepository $this_run$inlined;
        public /* synthetic */ FlowCollector $this_unsafeFlow;

        /* renamed from: com.android.systemui.qs.pipeline.data.repository.QSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$map$1$2$1, reason: invalid class name */
        public final class AnonymousClass1 extends ContinuationImpl {
            int I$0;
            int I$1;
            int I$2;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            Object L$6;
            Object L$7;
            Object L$8;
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

        /* JADX WARN: Code restructure failed: missing block: B:39:0x0184, code lost:
        
            if (r9.emit(r0, r3) == r4) goto L40;
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(java.lang.Object r18, kotlin.coroutines.Continuation r19) {
            /*
                Method dump skipped, instructions count: 398
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.pipeline.data.repository.QSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ QSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$map$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                Flow flow = this.$this_unsafeTransform$inlined;
                Mutex mutex = this.$mutex$inlined;
                Map map = this.$firstIntent$inlined;
                QSSettingsRestoredBroadcastRepository qSSettingsRestoredBroadcastRepository = this.$this_run$inlined;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                anonymousClass2.$mutex$inlined = mutex;
                anonymousClass2.$firstIntent$inlined = map;
                anonymousClass2.$this_run$inlined = qSSettingsRestoredBroadcastRepository;
                VarHandle.storeStoreFence();
                Object objCollect = flow.collect(anonymousClass2, continuation);
                if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            default:
                QSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$filter$1 qSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$filter$1 = (QSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$filter$1) this.$this_unsafeTransform$inlined;
                Mutex mutex2 = this.$mutex$inlined;
                Map map2 = this.$firstIntent$inlined;
                QSSettingsRestoredBroadcastRepository qSSettingsRestoredBroadcastRepository2 = this.$this_run$inlined;
                QSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$mapNotNull$1$2 qSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$mapNotNull$1$2 = new QSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$mapNotNull$1$2();
                qSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$mapNotNull$1$2.$this_unsafeFlow = flowCollector;
                qSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$mapNotNull$1$2.$mutex$inlined = mutex2;
                qSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$mapNotNull$1$2.$firstIntent$inlined = map2;
                qSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$mapNotNull$1$2.$this_run$inlined = qSSettingsRestoredBroadcastRepository2;
                VarHandle.storeStoreFence();
                Object objCollect2 = qSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$filter$1.collect(qSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$mapNotNull$1$2, continuation);
                if (objCollect2 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
