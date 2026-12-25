package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.android.systemui.R;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.ItemInfo;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.activity.FpQLSettingsActivity;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.activity.FpQLSettingsActivity$mItemClickListener$1;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.view.FpQLItemTextView;
import java.lang.invoke.VarHandle;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FpQLSettingRecyclerViewAdapter extends RecyclerView.Adapter {
    public IItemClickListener itemClickListener;
    private List<ItemInfo> mItemInfoList;
    private LayoutInflater mLayoutInflater;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface IItemClickListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ViewHolder extends RecyclerView.ViewHolder {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(View view) {
            super(view);
            view.getClass();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.adapter.FpQLSettingRecyclerViewAdapter$onBindViewHolder$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ FpQLSettingRecyclerViewAdapter this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            FpQLSettingsActivity.access$startSelectActivity(((FpQLSettingsActivity$mItemClickListener$1) this.this$0.getItemClickListener()).this$0);
        }
    }

    public FpQLSettingRecyclerViewAdapter(Context context) {
        this.mLayoutInflater = LayoutInflater.from(context);
    }

    public final IItemClickListener getItemClickListener() {
        IItemClickListener iItemClickListener = this.itemClickListener;
        if (iItemClickListener != null) {
            return iItemClickListener;
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<ItemInfo> list = this.mItemInfoList;
        if (list == null) {
            return 0;
        }
        Integer numValueOf = list != null ? Integer.valueOf(list.size()) : null;
        numValueOf.getClass();
        return numValueOf.intValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        List<ItemInfo> list = this.mItemInfoList;
        if (list == null) {
            return 0;
        }
        list.getClass();
        return list.get(i).getViewType();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(ViewHolder viewHolder, int i) {
        List<ItemInfo> list = this.mItemInfoList;
        ItemInfo itemInfo = list != null ? list.get(i) : null;
        FpQLItemTextView fpQLItemTextView = (FpQLItemTextView) viewHolder.itemView;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        fpQLItemTextView.setOnClickListener(anonymousClass1);
        if (itemInfo != null) {
            fpQLItemTextView.applyFpQLItem(itemInfo);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new ViewHolder((FpQLItemTextView) this.mLayoutInflater.inflate(R.layout.fp_ql_setting_recycle_view_item, viewGroup, false));
    }

    public final void setItemClickListener(IItemClickListener iItemClickListener) {
        this.itemClickListener = iItemClickListener;
    }

    public final void setItemInfoList(List<ItemInfo> list) {
        this.mItemInfoList = list;
    }
}
