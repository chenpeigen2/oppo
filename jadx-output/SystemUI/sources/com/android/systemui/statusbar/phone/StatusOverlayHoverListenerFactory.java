package com.android.systemui.statusbar.phone;

import android.content.res.Resources;
import android.view.View;
import com.android.app.displaylib.PerDisplayRepository;
import com.android.systemui.display.dagger.SystemUIDisplaySubcomponent;
import com.android.systemui.statusbar.data.repository.StatusBarConfigurationController;
import com.android.systemui.statusbar.policy.ConfigurationController;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class StatusOverlayHoverListenerFactory {
    private final ConfigurationController configurationController;
    private final PerDisplayRepository displaySubcomponentRepository;
    private final Resources resources;

    public StatusOverlayHoverListenerFactory(Resources resources, ConfigurationController configurationController, PerDisplayRepository perDisplayRepository) {
        this.resources = resources;
        this.configurationController = configurationController;
        this.displaySubcomponentRepository = perDisplayRepository;
    }

    public final StatusOverlayHoverListener createDarkAwareListener(View view, StateFlow stateFlow, Integer num) {
        SystemUIDisplaySubcomponent systemUIDisplaySubcomponent = (SystemUIDisplaySubcomponent) this.displaySubcomponentRepository.get(view.getContext().getDisplayId());
        StatusBarConfigurationController statusBarConfigurationController = systemUIDisplaySubcomponent != null ? systemUIDisplaySubcomponent.getStatusBarConfigurationController() : null;
        if (statusBarConfigurationController == null) {
            return null;
        }
        Resources resources = view.getResources();
        StatusOverlayHoverListenerFactory$createDarkAwareListener$$inlined$map$1 statusOverlayHoverListenerFactory$createDarkAwareListener$$inlined$map$1 = new StatusOverlayHoverListenerFactory$createDarkAwareListener$$inlined$map$1();
        statusOverlayHoverListenerFactory$createDarkAwareListener$$inlined$map$1.$this_unsafeTransform$inlined = stateFlow;
        statusOverlayHoverListenerFactory$createDarkAwareListener$$inlined$map$1.this$0 = this;
        statusOverlayHoverListenerFactory$createDarkAwareListener$$inlined$map$1.$view$inlined = view;
        VarHandle.storeStoreFence();
        return new StatusOverlayHoverListener(view, statusBarConfigurationController, resources, statusOverlayHoverListenerFactory$createDarkAwareListener$$inlined$map$1, num);
    }

    public final StatusOverlayHoverListener createListener(View view) {
        return new StatusOverlayHoverListener(view, this.configurationController, this.resources, FlowKt.flowOf(HoverTheme.LIGHT), null);
    }

    public final StatusOverlayHoverListener createDarkAwareListener(View view, StateFlow stateFlow) {
        return createDarkAwareListener(view, stateFlow, null);
    }

    public final StatusOverlayHoverListener createDarkAwareListener(View view, Integer num) {
        SystemUIDisplaySubcomponent systemUIDisplaySubcomponent = (SystemUIDisplaySubcomponent) this.displaySubcomponentRepository.get(view.getContext().getDisplayId());
        SysuiDarkIconDispatcher sysuiDarkIconDispatcher = systemUIDisplaySubcomponent != null ? systemUIDisplaySubcomponent.getSysuiDarkIconDispatcher() : null;
        if (sysuiDarkIconDispatcher == null) {
            return null;
        }
        return createDarkAwareListener(view, FlowKt.asStateFlow(((DarkIconDispatcherImpl) sysuiDarkIconDispatcher).mDarkChangeFlow), num);
    }
}
