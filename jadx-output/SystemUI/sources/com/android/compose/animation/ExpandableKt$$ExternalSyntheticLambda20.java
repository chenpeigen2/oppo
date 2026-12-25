package com.android.compose.animation;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import com.android.systemui.animation.Expandable;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ExpandableKt$$ExternalSyntheticLambda20 implements Function2 {
    public /* synthetic */ Expandable f$0;
    public /* synthetic */ long f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ Function3 f$3;
    public /* synthetic */ int f$4;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Expandable expandable = this.f$0;
        long j = this.f$1;
        boolean z = this.f$2;
        Function3 function3 = this.f$3;
        int i = this.f$4;
        ((Integer) obj2).intValue();
        ExpandableKt.m4852WrappedContent3IgeMak(expandable, j, z, function3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
