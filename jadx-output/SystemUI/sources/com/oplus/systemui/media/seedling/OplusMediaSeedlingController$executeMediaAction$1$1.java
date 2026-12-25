package com.oplus.systemui.media.seedling;

import com.oplus.systemui.seedlingservice.mediaControl.MediaAction;
import com.oplus.systemui.seedlingservice.mediaControl.MediaActionRunnable;
import com.oplus.systemui.seedlingservice.mediaControl.MediaButton;
import com.oplus.systemui.seedlingservice.mediaControl.SeedlingMediaData;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusMediaSeedlingController$executeMediaAction$1$1 implements Runnable {
    public /* synthetic */ String $buttonName;
    public /* synthetic */ String $cardEntrance;
    public /* synthetic */ SeedlingMediaData $it;

    @Override // java.lang.Runnable
    public final void run() {
        MediaActionRunnable action;
        MediaButton mediaButton = this.$it.getMediaButton();
        MediaAction actionByButtonName = mediaButton != null ? mediaButton.getActionByButtonName(this.$buttonName) : null;
        OplusNotificationLogger.logMediaSeedling("OplusMediaSeedlingController", "execute action: " + (actionByButtonName != null ? actionByButtonName.getAction() : null));
        if (actionByButtonName == null || (action = actionByButtonName.getAction()) == null) {
            return;
        }
        action.runOn(this.$cardEntrance);
    }
}
