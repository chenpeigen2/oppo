package com.android.systemui.statusbar.notification.row.dagger;

import android.app.Notification;
import com.android.systemui.statusbar.notification.row.AutomationNotificationUiEligibilityChecker;
import com.oplus.transition.OplusAnimationController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class EligibilityStaticModule {
    public static final EligibilityStaticModule INSTANCE = new EligibilityStaticModule();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.row.dagger.EligibilityStaticModule$providesAFlagEligibility$1, reason: invalid class name */
    public final class AnonymousClass1 implements AutomationNotificationUiEligibilityChecker {
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // com.android.systemui.statusbar.notification.row.AutomationNotificationUiEligibilityChecker
        public final boolean isEligible(Notification notification) {
            switch (this.$r8$classId) {
                case 0:
                    break;
                default:
                    if ((notification.flags & OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE) == 524288) {
                    }
                    break;
            }
            return false;
        }
    }

    public static final AutomationNotificationUiEligibilityChecker providesAFlagEligibility() {
        return new AnonymousClass1(0);
    }

    public static final AutomationNotificationUiEligibilityChecker providesNotificationFlagEligibility() {
        return new AnonymousClass1(1);
    }
}
