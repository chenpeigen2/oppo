package com.oplusos.systemui.common.util;

import android.content.Context;
import android.graphics.Color;
import android.util.MathUtils;
import com.android.systemui.R;
import com.oplusos.systemui.common.blurability.BlurMixConfig;
import com.oplusos.systemui.common.blurability.MixColor;
import com.oplusos.systemui.common.blurability.MixColorWithShader;
import com.oplusos.systemui.common.blurability.ViewBlurProxy;
import com.oplusos.systemui.common.feature.FeatureOption;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class NotifiAndQsPlatformBlurExKt {
    public static final String TAG = "NotifiAndQsPlatformBlurEx";
    private static final MixColor PANEL_DEPRECATED_MIX_COLOR = new MixColor(5, Color.parseColor("#99333333"), Color.parseColor("#80999999"));
    private static final MixColorWithShader PANEL_LIGHT_MIX_COLOR = new MixColorWithShader(5, Color.parseColor("#92000000"), 2, Color.parseColor("#66999999"));
    private static final MixColorWithShader PANEL_NIGHT_MIX_COLOR = new MixColorWithShader(5, Color.parseColor("#A6000000"), 2, Color.parseColor("#33999999"));
    private static final MixColor BOUNCER_MIX_COLOR = new MixColor(5, Color.parseColor("#73262626"), Color.parseColor("#66A6A6A6"));

    public static final void applyPanelMirrorScale(boolean z, float f, ViewBlurProxy viewBlurProxy) {
        viewBlurProxy.getBlurConfig().getPlatformMixConfig().setMirrorScale(z ? MathUtils.lerp(1.0f, panelMirrorScaleEnd(), f) : 1.0f);
    }

    public static final MixColor getBOUNCER_MIX_COLOR() {
        return BOUNCER_MIX_COLOR;
    }

    public static final MixColor getPANEL_DEPRECATED_MIX_COLOR() {
        return PANEL_DEPRECATED_MIX_COLOR;
    }

    public static final MixColorWithShader getPANEL_LIGHT_MIX_COLOR() {
        return PANEL_LIGHT_MIX_COLOR;
    }

    public static final MixColorWithShader getPANEL_NIGHT_MIX_COLOR() {
        return PANEL_NIGHT_MIX_COLOR;
    }

    public static final int panelBlurRadius(Context context) {
        return context.getResources().getInteger(R.integer.blur_radius_platform_config);
    }

    public static final BlurMixConfig panelBouncerMixConfig(boolean z) {
        BlurMixConfig.BlurMixSingle blurMixSingle = new BlurMixConfig.BlurMixSingle(BOUNCER_MIX_COLOR);
        LogUtil.i$default("NotifiAndQsPlatformBlurEx", "panelBouncerMixConfig", null, null, 12);
        blurMixSingle.setAlphaWithBlurAmount(!z);
        return blurMixSingle;
    }

    public static final BlurMixConfig panelElementPlatformMixConfig(MixColor mixColor) {
        return new BlurMixConfig.BlurMixMulti(mixColor, PANEL_DEPRECATED_MIX_COLOR);
    }

    public static final BlurMixConfig.BlurMixMultiWithShader panelElementPlatformMixWithShaderConfig(MixColorWithShader mixColorWithShader, boolean z, boolean z2) {
        MixColorWithShader empty;
        if (z2) {
            empty = PANEL_NIGHT_MIX_COLOR;
            if (!z) {
                empty = null;
            }
            if (empty == null) {
                empty = PANEL_LIGHT_MIX_COLOR;
            }
        } else {
            empty = MixColorWithShader.Companion.getEMPTY();
        }
        return new BlurMixConfig.BlurMixMultiWithShader(mixColorWithShader, empty);
    }

    public static final float panelMirrorScaleEnd() {
        FeatureOption.INSTANCE.getClass();
        return FeatureOption.isTablet() ? 0.96f : 0.94f;
    }

    public static final BlurMixConfig panelPlatformMixConfig(Context context, boolean z, boolean z2) {
        MixColorWithShader mixColorWithShader = PANEL_NIGHT_MIX_COLOR;
        if (!z2) {
            mixColorWithShader = null;
        }
        if (mixColorWithShader == null) {
            mixColorWithShader = PANEL_LIGHT_MIX_COLOR;
        }
        BlurMixConfig.BlurMixSingleWithShader blurMixSingleWithShader = new BlurMixConfig.BlurMixSingleWithShader(mixColorWithShader);
        blurMixSingleWithShader.setAlphaWithBlurAmount(!z);
        return blurMixSingleWithShader;
    }

    public static final BlurMixConfig.BlurMixMultiWithShader panelElementPlatformMixWithShaderConfig(Context context, MixColorWithShader mixColorWithShader, boolean z) {
        return panelElementPlatformMixWithShaderConfig(mixColorWithShader, context.getResources().getConfiguration().isNightModeActive(), z);
    }
}
