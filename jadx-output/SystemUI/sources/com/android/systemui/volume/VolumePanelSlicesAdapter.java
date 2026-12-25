package com.android.systemui.volume;

import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import androidx.slice.Slice;
import androidx.slice.SliceItem;
import androidx.slice.widget.SliceView;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.oplus.systemui.notification.lockscreen.statistic.LockScreenStatisticUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumePanelSlicesAdapter extends RecyclerView.Adapter {
    public VolumePanelDialogDelegate mLifecycleOwner;
    public SliceView.OnSliceActionListener mOnSliceActionListener;
    public List mSliceLiveData;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SliceRowViewHolder extends RecyclerView.ViewHolder {
        public final SliceView mSliceView;

        public SliceRowViewHolder(View view) {
            super(view);
            SliceView sliceView = (SliceView) view.findViewById(R.id.slice_view);
            this.mSliceView = sliceView;
            sliceView.setMode(2);
            sliceView.setShowTitleItems(true);
            sliceView.setImportantForAccessibility(2);
            sliceView.setOnSliceActionListener(VolumePanelSlicesAdapter.this.mOnSliceActionListener);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return ((ArrayList) this.mSliceLiveData).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        SliceRowViewHolder sliceRowViewHolder = (SliceRowViewHolder) viewHolder;
        LiveData liveData = (LiveData) ((ArrayList) this.mSliceLiveData).get(i);
        VolumePanelDialogDelegate volumePanelDialogDelegate = VolumePanelSlicesAdapter.this.mLifecycleOwner;
        SliceView sliceView = sliceRowViewHolder.mSliceView;
        liveData.observe(volumePanelDialogDelegate, sliceView);
        Slice slice = (Slice) liveData.getValue();
        if (slice != null && !slice.getHints().contains(LockScreenStatisticUtil.REPORT_ERROR)) {
            Iterator<SliceItem> it = slice.getItems().iterator();
            while (it.hasNext()) {
                if (it.next().getFormat().equals("slice")) {
                    sliceView.setVisibility(0);
                    return;
                }
            }
        }
        sliceView.setVisibility(8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new SliceRowViewHolder(OplusLockIconView$$ExternalSyntheticOutline0.m(viewGroup, R.layout.volume_panel_slice_slider_row, viewGroup, false));
    }

    public void setOnSliceActionListener(SliceView.OnSliceActionListener onSliceActionListener) {
        this.mOnSliceActionListener = onSliceActionListener;
    }
}
