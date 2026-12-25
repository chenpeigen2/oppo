package com.android.systemui.shade.ui.composable;

import androidx.compose.animation.core.Animatable;
import androidx.compose.foundation.ScrollState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.SnapshotMutableIntStateImpl;
import androidx.compose.runtime.State;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SingleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda5 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                return Boolean.valueOf(((ScrollState) obj).getValue() > 0);
            case 1:
                return Float.valueOf(((Number) ((Animatable) obj).getValue()).floatValue());
            case 2:
                return Float.valueOf(((SnapshotMutableIntStateImpl) ((MutableIntState) obj)).getIntValue());
            case 3:
                Boolean bool = (Boolean) ((State) obj).getValue();
                bool.booleanValue();
                return bool;
            case 4:
                return Float.valueOf(-((Number) ((SingleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda5) obj).invoke()).floatValue());
            default:
                return (Boolean) ((SingleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda14) obj).invoke();
        }
    }
}
