package com.oplus.systemui.statusbar.notification.customcard;

import com.coui.appcompat.poplist.PopupListItem;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuSessionRequest;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusCustomRowControllerManager$$ExternalSyntheticLambda4 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Ref$ObjectRef f$0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [T, kotlin.jvm.functions.Function0] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Ref$ObjectRef ref$ObjectRef = this.f$0;
        switch (i) {
            case 0:
                ref$ObjectRef.element = null;
                break;
            case 1:
                List<? extends PopupListItem> list = (List) obj;
                T t = ref$ObjectRef.element;
                (t != 0 ? (OverlayMenuSessionRequest) t : null).setItems(list);
                break;
            default:
                ref$ObjectRef.element = (Function0) obj;
                break;
        }
        return Unit.INSTANCE;
    }
}
