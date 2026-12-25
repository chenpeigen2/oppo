package kotlinx.coroutines.flow;

import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.functions.Function7;
import kotlinx.coroutines.flow.internal.CombineKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class FlowKt__ZipKt {
    public static final <T1, T2, T3, R> Flow combine(Flow flow, Flow flow2, Flow flow3, Function4 function4) {
        Flow[] flowArr = {flow, flow2, flow3};
        FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 = new FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1(0);
        flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1.$flows$inlined = flowArr;
        flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1.$transform$inlined$1 = function4;
        VarHandle.storeStoreFence();
        return flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;
    }

    public static final <T1, T2, R> Flow combineTransform(Flow flow, Flow flow2, Function4 function4) {
        return FlowKt.flow(new FlowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$2(new Flow[]{flow, flow2}, null, function4));
    }

    public static final <T1, T2, R> Flow flowCombine(Flow flow, Flow flow2, Function3 function3) {
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1 = new FlowKt__ZipKt$combine$$inlined$unsafeFlow$1();
        flowKt__ZipKt$combine$$inlined$unsafeFlow$1.$this_combine$inlined = flow;
        flowKt__ZipKt$combine$$inlined$unsafeFlow$1.$flow$inlined = flow2;
        flowKt__ZipKt$combine$$inlined$unsafeFlow$1.$transform$inlined = function3;
        VarHandle.storeStoreFence();
        return flowKt__ZipKt$combine$$inlined$unsafeFlow$1;
    }

    public static final <T1, T2, R> Flow flowCombineTransform(Flow flow, Flow flow2, Function4 function4) {
        return FlowKt.flow(new FlowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$1(new Flow[]{flow, flow2}, null, function4));
    }

    public static final <T1, T2, R> Flow zip(Flow flow, Flow flow2, Function3 function3) {
        return CombineKt.zipImpl(flow, flow2, function3);
    }

    public static final <T1, T2, T3, R> Flow combineTransform(Flow flow, Flow flow2, Flow flow3, Function5 function5) {
        return FlowKt.flow(new FlowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$3(new Flow[]{flow, flow2, flow3}, null, function5));
    }

    public static final <T1, T2, T3, T4, R> Flow combineTransform(Flow flow, Flow flow2, Flow flow3, Flow flow4, Function6 function6) {
        return FlowKt.flow(new FlowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$4(new Flow[]{flow, flow2, flow3, flow4}, null, function6));
    }

    public static final <T1, T2, R> Flow combine(Flow flow, Flow flow2, Function3 function3) {
        return FlowKt.flowCombine(flow, flow2, function3);
    }

    public static final <T1, T2, T3, T4, R> Flow combine(Flow flow, Flow flow2, Flow flow3, Flow flow4, Function5 function5) {
        Flow[] flowArr = {flow, flow2, flow3, flow4};
        FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 = new FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1(1);
        flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1.$flows$inlined = flowArr;
        flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1.$transform$inlined$1 = function5;
        VarHandle.storeStoreFence();
        return flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;
    }

    public static final <T1, T2, T3, T4, T5, R> Flow combineTransform(Flow flow, Flow flow2, Flow flow3, Flow flow4, Flow flow5, Function7 function7) {
        return FlowKt.flow(new FlowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$5(new Flow[]{flow, flow2, flow3, flow4, flow5}, null, function7));
    }

    public static final <T1, T2, T3, T4, T5, R> Flow combine(Flow flow, Flow flow2, Flow flow3, Flow flow4, Flow flow5, Function6 function6) {
        Flow[] flowArr = {flow, flow2, flow3, flow4, flow5};
        FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 = new FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1(2);
        flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1.$flows$inlined = flowArr;
        flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1.$transform$inlined$1 = function6;
        VarHandle.storeStoreFence();
        return flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;
    }
}
