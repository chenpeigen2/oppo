package com.airbnb.lottie.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.ContentScale;
import com.airbnb.lottie.AsyncUpdates;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.RenderMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class LottieAnimationKt$$ExternalSyntheticLambda4 implements Function2 {
    public /* synthetic */ LottieComposition f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ ContentScale f$10;
    public /* synthetic */ boolean f$11;
    public /* synthetic */ boolean f$12;
    public /* synthetic */ AsyncUpdates f$13;
    public /* synthetic */ int f$14;
    public /* synthetic */ int f$15;
    public /* synthetic */ int f$16;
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
        LottieComposition lottieComposition = this.f$0;
        float f = this.f$1;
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
        AsyncUpdates asyncUpdates = this.f$13;
        int i = this.f$14;
        int i2 = this.f$15;
        int i3 = this.f$16;
        ((Integer) obj2).intValue();
        LottieAnimationKt.LottieAnimation(lottieComposition, f, modifier, z, z2, z3, renderMode, z4, lottieDynamicProperties, alignment, contentScale, z5, z6, asyncUpdates, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }
}
