package com.oplus.systemui.notification.row.menupanel.snoozepanel;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.android.systemui.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SettingsPanelListContentAdapter extends RecyclerView.Adapter {
    private final Context context;
    private final List<ButtonModel> srcList = new ArrayList();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ViewHolder extends RecyclerView.ViewHolder {
        public RadioButton itemRadio;
        public TextView itemText;

        public ViewHolder(SettingsPanelListContentAdapter settingsPanelListContentAdapter, View view) {
            super(view);
            this.itemText = (TextView) view.findViewById(R.id.title);
            this.itemRadio = (RadioButton) view.findViewById(R.id.selected);
        }

        public final RadioButton getItemRadio() {
            return this.itemRadio;
        }

        public final TextView getItemText() {
            return this.itemText;
        }

        public final void setItemRadio(RadioButton radioButton) {
            this.itemRadio = radioButton;
        }

        public final void setItemText(TextView textView) {
            this.itemText = textView;
        }
    }

    public SettingsPanelListContentAdapter(Context context) {
        this.context = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.srcList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        ButtonModel buttonModel = (ButtonModel) CollectionsKt___CollectionsKt.getOrNull(this.srcList, i);
        if (buttonModel != null) {
            return buttonModel.getType();
        }
        return 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(ViewHolder viewHolder, int i) {
        ButtonModel buttonModel = (ButtonModel) CollectionsKt___CollectionsKt.getOrNull(this.srcList, i);
        if (buttonModel != null) {
            TextView itemText = viewHolder.getItemText();
            if (itemText != null) {
                itemText.setText(buttonModel.getTemplate().getText());
            }
            RadioButton itemRadio = viewHolder.getItemRadio();
            if (itemRadio != null) {
                itemRadio.setChecked(buttonModel.getTemplate().getChecked());
                SettingsPanelListContentAdapter$onBindViewHolder$1$2$1 settingsPanelListContentAdapter$onBindViewHolder$1$2$1 = new SettingsPanelListContentAdapter$onBindViewHolder$1$2$1();
                settingsPanelListContentAdapter$onBindViewHolder$1$2$1.$model = buttonModel;
                VarHandle.storeStoreFence();
                itemRadio.setOnClickListener(settingsPanelListContentAdapter$onBindViewHolder$1$2$1);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View viewInflate = LayoutInflater.from(this.context).inflate(R.layout.notification_settings_panel_content_button_radio, viewGroup, false);
        viewInflate.getClass();
        return new ViewHolder(this, viewInflate);
    }

    public final void setSrc(List<? extends ButtonModel> list) {
        this.srcList.clear();
        this.srcList.addAll(list);
        notifyItemRangeChanged(0, this.srcList.size());
    }
}
