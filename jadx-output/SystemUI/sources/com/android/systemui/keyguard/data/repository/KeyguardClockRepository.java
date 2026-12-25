package com.android.systemui.keyguard.data.repository;

import com.android.keyguard.ClockEventController;
import com.android.systemui.keyguard.shared.model.ClockSize;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface KeyguardClockRepository {
    ClockEventController getClockEventController();

    /* renamed from: getClockSize */
    StateFlow mo5958getClockSize();

    StateFlow getCurrentClock();

    Float getCurrentClockFontAxesWidth();

    Flow getCurrentClockId();

    Flow getForcedClockSize();

    StateFlow getSelectedClockSize();

    void setClockSize(ClockSize clockSize);
}
