package com.android.systemui.screenrecord.data.repository;

import com.android.systemui.screenrecord.shared.model.ScreenRecordingStatus;
import kotlin.jvm.functions.Function1;
import kotlin.time.Duration;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenRecordingServiceRepository$status$1$1 implements Function1 {
    public /* synthetic */ ScreenRecordingStatus $status;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long j = ((Duration) obj).rawValue;
        ScreenRecordingStatus.Starting starting = (ScreenRecordingStatus.Starting) this.$status;
        return starting.m6631copyVtjQ1oo(j, starting.parameters);
    }
}
