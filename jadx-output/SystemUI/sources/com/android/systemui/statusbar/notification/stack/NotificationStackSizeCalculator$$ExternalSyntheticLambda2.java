package com.android.systemui.statusbar.notification.stack;

import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.stack.NotificationStackSizeCalculator;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KProperty;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class NotificationStackSizeCalculator$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ NotificationStackSizeCalculator$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                ((Integer) obj).intValue();
                KProperty[] kPropertyArr = NotificationStackSizeCalculator.$$delegatedProperties;
                return (NotificationStackSizeCalculator.StackHeight) SequencesKt___SequencesKt.last((Sequence) obj2);
            default:
                NotificationStackSizeCalculator notificationStackSizeCalculator = (NotificationStackSizeCalculator) obj2;
                KProperty[] kPropertyArr2 = NotificationStackSizeCalculator.$$delegatedProperties;
                return Boolean.valueOf(notificationStackSizeCalculator.isShowable((ExpandableView) obj, notificationStackSizeCalculator.onLockscreen()));
        }
    }
}
