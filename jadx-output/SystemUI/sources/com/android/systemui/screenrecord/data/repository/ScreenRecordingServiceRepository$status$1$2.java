package com.android.systemui.screenrecord.data.repository;

import com.android.systemui.screenrecord.shared.model.ScreenRecordingStatus;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenRecordingServiceRepository$status$1$2 implements Function0 {
    public /* synthetic */ ScreenRecordingStatus $status;
    public /* synthetic */ ScreenRecordingServiceRepository this$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.this$0.startRecording(((ScreenRecordingStatus.Starting) this.$status).getParameters());
        return Unit.INSTANCE;
    }
}
