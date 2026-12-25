package com.android.systemui.shade;

import com.android.internal.dynamicanimation.animation.SpringAnimation;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class QuickSettingsControllerImpl$$ExternalSyntheticLambda13 implements Function2 {
    public /* synthetic */ QuickSettingsControllerImpl f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        QuickSettingsControllerImpl quickSettingsControllerImpl = this.f$0;
        Float f = (Float) obj;
        SpringAnimation springAnimation = (SpringAnimation) obj2;
        if (quickSettingsControllerImpl.mAnimating && springAnimation.canSkipToEnd()) {
            springAnimation.skipToEnd();
            return null;
        }
        quickSettingsControllerImpl.setExpansionHeight(f.floatValue());
        return null;
    }
}
