package com.android.systemui.screenrecord.service;

import android.content.Intent;
import android.net.Uri;
import com.android.systemui.screenrecord.service.ScreenRecordingService;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ScreenRecordingService$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) this.f$0;
                ScreenRecordingService.RecordingContext recordingContext = (ScreenRecordingService.RecordingContext) this.f$1;
                ScreenRecordingService.Companion companion = ScreenRecordingService.Companion;
                ((IScreenRecordingServiceCallback) obj).onRecordingSaveError((Uri) ref$ObjectRef.element, recordingContext.getNotificationId());
                break;
            case 1:
                ScreenRecordingService screenRecordingService = (ScreenRecordingService) this.f$0;
                Intent intent = (Intent) this.f$1;
                ScreenRecordingService.Companion companion2 = ScreenRecordingService.Companion;
                ((IScreenRecordingServiceCallback) obj).onRecordingInterrupted(screenRecordingService.getUserId(), intent.getIntExtra(ScreenRecordingService.EXTRA_STOP_REASON, 0));
                break;
            default:
                Uri uri = (Uri) this.f$0;
                ScreenRecordingService.RecordingContext recordingContext2 = (ScreenRecordingService.RecordingContext) this.f$1;
                ScreenRecordingService.Companion companion3 = ScreenRecordingService.Companion;
                ((IScreenRecordingServiceCallback) obj).onRecordingSaveError(uri, recordingContext2.getNotificationId());
                break;
        }
        return Unit.INSTANCE;
    }
}
