package com.android.systemui.dreams.homecontrols;

import com.android.systemui.dreams.homecontrols.HomeControlsDreamServiceImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class HomeControlsDreamServiceImpl$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ HomeControlsDreamServiceImpl f$0;

    public /* synthetic */ HomeControlsDreamServiceImpl$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        HomeControlsDreamServiceImpl homeControlsDreamServiceImpl = this.f$0;
        switch (i) {
            case 0:
                HomeControlsDreamServiceImpl.Companion companion = HomeControlsDreamServiceImpl.Companion;
                homeControlsDreamServiceImpl.endDream(false);
                return Unit.INSTANCE;
            default:
                return homeControlsDreamServiceImpl.wakeLockBuilder.setMaxTimeout(-1L).setTag(HomeControlsDreamServiceImpl.TAG).setLevelsAndFlags(10).build();
        }
    }
}
