package com.android.systemui.volume.panel.component.spatialaudio.ui.composable;

import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.systemui.volume.panel.component.selector.ui.composable.VolumePanelRadioButtonBarScope;
import com.android.systemui.volume.panel.component.selector.ui.composable.VolumePanelRadioButtonBarScopeImpl;
import com.android.systemui.volume.panel.component.spatial.ui.viewmodel.SpatialAudioButtonViewModel;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SpatialAudioPopup$$ExternalSyntheticLambda3 implements Function1 {
    public /* synthetic */ State f$0;
    public /* synthetic */ SpatialAudioPopup f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        State state = this.f$0;
        SpatialAudioPopup spatialAudioPopup = this.f$1;
        VolumePanelRadioButtonBarScope volumePanelRadioButtonBarScope = (VolumePanelRadioButtonBarScope) obj;
        for (SpatialAudioButtonViewModel spatialAudioButtonViewModel : (List) state.getValue()) {
            String string = spatialAudioButtonViewModel.getButton().getLabel().toString();
            boolean z = spatialAudioButtonViewModel.getButton().isActive;
            SpatialAudioPopup$$ExternalSyntheticLambda7 spatialAudioPopup$$ExternalSyntheticLambda7 = new SpatialAudioPopup$$ExternalSyntheticLambda7();
            spatialAudioPopup$$ExternalSyntheticLambda7.f$0 = spatialAudioPopup;
            spatialAudioPopup$$ExternalSyntheticLambda7.f$1 = spatialAudioButtonViewModel;
            VarHandle.storeStoreFence();
            SpatialAudioPopup$$ExternalSyntheticLambda8 spatialAudioPopup$$ExternalSyntheticLambda8 = new SpatialAudioPopup$$ExternalSyntheticLambda8(0);
            spatialAudioPopup$$ExternalSyntheticLambda8.f$0 = spatialAudioButtonViewModel;
            VarHandle.storeStoreFence();
            ComposableLambda composableLambdaComposableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(666734551, true, spatialAudioPopup$$ExternalSyntheticLambda8);
            SpatialAudioPopup$$ExternalSyntheticLambda8 spatialAudioPopup$$ExternalSyntheticLambda82 = new SpatialAudioPopup$$ExternalSyntheticLambda8(1);
            spatialAudioPopup$$ExternalSyntheticLambda82.f$0 = string;
            VarHandle.storeStoreFence();
            ((VolumePanelRadioButtonBarScopeImpl) volumePanelRadioButtonBarScope).item(z, spatialAudioPopup$$ExternalSyntheticLambda7, composableLambdaComposableLambdaInstance, ComposableLambdaKt.composableLambdaInstance(2005226806, true, spatialAudioPopup$$ExternalSyntheticLambda82), string);
        }
        return Unit.INSTANCE;
    }
}
