package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import android.content.Context;
import androidx.compose.runtime.State;
import com.android.systemui.qs.panels.ui.viewmodel.IconProvider;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import platform.test.motion.compose.values.MotionTestValueScope;
import platform.test.motion.compose.values.MotionTestValuesProviderNode;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class TileKt$$ExternalSyntheticLambda15 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                ((MotionTestValuesProviderNode.AnonymousClass1) ((MotionTestValueScope) obj)).exportAs(((Function0) obj2).invoke(), TileMotionTestKeys.INSTANCE.getSquishness());
                return Unit.INSTANCE;
            default:
                return TileKt.getTileIcon((Context) obj, (IconProvider) ((State) obj2).getValue());
        }
    }
}
