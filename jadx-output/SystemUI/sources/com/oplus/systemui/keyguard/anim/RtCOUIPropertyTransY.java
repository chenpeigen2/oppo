package com.oplus.systemui.keyguard.anim;

import android.view.View;
import com.coui.appcompat.animation.blendanimation.COUIProperty;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class RtCOUIPropertyTransY extends COUIProperty {
    private static final String TAG = "RtCOUIPropertyTransY";
    public static final Companion Companion = new Companion();
    private static final Lazy instance$delegate = LazyKt__LazyJVMKt.lazy(new RtCOUIPropertyTransY$$ExternalSyntheticLambda0());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final RtCOUIPropertyTransY getInstance() {
            return (RtCOUIPropertyTransY) RtCOUIPropertyTransY.instance$delegate.getValue();
        }
    }

    @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
    public float getValue(View view) {
        if (view != null) {
            return view.getTranslationY();
        }
        return 0.0f;
    }

    @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
    public void setValue(View view, float f) {
    }
}
