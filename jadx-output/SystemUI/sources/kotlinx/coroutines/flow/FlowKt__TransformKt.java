package kotlinx.coroutines.flow;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.reflect.KClass;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class FlowKt__TransformKt {
    public static final <T> Flow chunked(Flow flow, int i) {
        if (i < 1) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Expected positive chunk size, but got "));
            return null;
        }
        FlowKt__TransformKt$chunked$$inlined$unsafeFlow$1 flowKt__TransformKt$chunked$$inlined$unsafeFlow$1 = new FlowKt__TransformKt$chunked$$inlined$unsafeFlow$1();
        flowKt__TransformKt$chunked$$inlined$unsafeFlow$1.$this_chunked$inlined = flow;
        flowKt__TransformKt$chunked$$inlined$unsafeFlow$1.$size$inlined = i;
        VarHandle.storeStoreFence();
        return flowKt__TransformKt$chunked$$inlined$unsafeFlow$1;
    }

    public static final <T> Flow filter(Flow flow, Function2 function2) {
        FlowKt__TransformKt$map$$inlined$unsafeTransform$1 flowKt__TransformKt$map$$inlined$unsafeTransform$1 = new FlowKt__TransformKt$map$$inlined$unsafeTransform$1(1);
        flowKt__TransformKt$map$$inlined$unsafeTransform$1.$this_unsafeTransform$inlined = flow;
        flowKt__TransformKt$map$$inlined$unsafeTransform$1.$transform$inlined$1 = function2;
        VarHandle.storeStoreFence();
        return flowKt__TransformKt$map$$inlined$unsafeTransform$1;
    }

    public static final <R> Flow filterIsInstance(Flow flow, KClass kClass) {
        FlowKt__TransformKt$filterIsInstance$$inlined$filter$2 flowKt__TransformKt$filterIsInstance$$inlined$filter$2 = new FlowKt__TransformKt$filterIsInstance$$inlined$filter$2(0);
        flowKt__TransformKt$filterIsInstance$$inlined$filter$2.$this_unsafeTransform$inlined = flow;
        flowKt__TransformKt$filterIsInstance$$inlined$filter$2.$klass$inlined = kClass;
        VarHandle.storeStoreFence();
        return flowKt__TransformKt$filterIsInstance$$inlined$filter$2;
    }

    public static final <T> Flow filterNot(Flow flow, Function2 function2) {
        FlowKt__TransformKt$map$$inlined$unsafeTransform$1 flowKt__TransformKt$map$$inlined$unsafeTransform$1 = new FlowKt__TransformKt$map$$inlined$unsafeTransform$1(2);
        flowKt__TransformKt$map$$inlined$unsafeTransform$1.$this_unsafeTransform$inlined = flow;
        flowKt__TransformKt$map$$inlined$unsafeTransform$1.$transform$inlined$1 = function2;
        VarHandle.storeStoreFence();
        return flowKt__TransformKt$map$$inlined$unsafeTransform$1;
    }

    public static final <T> Flow filterNotNull(Flow flow) {
        FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 = new FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1(1);
        flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1.$this_withIndex$inlined = flow;
        VarHandle.storeStoreFence();
        return flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1;
    }

    public static final <T, R> Flow map(Flow flow, Function2 function2) {
        FlowKt__TransformKt$map$$inlined$unsafeTransform$1 flowKt__TransformKt$map$$inlined$unsafeTransform$1 = new FlowKt__TransformKt$map$$inlined$unsafeTransform$1(0);
        flowKt__TransformKt$map$$inlined$unsafeTransform$1.$this_unsafeTransform$inlined = flow;
        flowKt__TransformKt$map$$inlined$unsafeTransform$1.$transform$inlined$1 = function2;
        VarHandle.storeStoreFence();
        return flowKt__TransformKt$map$$inlined$unsafeTransform$1;
    }

    public static final <T, R> Flow mapNotNull(Flow flow, Function2 function2) {
        FlowKt__TransformKt$map$$inlined$unsafeTransform$1 flowKt__TransformKt$map$$inlined$unsafeTransform$1 = new FlowKt__TransformKt$map$$inlined$unsafeTransform$1(3);
        flowKt__TransformKt$map$$inlined$unsafeTransform$1.$this_unsafeTransform$inlined = flow;
        flowKt__TransformKt$map$$inlined$unsafeTransform$1.$transform$inlined$1 = function2;
        VarHandle.storeStoreFence();
        return flowKt__TransformKt$map$$inlined$unsafeTransform$1;
    }

    public static final <T> Flow onEach(Flow flow, Function2 function2) {
        FlowKt__TransformKt$map$$inlined$unsafeTransform$1 flowKt__TransformKt$map$$inlined$unsafeTransform$1 = new FlowKt__TransformKt$map$$inlined$unsafeTransform$1(4);
        flowKt__TransformKt$map$$inlined$unsafeTransform$1.$this_unsafeTransform$inlined = flow;
        flowKt__TransformKt$map$$inlined$unsafeTransform$1.$transform$inlined$1 = function2;
        VarHandle.storeStoreFence();
        return flowKt__TransformKt$map$$inlined$unsafeTransform$1;
    }

    public static final <T, R> Flow runningFold(Flow flow, R r, Function3 function3) {
        FlowKt__TransformKt$runningFold$$inlined$unsafeFlow$1 flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1 = new FlowKt__TransformKt$runningFold$$inlined$unsafeFlow$1();
        flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1.$initial$inlined = r;
        flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1.$this_runningFold$inlined = flow;
        flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1.$operation$inlined = function3;
        VarHandle.storeStoreFence();
        return flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1;
    }

    public static final <T> Flow runningReduce(Flow flow, Function3 function3) {
        FlowKt__TransformKt$filterIsInstance$$inlined$filter$2 flowKt__TransformKt$filterIsInstance$$inlined$filter$2 = new FlowKt__TransformKt$filterIsInstance$$inlined$filter$2(1);
        flowKt__TransformKt$filterIsInstance$$inlined$filter$2.$this_unsafeTransform$inlined = flow;
        flowKt__TransformKt$filterIsInstance$$inlined$filter$2.$klass$inlined = function3;
        VarHandle.storeStoreFence();
        return flowKt__TransformKt$filterIsInstance$$inlined$filter$2;
    }

    public static final <T, R> Flow scan(Flow flow, R r, Function3 function3) {
        return FlowKt.runningFold(flow, r, function3);
    }

    public static final <T> Flow withIndex(Flow flow) {
        FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 = new FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1(0);
        flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1.$this_withIndex$inlined = flow;
        VarHandle.storeStoreFence();
        return flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1;
    }
}
