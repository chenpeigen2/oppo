package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import androidx.compose.runtime.MutableState;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CommonTileKt$$ExternalSyntheticLambda7 implements Function1 {
    public /* synthetic */ Drawable f$0;
    public /* synthetic */ MutableState f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object obj2 = this.f$0;
        MutableState mutableState = this.f$1;
        if (obj2 instanceof AnimatedVectorDrawable) {
            ((AnimatedVectorDrawable) obj2).forceAnimationOnUI();
        }
        if (((Boolean) mutableState.getValue()).booleanValue()) {
            ((Animatable) obj2).stop();
        }
        return new CommonTileKt$SmallTileContent_8V94_ZQ$lambda$38$lambda$37$$inlined$onDispose$1();
    }
}
