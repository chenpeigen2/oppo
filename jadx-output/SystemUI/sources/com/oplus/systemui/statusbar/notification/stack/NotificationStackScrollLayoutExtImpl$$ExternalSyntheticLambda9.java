package com.oplus.systemui.statusbar.notification.stack;

import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.oplus.systemui.statusbar.notification.stack.NotificationStackScrollLayoutExtImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class NotificationStackScrollLayoutExtImpl$$ExternalSyntheticLambda9 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ NotificationStackScrollLayoutExtImpl$$ExternalSyntheticLambda9(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                return ((NotificationStackScrollLayoutExtImpl) obj2).getCurrentAlphaAndScale();
            case 1:
                return ((NotificationStackScrollLayoutExtImpl) obj2).getCurrentAlphaAndScale();
            default:
                float fFloatValue = ((Float) obj).floatValue();
                NotificationStackScrollLayoutExtImpl.Companion companion = NotificationStackScrollLayoutExtImpl.Companion;
                ((NotificationStackScrollLayout) obj2).setAlpha(fFloatValue);
                return Unit.INSTANCE;
        }
    }
}
