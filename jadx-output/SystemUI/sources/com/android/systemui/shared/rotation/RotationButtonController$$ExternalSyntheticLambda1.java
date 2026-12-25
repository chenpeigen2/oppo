package com.android.systemui.shared.rotation;

import android.content.ContentResolver;
import android.provider.Settings;
import android.util.Log;
import android.view.View;
import com.android.systemui.shared.rotation.RotationButtonController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class RotationButtonController$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public /* synthetic */ RotationButtonController f$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        RotationButtonController rotationButtonController = this.f$0;
        rotationButtonController.mUiEventLogger.log(RotationButtonController.RotationButtonEvent.ROTATION_SUGGESTION_ACCEPTED);
        ContentResolver contentResolver = rotationButtonController.mContext.getContentResolver();
        int i = Settings.Secure.getInt(contentResolver, "num_rotation_suggestions_accepted", 0);
        if (i < 3) {
            Settings.Secure.putInt(contentResolver, "num_rotation_suggestions_accepted", i + 1);
        }
        Boolean boolIsRotationLocked = RotationPolicyUtil.isRotationLocked(rotationButtonController.mContext);
        int i2 = rotationButtonController.mLastRotationSuggestion;
        if (boolIsRotationLocked != null) {
            rotationButtonController.mRotationPolicyWrapper.setRotationAtAngleIfAllowed(i2, "RotationButtonController#onRotateSuggestionClick");
        }
        Log.i("RotationButtonController", "onRotateSuggestionClick() mLastRotationSuggestion=" + rotationButtonController.mLastRotationSuggestion);
        view.performHapticFeedback(1);
    }
}
