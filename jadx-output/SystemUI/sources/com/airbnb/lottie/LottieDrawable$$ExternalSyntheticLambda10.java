package com.airbnb.lottie;

import com.airbnb.lottie.LottieDrawable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class LottieDrawable$$ExternalSyntheticLambda10 implements LottieDrawable.LazyCompositionTask {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LottieDrawable f$0;
    public /* synthetic */ int f$1;

    @Override // com.airbnb.lottie.LottieDrawable.LazyCompositionTask
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.setFrame(this.f$1);
                break;
            case 1:
                this.f$0.setMaxFrame(this.f$1);
                break;
            default:
                this.f$0.setMinFrame(this.f$1);
                break;
        }
    }
}
