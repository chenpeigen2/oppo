package com.android.systemui.deviceentry.data.repository;

import com.android.systemui.power.shared.model.WakeSleepReason;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface FaceWakeUpTriggersConfig {
    boolean shouldTriggerFaceAuthOnWakeUpFrom(WakeSleepReason wakeSleepReason);
}
