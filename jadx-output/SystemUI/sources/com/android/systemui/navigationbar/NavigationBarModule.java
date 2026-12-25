package com.android.systemui.navigationbar;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.android.app.displaylib.PerDisplayRepository;
import com.android.systemui.R;
import com.android.systemui.model.SysUiState;
import com.android.systemui.navigationbar.views.NavigationBarFrame;
import com.android.systemui.navigationbar.views.NavigationBarView;
import com.android.systemui.utils.windowmanager.WindowManagerProvider;
import com.android.systemui.utils.windowmanager.WindowManagerProviderImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface NavigationBarModule {
    static LayoutInflater provideLayoutInflater(Context context) {
        return LayoutInflater.from(context);
    }

    static NavigationBarFrame provideNavigationBarFrame(LayoutInflater layoutInflater) {
        return (NavigationBarFrame) layoutInflater.inflate(R.layout.navigation_bar_window, (ViewGroup) null);
    }

    static NavigationBarView provideNavigationBarview(LayoutInflater layoutInflater, NavigationBarFrame navigationBarFrame) {
        return (NavigationBarView) layoutInflater.inflate(R.layout.navigation_bar, navigationBarFrame).findViewById(R.id.navigation_bar_view);
    }

    static SysUiState provideSysUiState(Context context, SysUiState sysUiState, PerDisplayRepository perDisplayRepository) {
        SysUiState sysUiState2 = (SysUiState) perDisplayRepository.get(context.getDisplayId());
        return sysUiState2 == null ? sysUiState : sysUiState2;
    }

    static WindowManager provideWindowManager(Context context, WindowManagerProvider windowManagerProvider) {
        return ((WindowManagerProviderImpl) windowManagerProvider).getWindowManager(context);
    }
}
