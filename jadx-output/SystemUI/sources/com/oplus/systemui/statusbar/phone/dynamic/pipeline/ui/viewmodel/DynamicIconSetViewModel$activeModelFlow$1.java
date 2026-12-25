package com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.viewmodel;

import com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.model.DynamicIconModel;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class DynamicIconSetViewModel$activeModelFlow$1 extends SuspendLambda implements Function3 {
    long J$0;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ DynamicIconSetViewModel this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.viewmodel.DynamicIconSetViewModel$activeModelFlow$1$3, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass3 implements LogUtil.IDebug {
        public /* synthetic */ DynamicIconModel $nextActive;

        @Override // com.oplusos.systemui.common.util.LogUtil.IDebug
        public final String debugInfo() {
            return "next is same as current: " + this.$nextActive;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicIconSetViewModel$activeModelFlow$1(DynamicIconSetViewModel dynamicIconSetViewModel, Continuation continuation) {
        super(3, continuation);
        this.this$0 = dynamicIconSetViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        DynamicIconSetViewModel$activeModelFlow$1 dynamicIconSetViewModel$activeModelFlow$1 = new DynamicIconSetViewModel$activeModelFlow$1(this.this$0, (Continuation) obj3);
        dynamicIconSetViewModel$activeModelFlow$1.L$0 = (FlowCollector) obj;
        dynamicIconSetViewModel$activeModelFlow$1.L$1 = (Set) obj2;
        return dynamicIconSetViewModel$activeModelFlow$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x010e, code lost:
    
        if (kotlinx.coroutines.DelayKt.delay(10 + r11, r19) == r3) goto L36;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:18:0x0086, B:21:0x00a0], limit reached: 41 */
    /* JADX WARN: Path cross not found for [B:21:0x00a0, B:18:0x0086], limit reached: 41 */
    /* JADX WARN: Path cross not found for [B:28:0x00cf, B:31:0x00f7], limit reached: 41 */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0130  */
    /* JADX WARN: Type inference failed for: r10v8, types: [T, com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.model.DynamicIconModel] */
    /* JADX WARN: Type inference failed for: r11v1, types: [T, com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.model.DynamicIconModel] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00fb -> B:37:0x0111). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x010e -> B:37:0x0111). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 312
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.viewmodel.DynamicIconSetViewModel$activeModelFlow$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
