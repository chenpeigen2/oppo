package com.android.systemui.statusbar.phone.dagger;

import com.android.systemui.keyguard.OplusDisplayPresentationManagerEx;
import com.android.systemui.statusbar.domain.interactor.OplusStatusBarIconRefreshInteractorEx;
import com.android.systemui.statusbar.pipeline.shared.domain.interactor.OplusHomeStatusBarInteractorEx;
import com.android.systemui.statusbar.pipeline.shared.domain.interactor.OplusStatusBarVisibilityInteractorEx;
import com.android.systemui.statusbar.policy.ShouldShowForDisplay;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface PerDisplayStatusBarReferenceModuleEx {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final OplusDisplayPresentationManagerEx provideOplusDisplayPresentationManagerEx() {
            return new OplusDisplayPresentationManagerEx();
        }

        public final OplusHomeStatusBarInteractorEx provideOplusHomeStatusBarInteractorEx() {
            return new OplusHomeStatusBarInteractorEx();
        }

        public final OplusStatusBarVisibilityInteractorEx provideOplusStatusBarVisibilityInteractorEx() {
            return new OplusStatusBarVisibilityInteractorEx();
        }

        public final ShouldShowForDisplay provideShouldShowForDisplay(int i) {
            return new ShouldShowForDisplay(i);
        }

        public final OplusStatusBarIconRefreshInteractorEx provideStatusBarIconRefreshInteractorEx() {
            return new OplusStatusBarIconRefreshInteractorEx();
        }
    }
}
