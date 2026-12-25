package com.android.systemui.keyguard.ui.composable;

import androidx.compose.animation.core.Animatable;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.SnapshotMutableFloatStateImpl;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class LockscreenContent$$ExternalSyntheticLambda7 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ LockscreenContent$$ExternalSyntheticLambda7(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        float floatValue;
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                floatValue = ((SnapshotMutableFloatStateImpl) ((MutableFloatState) obj)).getFloatValue();
                break;
            default:
                floatValue = ((Number) ((Animatable) obj).getValue()).floatValue();
                break;
        }
        return Float.valueOf(floatValue);
    }
}
