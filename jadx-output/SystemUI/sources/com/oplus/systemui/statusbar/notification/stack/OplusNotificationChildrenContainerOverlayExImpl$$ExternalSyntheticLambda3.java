package com.oplus.systemui.statusbar.notification.stack;

import android.graphics.Canvas;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusNotificationChildrenContainerOverlayExImpl$$ExternalSyntheticLambda3 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusNotificationChildrenContainerOverlayExImpl f$0;

    public /* synthetic */ OplusNotificationChildrenContainerOverlayExImpl$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        OplusNotificationChildrenContainerOverlayExImpl oplusNotificationChildrenContainerOverlayExImpl = this.f$0;
        Canvas canvas = (Canvas) obj;
        switch (i) {
            case 0:
                return OplusNotificationChildrenContainerOverlayExImpl.$r8$lambda$X1RwVDBVCobMLsDK28S6eWKo6ps(oplusNotificationChildrenContainerOverlayExImpl, canvas);
            case 1:
                return OplusNotificationChildrenContainerOverlayExImpl.m10591$r8$lambda$o__Z4oa7no93D342QhkgCzScI(oplusNotificationChildrenContainerOverlayExImpl, canvas);
            default:
                return OplusNotificationChildrenContainerOverlayExImpl.$r8$lambda$TkVlzmF6ko9wHQNMkPxiPgUh1AY(oplusNotificationChildrenContainerOverlayExImpl, canvas);
        }
    }
}
