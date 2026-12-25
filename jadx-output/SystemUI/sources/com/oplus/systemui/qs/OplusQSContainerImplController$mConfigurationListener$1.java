package com.oplus.systemui.qs;

import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.View;
import androidx.core.view.OneShotPreDrawListener;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.oplus.systemui.qs.fake.OplusQSFakeStatusController;
import com.oplus.systemui.qs.fake.OplusQSFakeStatusController$updateResource$$inlined$doOnPreDraw$1;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQSContainerImplController$mConfigurationListener$1 implements ConfigurationController.ConfigurationListener {
    public /* synthetic */ OplusQSContainerImplController this$0;

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onConfigChanged(Configuration configuration) throws Resources.NotFoundException {
        OplusQSContainerImplController oplusQSContainerImplController = this.this$0;
        OplusQSContainerImpl oplusQSContainerImpl = (OplusQSContainerImpl) oplusQSContainerImplController.mView;
        oplusQSContainerImpl.updateResources$8();
        ExpandHelper$$ExternalSyntheticOutline0.m$1(LogUtil.TAG_QS, "OplusQSContainerImpl", new StringBuilder("onConfigChanged mHasDispatchConfig= "), oplusQSContainerImpl.mHasDispatchConfig);
        if (oplusQSContainerImpl.mHasDispatchConfig && oplusQSContainerImpl.getVisibility() == 0 && oplusQSContainerImpl.mInflateConfiguration.diffPublicOnly(oplusQSContainerImpl.getResources().getConfiguration()) != 0) {
            LogUtil.i(LogUtil.TAG_QS, "OplusQSContainerImpl", "onConfigChanged => dispatchConfigurationChanged()");
            oplusQSContainerImpl.dispatchConfigurationChanged(oplusQSContainerImpl.getResources().getConfiguration());
        }
        oplusQSContainerImpl.mHasDispatchConfig = false;
        OplusQSFakeStatusController oplusQSFakeStatusController = oplusQSContainerImplController.oplusQSFakeStatusController;
        View view = oplusQSFakeStatusController.mView;
        OplusQSFakeStatusController$updateResource$$inlined$doOnPreDraw$1 oplusQSFakeStatusController$updateResource$$inlined$doOnPreDraw$1 = new OplusQSFakeStatusController$updateResource$$inlined$doOnPreDraw$1(0);
        oplusQSFakeStatusController$updateResource$$inlined$doOnPreDraw$1.this$0 = oplusQSFakeStatusController;
        VarHandle.storeStoreFence();
        OneShotPreDrawListener.add(view, oplusQSFakeStatusController$updateResource$$inlined$doOnPreDraw$1);
    }
}
