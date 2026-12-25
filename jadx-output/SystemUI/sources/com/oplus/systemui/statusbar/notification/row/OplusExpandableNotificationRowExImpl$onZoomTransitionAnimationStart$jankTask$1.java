package com.oplus.systemui.statusbar.notification.row;

import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.util.JankUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusExpandableNotificationRowExImpl$onZoomTransitionAnimationStart$jankTask$1 implements Runnable {
    public /* synthetic */ ExpandableNotificationRow $notification;

    @Override // java.lang.Runnable
    public final void run() {
        JankUtils.gfxSceneBegin(this.$notification.getContext(), 47, JankUtils.BANNER_NF_SW_OPEN, 0L, 4L, false);
    }
}
