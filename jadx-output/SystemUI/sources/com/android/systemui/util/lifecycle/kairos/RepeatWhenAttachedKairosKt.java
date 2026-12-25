package com.android.systemui.util.lifecycle.kairos;

import android.view.View;
import com.android.systemui.coroutines.TracingKt;
import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.State;
import com.android.systemui.kairos.util.NameTag;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.lifecycle.WindowLifecycleState;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class RepeatWhenAttachedKairosKt {
    public static final /* synthetic */ int $r8$clinit = 0;
    private static final CoroutineContext MAIN_DISPATCHER_SINGLETON = Dispatchers.getMain().getImmediate().plus(TracingKt.newTracingContext("RepeatWhenAttachedKairos"));

    public static final void repeatOnWindowLifecycle(BuildScope buildScope, View view, WindowLifecycleState windowLifecycleState, NameTag nameTag, Function1 function1) {
        int iOrdinal = windowLifecycleState.ordinal();
        if (iOrdinal == 0) {
            repeatWhenAttachedToWindow(buildScope, view, nameTag, function1);
            return;
        }
        if (iOrdinal == 1) {
            repeatWhenWindowIsVisible(buildScope, view, nameTag, function1);
        } else if (iOrdinal == 2) {
            repeatWhenWindowHasFocus(buildScope, view, nameTag, function1);
        } else {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        }
    }

    public static final void repeatWhenAttachedToWindow(BuildScope buildScope, View view, NameTag nameTag, Function1 function1) {
        State state = buildScope.toState(FlowKt.flowOn(FlowConflatedKt.conflatedCallbackFlow(new RepeatWhenAttachedKairosKt$isAttached$1(view, null)), MAIN_DISPATCHER_SINGLETON), Boolean.FALSE, nameTag != null ? TaggingKt.map(nameTag, new RepeatWhenAttachedKairosKt$$ExternalSyntheticLambda0(1)) : null);
        RepeatWhenAttachedKairosKt$$ExternalSyntheticLambda1 repeatWhenAttachedKairosKt$$ExternalSyntheticLambda1 = new RepeatWhenAttachedKairosKt$$ExternalSyntheticLambda1(1);
        repeatWhenAttachedKairosKt$$ExternalSyntheticLambda1.f$0 = function1;
        VarHandle.storeStoreFence();
        buildScope.observeLatestBuild(state, nameTag, repeatWhenAttachedKairosKt$$ExternalSyntheticLambda1);
    }

    public static final void repeatWhenWindowHasFocus(BuildScope buildScope, View view, NameTag nameTag, Function1 function1) {
        Flow flowConflatedCallbackFlow = FlowConflatedKt.conflatedCallbackFlow(new RepeatWhenAttachedKairosKt$isAttached$1(view, null));
        RepeatWhenAttachedKairosKt$special$$inlined$map$1 repeatWhenAttachedKairosKt$special$$inlined$map$1 = new RepeatWhenAttachedKairosKt$special$$inlined$map$1();
        repeatWhenAttachedKairosKt$special$$inlined$map$1.$this_unsafeTransform$inlined = flowConflatedCallbackFlow;
        repeatWhenAttachedKairosKt$special$$inlined$map$1.$this_currentViewTreeObserver$inlined = view;
        VarHandle.storeStoreFence();
        Flow flowFlatMapLatestConflated = LatestConflatedKt.flatMapLatestConflated(repeatWhenAttachedKairosKt$special$$inlined$map$1, new RepeatWhenAttachedKairosKt$isWindowFocused$1(view, null));
        CoroutineContext coroutineContext = MAIN_DISPATCHER_SINGLETON;
        State state = buildScope.toState(FlowKt.flowOn(FlowKt.flowOn(flowFlatMapLatestConflated, coroutineContext), coroutineContext), Boolean.FALSE, nameTag != null ? TaggingKt.map(nameTag, new RepeatWhenAttachedKairosKt$$ExternalSyntheticLambda0(0)) : null);
        RepeatWhenAttachedKairosKt$$ExternalSyntheticLambda1 repeatWhenAttachedKairosKt$$ExternalSyntheticLambda1 = new RepeatWhenAttachedKairosKt$$ExternalSyntheticLambda1(0);
        repeatWhenAttachedKairosKt$$ExternalSyntheticLambda1.f$0 = function1;
        VarHandle.storeStoreFence();
        buildScope.observeLatestBuild(state, nameTag, repeatWhenAttachedKairosKt$$ExternalSyntheticLambda1);
    }

    public static final void repeatWhenWindowIsVisible(BuildScope buildScope, View view, NameTag nameTag, Function1 function1) {
        Flow flowConflatedCallbackFlow = FlowConflatedKt.conflatedCallbackFlow(new RepeatWhenAttachedKairosKt$isAttached$1(view, null));
        RepeatWhenAttachedKairosKt$special$$inlined$map$1 repeatWhenAttachedKairosKt$special$$inlined$map$1 = new RepeatWhenAttachedKairosKt$special$$inlined$map$1();
        repeatWhenAttachedKairosKt$special$$inlined$map$1.$this_unsafeTransform$inlined = flowConflatedCallbackFlow;
        repeatWhenAttachedKairosKt$special$$inlined$map$1.$this_currentViewTreeObserver$inlined = view;
        VarHandle.storeStoreFence();
        Flow flowFlatMapLatestConflated = LatestConflatedKt.flatMapLatestConflated(repeatWhenAttachedKairosKt$special$$inlined$map$1, new RepeatWhenAttachedKairosKt$isWindowVisible$1(view, null));
        CoroutineContext coroutineContext = MAIN_DISPATCHER_SINGLETON;
        State state = buildScope.toState(FlowKt.flowOn(FlowKt.flowOn(flowFlatMapLatestConflated, coroutineContext), coroutineContext), Boolean.FALSE, nameTag != null ? TaggingKt.map(nameTag, new RepeatWhenAttachedKairosKt$$ExternalSyntheticLambda0(2)) : null);
        RepeatWhenAttachedKairosKt$$ExternalSyntheticLambda1 repeatWhenAttachedKairosKt$$ExternalSyntheticLambda1 = new RepeatWhenAttachedKairosKt$$ExternalSyntheticLambda1(2);
        repeatWhenAttachedKairosKt$$ExternalSyntheticLambda1.f$0 = function1;
        VarHandle.storeStoreFence();
        buildScope.observeLatestBuild(state, nameTag, repeatWhenAttachedKairosKt$$ExternalSyntheticLambda1);
    }
}
