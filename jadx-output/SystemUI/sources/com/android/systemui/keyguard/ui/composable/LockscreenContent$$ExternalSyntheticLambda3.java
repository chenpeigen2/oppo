package com.android.systemui.keyguard.ui.composable;

import android.view.View;
import androidx.compose.animation.core.Animatable;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import com.android.systemui.keyguard.ui.viewmodel.LockscreenContentViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class LockscreenContent$$ExternalSyntheticLambda3 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ LockscreenContent$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return LockscreenContent.$r8$lambda$XqbWaf9S0XiK5MPxokqho40ja4s((LockscreenContent) this.f$0, (View) this.f$1);
            default:
                ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) ((GraphicsLayerScope) obj);
                reusableGraphicsLayerScope.setAlpha(Math.min(((LockscreenContentViewModel) this.f$0).getAlpha(), ((Number) ((Animatable) this.f$1).getValue()).floatValue()));
                return Unit.INSTANCE;
        }
    }
}
