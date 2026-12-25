package com.android.wm.shell.dagger.pip;

import com.android.wm.shell.dagger.WMSingleton;
import com.android.wm.shell.pip.Pip;
import com.android.wm.shell.pip.PipTransitionController;
import com.android.wm.shell.pip.tv.TvPipController;
import com.android.wm.shell.pip.tv.TvPipTransition;
import com.android.wm.shell.pip2.tv.TvPipController;
import com.android.wm.shell.shared.pip.PipFlags;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class TvPipModule {
    @WMSingleton
    public static Optional<Pip> providePip(Optional<TvPipController.TvPipImpl> optional, Optional<TvPipController.TvPipImpl> optional2) {
        return PipFlags.isPip2ExperimentEnabled() ? Optional.ofNullable(optional2.orElse(null)) : Optional.ofNullable(optional.orElse(null));
    }

    @WMSingleton
    public static PipTransitionController providePipTransitionController(TvPipTransition tvPipTransition, com.android.wm.shell.pip2.tv.TvPipTransition tvPipTransition2) {
        return PipFlags.isPip2ExperimentEnabled() ? tvPipTransition2 : tvPipTransition;
    }
}
