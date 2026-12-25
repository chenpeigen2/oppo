package com.oplus.systemui.plugins.qs.customize.view.animation.drag.animator;

import android.view.View;
import com.oplus.systemui.plugins.qs.customize.view.animation.drag.animator.DropAnim;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class DropAnim$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DropAnim f$0;
    public /* synthetic */ View f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                DropAnim dropAnim = this.f$0;
                View view = this.f$1;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                DropAnim.Companion companion = DropAnim.Companion;
                dropAnim.onDeformationEnd(view, zBooleanValue);
                break;
            default:
                DropAnim dropAnim2 = this.f$0;
                View view2 = this.f$1;
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                DropAnim.Companion companion2 = DropAnim.Companion;
                dropAnim2.onDeformationEnd(view2, zBooleanValue2);
                break;
        }
        return Unit.INSTANCE;
    }
}
