package com.android.systemui.bluetooth.ui.viewModel;

import com.android.systemui.plugins.qs.TileDetailsViewModel;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BluetoothDetailsViewModel implements TileDetailsViewModel {
    private final BluetoothDetailsContentViewModel detailsContentViewModel;
    private final Function0 onSettingsClick;

    public BluetoothDetailsViewModel(Function0 function0, BluetoothDetailsContentViewModel bluetoothDetailsContentViewModel) {
        this.onSettingsClick = function0;
        this.detailsContentViewModel = bluetoothDetailsContentViewModel;
    }

    @Override // com.android.systemui.plugins.qs.TileDetailsViewModel
    public final void clickOnSettingsButton() {
        this.onSettingsClick.invoke();
    }

    public final BluetoothDetailsContentViewModel getDetailsContentViewModel() {
        return this.detailsContentViewModel;
    }

    @Override // com.android.systemui.plugins.qs.TileDetailsViewModel
    public boolean getRequiresAsyncLoading() {
        return true;
    }

    @Override // com.android.systemui.plugins.qs.TileDetailsViewModel
    public String getSubTitle() {
        return this.detailsContentViewModel.getSubTitle();
    }

    @Override // com.android.systemui.plugins.qs.TileDetailsViewModel
    public String getTitle() {
        return this.detailsContentViewModel.getTitle();
    }
}
