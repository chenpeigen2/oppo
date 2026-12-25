package com.oplus.systemui.biometrics.finger.udfps;

import android.content.Context;
import android.os.SystemProperties;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.android.systemui.R;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OnScreenFingerprintPressedIcon extends ImageView {
    public static final Companion Companion = new Companion();
    public static final String TAG = "OnScreenFingerprintPressedIcon";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OnScreenFingerprintPressedIcon(Context context) {
        super(context);
        try {
            String str = SystemProperties.get("persist.vendor.fingerprint.optical.iconnumber");
            KgdLogUtil.i("OnScreenFingerprintPressedIcon", "OnScreenFingerprintPressedIcon init iconnumber = " + str);
            KeyguardFeatureOption.INSTANCE.getClass();
            if (!KeyguardFeatureOption.isSupportUltrasonicFps() && !KeyguardFeatureOption.isLocalHBMAccel()) {
                if ("0".equals(str)) {
                    setImageResource(R.drawable.kgd_onscreen_fingerprint_icon_pressed_full_green);
                    return;
                }
                if ("1".equals(str)) {
                    setImageResource(R.drawable.kgd_onscreen_fingerprint_icon_pressed_linear_green);
                    return;
                }
                if ("2".equals(str)) {
                    setImageResource(R.drawable.kgd_onscreen_fingerprint_icon_pressed_linear_green_mtk);
                    return;
                }
                if ("3".equals(str)) {
                    setImageResource(R.drawable.kgd_onscreen_fingerprint_icon_pressed_3);
                    return;
                }
                if ("4".equals(str)) {
                    setImageResource(R.drawable.kgd_onscreen_fingerprint_icon_pressed_linear_white);
                    return;
                }
                if ("5".equals(str)) {
                    setImageResource(R.drawable.kgd_onscreen_fingerprint_icon_pressed_linear_white_silead);
                    return;
                }
                if ("6".equals(str)) {
                    setImageResource(R.drawable.kgd_onscreen_fingerprint_icon_pressed_6);
                    return;
                }
                if ("7".equals(str)) {
                    setImageResource(R.drawable.kgd_onscreen_fingerprint_icon_pressed_rice_white);
                    return;
                }
                if ("8".equals(str)) {
                    setImageResource(R.drawable.kgd_onscreen_fingerprint_icon_pressed_mona);
                    return;
                }
                if ("9".equals(str)) {
                    setImageResource(R.drawable.kgd_onscreen_fingerprint_icon_pressed_jiiov);
                    return;
                }
                if ("10".equals(str)) {
                    setImageResource(R.drawable.kgd_onscreen_fingerprint_icon_pressed_jiiov_heart_rate);
                    return;
                }
                if ("11".equals(str)) {
                    setImageResource(R.drawable.kgd_onscreen_fingerprint_icon_pressed_11);
                    return;
                }
                if ("12".equals(str)) {
                    setImageResource(R.drawable.kgd_onscreen_fingerprint_icon_pressed_12);
                    return;
                }
                if ("13".equals(str)) {
                    setImageResource(R.drawable.kgd_onscreen_fingerprint_icon_pressed_13);
                    return;
                } else if ("20".equals(str)) {
                    setImageResource(R.drawable.kgd_onscreen_fingerprint_icon_pressed_20);
                    return;
                } else {
                    setImageResource(R.drawable.kgd_onscreen_fingerprint_icon_pressed);
                    return;
                }
            }
            setBackgroundColor(0);
        } catch (Exception e) {
            KgdLogUtil.e("OnScreenFingerprintPressedIcon", "OnScreenFingerprintPressedIcon init error: " + e.getMessage());
            setImageResource(R.drawable.kgd_onscreen_fingerprint_icon_pressed);
        }
    }

    public OnScreenFingerprintPressedIcon(Context context, AttributeSet attributeSet) {
        this(context);
    }

    public OnScreenFingerprintPressedIcon(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet);
    }
}
