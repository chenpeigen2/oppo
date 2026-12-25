package com.oplus.systemui.statusbar.notification.customcard;

import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPrepareKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusCustomRowControllerManager$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ OplusCustomRowControllerManager$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                OverlayMenuPrepareKt.resetExposedMenuView(((OplusCustomRowControllerManager) obj).getSwipeHepler());
                break;
            default:
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) obj;
                Function0 function0 = (Function0) ref$ObjectRef.element;
                if (function0 != null) {
                    function0.invoke();
                }
                ref$ObjectRef.element = null;
                break;
        }
        return Unit.INSTANCE;
    }
}
