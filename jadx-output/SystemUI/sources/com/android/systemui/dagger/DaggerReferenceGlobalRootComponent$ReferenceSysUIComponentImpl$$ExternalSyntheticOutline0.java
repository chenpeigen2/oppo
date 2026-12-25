package com.android.systemui.dagger;

import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import dagger.internal.DoubleCheck;
import dagger.internal.Provider;
import dagger.internal.SetBuilder;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class DaggerReferenceGlobalRootComponent$ReferenceSysUIComponentImpl$$ExternalSyntheticOutline0 {
    public static Set m(Provider provider, SetBuilder setBuilder) {
        setBuilder.add(provider.get());
        return setBuilder.build();
    }

    public static DoubleCheck m(DaggerReferenceGlobalRootComponent.ReferenceGlobalRootComponentImpl referenceGlobalRootComponentImpl, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl referenceSysUIComponentImpl, int i) {
        return DoubleCheck.provider(new DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider(referenceGlobalRootComponentImpl, referenceSysUIComponentImpl, i));
    }
}
