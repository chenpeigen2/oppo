package com.oplus.systemui.media.controls.pipeline;

import android.media.session.MediaController;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class SpotifyMediaDataManagerStrategy$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MediaController f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        MediaController mediaController = this.f$0;
        switch (i) {
            case 0:
                OplusNotificationLogger.logAodMediaPanel("SpotifyMediaDataManager", "click media panel pre song");
                mediaController.getTransportControls().skipToPrevious();
                break;
            case 1:
                OplusNotificationLogger.logAodMediaPanel("SpotifyMediaDataManager", "click media panel pause song");
                mediaController.getTransportControls().pause();
                break;
            case 2:
                OplusNotificationLogger.logAodMediaPanel("SpotifyMediaDataManager", "click media panel next song");
                mediaController.getTransportControls().skipToNext();
                break;
            case 3:
                OplusNotificationLogger.logAodMediaPanel("SpotifyMediaDataManager", "click media panel stop song");
                mediaController.getTransportControls().stop();
                break;
            default:
                OplusNotificationLogger.logAodMediaPanel("SpotifyMediaDataManager", "click media panel resume song");
                mediaController.getTransportControls().play();
                break;
        }
        return Unit.INSTANCE;
    }
}
