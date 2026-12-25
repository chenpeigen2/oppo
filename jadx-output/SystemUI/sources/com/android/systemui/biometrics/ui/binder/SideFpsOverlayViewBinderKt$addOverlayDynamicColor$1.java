package com.android.systemui.biometrics.ui.binder;

import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieOnCompositionLoadedListener;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.value.LottieFrameInfo;
import com.airbnb.lottie.value.SimpleLottieValueCallback;
import com.android.systemui.biometrics.shared.model.LottieCallback;
import java.lang.invoke.VarHandle;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SideFpsOverlayViewBinderKt$addOverlayDynamicColor$1 implements LottieOnCompositionLoadedListener {
    public /* synthetic */ List $colorCallbacks;
    public /* synthetic */ LottieAnimationView $this_addOverlayDynamicColor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.ui.binder.SideFpsOverlayViewBinderKt$addOverlayDynamicColor$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements SimpleLottieValueCallback {
        public /* synthetic */ LottieCallback $callback;

        @Override // com.airbnb.lottie.value.SimpleLottieValueCallback
        public final Object getValue(LottieFrameInfo lottieFrameInfo) {
            return new PorterDuffColorFilter(this.$callback.getColor(), PorterDuff.Mode.SRC_ATOP);
        }
    }

    @Override // com.airbnb.lottie.LottieOnCompositionLoadedListener
    public final void onCompositionLoaded(LottieComposition lottieComposition) {
        LottieAnimationView lottieAnimationView = this.$this_addOverlayDynamicColor;
        for (LottieCallback lottieCallback : this.$colorCallbacks) {
            KeyPath keypath = lottieCallback.getKeypath();
            ColorFilter colorFilter = LottieProperty.COLOR_FILTER;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$callback = lottieCallback;
            VarHandle.storeStoreFence();
            lottieAnimationView.addValueCallback(keypath, (KeyPath) colorFilter, (SimpleLottieValueCallback) anonymousClass1);
        }
        lottieAnimationView.resumeAnimation();
    }
}
