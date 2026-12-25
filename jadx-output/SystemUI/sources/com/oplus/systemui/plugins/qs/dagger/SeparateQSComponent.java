package com.oplus.systemui.plugins.qs.dagger;

import com.android.systemui.plugins.qs.OplusSeparateQSPlugin;
import com.oplus.systemui.plugins.qs.ContextInstance;
import com.oplus.systemui.plugins.qs.OplusSeparateQSPluginImpl;
import com.oplus.systemui.plugins.qs.dagger.SeparateQSViewComponent;
import com.oplus.systemui.plugins.qs.dagger.SeparateQsGuideComponent;
import java.util.Map;
import javax.inject.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface SeparateQSComponent {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Builder {
        SeparateQSComponent build();

        Builder contextInstance(ContextInstance contextInstance);

        Builder pluginStub(OplusSeparateQSPlugin.IStub iStub);
    }

    SeparateQsGuideComponent.Builder getGuideComponent();

    SeparateQSViewComponent.Factory getSeparateQSViewComponent();

    Map<Class<?>, Provider> getStartables();

    void inject(OplusSeparateQSPluginImpl oplusSeparateQSPluginImpl);
}
