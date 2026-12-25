package com.android.systemui.dreams.homecontrols;

import androidx.lifecycle.LifecycleOwnerKt;
import com.android.systemui.dreams.homecontrols.HomeControlsDreamServiceImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class HomeControlsDreamServiceImpl$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ HomeControlsDreamServiceImpl f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        HomeControlsDreamServiceImpl homeControlsDreamServiceImpl = this.f$0;
        HomeControlsDreamServiceImpl.Companion companion = HomeControlsDreamServiceImpl.Companion;
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(homeControlsDreamServiceImpl), null, null, new HomeControlsDreamServiceImpl$launchActivity$1(homeControlsDreamServiceImpl, null), 3);
        return Unit.INSTANCE;
    }
}
