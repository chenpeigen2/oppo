package com.android.systemui.biometrics.ui.binder;

import android.R;
import android.graphics.Rect;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintSet;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class OplusPromptIconViewBinderEx {
    public void applySubDisplayBiometricIconLayout(ConstraintSet constraintSet, boolean z) {
    }

    public void applySubDisplayToolbarLayout(ConstraintSet constraintSet, int i, View view) {
    }

    public void bindSubDisplayTitle(View view, CharSequence charSequence, CharSequence charSequence2, TextView textView, TextView textView2, TextView textView3) {
    }

    public int getFingerIconMarginBottom(Rect rect) {
        return rect.bottom;
    }

    public int getFingerprintErrorNotMatchStr() {
        return R.string.indeterminate_progress_54;
    }

    public int getHelpForSuccessfulAuthentication() {
        return com.android.systemui.R.string.biometric_dialog_tap_confirm_with_face_alt_1;
    }

    public int getMoreStr() {
        return com.android.systemui.R.string.biometric_dialog_content_view_more_options_button;
    }

    public int getSfpsFingerIconMarginBottom(int i) {
        return i;
    }

    public int getUseFingerPrintInsteadStr() {
        return R.string.indeterminate_progress_45;
    }

    public void hideSubDisplayTitle(View view) {
    }

    public void setIndicatorPositon(ConstraintSet constraintSet, int i) {
    }
}
