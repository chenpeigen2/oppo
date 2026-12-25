package com.android.systemui.biometrics;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.android.systemui.R;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class FaceAuthAccessibilityDelegate extends View.AccessibilityDelegate {
    private final DeviceEntryFaceAuthInteractor faceAuthInteractor;
    private final Resources resources;

    public FaceAuthAccessibilityDelegate(Resources resources, DeviceEntryFaceAuthInteractor deviceEntryFaceAuthInteractor) {
        this.resources = resources;
        this.faceAuthInteractor = deviceEntryFaceAuthInteractor;
    }

    @Override // android.view.View.AccessibilityDelegate
    public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        if (this.faceAuthInteractor.canFaceAuthRun()) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId(), this.resources.getString(R.string.retry_face)));
        }
    }

    @Override // android.view.View.AccessibilityDelegate
    public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        if (i != AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId()) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        this.faceAuthInteractor.onAccessibilityAction();
        return true;
    }
}
