package com.android.systemui.notifications.ui.composable;

import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.util.MathHelpersKt;
import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.ContentScope;
import com.android.compose.animation.scene.SceneTransitionLayoutState;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.statusbar.notification.stack.shared.model.ShadeScrimRounding;
import com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationsPlaceholderViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class NotificationsKt$$ExternalSyntheticLambda22 implements Function1 {
    public /* synthetic */ float f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ ContentScope f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ NotificationsPlaceholderViewModel f$4;
    public /* synthetic */ State f$5;
    public /* synthetic */ State f$6;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float fM4514constructorimpl = this.f$0;
        float f = this.f$1;
        ContentScope contentScope = this.f$2;
        boolean z = this.f$3;
        NotificationsPlaceholderViewModel notificationsPlaceholderViewModel = this.f$4;
        State state = this.f$5;
        State state2 = this.f$6;
        GraphicsLayerScope graphicsLayerScope = (GraphicsLayerScope) obj;
        SceneTransitionLayoutState layoutState = contentScope.getLayoutState();
        ContentKey notificationsShadeContentKey = notificationsPlaceholderViewModel.getNotificationsShadeContentKey();
        if (z || layoutState.isTransitioning(notificationsShadeContentKey, Scenes.Lockscreen)) {
            fM4514constructorimpl = Dp.m4514constructorimpl(MathHelpersKt.lerp(f, fM4514constructorimpl, RangesKt___RangesKt.coerceIn(((Number) state.getValue()).floatValue() / 0.1f, 0.0f, 1.0f)));
        }
        ShadeScrimRounding shadeScrimRounding = (ShadeScrimRounding) state2.getValue();
        float fM4514constructorimpl2 = shadeScrimRounding.isTopRounded ? fM4514constructorimpl : Dp.m4514constructorimpl(0.0f);
        if (!shadeScrimRounding.isBottomRounded) {
            fM4514constructorimpl = Dp.m4514constructorimpl(0.0f);
        }
        ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) graphicsLayerScope;
        reusableGraphicsLayerScope.setShape(RoundedCornerShapeKt.m638RoundedCornerShapea9UjIt4(fM4514constructorimpl2, fM4514constructorimpl2, fM4514constructorimpl, fM4514constructorimpl));
        reusableGraphicsLayerScope.setClip(true);
        return Unit.INSTANCE;
    }
}
