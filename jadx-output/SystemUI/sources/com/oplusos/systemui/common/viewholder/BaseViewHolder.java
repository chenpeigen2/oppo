package com.oplusos.systemui.common.viewholder;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.lifecycle.ViewModel;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class BaseViewHolder extends RecyclerView.ViewHolder {
    private final Context context;
    private Object data;
    private final ViewModel viewModel;

    public BaseViewHolder(Context context, int i, ViewGroup viewGroup, ViewModel viewModel) {
        super(LayoutInflater.from(context).inflate(i, viewGroup, false));
        this.context = context;
        this.viewModel = viewModel;
    }

    public void bindData(Object obj) {
        this.data = obj;
    }

    public final Context getContext() {
        return this.context;
    }

    public final Object getData() {
        return this.data;
    }

    public final ViewModel getViewModel() {
        return this.viewModel;
    }

    public void onRecycled() {
        this.data = null;
    }

    public abstract void onViewCreated();

    public final void setData(Object obj) {
        this.data = obj;
    }
}
