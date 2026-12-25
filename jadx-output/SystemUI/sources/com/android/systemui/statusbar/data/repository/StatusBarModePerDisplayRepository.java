package com.android.systemui.statusbar.data.repository;

import com.android.internal.view.AppearanceRegion;
import com.android.systemui.statusbar.core.StatusBarInitializer;
import com.android.systemui.statusbar.phone.fragment.dagger.HomeStatusBarComponent;
import java.util.List;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface StatusBarModePerDisplayRepository extends StatusBarInitializer.StatusBarViewLifecycleListener {
    StateFlow getOngoingProcessRequiresStatusBarVisible();

    StateFlow getStatusBarAppearance();

    StateFlow getStatusBarMode();

    StateFlow isInFullscreenMode();

    StateFlow isTransientShown();

    @Override // com.android.systemui.statusbar.core.StatusBarInitializer.StatusBarViewLifecycleListener
    /* bridge */ /* synthetic */ default void onStatusBarViewDestroyed(HomeStatusBarComponent homeStatusBarComponent) {
        super.onStatusBarViewDestroyed(homeStatusBarComponent);
    }

    @Override // com.android.systemui.statusbar.core.StatusBarInitializer.StatusBarViewLifecycleListener
    /* synthetic */ void onStatusBarViewInitialized(HomeStatusBarComponent homeStatusBarComponent);

    void setOngoingProcessRequiresStatusBarVisible(boolean z);

    void setSampledAppearanceRegions(List<? extends AppearanceRegion> list);
}
