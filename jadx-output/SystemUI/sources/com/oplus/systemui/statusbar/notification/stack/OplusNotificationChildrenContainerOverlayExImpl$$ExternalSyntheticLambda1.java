package com.oplus.systemui.statusbar.notification.stack;

import com.oplus.systemui.statusbar.notification.stack.OplusNotificationChildrenContainerOverlayExImpl;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class OplusNotificationChildrenContainerOverlayExImpl$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusNotificationChildrenContainerOverlayExImpl f$0;

    public /* synthetic */ OplusNotificationChildrenContainerOverlayExImpl$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        OplusNotificationChildrenContainerOverlayExImpl oplusNotificationChildrenContainerOverlayExImpl = this.f$0;
        switch (i) {
            case 0:
                OplusNotificationChildrenContainerOverlayExImpl.Companion companion = OplusNotificationChildrenContainerOverlayExImpl.Companion;
                OplusNotificationChildrenContainerOverlayExImpl$materialColorChangeCallback$2$1 oplusNotificationChildrenContainerOverlayExImpl$materialColorChangeCallback$2$1 = new OplusNotificationChildrenContainerOverlayExImpl$materialColorChangeCallback$2$1();
                oplusNotificationChildrenContainerOverlayExImpl$materialColorChangeCallback$2$1.this$0 = oplusNotificationChildrenContainerOverlayExImpl;
                VarHandle.storeStoreFence();
                return oplusNotificationChildrenContainerOverlayExImpl$materialColorChangeCallback$2$1;
            default:
                OplusNotificationChildrenContainerOverlayExImpl.Companion companion2 = OplusNotificationChildrenContainerOverlayExImpl.Companion;
                oplusNotificationChildrenContainerOverlayExImpl.applyOverlayStrokeBounds();
                return Unit.INSTANCE;
        }
    }
}
