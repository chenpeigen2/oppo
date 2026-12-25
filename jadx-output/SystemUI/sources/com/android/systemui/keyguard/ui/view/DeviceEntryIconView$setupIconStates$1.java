package com.android.systemui.keyguard.ui.view;

import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DeviceEntryIconView$setupIconStates$1 implements LottieListener {
    public /* synthetic */ DeviceEntryIconView this$0;

    @Override // com.airbnb.lottie.LottieListener
    public final void onResult(Object obj) {
        this.this$0.getAodFpDrawable().setComposition((LottieComposition) obj);
    }
}
