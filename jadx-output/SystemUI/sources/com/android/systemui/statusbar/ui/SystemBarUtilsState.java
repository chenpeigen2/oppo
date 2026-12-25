package com.android.systemui.statusbar.ui;

import android.content.Context;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.ConfigurationControllerExtKt;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SystemBarUtilsState {
    private final Flow statusBarHeaderHeightKeyguard;
    private final Flow statusBarHeight;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        SystemBarUtilsState create(Context context, ConfigurationController configurationController);
    }

    public SystemBarUtilsState(Context context, CoroutineContext coroutineContext, CoroutineContext coroutineContext2, ConfigurationController configurationController, SystemBarUtilsProxy systemBarUtilsProxy) {
        Flow flowConflate = FlowKt.conflate(FlowKt.flowOn(FlowKt.onStart(ConfigurationControllerExtKt.getOnConfigChanged(configurationController), new SystemBarUtilsState$statusBarHeight$1(2, null)), coroutineContext2));
        SystemBarUtilsState$special$$inlined$map$1 systemBarUtilsState$special$$inlined$map$1 = new SystemBarUtilsState$special$$inlined$map$1(0);
        systemBarUtilsState$special$$inlined$map$1.$this_unsafeTransform$inlined = flowConflate;
        systemBarUtilsState$special$$inlined$map$1.$proxy$inlined = systemBarUtilsProxy;
        systemBarUtilsState$special$$inlined$map$1.$context$inlined = context;
        VarHandle.storeStoreFence();
        this.statusBarHeight = FlowKt.conflate(FlowKt.flowOn(FlowKt.distinctUntilChanged(systemBarUtilsState$special$$inlined$map$1), coroutineContext));
        Flow flowConflate2 = FlowKt.conflate(FlowKt.flowOn(FlowKt.onStart(ConfigurationControllerExtKt.getOnConfigChanged(configurationController), new SystemBarUtilsState$statusBarHeaderHeightKeyguard$1(2, null)), coroutineContext2));
        SystemBarUtilsState$special$$inlined$map$1 systemBarUtilsState$special$$inlined$map$12 = new SystemBarUtilsState$special$$inlined$map$1(1);
        systemBarUtilsState$special$$inlined$map$12.$this_unsafeTransform$inlined = flowConflate2;
        systemBarUtilsState$special$$inlined$map$12.$proxy$inlined = systemBarUtilsProxy;
        systemBarUtilsState$special$$inlined$map$12.$context$inlined = context;
        VarHandle.storeStoreFence();
        this.statusBarHeaderHeightKeyguard = FlowKt.conflate(FlowKt.flowOn(FlowKt.distinctUntilChanged(systemBarUtilsState$special$$inlined$map$12), coroutineContext));
    }

    public final Flow getStatusBarHeaderHeightKeyguard() {
        return this.statusBarHeaderHeightKeyguard;
    }

    public final Flow getStatusBarHeight() {
        return this.statusBarHeight;
    }
}
