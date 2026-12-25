package com.oplus.systemui;

import android.content.Context;
import com.android.systemui.SystemUIInitializer;
import com.android.systemui.dagger.GlobalRootComponent;
import com.oplus.systemui.dagger.DaggerOplusReferenceGlobalRootComponent;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusSystemUIInitializerImpl extends SystemUIInitializer {
    public OplusSystemUIInitializerImpl(Context context) {
        super(context);
    }

    @Override // com.android.systemui.SystemUIInitializer
    public GlobalRootComponent.Builder getGlobalRootComponentBuilder() {
        return new DaggerOplusReferenceGlobalRootComponent.Builder();
    }
}
