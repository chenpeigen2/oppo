package com.android.systemui.dagger;

import com.android.systemui.unfold.SysUIUnfoldComponent;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class CommonSystemUIUnfoldModule {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final Optional<SysUIUnfoldComponent> sysUiUnfoldComponent(Optional<Optional<SysUIUnfoldComponent>> optional) {
            return optional.isPresent() ? optional.get() : Optional.empty();
        }
    }
}
