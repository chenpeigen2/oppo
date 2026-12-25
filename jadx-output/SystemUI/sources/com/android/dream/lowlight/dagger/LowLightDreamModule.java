package com.android.dream.lowlight.dagger;

import android.content.Context;
import com.android.systemui.R;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class LowLightDreamModule {
    public static final LowLightDreamModule INSTANCE = new LowLightDreamModule();
    public static final String LOW_LIGHT_DREAM_COMPONENT = "low_light_dream_component";
    public static final String LOW_LIGHT_TRANSITION_TIMEOUT_MS = "low_light_transition_timeout";

    public final CoroutineScope providesApplicationScope(CoroutineDispatcher coroutineDispatcher) {
        return CoroutineScopeKt.CoroutineScope(coroutineDispatcher);
    }

    public final long providesLowLightTransitionTimeout(Context context) {
        return context.getResources().getInteger(R.integer.config_lowLightTransitionTimeoutMs);
    }

    public final CoroutineDispatcher providesMainDispatcher() {
        return Dispatchers.getMain().getImmediate();
    }
}
