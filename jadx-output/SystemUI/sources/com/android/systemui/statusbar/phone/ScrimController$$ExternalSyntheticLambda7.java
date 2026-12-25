package com.android.systemui.statusbar.phone;

import com.android.internal.colorextraction.ColorExtractor;
import com.android.internal.util.function.TriConsumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class ScrimController$$ExternalSyntheticLambda7 implements TriConsumer {
    public /* synthetic */ LightBarController f$0;

    public final void accept(Object obj, Object obj2, Object obj3) {
        ((LightBarControllerImpl) this.f$0).setScrimState((ScrimState) obj, ((Float) obj2).floatValue(), (ColorExtractor.GradientColors) obj3);
    }
}
