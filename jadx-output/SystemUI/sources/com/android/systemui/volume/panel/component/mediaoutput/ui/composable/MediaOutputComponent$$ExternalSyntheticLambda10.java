package com.android.systemui.volume.panel.component.mediaoutput.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.volume.panel.component.mediaoutput.ui.viewmodel.DeviceIconViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MediaOutputComponent$$ExternalSyntheticLambda10 implements Function2 {
    public /* synthetic */ MediaOutputComponent f$0;
    public /* synthetic */ DeviceIconViewModel f$1;
    public /* synthetic */ Modifier f$2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Integer) obj2).getClass();
        this.f$0.ConnectedDeviceIcon(this.f$1, this.f$2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(1));
        return Unit.INSTANCE;
    }
}
