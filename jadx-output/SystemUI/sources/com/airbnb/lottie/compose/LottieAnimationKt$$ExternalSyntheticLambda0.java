package com.airbnb.lottie.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.ContentScale;
import com.airbnb.lottie.AsyncUpdates;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.RenderMode;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class LottieAnimationKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LottieComposition f$0;
    public /* synthetic */ Function0 f$1;
    public /* synthetic */ ContentScale f$10;
    public /* synthetic */ boolean f$11;
    public /* synthetic */ boolean f$12;
    public /* synthetic */ Map f$13;
    public /* synthetic */ AsyncUpdates f$14;
    public /* synthetic */ boolean f$15;
    public /* synthetic */ int f$16;
    public /* synthetic */ int f$17;
    public /* synthetic */ int f$18;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ boolean f$5;
    public /* synthetic */ RenderMode f$6;
    public /* synthetic */ boolean f$7;
    public /* synthetic */ LottieDynamicProperties f$8;
    public /* synthetic */ Alignment f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                LottieComposition lottieComposition = this.f$0;
                Function0 function0 = this.f$1;
                Modifier modifier = this.f$2;
                boolean z = this.f$3;
                boolean z2 = this.f$4;
                boolean z3 = this.f$5;
                RenderMode renderMode = this.f$6;
                boolean z4 = this.f$7;
                LottieDynamicProperties lottieDynamicProperties = this.f$8;
                Alignment alignment = this.f$9;
                ContentScale contentScale = this.f$10;
                boolean z5 = this.f$11;
                boolean z6 = this.f$12;
                Map map = this.f$13;
                AsyncUpdates asyncUpdates = this.f$14;
                boolean z7 = this.f$15;
                int i = this.f$16;
                int i2 = this.f$17;
                int i3 = this.f$18;
                ((Integer) obj2).intValue();
                LottieAnimationKt.LottieAnimation(lottieComposition, function0, modifier, z, z2, z3, renderMode, z4, lottieDynamicProperties, alignment, contentScale, z5, z6, map, asyncUpdates, z7, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
                break;
            default:
                LottieComposition lottieComposition2 = this.f$0;
                Function0 function02 = this.f$1;
                Modifier modifier2 = this.f$2;
                boolean z8 = this.f$3;
                boolean z9 = this.f$4;
                boolean z10 = this.f$5;
                RenderMode renderMode2 = this.f$6;
                boolean z11 = this.f$7;
                LottieDynamicProperties lottieDynamicProperties2 = this.f$8;
                Alignment alignment2 = this.f$9;
                ContentScale contentScale2 = this.f$10;
                boolean z12 = this.f$11;
                boolean z13 = this.f$12;
                Map map2 = this.f$13;
                AsyncUpdates asyncUpdates2 = this.f$14;
                boolean z14 = this.f$15;
                int i4 = this.f$16;
                int i5 = this.f$17;
                int i6 = this.f$18;
                ((Integer) obj2).intValue();
                LottieAnimationKt.LottieAnimation(lottieComposition2, function02, modifier2, z8, z9, z10, renderMode2, z11, lottieDynamicProperties2, alignment2, contentScale2, z12, z13, map2, asyncUpdates2, z14, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i4 | 1), RecomposeScopeImplKt.updateChangedFlags(i5), i6);
                break;
        }
        return Unit.INSTANCE;
    }
}
