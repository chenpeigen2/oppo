package com.oplus.systemui.statusbar.phone;

import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.oplus.charge.viewmodel.OplusChargeAnimController$$ExternalSyntheticOutline0;
import com.oplus.systemui.blur.GaussBlurUtils;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class ScrimBlurStateUtilsExImpl$$ExternalSyntheticLambda0 implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean zIsGaussBlurDisabled = GaussBlurUtils.isGaussBlurDisabled();
        KeyguardFeatureOption.INSTANCE.getClass();
        boolean z = KeyguardFeatureOption.isDisableBouncerBlurScrim;
        boolean z2 = KeyguardFeatureOption.isEnableBouncerWallpaperBlur;
        boolean zIsNonLocalHbmSupportOpticalFp = KeyguardFeatureOption.isNonLocalHbmSupportOpticalFp();
        boolean zIs8BitScreen = KeyguardFeatureOption.is8BitScreen();
        StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("GaussBlurUtils.isGaussBlurDisabled()=", " KeyguardFeatureOption.isDisableBouncerBlurScrim: ", "  KeyguardFeatureOption.isEnableBouncerWallpaperBlur=", zIsGaussBlurDisabled, z);
        KeyguardLogger$$ExternalSyntheticOutline0.m(" KeyguardFeatureOption.isNonLocalHbmSupportOpticalFp()=", " KeyguardFeatureOption.is8BitScreen=", sbM, z2, zIsNonLocalHbmSupportOpticalFp);
        OplusChargeAnimController$$ExternalSyntheticOutline0.m("ScrimBlurStateUtils", sbM, zIs8BitScreen);
        return Boolean.valueOf((KeyguardFeatureOption.isDisableBouncerBlurScrim || !KeyguardFeatureOption.isEnableBouncerWallpaperBlur || KeyguardFeatureOption.isNonLocalHbmSupportOpticalFp() || KeyguardFeatureOption.is8BitScreen()) ? false : true);
    }
}
