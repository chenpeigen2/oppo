package com.android.systemui.controls.management;

import android.view.View;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ControlsAnimations$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        View view = (View) obj;
        switch (this.$r8$classId) {
            case 0:
                return ControlsAnimations.INSTANCE.enterAnimation(view);
            default:
                return ControlsAnimations.exitAnimation(view, null);
        }
    }
}
