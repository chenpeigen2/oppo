package com.android.systemui.statusbar.dagger;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.Display;
import com.android.systemui.R;
import com.android.systemui.common.ui.ConfigurationState;
import com.android.systemui.common.ui.ConfigurationStateImpl;
import com.android.systemui.statusbar.data.repository.StatusBarConfigurationController;
import com.android.systemui.statusbar.data.repository.StatusBarModePerDisplayRepository;
import com.android.systemui.statusbar.phone.ConfigurationControllerImpl;
import com.android.systemui.statusbar.quickactions.av.domain.interactor.AvControlsChipInteractor;
import com.android.systemui.statusbar.quickactions.av.domain.interactor.AvControlsChipInteractorImpl;
import com.android.systemui.statusbar.ui.SystemBarUtilsState;
import com.android.systemui.statusbar.window.StatusBarWindowController;
import com.android.systemui.statusbar.window.StatusBarWindowControllerStore;
import javax.inject.Provider;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface PerDisplayStatusBarModule {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final AvControlsChipInteractor avControlsChipInteractor(Provider provider, AvControlsChipInteractorImpl.Factory factory, CoroutineScope coroutineScope, StatusBarModePerDisplayRepository statusBarModePerDisplayRepository) {
            Object obj = provider.get();
            obj.getClass();
            return (AvControlsChipInteractor) obj;
        }

        public final ConfigurationState configurationState(ConfigurationStateImpl.Factory factory, StatusBarConfigurationController statusBarConfigurationController, Context context) {
            return factory.create(context, statusBarConfigurationController);
        }

        public final StatusBarConfigurationController provideStatusBarConfigurationController(Context context, ConfigurationControllerImpl.Factory factory) {
            return factory.create(context);
        }

        public final Context provideStatusBarWindowContext(Display display, Context context) {
            if (display.getDisplayId() == 0) {
                return context;
            }
            Context contextCreateWindowContext = context.createWindowContext(display, 2000, Bundle.EMPTY);
            contextCreateWindowContext.setTheme(R.style.Theme_SystemUI);
            return contextCreateWindowContext;
        }

        public final Resources provideStatusBarWindowResources(Context context) {
            return context.getResources();
        }

        public final StatusBarWindowController statusBarWindowController(int i, StatusBarWindowControllerStore statusBarWindowControllerStore) {
            return (StatusBarWindowController) statusBarWindowControllerStore.forDisplay(i);
        }

        public final SystemBarUtilsState systemBarUtilsState(Context context, StatusBarConfigurationController statusBarConfigurationController, SystemBarUtilsState.Factory factory) {
            return factory.create(context, statusBarConfigurationController);
        }
    }
}
