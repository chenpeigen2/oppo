package com.android.systemui.scene;

import com.android.internal.jank.InteractionJankMonitor;
import com.android.systemui.keyguard.domain.interactor.KeyguardClockInteractor;
import com.android.systemui.keyguard.ui.composable.LockscreenContent;
import com.android.systemui.keyguard.ui.composable.elements.LockscreenElements;
import com.android.systemui.keyguard.ui.viewmodel.LockscreenBehindScrimViewModel;
import com.android.systemui.keyguard.ui.viewmodel.LockscreenContentViewModel;
import com.android.systemui.keyguard.ui.viewmodel.LockscreenFrontScrimViewModel;
import java.lang.invoke.VarHandle;
import javax.inject.Provider;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface LockscreenSceneModule {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final LockscreenContent providesLockscreenContent(LockscreenContentViewModel.Factory factory, LockscreenFrontScrimViewModel.Factory factory2, LockscreenBehindScrimViewModel.Factory factory3, LockscreenElements lockscreenElements, KeyguardClockInteractor keyguardClockInteractor, InteractionJankMonitor interactionJankMonitor) {
            return new LockscreenContent(factory, factory2, factory3, lockscreenElements, keyguardClockInteractor, interactionJankMonitor);
        }

        public final Function0 viewProvider(Provider provider) {
            LockscreenSceneModule$Companion$$ExternalSyntheticLambda0 lockscreenSceneModule$Companion$$ExternalSyntheticLambda0 = new LockscreenSceneModule$Companion$$ExternalSyntheticLambda0();
            lockscreenSceneModule$Companion$$ExternalSyntheticLambda0.f$0 = provider;
            VarHandle.storeStoreFence();
            return lockscreenSceneModule$Companion$$ExternalSyntheticLambda0;
        }
    }
}
