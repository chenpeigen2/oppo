package com.android.systemui.volume.panel.component.devicesetting.ui.composable;

import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.SnapshotMutableIntStateImpl;
import androidx.compose.ui.layout.LayoutCoordinates;
import com.android.systemui.volume.panel.component.popup.ui.composable.VolumePanelPopup;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DeviceSettingComponent$$ExternalSyntheticLambda3 implements Function1 {
    public /* synthetic */ float f$0;
    public /* synthetic */ MutableIntState f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float f = this.f$0;
        MutableIntState mutableIntState = this.f$1;
        SnapshotMutableIntStateImpl snapshotMutableIntStateImpl = (SnapshotMutableIntStateImpl) mutableIntState;
        snapshotMutableIntStateImpl.setIntValue(VolumePanelPopup.Companion.calculateGravity((LayoutCoordinates) obj, f));
        return Unit.INSTANCE;
    }
}
