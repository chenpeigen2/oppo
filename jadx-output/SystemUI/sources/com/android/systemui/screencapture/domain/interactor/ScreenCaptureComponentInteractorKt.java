package com.android.systemui.screencapture.domain.interactor;

import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ScreenCaptureComponentInteractorKt {
    public static final /* synthetic */ int $r8$clinit = 0;
    private static final String TAG = "ScreenCaptureComponentInteractor";
    public static final long releasablesTimeout;
    public static final long startablesTimeout;

    static {
        Duration.Companion companion = Duration.Companion;
        DurationUnit durationUnit = DurationUnit.SECONDS;
        startablesTimeout = DurationKt.toDuration(1, durationUnit);
        releasablesTimeout = DurationKt.toDuration(1, durationUnit);
    }
}
