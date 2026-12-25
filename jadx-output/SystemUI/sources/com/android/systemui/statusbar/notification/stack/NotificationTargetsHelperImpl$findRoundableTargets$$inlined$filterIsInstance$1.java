package com.android.systemui.statusbar.notification.stack;

import com.android.systemui.statusbar.notification.row.ExpandableView;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class NotificationTargetsHelperImpl$findRoundableTargets$$inlined$filterIsInstance$1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public static final NotificationTargetsHelperImpl$findRoundableTargets$$inlined$filterIsInstance$1 INSTANCE$1 = new NotificationTargetsHelperImpl$findRoundableTargets$$inlined$filterIsInstance$1(1);
    public static final NotificationTargetsHelperImpl$findRoundableTargets$$inlined$filterIsInstance$1 INSTANCE = new NotificationTargetsHelperImpl$findRoundableTargets$$inlined$filterIsInstance$1(0);

    public /* synthetic */ NotificationTargetsHelperImpl$findRoundableTargets$$inlined$filterIsInstance$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
        }
        return Boolean.valueOf(obj instanceof ExpandableView);
    }
}
