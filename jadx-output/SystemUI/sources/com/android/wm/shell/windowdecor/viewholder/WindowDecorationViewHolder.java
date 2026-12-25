package com.android.wm.shell.windowdecor.viewholder;

import android.view.View;
import com.android.wm.shell.windowdecor.viewholder.WindowDecorationViewHolder.Data;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class WindowDecorationViewHolder<T extends Data> implements AutoCloseable {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Data {
    }

    public abstract void bindData(T t);

    @Override // java.lang.AutoCloseable
    public abstract void close();

    public abstract View getRootView();

    public abstract void onHandleMenuClosed();

    public abstract void onHandleMenuOpened();

    public abstract void setTaskFocusState(boolean z);

    public final void setTopPadding(int i) {
        getRootView().setPadding(getRootView().getPaddingLeft(), i, getRootView().getPaddingRight(), getRootView().getPaddingBottom());
    }
}
