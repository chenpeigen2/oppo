package com.android.wm.shell.common;

import android.graphics.Rect;
import com.android.wm.shell.common.FloatingContentCoordinator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class FloatingContentCoordinator$Companion$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Rect f$0;
    public /* synthetic */ Ref$ObjectRef f$1;
    public /* synthetic */ Rect f$2;

    public /* synthetic */ FloatingContentCoordinator$Companion$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return FloatingContentCoordinator.Companion.findAreaForContentVertically$lambda$2(this.f$0, this.f$1, this.f$2);
            default:
                return FloatingContentCoordinator.Companion.findAreaForContentVertically$lambda$4(this.f$0, this.f$1, this.f$2);
        }
    }
}
