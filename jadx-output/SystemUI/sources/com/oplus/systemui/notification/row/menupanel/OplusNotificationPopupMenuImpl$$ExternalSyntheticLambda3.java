package com.oplus.systemui.notification.row.menupanel;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusNotificationPopupMenuImpl$$ExternalSyntheticLambda3 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Ref$ObjectRef f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Ref$ObjectRef ref$ObjectRef = this.f$0;
        switch (i) {
            case 0:
                Function0 function0 = (Function0) ref$ObjectRef.element;
                if (function0 != null) {
                    function0.invoke();
                }
                ref$ObjectRef.element = null;
                break;
            default:
                ref$ObjectRef.element = null;
                break;
        }
        return Unit.INSTANCE;
    }
}
