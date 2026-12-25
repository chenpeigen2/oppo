package com.android.systemui.statusbar.notification.collection;

import com.android.systemui.notification.NotificationEx;
import com.android.systemui.shade.NotificationPanelViewController;
import com.android.systemui.statusbar.notification.collection.listbuilder.PipelineState;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class ShadeListBuilderEx implements NotificationEx {
    public void attach(ShadeListBuilder shadeListBuilder, NotifCollection notifCollection, PipelineState pipelineState) {
    }

    public void dealLabel(GroupEntry groupEntry) {
    }

    public boolean isHeadsUpAnimatingAway() {
        return false;
    }

    public void markSuppressPromotionAnimations(GroupEntry groupEntry) {
    }

    public void setDndVisualEffectsInvalidateAction(Consumer<String> consumer) {
    }

    public void setNotificationPanelViewController(NotificationPanelViewController notificationPanelViewController) {
    }
}
