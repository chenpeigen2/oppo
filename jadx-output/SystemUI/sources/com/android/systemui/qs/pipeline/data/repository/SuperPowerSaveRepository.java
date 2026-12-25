package com.android.systemui.qs.pipeline.data.repository;

import kotlin.Deprecated;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface SuperPowerSaveRepository {
    @Deprecated
    static /* synthetic */ void getSuperPowerSaveModeDeprecated$annotations() {
    }

    default boolean getInSuperPowerSaveMode() {
        return ((Boolean) getSuperPowerSaveMode().getValue()).booleanValue();
    }

    StateFlow getSuperPowerSaveMode();

    Flow getSuperPowerSaveModeDeprecated();

    StateFlow isRelatedTileAvailable();
}
