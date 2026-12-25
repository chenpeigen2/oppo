package com.oplus.systemui.subdisplay.biometrics;

import android.content.res.ColorStateList;
import androidx.core.graphics.ColorUtils;
import com.android.systemui.R;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.log.table.TableChange;
import com.oplus.anim.EffectiveAnimationProperty;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.anim.SimpleColorFilter;
import com.oplus.anim.model.KeyPath;
import com.oplus.anim.value.EffectiveValueCallback;
import com.oplus.systemui.subdisplay.security.LockViewAnim;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusSubAuthLockViewHelper {
    public static final Companion Companion = new Companion();
    public static final String TAG = "SubAuthLockViewHelper";
    private final EffectiveAnimationView lockLav;
    private final LockViewAnim lockViewAnim;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusSubAuthLockViewHelper(EffectiveAnimationView effectiveAnimationView) {
        this.lockLav = effectiveAnimationView;
        this.lockViewAnim = new LockViewAnim(effectiveAnimationView);
    }

    public final void applyTint(int i) {
        this.lockLav.setImageTintList(ColorStateList.valueOf(i));
        EffectiveAnimationView effectiveAnimationView = this.lockLav;
        effectiveAnimationView.effectiveDrawable.addValueCallback(new KeyPath(TableChange.IS_INITIAL_PREFIX), EffectiveAnimationProperty.COLOR_FILTER, new EffectiveValueCallback(new SimpleColorFilter(i)));
    }

    public final void applyTintForCredentialBackground() {
        if (ColorUtils.calculateLuminance(this.lockLav.getContext().getColor(R.color.oplus_sub_credential_password_bg_color)) > 0.5d) {
            applyTint(this.lockLav.getContext().getColor(R.color.coui_color_label_primary));
        } else {
            applyTint(-1);
        }
    }

    public final void updateState(int i) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            KeyguardService$$ExternalSyntheticOutline0.m(i, "updateState state:", "SubAuthLockViewHelper-->", "SystemUi--Keyguard");
        }
        switch (i) {
            case 6:
                this.lockViewAnim.faceRecognizeFail();
                break;
            case 7:
                this.lockViewAnim.cancelFaceRecognize();
                break;
            case 8:
                this.lockViewAnim.fingerRecognizeFail();
                break;
            case 9:
                this.lockViewAnim.lock();
                break;
            case 10:
                this.lockViewAnim.unlock();
                break;
            case 11:
                this.lockViewAnim.startFaceRecognize();
                break;
        }
    }
}
