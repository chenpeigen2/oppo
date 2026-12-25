package com.android.keyguard;

import android.content.res.Resources;
import com.android.systemui.statusbar.policy.DevicePostureController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class KeyguardPatternViewController$$ExternalSyntheticLambda0 implements DevicePostureController.Callback {
    public /* synthetic */ KeyguardPatternViewController f$0;

    @Override // com.android.systemui.statusbar.policy.DevicePostureController.Callback
    public final void onPostureChanged(int i) throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        ((KeyguardPatternView) this.f$0.mView).onDevicePostureChanged(i);
    }
}
