package com.oplus.systemui.notification.lockscreen.capsule;

import android.view.View;
import com.oplus.systemui.notification.lockscreen.capsule.NotificationCapsuleContainer;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class NotificationCapsuleContainer$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ NotificationCapsuleContainer$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        View view = (View) obj;
        switch (this.$r8$classId) {
            case 0:
                NotificationCapsuleContainer.Companion companion = NotificationCapsuleContainer.Companion;
                if (view instanceof CapsuleItemView) {
                    return (CapsuleItemView) view;
                }
                return null;
            case 1:
                NotificationCapsuleContainer.Companion companion2 = NotificationCapsuleContainer.Companion;
                if (view instanceof CapsuleItemView) {
                    return (CapsuleItemView) view;
                }
                return null;
            case 2:
                return NotificationCapsuleContainer.setScrimAlpha$lambda$15(view);
            default:
                NotificationCapsuleContainer.Companion companion3 = NotificationCapsuleContainer.Companion;
                if (view instanceof CapsuleItemView) {
                    return (CapsuleItemView) view;
                }
                return null;
        }
    }
}
