package com.oplusos.systemui.aod.mediapanel;

import android.view.View;
import com.android.systemui.media.controls.shared.model.MediaAction;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AodMediaControlPanel$setCustomButton$2 implements View.OnClickListener {
    public /* synthetic */ int $indexToButton;
    public /* synthetic */ MediaAction $mediaAction;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        OplusNotificationLogger.logAodMediaPanel("AodMediaControlPanel", "customButton() click called-->" + this.$indexToButton + " hadAction: " + (this.$mediaAction.getAction() != null));
        Runnable action = this.$mediaAction.getAction();
        if (action != null) {
            action.run();
        }
    }
}
