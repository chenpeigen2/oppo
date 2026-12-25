package com.android.systemui.statusbar.pipeline.shared.domain.interactor;

import android.content.res.Resources;
import com.android.systemui.R;
import com.android.systemui.shared.settings.data.repository.SecureSettingsRepository;
import com.android.systemui.statusbar.systemstatusicons.domain.interactor.SystemStatusIconBlocklistInteractor;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class HomeStatusBarIconBlockListInteractor implements SystemStatusIconBlocklistInteractor {
    private final Flow blockedIconSlots;
    private final String[] defaultBlockedIcons;
    private final Flow iconBlockList;
    private final Flow shouldShowVibrateIcon;
    private final String vibrateIconSlot;

    public HomeStatusBarIconBlockListInteractor(Resources resources, SecureSettingsRepository secureSettingsRepository) {
        this.defaultBlockedIcons = resources.getStringArray(R.array.config_collapsed_statusbar_icon_blocklist);
        this.vibrateIconSlot = resources.getString(17042168);
        Flow flowIntSetting = secureSettingsRepository.intSetting("status_bar_show_vibrate_icon", 0);
        HomeStatusBarIconBlockListInteractor$special$$inlined$map$1 homeStatusBarIconBlockListInteractor$special$$inlined$map$1 = new HomeStatusBarIconBlockListInteractor$special$$inlined$map$1(0);
        homeStatusBarIconBlockListInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flowIntSetting;
        VarHandle.storeStoreFence();
        this.shouldShowVibrateIcon = homeStatusBarIconBlockListInteractor$special$$inlined$map$1;
        HomeStatusBarIconBlockListInteractor$special$$inlined$map$2 homeStatusBarIconBlockListInteractor$special$$inlined$map$2 = new HomeStatusBarIconBlockListInteractor$special$$inlined$map$2();
        homeStatusBarIconBlockListInteractor$special$$inlined$map$2.$this_unsafeTransform$inlined = homeStatusBarIconBlockListInteractor$special$$inlined$map$1;
        homeStatusBarIconBlockListInteractor$special$$inlined$map$2.this$0 = this;
        VarHandle.storeStoreFence();
        this.blockedIconSlots = homeStatusBarIconBlockListInteractor$special$$inlined$map$2;
        Flow blockedIconSlots = getBlockedIconSlots();
        HomeStatusBarIconBlockListInteractor$special$$inlined$map$1 homeStatusBarIconBlockListInteractor$special$$inlined$map$12 = new HomeStatusBarIconBlockListInteractor$special$$inlined$map$1(1);
        homeStatusBarIconBlockListInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = blockedIconSlots;
        VarHandle.storeStoreFence();
        this.iconBlockList = homeStatusBarIconBlockListInteractor$special$$inlined$map$12;
    }

    @Override // com.android.systemui.statusbar.systemstatusicons.domain.interactor.SystemStatusIconBlocklistInteractor
    public Flow getBlockedIconSlots() {
        return this.blockedIconSlots;
    }

    public final Flow getIconBlockList() {
        return this.iconBlockList;
    }
}
