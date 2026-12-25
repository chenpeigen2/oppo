package com.oplus.systemui.notification.row;

import android.content.Context;
import com.oplus.systemui.notification.row.material.MaterialColorMode;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class NotificationMenuRowExtImpl$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ NotificationMenuRowExtImpl$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                return NotificationMenuRowExtImpl.$r8$lambda$KqCT7kLcfL0yEcvFRG2yvWgMtas((NotificationMenuRowExtImpl) obj);
            case 1:
                return NotificationMenuRowExtImpl.m10329$r8$lambda$I3D9B6zCD7LTQHUjUZGE8MFE78((NotificationMenuRowExtImpl) obj);
            default:
                return NotificationMenuRowItemResourceHelperKt.getDeleteItemLottieRes((Context) obj, MaterialColorMode.MATERIAL);
        }
    }
}
