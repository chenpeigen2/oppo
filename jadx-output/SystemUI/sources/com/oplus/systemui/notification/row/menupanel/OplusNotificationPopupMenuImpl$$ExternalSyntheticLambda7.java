package com.oplus.systemui.notification.row.menupanel;

import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusNotificationPopupMenuImpl$$ExternalSyntheticLambda7 implements Function1 {
    public /* synthetic */ OplusNotificationPopupMenuImpl$$ExternalSyntheticLambda3 f$0;
    public /* synthetic */ OplusNotificationPopupMenuImpl$$ExternalSyntheticLambda1 f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        OplusNotificationPopupMenuImpl$$ExternalSyntheticLambda3 oplusNotificationPopupMenuImpl$$ExternalSyntheticLambda3 = this.f$0;
        OplusNotificationPopupMenuImpl$$ExternalSyntheticLambda1 oplusNotificationPopupMenuImpl$$ExternalSyntheticLambda1 = this.f$1;
        String str = (String) obj;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("overlay aborted ", str, "ExpandableNotificationRowControllerExtImpl-->", "SystemUi--Notification");
        }
        oplusNotificationPopupMenuImpl$$ExternalSyntheticLambda3.invoke();
        oplusNotificationPopupMenuImpl$$ExternalSyntheticLambda1.invoke();
        return Unit.INSTANCE;
    }
}
