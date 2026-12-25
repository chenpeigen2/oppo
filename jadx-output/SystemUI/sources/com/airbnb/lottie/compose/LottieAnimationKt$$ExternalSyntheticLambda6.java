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
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class LottieAnimationKt$$ExternalSyntheticLambda6 implements Function2 {
    public /* synthetic */ LottieComposition f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ RenderMode f$10;
    public /* synthetic */ boolean f$11;
    public /* synthetic */ boolean f$12;
    public /* synthetic */ LottieDynamicProperties f$13;
    public /* synthetic */ Alignment f$14;
    public /* synthetic */ ContentScale f$15;
    public /* synthetic */ boolean f$16;
    public /* synthetic */ boolean f$17;
    public /* synthetic */ Map f$18;
    public /* synthetic */ boolean f$19;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ AsyncUpdates f$20;
    public /* synthetic */ int f$21;
    public /* synthetic */ int f$22;
    public /* synthetic */ int f$23;
    public /* synthetic */ int f$24;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ LottieClipSpec f$4;
    public /* synthetic */ float f$5;
    public /* synthetic */ int f$6;
    public /* synthetic */ boolean f$7;
    public /* synthetic */ boolean f$8;
    public /* synthetic */ boolean f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        LottieComposition lottieComposition = this.f$0;
        Modifier modifier = this.f$1;
        boolean z = this.f$2;
        boolean z2 = this.f$3;
        LottieClipSpec lottieClipSpec = this.f$4;
        float f = this.f$5;
        int i = this.f$6;
        boolean z3 = this.f$7;
        boolean z4 = this.f$8;
        boolean z5 = this.f$9;
        RenderMode renderMode = this.f$10;
        boolean z6 = this.f$11;
        boolean z7 = this.f$12;
        LottieDynamicProperties lottieDynamicProperties = this.f$13;
        Alignment alignment = this.f$14;
        ContentScale contentScale = this.f$15;
        boolean z8 = this.f$16;
        boolean z9 = this.f$17;
        Map map = this.f$18;
        boolean z10 = this.f$19;
        AsyncUpdates asyncUpdates = this.f$20;
        int i2 = this.f$21;
        int i3 = this.f$22;
        int i4 = this.f$23;
        int i5 = this.f$24;
        ((Integer) obj2).intValue();
        LottieAnimationKt.LottieAnimation(lottieComposition, modifier, z, z2, lottieClipSpec, f, i, z3, z4, z5, renderMode, z6, z7, lottieDynamicProperties, alignment, contentScale, z8, z9, map, z10, asyncUpdates, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), RecomposeScopeImplKt.updateChangedFlags(i3), RecomposeScopeImplKt.updateChangedFlags(i4), i5);
        return Unit.INSTANCE;
    }
}
