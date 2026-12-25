package com.android.systemui.statusbar.phone.dagger;

import android.content.Context;
import com.android.app.displaylib.PerDisplayInstanceRepositoryImpl;
import com.android.app.displaylib.PerDisplayRepository;
import com.android.systemui.display.dagger.ReferenceSysUIDisplaySubcomponent;
import com.android.systemui.statusbar.core.StatusBarInitializerImpl;
import com.android.systemui.statusbar.domain.interactor.StatusBarIconRefreshPerDisplayInstanceProvider;
import com.android.systemui.statusbar.gesture.StatusBarLongPressGestureDetector;
import com.android.systemui.statusbar.window.StatusBarWindowController;
import com.android.systemui.statusbar.window.StatusBarWindowControllerStore;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface StatusBarPhoneModule {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final StatusBarLongPressGestureDetector defaultLongPressGestureDetector(Context context, StatusBarLongPressGestureDetector.Factory factory) {
            return factory.create(context);
        }

        public final PerDisplayRepository provideStatusBarIconRefreshPerDisplayProvider(PerDisplayInstanceRepositoryImpl.Factory factory, StatusBarIconRefreshPerDisplayInstanceProvider statusBarIconRefreshPerDisplayInstanceProvider) {
            return factory.create("StatusBarIconRefreshInteractor", statusBarIconRefreshPerDisplayInstanceProvider, null, (28 & 8) == 0, (28 & 16) == 0);
        }

        public final StatusBarInitializerImpl statusBarInitializerImpl(StatusBarInitializerImpl.Factory factory, StatusBarWindowControllerStore statusBarWindowControllerStore, PerDisplayRepository perDisplayRepository) {
            Object obj = perDisplayRepository.get(0);
            obj.getClass();
            ReferenceSysUIDisplaySubcomponent referenceSysUIDisplaySubcomponent = (ReferenceSysUIDisplaySubcomponent) obj;
            return factory.create(0, (StatusBarWindowController) statusBarWindowControllerStore.getDefaultDisplay(), referenceSysUIDisplaySubcomponent.getStatusBarModeRepo(), referenceSysUIDisplaySubcomponent.getStatusBarRootFactory(), referenceSysUIDisplaySubcomponent.getHomeStatusBarComponentFactory());
        }
    }
}
