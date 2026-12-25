package com.android.settingslib.widget;

import android.view.View;
import android.view.ViewGroup;
import com.airbnb.lottie.LottieAnimationView;
import com.android.settingslib.widget.IllustrationPreference.AnonymousClass3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class IllustrationPreference$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public /* synthetic */ IllustrationPreference f$0;
    public /* synthetic */ LottieAnimationView f$1;
    public /* synthetic */ ViewGroup f$2;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        IllustrationPreference illustrationPreference = this.f$0;
        LottieAnimationView lottieAnimationView = this.f$1;
        ViewGroup viewGroup = this.f$2;
        boolean z = illustrationPreference.mIsAnimationPaused;
        illustrationPreference.mIsAnimationPaused = !z;
        if (z) {
            lottieAnimationView.resumeAnimation();
        } else {
            lottieAnimationView.pauseAnimation();
        }
        viewGroup.setAccessibilityDelegate(illustrationPreference.new AnonymousClass3());
    }
}
