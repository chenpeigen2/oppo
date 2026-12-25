package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.animation.CrossfadeKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaKt$$ExternalSyntheticLambda20 implements Function3 {
    public /* synthetic */ String f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ long f$2;
    public /* synthetic */ boolean f$3;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        String str = this.f$0;
        String str2 = this.f$1;
        long j = this.f$2;
        boolean z = this.f$3;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1749450224, iIntValue, -1, "com.android.systemui.media.remedia.ui.compose.Metadata.<anonymous> (Media.kt:1458)");
            }
            Pair pair = TuplesKt.to(str, str2);
            MediaKt$$ExternalSyntheticLambda33 mediaKt$$ExternalSyntheticLambda33 = new MediaKt$$ExternalSyntheticLambda33();
            mediaKt$$ExternalSyntheticLambda33.f$0 = j;
            mediaKt$$ExternalSyntheticLambda33.f$1 = z;
            VarHandle.storeStoreFence();
            CrossfadeKt.Crossfade(pair, (Modifier) null, (FiniteAnimationSpec) null, "Labels.crossfade", ComposableLambdaKt.rememberComposableLambda(-667095593, true, mediaKt$$ExternalSyntheticLambda33, composer, 54), composer, 27648, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
