package com.oplus.systemui.qs.base.widget.recyclerview;

import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class PlaceHolder$updateLastPlaceHolderBoundsToCell$1 implements ViewTreeObserver.OnPreDrawListener {
    public /* synthetic */ PlaceHolder this$0;

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        RecyclerView hostRecyclerView;
        ViewTreeObserver viewTreeObserver;
        EmptyPlaceHolderHandler emptyPlaceHolderHandler$vendor__oplus__packages__apps__systemui__oplus_qs_base__android_common__OplusSystemUIQSBaseLib = this.this$0.getEmptyPlaceHolderHandler$vendor__oplus__packages__apps__systemui__oplus_qs_base__android_common__OplusSystemUIQSBaseLib();
        if (emptyPlaceHolderHandler$vendor__oplus__packages__apps__systemui__oplus_qs_base__android_common__OplusSystemUIQSBaseLib != null && (hostRecyclerView = emptyPlaceHolderHandler$vendor__oplus__packages__apps__systemui__oplus_qs_base__android_common__OplusSystemUIQSBaseLib.getHostRecyclerView()) != null && (viewTreeObserver = hostRecyclerView.getViewTreeObserver()) != null) {
            viewTreeObserver.removeOnPreDrawListener(this);
        }
        this.this$0.lastPlaceHolderBoundsToCell.set(this.this$0.lastPlaceHolderBoundsToCell.left + this.this$0.getBoundsDiff$vendor__oplus__packages__apps__systemui__oplus_qs_base__android_common__OplusSystemUIQSBaseLib().left, this.this$0.lastPlaceHolderBoundsToCell.top + this.this$0.getBoundsDiff$vendor__oplus__packages__apps__systemui__oplus_qs_base__android_common__OplusSystemUIQSBaseLib().top, this.this$0.lastPlaceHolderBoundsToCell.right + this.this$0.getBoundsDiff$vendor__oplus__packages__apps__systemui__oplus_qs_base__android_common__OplusSystemUIQSBaseLib().right, this.this$0.lastPlaceHolderBoundsToCell.bottom + this.this$0.getBoundsDiff$vendor__oplus__packages__apps__systemui__oplus_qs_base__android_common__OplusSystemUIQSBaseLib().bottom);
        return true;
    }
}
