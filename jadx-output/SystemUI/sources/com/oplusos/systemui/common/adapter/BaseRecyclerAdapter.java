package com.oplusos.systemui.common.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.oplusos.systemui.common.viewholder.BaseViewHolder;
import com.oplusos.systemui.common.viewholder.IViewHolderCreator;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class BaseRecyclerAdapter extends RecyclerView.Adapter {
    private final List<Object> _dataListField;
    private final Context context;
    private final List<Object> dataList;
    private final IViewHolderCreator viewHolderCreator;

    public BaseRecyclerAdapter(Context context, IViewHolderCreator iViewHolderCreator) {
        this.context = context;
        this.viewHolderCreator = iViewHolderCreator;
        ArrayList arrayList = new ArrayList();
        this._dataListField = arrayList;
        this.dataList = arrayList;
    }

    public final List<Object> getDataList() {
        return this.dataList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this._dataListField.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(BaseViewHolder baseViewHolder, int i) {
        if (i < 0 || i >= this._dataListField.size()) {
            return;
        }
        baseViewHolder.bindData(this._dataListField.get(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public BaseViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        BaseViewHolder baseViewHolderCreate = this.viewHolderCreator.create(this.context, i, viewGroup);
        baseViewHolderCreate.onViewCreated();
        return baseViewHolderCreate;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewRecycled(BaseViewHolder baseViewHolder) {
        super.onViewRecycled((RecyclerView.ViewHolder) baseViewHolder);
        baseViewHolder.onRecycled();
    }

    public final Object removeItemData(int i) {
        if (i < 0 || i >= this._dataListField.size()) {
            return null;
        }
        Object objRemove = this._dataListField.remove(i);
        notifyItemRemoved(i);
        return objRemove;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void setDataList(List<Object> list) {
        this._dataListField.clear();
        this._dataListField.addAll(list);
    }

    public final Object updateItemData(Object obj, int i) {
        if (i < 0 || i >= this._dataListField.size()) {
            return null;
        }
        Object obj2 = this._dataListField.set(i, obj);
        notifyItemChanged(i);
        return obj2;
    }
}
