package com.android.systemui.shade.ui.composable;

import androidx.compose.animation.core.Animatable;
import androidx.compose.foundation.ScrollState;
import com.android.systemui.statusbar.notification.stack.shared.model.ShadeScrollState;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SingleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda15 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Animatable f$0;
    public /* synthetic */ ScrollState f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean z = false;
        switch (this.$r8$classId) {
            case 0:
                Animatable animatable = this.f$0;
                ScrollState scrollState = this.f$1;
                if (((Number) animatable.getValue()).floatValue() >= 0.0f && scrollState.getValue() == 0) {
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                Animatable animatable2 = this.f$0;
                ScrollState scrollState2 = this.f$1;
                if (((Number) animatable2.getValue()).floatValue() >= 0.0f && scrollState2.getValue() == 0) {
                    z = true;
                }
                return new ShadeScrollState(scrollState2.getValue(), scrollState2.getMaxValue(), z);
        }
    }
}
