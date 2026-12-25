package com.android.systemui.education;

import com.android.systemui.contextualeducation.GestureType;
import com.android.systemui.education.shared.model.EducationUiType;
import com.android.systemui.shared.system.SysUiStatsLog;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ContextualEducationMetricsLogger {
    public final void logContextualEducationTriggered(GestureType gestureType, EducationUiType educationUiType) {
        int i;
        int iOrdinal = gestureType.ordinal();
        int i2 = 2;
        if (iOrdinal == 0) {
            i = 1;
        } else if (iOrdinal != 1) {
            i = 3;
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return;
                }
                i = 4;
            }
        } else {
            i = 2;
        }
        int iOrdinal2 = educationUiType.ordinal();
        if (iOrdinal2 == 0) {
            i2 = 1;
        } else if (iOrdinal2 != 1) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return;
        }
        SysUiStatsLog.write(971, i2, i);
    }
}
