package com.android.compose.animation;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.android.systemui.animation.Expandable;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ExpandableKt$$ExternalSyntheticLambda3 implements Function3 {
    public /* synthetic */ long f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ Function3 f$2;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        long j = this.f$0;
        boolean z = this.f$1;
        Function3 function3 = this.f$2;
        Expandable expandable = (Expandable) obj;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-200680535, iIntValue, -1, "com.android.compose.animation.Expandable.<anonymous>.<anonymous> (Expandable.kt:255)");
        }
        ExpandableKt.m4852WrappedContent3IgeMak(expandable, j, z, function3, composer, iIntValue & 14);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
