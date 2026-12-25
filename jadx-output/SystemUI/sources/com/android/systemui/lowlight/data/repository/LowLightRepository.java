package com.android.systemui.lowlight.data.repository;

import com.android.systemui.lowlight.shared.model.LowLightActionEntry;
import com.android.systemui.lowlight.shared.model.LowLightDisplayBehavior;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface LowLightRepository {
    LowLightActionEntry getEntry(LowLightDisplayBehavior lowLightDisplayBehavior);
}
