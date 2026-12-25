package com.android.wm.shell.dagger.pip;

import com.android.wm.shell.dagger.WMSingleton;
import com.android.wm.shell.pip.Pip;
import com.android.wm.shell.pip.PipTransition;
import com.android.wm.shell.pip.PipTransitionController;
import com.android.wm.shell.pip.phone.PipController;
import com.android.wm.shell.pip2.phone.PipController;
import com.android.wm.shell.shared.pip.PipFlags;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class PipModule {
    @WMSingleton
    public static Optional<Pip> providePip(Optional<PipController.PipImpl> optional, Optional<PipController.PipImpl> optional2) {
        return PipFlags.isPip2ExperimentEnabled() ? Optional.ofNullable(optional2.orElse(null)) : Optional.ofNullable(optional.orElse(null));
    }

    @WMSingleton
    public static PipTransitionController providePipTransitionController(PipTransition pipTransition, com.android.wm.shell.pip2.phone.PipTransition pipTransition2) {
        return PipFlags.isPip2ExperimentEnabled() ? pipTransition2 : pipTransition;
    }
}
