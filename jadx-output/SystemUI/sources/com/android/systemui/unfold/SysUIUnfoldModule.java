package com.android.systemui.unfold;

import com.android.systemui.unfold.SysUIUnfoldComponent;
import com.android.systemui.unfold.util.NaturalRotationUnfoldProgressProvider;
import com.android.systemui.unfold.util.ScopedUnfoldTransitionProgressProvider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class SysUIUnfoldModule {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final Optional<SysUIUnfoldComponent> provideSysUIUnfoldComponent(Optional<UnfoldTransitionProgressProvider> optional, Optional<NaturalRotationUnfoldProgressProvider> optional2, Optional<ScopedUnfoldTransitionProgressProvider> optional3, Optional<UnfoldTransitionProgressProvider> optional4, SysUIUnfoldComponent.Factory factory) {
            UnfoldTransitionProgressProvider unfoldTransitionProgressProviderOrElse = optional.orElse(null);
            NaturalRotationUnfoldProgressProvider naturalRotationUnfoldProgressProviderOrElse = optional2.orElse(null);
            ScopedUnfoldTransitionProgressProvider scopedUnfoldTransitionProgressProviderOrElse = optional3.orElse(null);
            UnfoldTransitionProgressProvider unfoldTransitionProgressProviderOrElse2 = optional4.orElse(null);
            if (unfoldTransitionProgressProviderOrElse == null || naturalRotationUnfoldProgressProviderOrElse == null || scopedUnfoldTransitionProgressProviderOrElse == null || unfoldTransitionProgressProviderOrElse2 == null) {
                Optional<SysUIUnfoldComponent> optionalEmpty = Optional.empty();
                optionalEmpty.getClass();
                return optionalEmpty;
            }
            Optional<SysUIUnfoldComponent> optionalOf = Optional.of(factory.create(unfoldTransitionProgressProviderOrElse, naturalRotationUnfoldProgressProviderOrElse, scopedUnfoldTransitionProgressProviderOrElse, unfoldTransitionProgressProviderOrElse2));
            optionalOf.getClass();
            return optionalOf;
        }
    }
}
