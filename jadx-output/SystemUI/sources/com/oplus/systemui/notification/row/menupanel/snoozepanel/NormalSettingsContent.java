package com.oplus.systemui.notification.row.menupanel.snoozepanel;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.systemui.R;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class NormalSettingsContent extends LinearLayout {
    private SettingsPanelListContentAdapter listContentAdapter;
    private RecyclerView recyclerView;

    public NormalSettingsContent(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        Resources resources = getResources();
        if (resources != null) {
            resources.getDimensionPixelSize(R.dimen.setting_panel_container_margin_top);
        }
        Resources resources2 = getResources();
        if (resources2 != null) {
            resources2.getDimensionPixelSize(R.dimen.setting_panel_header_height);
        }
    }

    public final void applyModel(SettingsPanelModel settingsPanelModel) throws Resources.NotFoundException {
        List<ButtonModel> listEmptyList;
        if (settingsPanelModel == null || !settingsPanelModel.isLargeSpaceMargin) {
            Resources resources = getResources();
            if (resources != null) {
                resources.getDimensionPixelSize(R.dimen.settings_panel_margin_vertical);
            }
        } else {
            Resources resources2 = getResources();
            if (resources2 != null) {
                resources2.getDimensionPixelSize(R.dimen.settings_panel_margin_vertical_large);
            }
        }
        if (settingsPanelModel != null) {
            settingsPanelModel.setPanelContent(this);
        }
        SettingsPanelListContentAdapter settingsPanelListContentAdapter = this.listContentAdapter;
        if (settingsPanelListContentAdapter != null) {
            if (settingsPanelModel == null || (listEmptyList = settingsPanelModel.getActions()) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            settingsPanelListContentAdapter.setSrc(listEmptyList);
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.listContentAdapter = new SettingsPanelListContentAdapter(getContext());
        this.recyclerView = (RecyclerView) findViewById(R.id.recycler_view);
        getContext();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(1);
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(linearLayoutManager);
        }
        RecyclerView recyclerView2 = this.recyclerView;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.listContentAdapter);
        }
    }

    public NormalSettingsContent(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NormalSettingsContent(Context context) {
        this(context, null);
    }
}
