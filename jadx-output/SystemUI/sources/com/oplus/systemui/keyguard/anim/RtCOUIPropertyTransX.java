package com.oplus.systemui.keyguard.anim;

import android.view.View;
import com.coui.appcompat.animation.blendanimation.COUIProperty;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class RtCOUIPropertyTransX extends COUIProperty {
    private static final String TAG = "RtCOUIPropertyTransX";
    public static final Companion Companion = new Companion();
    private static final Lazy instance$delegate = LazyKt__LazyJVMKt.lazy(new RtCOUIPropertyTransX$$ExternalSyntheticLambda0());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final RtCOUIPropertyTransX getInstance() {
            return (RtCOUIPropertyTransX) RtCOUIPropertyTransX.instance$delegate.getValue();
        }
    }

    @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
    public float getValue(View view) {
        if (view != null) {
            return view.getTranslationX();
        }
        return 0.0f;
    }

    @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
    public void setValue(View view, float f) {
    }
}
