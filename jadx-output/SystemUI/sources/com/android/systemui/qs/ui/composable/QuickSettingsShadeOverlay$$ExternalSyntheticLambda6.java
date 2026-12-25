package com.android.systemui.qs.ui.composable;

import androidx.compose.ui.geometry.Rect;
import com.android.systemui.qs.ui.viewmodel.QuickSettingsShadeOverlayContentViewModel;
import com.android.systemui.statusbar.notification.stack.shared.model.ShadeScrimBounds;
import com.android.systemui.statusbar.notification.stack.shared.model.ShadeScrimShape;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class QuickSettingsShadeOverlay$$ExternalSyntheticLambda6 implements Function3 {
    public /* synthetic */ QuickSettingsShadeOverlayContentViewModel f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        QuickSettingsShadeOverlayContentViewModel quickSettingsShadeOverlayContentViewModel = this.f$0;
        Rect rect = (Rect) obj;
        float fFloatValue = ((Float) obj2).floatValue();
        float fFloatValue2 = ((Float) obj3).floatValue();
        quickSettingsShadeOverlayContentViewModel.onShadeOverlayBoundsChanged(rect);
        quickSettingsShadeOverlayContentViewModel.onPanelShapeInWindowChanged(new ShadeScrimShape(new ShadeScrimBounds(rect), MathKt.roundToInt(fFloatValue), MathKt.roundToInt(fFloatValue2)));
        return Unit.INSTANCE;
    }
}
