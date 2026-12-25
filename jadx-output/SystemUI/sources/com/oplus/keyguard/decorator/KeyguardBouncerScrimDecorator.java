package com.oplus.keyguard.decorator;

import android.view.View;
import com.oplus.systemui.blur.GaussBlurUtils;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class KeyguardBouncerScrimDecorator {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class Companion {
        /* JADX INFO: Access modifiers changed from: private */
        public final float getBouncerScrimAlpha() {
            if (GaussBlurUtils.isGaussBlurDisabled()) {
                return 1.0f;
            }
            KeyguardFeatureOption.INSTANCE.getClass();
            return KeyguardFeatureOption.isDisableBouncerBlurScrim ? 1.0f : 0.2f;
        }

        private final int getBouncerScrimTint() {
            return -16777216;
        }

        public final KeyguardBouncerScrimDecorator decorate(View view) {
            return null;
        }

        public final int getBouncerScrimTintLegacy() {
            return getBouncerScrimTint();
        }
    }

    public abstract int getScrimAlpha();
}
