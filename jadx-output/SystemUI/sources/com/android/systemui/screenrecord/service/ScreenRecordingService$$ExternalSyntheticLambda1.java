package com.android.systemui.screenrecord.service;

import android.app.NotificationManager;
import android.content.Context;
import com.android.systemui.screencapture.data.repository.StaticScreenCaptureDeviceStateRepository;
import com.android.systemui.screencapture.record.domain.interactor.ScreenCaptureRecordFeaturesInteractor;
import com.android.systemui.screenrecord.notification.ScreenRecordingServiceNotificationInteractor;
import com.android.systemui.screenrecord.service.ScreenRecordingService;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ScreenRecordingService$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ScreenRecordingService$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                Context context = (Context) obj;
                ScreenRecordingService.Companion companion = ScreenRecordingService.Companion;
                Object systemService = context.getSystemService((Class<Object>) NotificationManager.class);
                systemService.getClass();
                return new ScreenRecordingServiceNotificationInteractor(context, (NotificationManager) systemService, new ScreenCaptureRecordFeaturesInteractor(new StaticScreenCaptureDeviceStateRepository(context.getResources())));
            default:
                ((IScreenRecordingServiceCallback) obj).onRecordingStarted();
                return Unit.INSTANCE;
        }
    }
}
