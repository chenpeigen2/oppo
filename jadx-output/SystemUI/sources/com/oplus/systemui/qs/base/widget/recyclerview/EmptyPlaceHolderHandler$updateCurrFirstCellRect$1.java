package com.oplus.systemui.qs.base.widget.recyclerview;

import android.view.ViewTreeObserver;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class EmptyPlaceHolderHandler$updateCurrFirstCellRect$1 implements ViewTreeObserver.OnPreDrawListener {
    public /* synthetic */ EmptyPlaceHolderHandler this$0;

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        this.this$0.getHostRecyclerView().getViewTreeObserver().removeOnPreDrawListener(this);
        this.this$0.currFirstCellRect.set(this.this$0.currFirstCellRect.left + this.this$0.cellRectDiff.left, this.this$0.currFirstCellRect.top + this.this$0.cellRectDiff.top, this.this$0.currFirstCellRect.right + this.this$0.cellRectDiff.right, this.this$0.currFirstCellRect.bottom + this.this$0.cellRectDiff.bottom);
        return true;
    }
}
