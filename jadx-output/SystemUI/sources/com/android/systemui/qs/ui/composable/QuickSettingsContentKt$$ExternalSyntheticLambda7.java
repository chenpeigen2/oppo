package com.android.systemui.qs.ui.composable;

import androidx.compose.runtime.MutableState;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.qs.shared.ui.QuickSettings$Elements;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class QuickSettingsContentKt$$ExternalSyntheticLambda7 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                Boolean bool = (Boolean) ((MutableState) obj).getValue();
                bool.booleanValue();
                return bool;
            default:
                return ((ContentScope) obj).currentAlpha(QuickSettings$Elements.INSTANCE.getQuickSettingsContent());
        }
    }
}
