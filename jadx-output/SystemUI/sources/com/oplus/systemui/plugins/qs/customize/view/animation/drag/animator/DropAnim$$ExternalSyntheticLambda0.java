package com.oplus.systemui.plugins.qs.customize.view.animation.drag.animator;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.oplus.systemui.plugins.qs.customize.view.animation.drag.animator.DropAnim;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class DropAnim$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DropAnim f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ DropAnim$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                DropAnim dropAnim = this.f$0;
                RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) this.f$1;
                DropAnim.Companion companion = DropAnim.Companion;
                dropAnim.completeAnimation(viewHolder.itemView);
                break;
            default:
                DropAnim dropAnim2 = this.f$0;
                View view = (View) this.f$1;
                LogUtil.i$default(LogUtil.TAG_QS, "DropAnim", KeyguardLogger$$ExternalSyntheticOutline0.m("onDrop Move animation ended, isDeformationEnded = ", dropAnim2.isDeformationEnded), null, 8);
                dropAnim2.isMoveAnimEnded = true;
                dropAnim2.checkAnimationCompletion(view);
                break;
        }
        return Unit.INSTANCE;
    }
}
