package com.oplus.deviceplugin.sdk.ui.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.android.systemui.R;
import com.oplus.deviceplugin.sdk.entity.ImageState;
import com.oplus.deviceplugin.sdk.entity.PanelDevice;
import com.oplus.deviceplugin.sdk.entity.PanelStyle;
import com.oplus.deviceplugin.sdk.ui.view.battery.CompositeBatteryView;
import com.oplus.deviceplugin.sdk.utils.PlatformUtils;
import com.oplus.deviceplugin.sdk.utils.PluginLog;
import com.oplus.deviceplugin.sdk.utils.PluginUtils;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.TypeIntrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class j extends RecyclerView.Adapter {
    public Context a;
    public Context b;
    public n c;
    public com.oplus.deviceplugin.sdk.data.i d;
    public g e;
    public ArrayList f;
    public ArrayList g;

    public final void b(List list) {
        List list2 = CollectionsKt___CollectionsKt.toList(this.f);
        i iVar = new i();
        iVar.a = list2;
        iVar.b = list;
        iVar.c = true;
        VarHandle.storeStoreFence();
        DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(iVar);
        this.f.clear();
        this.f.addAll(list);
        diffResultCalculateDiff.dispatchUpdatesTo(this);
        PluginLog pluginLog = PluginLog.INSTANCE;
        int size = list2.size();
        int size2 = list.size();
        boolean z = false;
        if (list2.size() == list.size()) {
            int size3 = list2.size();
            int i = 0;
            while (true) {
                if (i >= size3) {
                    z = iVar.c;
                    break;
                } else if (!iVar.areItemsTheSame(i, i) || !iVar.areContentsTheSame(i, i)) {
                    break;
                } else {
                    i++;
                }
            }
        }
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("submitList: oldSize=", size, size2, ", newSize=", ", hasChange=");
        sbM.append(!z);
        pluginLog.i("PanelDeviceAdapter", sbM.toString());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.f.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (viewHolder instanceof h) {
            PanelDevice panelDevice = (PanelDevice) this.f.get(i);
            PluginLog.INSTANCE.d("PanelDeviceAdapter", "onBindViewHolder: position:" + i + "; " + panelDevice);
            View view = viewHolder.itemView;
            com.oplus.deviceplugin.sdk.ui.view.d dVar = view instanceof com.oplus.deviceplugin.sdk.ui.view.d ? (com.oplus.deviceplugin.sdk.ui.view.d) view : null;
            if (dVar != null) {
                dVar.f(panelDevice);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        PluginLog pluginLog = PluginLog.INSTANCE;
        pluginLog.d("PanelDeviceAdapter", "onCreateViewHolder");
        Context context = this.a;
        Context context2 = this.b;
        com.oplus.deviceplugin.sdk.data.i iVar = this.d;
        g gVar = this.e;
        n nVar = this.c;
        com.oplus.deviceplugin.sdk.ui.view.d dVar = new com.oplus.deviceplugin.sdk.ui.view.d(context2);
        dVar.a = context;
        dVar.b = context2;
        dVar.c = iVar;
        dVar.d = gVar;
        dVar.f = ImageState.NONE;
        dVar.q = PlatformUtils.isBlurEnable(context, dVar.getResources());
        dVar.r = PlatformUtils.isGlobalThemeApplied(dVar.getResources());
        dVar.s = PluginUtils.getCustomConfig(dVar.getResources(), dVar.getResources().getConfiguration());
        dVar.t = dVar.getResources().getDimension(R.dimen.classic_panel_bg_radius);
        dVar.u = 1.5f;
        dVar.setClipChildren(false);
        dVar.setClipToPadding(false);
        nVar.getClass();
        pluginLog.i("UiAdapter", "inflateItemLayout");
        View viewInflate = LayoutInflater.from(nVar.b).inflate(PanelStyle.Companion.isGenericStyle((PanelStyle) nVar.d.getValue()) ? R.layout.device_item : R.layout.device_item_flat, (ViewGroup) dVar, false);
        viewInflate.getClass();
        dVar.h = viewInflate;
        dVar.addView(viewInflate);
        pluginLog.i("UiAdapter", "setRecyclerViewItemWidth");
        n.a(nVar.a(), viewInflate);
        dVar.i = (ImageView) dVar.findViewById(R.id.deviceIcon);
        dVar.j = (TextView) dVar.findViewById(R.id.deviceName);
        dVar.k = (LinearLayout) dVar.findViewById(R.id.device_status);
        dVar.l = (TextView) dVar.findViewById(R.id.main_status);
        dVar.m = dVar.findViewById(R.id.divider);
        dVar.n = (TextView) dVar.findViewById(R.id.sub_status);
        dVar.o = (CompositeBatteryView) dVar.findViewById(R.id.composite_battery);
        dVar.p = (ImageView) dVar.findViewById(R.id.connection_status_icon);
        VarHandle.storeStoreFence();
        PluginUtils.initPressFeedback(this.a, dVar);
        h hVar = new h(dVar);
        hVar.a = dVar;
        VarHandle.storeStoreFence();
        return hVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        super.onViewAttachedToWindow(viewHolder);
        h hVar = (h) viewHolder;
        this.g.add(hVar);
        n nVar = this.c;
        View contentView = hVar.a.getContentView();
        nVar.getClass();
        PluginLog.INSTANCE.i("UiAdapter", "setRecyclerViewItemWidth");
        n.a(nVar.a(), contentView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        super.onViewDetachedFromWindow(viewHolder);
        TypeIntrinsics.asMutableCollection(this.g).remove(viewHolder);
    }
}
