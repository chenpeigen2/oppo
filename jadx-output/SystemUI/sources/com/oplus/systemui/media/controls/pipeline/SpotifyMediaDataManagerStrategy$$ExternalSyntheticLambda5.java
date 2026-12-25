package com.oplus.systemui.media.controls.pipeline;

import android.media.session.MediaController;
import android.media.session.PlaybackState;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class SpotifyMediaDataManagerStrategy$$ExternalSyntheticLambda5 implements Function0 {
    public /* synthetic */ PlaybackState.CustomAction f$0;
    public /* synthetic */ MediaController f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        PlaybackState.CustomAction customAction = this.f$0;
        MediaController mediaController = this.f$1;
        OplusNotificationLogger.logAodMediaPanel("SpotifyMediaDataManager", "click media panel customAction: " + customAction.getAction());
        mediaController.getTransportControls().sendCustomAction(customAction, customAction.getExtras());
        return Unit.INSTANCE;
    }
}
