package com.oplus.systemui.qs.base.widget.recyclerview;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.oplusos.systemui.common.model.Loc;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class EmptyPlaceHolderHandler$setPlaceHolderVisible$springAnimation$1$1 implements COUIDynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ EmptyPlaceHolderHandler this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        Object next;
        Loc loc;
        EmptyPlaceHolderHandler emptyPlaceHolderHandler = this.this$0;
        if (f == 0.0f) {
            Iterator it = emptyPlaceHolderHandler.emptyCells.values().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (Intrinsics.areEqual(((EmptyCell) next).getSpringAnimation(), cOUIDynamicAnimation)) {
                        break;
                    }
                }
            }
            EmptyCell emptyCell = (EmptyCell) next;
            if (emptyCell == null || (loc = emptyCell.getLoc()) == null) {
                return;
            }
            emptyPlaceHolderHandler.emptyCells.remove(loc);
        }
    }
}
