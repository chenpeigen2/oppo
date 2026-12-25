package com.oplus.systemui;

import android.content.Context;
import com.android.systemui.SystemUIAppComponentFactoryBase;
import com.android.systemui.SystemUIInitializer;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.observer.ObserverDispatcher;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusSystemUIAppComponentFactory extends SystemUIAppComponentFactoryBase {
    @Override // com.android.systemui.SystemUIAppComponentFactoryBase
    public SystemUIInitializer createSystemUIInitializer(Context context) {
        FeatureOption.INSTANCE.init(context);
        ObserverDispatcher.getInstance().init(context);
        return new OplusSystemUIInitializerImpl(context);
    }
}
