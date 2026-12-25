package com.android.systemui.lowlightclock.dagger;

import com.android.systemui.lifecycle.ExclusiveActivatable;
import javax.inject.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LowLightClockModule$Companion$providesLowLightClockActionEntry$1 implements Provider {
    public /* synthetic */ Provider $lowLightClock;

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public final ExclusiveActivatable get() {
        return (ExclusiveActivatable) this.$lowLightClock.get();
    }
}
