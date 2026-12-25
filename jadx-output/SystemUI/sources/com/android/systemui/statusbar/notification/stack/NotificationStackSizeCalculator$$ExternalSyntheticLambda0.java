package com.android.systemui.statusbar.notification.stack;

import com.android.systemui.statusbar.notification.stack.NotificationStackSizeCalculator;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KProperty;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class NotificationStackSizeCalculator$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NotificationStackSizeCalculator f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ float f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z = false;
        switch (this.$r8$classId) {
            case 0:
                float f = this.f$1;
                float f2 = this.f$2;
                NotificationStackSizeCalculator.StackHeight stackHeight = (NotificationStackSizeCalculator.StackHeight) obj;
                KProperty[] kPropertyArr = NotificationStackSizeCalculator.$$delegatedProperties;
                if (!stackHeight.getShouldForceIntoShelf() && NotificationStackSizeCalculator.canStackFitInSpace(stackHeight, f, f2) == NotificationStackSizeCalculator.FitResult.FIT) {
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                float f3 = this.f$1;
                float f4 = this.f$2;
                NotificationStackSizeCalculator.StackHeight stackHeight2 = (NotificationStackSizeCalculator.StackHeight) obj;
                KProperty[] kPropertyArr2 = NotificationStackSizeCalculator.$$delegatedProperties;
                if (!stackHeight2.getShouldForceIntoShelf() && NotificationStackSizeCalculator.canStackFitInSpace(stackHeight2, f3, f4) != NotificationStackSizeCalculator.FitResult.NO_FIT) {
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }
}
