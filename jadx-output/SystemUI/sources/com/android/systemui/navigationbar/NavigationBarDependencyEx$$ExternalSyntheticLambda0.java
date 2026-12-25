package com.android.systemui.navigationbar;

import android.content.Context;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class NavigationBarDependencyEx$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Context f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Context context = this.f$0;
        switch (i) {
            case 0:
                return new NavigationBarViewControlEx(context);
            case 1:
                return new NavigationModeControllerEx(context);
            default:
                return new NavigationBarGestureGearEx(context);
        }
    }
}
