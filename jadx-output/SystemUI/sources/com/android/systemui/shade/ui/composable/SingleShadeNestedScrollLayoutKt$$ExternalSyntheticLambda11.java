package com.android.systemui.shade.ui.composable;

import androidx.compose.animation.core.Animatable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SingleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda11 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CoroutineScope f$0;
    public /* synthetic */ Animatable f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                BuildersKt.launch$default(this.f$0, null, null, new SingleShadeNestedScrollLayoutKt$SingleShadeNestedScrollLayout$6$1$2$1(this.f$1, ((Float) obj).floatValue(), null), 3);
                break;
            default:
                BuildersKt.launch$default(this.f$0, null, null, new SingleShadeNestedScrollLayoutKt$SingleShadeNestedScrollLayout$6$1$3$1(this.f$1, ((Float) obj).floatValue(), null), 3);
                break;
        }
        return Unit.INSTANCE;
    }
}
