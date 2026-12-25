package com.oplus.systemui.qs.base.widget.recyclerview;

import androidx.recyclerview.widget.RecyclerView;
import com.oplus.systemui.qs.base.widget.recyclerview.OplusItemSpringAnimator;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusItemSpringAnimator$runPendingAnimations$adder$1 implements Runnable {
    public /* synthetic */ ArrayList $additions;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusItemSpringAnimator this$0;

    public /* synthetic */ OplusItemSpringAnimator$runPendingAnimations$adder$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = 0;
        switch (this.$r8$classId) {
            case 0:
                ArrayList arrayList = this.$additions;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    OplusItemSpringAnimator.access$animateAddImpl(this.this$0, (RecyclerView.ViewHolder) obj);
                }
                this.$additions.clear();
                this.this$0.additionsList.remove(this.$additions);
                break;
            case 1:
                ArrayList arrayList2 = this.$additions;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    OplusItemSpringAnimator.access$animateChangeImpl(this.this$0, (OplusItemSpringAnimator.ChangeInfo) obj2);
                }
                this.$additions.clear();
                this.this$0.changesList.remove(this.$additions);
                break;
            default:
                ArrayList arrayList3 = this.$additions;
                int size3 = arrayList3.size();
                while (i < size3) {
                    Object obj3 = arrayList3.get(i);
                    i++;
                    OplusItemSpringAnimator.MoveInfo moveInfo = (OplusItemSpringAnimator.MoveInfo) obj3;
                    OplusItemSpringAnimator.access$animateMoveImpl(this.this$0, moveInfo.getHolder(), moveInfo.getFromX(), moveInfo.getFromY(), moveInfo.getToX(), moveInfo.getToY());
                }
                this.$additions.clear();
                this.this$0.movesList.remove(this.$additions);
                break;
        }
    }
}
