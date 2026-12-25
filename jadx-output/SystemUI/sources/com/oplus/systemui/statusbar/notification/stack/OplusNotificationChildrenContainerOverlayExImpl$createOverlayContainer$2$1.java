package com.oplus.systemui.statusbar.notification.stack;

import android.service.notification.StatusBarNotification;
import android.util.Log;
import android.view.View;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.oplus.systemui.notification.color.MaterialColorManager;
import com.oplus.systemui.statusbar.notification.stack.OplusNotificationChildrenContainerOverlayExImpl;
import com.oplus.systemui.statusbar.notification.view.GroupOverlayContainerView;
import com.oplusos.systemui.common.blurability.DebugToolKt;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ScrimUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusNotificationChildrenContainerOverlayExImpl$createOverlayContainer$2$1 implements View.OnAttachStateChangeListener {
    public /* synthetic */ GroupOverlayContainerView $this_apply;
    public /* synthetic */ OplusNotificationChildrenContainerOverlayExImpl this$0;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        NotificationEntry entry;
        StatusBarNotification sbn;
        OplusNotificationChildrenContainerOverlayExImpl oplusNotificationChildrenContainerOverlayExImpl = this.this$0;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            String name = DebugToolKt.getName(view, false);
            OplusNotificationChildrenContainerOverlayExImpl.Companion companion = OplusNotificationChildrenContainerOverlayExImpl.Companion;
            ExpandableNotificationRow containingNotification = oplusNotificationChildrenContainerOverlayExImpl.getChildrenContainer().getContainingNotification();
            Log.d("SystemUi--Notification", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("onViewAttachedToWindow view=", name, ",key=", (containingNotification == null || (entry = containingNotification.getEntry()) == null || (sbn = entry.getSbn()) == null) ? null : sbn.getKey(), "OplusNCCOverlayEx-->"));
        }
        OplusNotificationChildrenContainerOverlayExImpl oplusNotificationChildrenContainerOverlayExImpl2 = this.this$0;
        OplusNotificationChildrenContainerOverlayExImpl.Companion companion2 = OplusNotificationChildrenContainerOverlayExImpl.Companion;
        oplusNotificationChildrenContainerOverlayExImpl2.refreshOverlayContent(oplusNotificationChildrenContainerOverlayExImpl2.getChildrenContainer().getContainingNotification(), "attach to window");
        OplusNotificationChildrenContainerOverlayExImpl oplusNotificationChildrenContainerOverlayExImpl3 = this.this$0;
        oplusNotificationChildrenContainerOverlayExImpl3.flushBackground(view, oplusNotificationChildrenContainerOverlayExImpl3.getChildrenContainer().getContainingNotification(), "attach to window");
        OplusNotificationChildrenContainerOverlayExImpl.access$addPreDrawListener(this.this$0, view);
        if (ScrimUtil.isLowGaussianLevel(this.$this_apply.getContext(), false)) {
            ((MaterialColorManager) this.this$0.materialColorManager.get()).addMaterialColorCallback(this.this$0.getMaterialColorChangeCallback());
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        NotificationEntry entry;
        StatusBarNotification sbn;
        NotificationEntry entry2;
        StatusBarNotification sbn2;
        OplusNotificationChildrenContainerOverlayExImpl oplusNotificationChildrenContainerOverlayExImpl = this.this$0;
        String key = null;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            String name = DebugToolKt.getName(view, false);
            OplusNotificationChildrenContainerOverlayExImpl.Companion companion = OplusNotificationChildrenContainerOverlayExImpl.Companion;
            ExpandableNotificationRow containingNotification = oplusNotificationChildrenContainerOverlayExImpl.getChildrenContainer().getContainingNotification();
            Log.d("SystemUi--Notification", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("onViewDetachedFromWindow view=", name, ",key=", (containingNotification == null || (entry2 = containingNotification.getEntry()) == null || (sbn2 = entry2.getSbn()) == null) ? null : sbn2.getKey(), "OplusNCCOverlayEx-->"));
        }
        boolean zAccess$shouldSkipCacheClearOnPositionChange = OplusNotificationChildrenContainerOverlayExImpl.access$shouldSkipCacheClearOnPositionChange(this.this$0);
        OplusNotificationChildrenContainerOverlayExImpl oplusNotificationChildrenContainerOverlayExImpl2 = this.this$0;
        if (!zAccess$shouldSkipCacheClearOnPositionChange) {
            OplusNotificationChildrenContainerOverlayExImpl.access$releaseRes(oplusNotificationChildrenContainerOverlayExImpl2);
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            ExpandableNotificationRow containingNotification2 = oplusNotificationChildrenContainerOverlayExImpl2.getChildrenContainer().getContainingNotification();
            if (containingNotification2 != null && (entry = containingNotification2.getEntry()) != null && (sbn = entry.getSbn()) != null) {
                key = sbn.getKey();
            }
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("skip resource release on position change, key=", key, "OplusNCCOverlayEx-->", "SystemUi--Notification");
        }
    }
}
