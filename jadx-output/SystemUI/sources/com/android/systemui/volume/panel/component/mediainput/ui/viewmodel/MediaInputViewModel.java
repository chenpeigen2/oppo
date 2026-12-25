package com.android.systemui.volume.panel.component.mediainput.ui.viewmodel;

import com.android.internal.logging.UiEventLogger;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.lifecycle.Hydrator;
import com.android.systemui.media.dialog.MediaSwitchingType;
import com.android.systemui.volume.panel.component.mediainput.domain.interactor.MediaInputComponentInteractor;
import com.android.systemui.volume.panel.component.mediaoutput.domain.interactor.MediaOutputActionsInteractor;
import com.android.systemui.volume.panel.ui.VolumePanelUiEvent;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MediaInputViewModel extends HydratedActivatable {
    public static final /* synthetic */ KProperty[] $$delegatedProperties = {new PropertyReference1Impl(MediaInputViewModel.class, "hasInputDevice", "getHasInputDevice()Z", 0), ExpandHelper$$ExternalSyntheticOutline0.m(Reflection.factory, MediaInputViewModel.class, "connectedDeviceName", "getConnectedDeviceName()Ljava/lang/String;", 0), new PropertyReference1Impl(MediaInputViewModel.class, "connectedDeviceIcon", "getConnectedDeviceIcon()Lcom/android/systemui/common/shared/model/Icon;", 0)};
    private final MediaOutputActionsInteractor actionsInteractor;
    private final ReadOnlyProperty connectedDeviceIcon$delegate;
    private final ReadOnlyProperty connectedDeviceName$delegate;
    private final ReadOnlyProperty hasInputDevice$delegate;
    private final UiEventLogger uiEventLogger;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        MediaInputViewModel create();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MediaInputViewModel(MediaInputComponentInteractor mediaInputComponentInteractor, MediaOutputActionsInteractor mediaOutputActionsInteractor, UiEventLogger uiEventLogger) {
        super(3, null, false);
        this.actionsInteractor = mediaOutputActionsInteractor;
        this.uiEventLogger = uiEventLogger;
        Flow currentInputDevice = mediaInputComponentInteractor.getCurrentInputDevice();
        MediaInputViewModel$special$$inlined$map$1 mediaInputViewModel$special$$inlined$map$1 = new MediaInputViewModel$special$$inlined$map$1(0 == true ? 1 : 0);
        mediaInputViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = currentInputDevice;
        VarHandle.storeStoreFence();
        Hydrator.StateDelegateProvider stateDelegateProviderHydratedStateOf = hydratedStateOf((Flow) mediaInputViewModel$special$$inlined$map$1, (MediaInputViewModel$special$$inlined$map$1) Boolean.FALSE);
        KProperty[] kPropertyArr = $$delegatedProperties;
        this.hasInputDevice$delegate = stateDelegateProviderHydratedStateOf.provideDelegate(this, kPropertyArr[0]);
        Flow currentInputDevice2 = mediaInputComponentInteractor.getCurrentInputDevice();
        MediaInputViewModel$special$$inlined$map$1 mediaInputViewModel$special$$inlined$map$12 = new MediaInputViewModel$special$$inlined$map$1(1);
        mediaInputViewModel$special$$inlined$map$12.$this_unsafeTransform$inlined = currentInputDevice2;
        VarHandle.storeStoreFence();
        this.connectedDeviceName$delegate = hydratedStateOf(mediaInputViewModel$special$$inlined$map$12, (MediaInputViewModel$special$$inlined$map$1) null).provideDelegate(this, kPropertyArr[1]);
        Flow currentInputDevice3 = mediaInputComponentInteractor.getCurrentInputDevice();
        MediaInputViewModel$special$$inlined$map$1 mediaInputViewModel$special$$inlined$map$13 = new MediaInputViewModel$special$$inlined$map$1(2);
        mediaInputViewModel$special$$inlined$map$13.$this_unsafeTransform$inlined = currentInputDevice3;
        VarHandle.storeStoreFence();
        this.connectedDeviceIcon$delegate = hydratedStateOf((Flow) mediaInputViewModel$special$$inlined$map$13, (MediaInputViewModel$special$$inlined$map$1) new Icon.Resource(R.drawable.ic_media_home_devices, null)).provideDelegate(this, kPropertyArr[2]);
    }

    public final Icon getConnectedDeviceIcon() {
        return (Icon) this.connectedDeviceIcon$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final String getConnectedDeviceName() {
        return (String) this.connectedDeviceName$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final boolean getHasInputDevice() {
        return ((Boolean) this.hasInputDevice$delegate.getValue(this, $$delegatedProperties[0])).booleanValue();
    }

    public final void onBarClick(Expandable expandable) {
        this.uiEventLogger.log(VolumePanelUiEvent.VOLUME_PANEL_MEDIA_INPUT_CLICKED);
        this.actionsInteractor.onBarClick(null, expandable, MediaSwitchingType.INPUT);
    }
}
