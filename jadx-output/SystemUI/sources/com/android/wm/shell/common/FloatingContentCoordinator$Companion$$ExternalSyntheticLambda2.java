package com.android.wm.shell.common;

import android.graphics.Rect;
import com.android.wm.shell.common.FloatingContentCoordinator;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class FloatingContentCoordinator$Companion$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Rect f$0;
    public /* synthetic */ Lazy f$1;

    public /* synthetic */ FloatingContentCoordinator$Companion$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean zFindAreaForContentVertically$lambda$6;
        switch (this.$r8$classId) {
            case 0:
                zFindAreaForContentVertically$lambda$6 = FloatingContentCoordinator.Companion.findAreaForContentVertically$lambda$6(this.f$0, this.f$1);
                break;
            default:
                zFindAreaForContentVertically$lambda$6 = FloatingContentCoordinator.Companion.findAreaForContentVertically$lambda$8(this.f$0, this.f$1);
                break;
        }
        return Boolean.valueOf(zFindAreaForContentVertically$lambda$6);
    }
}
