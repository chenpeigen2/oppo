package com.oplus.systemui.media.output;

import android.content.res.Resources;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.systemui.media.output.OplusMediaOutputShareDevicePage;
import com.oplus.systemui.media.output.data.BluetoothWrapper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusMediaOutputShareDevicePage$createViewPagerAdapter$1 extends RecyclerView.Adapter {
    public final /* synthetic */ OplusMediaOutputShareDevicePage this$0;

    public OplusMediaOutputShareDevicePage$createViewPagerAdapter$1(OplusMediaOutputShareDevicePage oplusMediaOutputShareDevicePage) {
        this.this$0 = oplusMediaOutputShareDevicePage;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.this$0.deviceList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) throws Resources.NotFoundException {
        OplusMediaOutputShareDevicePage oplusMediaOutputShareDevicePage = this.this$0;
        ((OplusMediaOutputShareDevicePage.PageViewHolder) viewHolder).bind(oplusMediaOutputShareDevicePage.getContext(), (BluetoothWrapper) oplusMediaOutputShareDevicePage.deviceList.get(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new OplusMediaOutputShareDevicePage.PageViewHolder(viewGroup);
    }
}
