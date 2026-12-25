package com.android.systemui.brightness.data.repository;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface ScreenBrightnessRepository {
    Flow getLinearBrightness();

    Flow getMaxLinearBrightness();

    Flow getMinLinearBrightness();

    Object getMinMaxLinearBrightness(Continuation continuation);

    StateFlow isBrightnessOverriddenByWindow();

    /* renamed from: setBrightness-Zb0n0tE */
    void mo5528setBrightnessZb0n0tE(float f);

    /* renamed from: setTemporaryBrightness-Zb0n0tE */
    void mo5529setTemporaryBrightnessZb0n0tE(float f);
}
