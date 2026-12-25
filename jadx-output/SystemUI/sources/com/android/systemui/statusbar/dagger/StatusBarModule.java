package com.android.systemui.statusbar.dagger;

import android.content.Context;
import com.android.app.displaylib.PerDisplayRepository;
import com.android.systemui.CoreStartable;
import com.android.systemui.display.dagger.SystemUIDisplaySubcomponent;
import com.android.systemui.display.data.repository.DisplayWindowPropertiesRepositoryImpl;
import com.android.systemui.display.shared.model.DisplayWindowProperties;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogBufferFactory;
import com.android.systemui.statusbar.data.repository.LightBarControllerStore;
import com.android.systemui.statusbar.layout.StatusBarContentInsetsProvider;
import com.android.systemui.statusbar.layout.ui.viewmodel.StatusBarContentInsetsViewModel;
import com.android.systemui.statusbar.phone.LightBarController;
import dagger.Lazy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface StatusBarModule {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final StatusBarContentInsetsProvider contentInsetsProvider(PerDisplayRepository perDisplayRepository) {
            Object obj = perDisplayRepository.get(0);
            obj.getClass();
            return ((SystemUIDisplaySubcomponent) obj).getStatusBarContentInsetsProvider();
        }

        public final StatusBarContentInsetsViewModel contentInsetsViewModel(StatusBarContentInsetsProvider statusBarContentInsetsProvider) {
            return new StatusBarContentInsetsViewModel(statusBarContentInsetsProvider);
        }

        public final LightBarController lightBarController(LightBarControllerStore lightBarControllerStore) {
            return (LightBarController) lightBarControllerStore.getDefaultDisplay();
        }

        public final Context provideDefaultStatusBarContext(DisplayWindowPropertiesRepositoryImpl displayWindowPropertiesRepositoryImpl, Context context) {
            Context context2;
            DisplayWindowProperties displayWindowProperties = displayWindowPropertiesRepositoryImpl.get(0, 2000);
            return (displayWindowProperties == null || (context2 = displayWindowProperties.getContext()) == null) ? context : context2;
        }

        public final LogBuffer provideOngoingCallLogBuffer(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "OngoingCall", 75, false, null, 28);
        }

        public final LogBuffer provideWindowLogBuffer(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "StatusBarWindow", 120, false, null, 28);
        }

        public final CoreStartable providesShareToAppChipViewModel(Lazy lazy) {
            Object obj = lazy.get();
            obj.getClass();
            return (CoreStartable) obj;
        }
    }
}
