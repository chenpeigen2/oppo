package com.oplus.systemui.plugins.qs.customize.view.animation.drag;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class DragAnimationHelper$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DragAnimationHelper f$0;
    public /* synthetic */ View f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                DragAnimationHelper dragAnimationHelper = this.f$0;
                View view = this.f$1;
                ((Boolean) obj).getClass();
                dragAnimationHelper.onDeformationEnd(view);
                break;
            default:
                DragAnimationHelper dragAnimationHelper2 = this.f$0;
                View view2 = this.f$1;
                ((Boolean) obj).getClass();
                dragAnimationHelper2.onDeformationEnd(view2);
                break;
        }
        return Unit.INSTANCE;
    }
}
