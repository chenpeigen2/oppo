package com.android.settingslib.widget;

import android.util.Log;
import com.airbnb.lottie.LottieListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class IllustrationPreference$$ExternalSyntheticLambda2 implements LottieListener {
    public /* synthetic */ int f$0;

    @Override // com.airbnb.lottie.LottieListener
    public final void onResult(Object obj) {
        Log.w("IllustrationPreference", "Invalid illustration resource id: " + this.f$0, (Throwable) obj);
    }
}
