package com.android.systemui.keyguard.data.repository;

import androidx.core.animation.ValueAnimator;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class LightRevealScrimRepositoryImpl$revealAmount$1$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LightRevealScrimRepositoryImpl f$0;
    public /* synthetic */ Object f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                LightRevealScrimRepositoryImpl lightRevealScrimRepositoryImpl = this.f$0;
                LightRevealScrimRepositoryImpl$revealAmount$1$updateListener$1 lightRevealScrimRepositoryImpl$revealAmount$1$updateListener$1 = (LightRevealScrimRepositoryImpl$revealAmount$1$updateListener$1) this.f$1;
                ValueAnimator valueAnimator = lightRevealScrimRepositoryImpl.revealAmountAnimator;
                ArrayList arrayList = valueAnimator.mUpdateListeners;
                if (arrayList != null) {
                    arrayList.remove(lightRevealScrimRepositoryImpl$revealAmount$1$updateListener$1);
                    if (valueAnimator.mUpdateListeners.size() == 0) {
                        valueAnimator.mUpdateListeners = null;
                    }
                }
                break;
            default:
                LightRevealScrimRepositoryImpl lightRevealScrimRepositoryImpl2 = this.f$0;
                lightRevealScrimRepositoryImpl2.colorExtractor.removeOnColorsChangedListener((LightRevealScrimRepositoryImpl$useDarkWallpaperScrim$1$listener$1) this.f$1);
                break;
        }
        return Unit.INSTANCE;
    }
}
