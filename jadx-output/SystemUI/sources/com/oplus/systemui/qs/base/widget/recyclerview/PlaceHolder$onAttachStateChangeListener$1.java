package com.oplus.systemui.qs.base.widget.recyclerview;

import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PlaceHolder$onAttachStateChangeListener$1 implements View.OnAttachStateChangeListener {
    public /* synthetic */ PlaceHolder this$0;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        RecyclerView hostRecyclerView;
        ViewTreeObserver viewTreeObserver;
        EmptyPlaceHolderHandler emptyPlaceHolderHandler$vendor__oplus__packages__apps__systemui__oplus_qs_base__android_common__OplusSystemUIQSBaseLib = this.this$0.getEmptyPlaceHolderHandler$vendor__oplus__packages__apps__systemui__oplus_qs_base__android_common__OplusSystemUIQSBaseLib();
        if (emptyPlaceHolderHandler$vendor__oplus__packages__apps__systemui__oplus_qs_base__android_common__OplusSystemUIQSBaseLib == null || (hostRecyclerView = emptyPlaceHolderHandler$vendor__oplus__packages__apps__systemui__oplus_qs_base__android_common__OplusSystemUIQSBaseLib.getHostRecyclerView()) == null || (viewTreeObserver = hostRecyclerView.getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.removeOnPreDrawListener(this.this$0.updateLastPlaceHolderBoundsToCell);
    }
}
