package com.android.systemui.accessibility.hearingaid;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.bluetooth.qsdialog.DeviceItem;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Pair;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class HearingDevicesListAdapter extends RecyclerView.Adapter {
    public HearingDevicesDialogDelegate mCallback;
    public List mItemList;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DeviceItemViewHolder extends RecyclerView.ViewHolder {
        public View mContainer;
        public Context mContext;
        public View mDividerView;
        public ImageView mGearIcon;
        public View mGearView;
        public ImageView mIconView;
        public TextView mNameView;
        public TextView mSummaryView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mItemList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        DeviceItem deviceItem = (DeviceItem) this.mItemList.get(i);
        DeviceItemViewHolder deviceItemViewHolder = (DeviceItemViewHolder) viewHolder;
        HearingDevicesDialogDelegate hearingDevicesDialogDelegate = this.mCallback;
        deviceItemViewHolder.mContainer.setEnabled(deviceItem.isEnabled);
        View view = deviceItemViewHolder.mContainer;
        HearingDevicesListAdapter$DeviceItemViewHolder$$ExternalSyntheticLambda0 hearingDevicesListAdapter$DeviceItemViewHolder$$ExternalSyntheticLambda0 = new HearingDevicesListAdapter$DeviceItemViewHolder$$ExternalSyntheticLambda0(0);
        hearingDevicesListAdapter$DeviceItemViewHolder$$ExternalSyntheticLambda0.f$0 = hearingDevicesDialogDelegate;
        hearingDevicesListAdapter$DeviceItemViewHolder$$ExternalSyntheticLambda0.f$1 = deviceItem;
        VarHandle.storeStoreFence();
        view.setOnClickListener(hearingDevicesListAdapter$DeviceItemViewHolder$$ExternalSyntheticLambda0);
        if (deviceItem.getBackground() != null) {
            deviceItemViewHolder.mContainer.setBackground(deviceItemViewHolder.mContext.getDrawable(deviceItem.getBackground().intValue()));
        }
        boolean z = deviceItem.isActive;
        Context context = deviceItemViewHolder.mContext;
        int color = z ? context.getColor(R.color.primary_text_default_material_light) : context.getColor(R.color.primary_text_holo_light);
        Pair<Drawable, String> iconWithDescription = deviceItem.getIconWithDescription();
        if (iconWithDescription != null) {
            deviceItemViewHolder.mIconView.setImageDrawable(iconWithDescription.getFirst());
            deviceItemViewHolder.mIconView.setContentDescription(iconWithDescription.getSecond());
        }
        TextView textView = deviceItemViewHolder.mNameView;
        boolean z2 = deviceItem.isActive;
        int i2 = com.android.systemui.R.style.TextAppearance_BluetoothTileDialog;
        textView.setTextAppearance(z2 ? 2132018717 : 2132018716);
        deviceItemViewHolder.mNameView.setText(deviceItem.getDeviceName());
        TextView textView2 = deviceItemViewHolder.mSummaryView;
        if (deviceItem.isActive) {
            i2 = 2132018717;
        }
        textView2.setTextAppearance(i2);
        deviceItemViewHolder.mSummaryView.setText(deviceItem.getConnectionSummary());
        deviceItemViewHolder.mGearIcon.getDrawable().mutate().setTint(color);
        View view2 = deviceItemViewHolder.mGearView;
        HearingDevicesListAdapter$DeviceItemViewHolder$$ExternalSyntheticLambda0 hearingDevicesListAdapter$DeviceItemViewHolder$$ExternalSyntheticLambda02 = new HearingDevicesListAdapter$DeviceItemViewHolder$$ExternalSyntheticLambda0(1);
        hearingDevicesListAdapter$DeviceItemViewHolder$$ExternalSyntheticLambda02.f$0 = hearingDevicesDialogDelegate;
        hearingDevicesListAdapter$DeviceItemViewHolder$$ExternalSyntheticLambda02.f$1 = deviceItem;
        VarHandle.storeStoreFence();
        view2.setOnClickListener(hearingDevicesListAdapter$DeviceItemViewHolder$$ExternalSyntheticLambda02);
        deviceItemViewHolder.mDividerView.setBackgroundColor(color);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View viewM = OplusLockIconView$$ExternalSyntheticOutline0.m(viewGroup, com.android.systemui.R.layout.bluetooth_device_item, viewGroup, false);
        Context context = viewGroup.getContext();
        DeviceItemViewHolder deviceItemViewHolder = new DeviceItemViewHolder(viewM);
        deviceItemViewHolder.mContext = context;
        deviceItemViewHolder.mContainer = viewM.requireViewById(com.android.systemui.R.id.bluetooth_device_row);
        deviceItemViewHolder.mNameView = (TextView) viewM.requireViewById(com.android.systemui.R.id.bluetooth_device_name);
        deviceItemViewHolder.mSummaryView = (TextView) viewM.requireViewById(com.android.systemui.R.id.bluetooth_device_summary);
        deviceItemViewHolder.mIconView = (ImageView) viewM.requireViewById(com.android.systemui.R.id.bluetooth_device_icon);
        deviceItemViewHolder.mGearIcon = (ImageView) viewM.requireViewById(com.android.systemui.R.id.gear_icon_image);
        deviceItemViewHolder.mGearView = viewM.requireViewById(com.android.systemui.R.id.gear_icon);
        deviceItemViewHolder.mDividerView = viewM.requireViewById(com.android.systemui.R.id.divider);
        VarHandle.storeStoreFence();
        return deviceItemViewHolder;
    }
}
