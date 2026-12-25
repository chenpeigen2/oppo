package com.android.systemui.qs.tiles.dialog;

import android.content.Context;
import com.android.systemui.R;
import com.android.systemui.plugins.qs.TileDetailsViewModel;
import com.android.systemui.statusbar.policy.ui.dialog.viewmodel.ModesDialogViewModel;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ModesDetailsViewModel implements TileDetailsViewModel {
    private final Function0 onSettingsClick;
    private final String subTitle = "";
    private final String title;
    private final ModesDialogViewModel viewModel;

    public ModesDetailsViewModel(Context context, Function0 function0, ModesDialogViewModel modesDialogViewModel) {
        this.onSettingsClick = function0;
        this.viewModel = modesDialogViewModel;
        this.title = context.getString(R.string.quick_settings_modes_label);
    }

    @Override // com.android.systemui.plugins.qs.TileDetailsViewModel
    public final void clickOnSettingsButton() {
        this.onSettingsClick.invoke();
    }

    @Override // com.android.systemui.plugins.qs.TileDetailsViewModel
    public String getSubTitle() {
        return this.subTitle;
    }

    @Override // com.android.systemui.plugins.qs.TileDetailsViewModel
    public String getTitle() {
        return this.title;
    }

    public final ModesDialogViewModel getViewModel() {
        return this.viewModel;
    }
}
