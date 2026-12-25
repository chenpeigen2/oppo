package com.android.settingslib.widget;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import com.airbnb.lottie.value.LottieFrameInfo;
import com.airbnb.lottie.value.SimpleLottieValueCallback;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class LottieColorUtils$$ExternalSyntheticLambda0 implements SimpleLottieValueCallback {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ int f$0;

    @Override // com.airbnb.lottie.value.SimpleLottieValueCallback
    public final Object getValue(LottieFrameInfo lottieFrameInfo) {
        int i = this.$r8$classId;
        int i2 = this.f$0;
        switch (i) {
        }
        return new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_ATOP);
    }
}
