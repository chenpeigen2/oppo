package com.android.systemui.qs.ui.composable;

import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import com.android.systemui.qs.ui.viewmodel.QuickSettingsShadeOverlayContentViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class QuickSettingsShadeOverlay$$ExternalSyntheticLambda4 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ QuickSettingsShadeOverlay$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                QuickSettingsShadeOverlay$Content$lambda$14$lambda$13$$inlined$onDispose$1 quickSettingsShadeOverlay$Content$lambda$14$lambda$13$$inlined$onDispose$1 = new QuickSettingsShadeOverlay$Content$lambda$14$lambda$13$$inlined$onDispose$1();
                quickSettingsShadeOverlay$Content$lambda$14$lambda$13$$inlined$onDispose$1.$contentViewModel$inlined = (QuickSettingsShadeOverlayContentViewModel) obj2;
                VarHandle.storeStoreFence();
                return quickSettingsShadeOverlay$Content$lambda$14$lambda$13$$inlined$onDispose$1;
            default:
                ((ReusableGraphicsLayerScope) ((GraphicsLayerScope) obj)).setAlpha(((Number) ((State) obj2).getValue()).floatValue());
                return Unit.INSTANCE;
        }
    }
}
