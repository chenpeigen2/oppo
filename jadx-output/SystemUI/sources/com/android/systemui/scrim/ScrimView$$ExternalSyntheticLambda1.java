package com.android.systemui.scrim;

import com.android.internal.colorextraction.ColorExtractor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class ScrimView$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ ScrimView f$0;
    public /* synthetic */ ColorExtractor.GradientColors f$1;
    public /* synthetic */ boolean f$2;

    @Override // java.lang.Runnable
    public final void run() {
        ScrimView scrimView = this.f$0;
        ColorExtractor.GradientColors gradientColors = this.f$1;
        boolean z = this.f$2;
        synchronized (scrimView.mColorLock) {
            try {
                if (scrimView.mColors.equals(gradientColors)) {
                    return;
                }
                scrimView.mColors.set(gradientColors);
                scrimView.updateColorWithTint(z);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
