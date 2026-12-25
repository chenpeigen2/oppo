package com.android.systemui.screenrecord.domain.interactor;

import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ScreenRecordingServiceInteractorKt {
    public static final long defaultRecordingRelay;

    static {
        Duration.Companion companion = Duration.Companion;
        defaultRecordingRelay = DurationKt.toDuration(3, DurationUnit.SECONDS);
    }
}
