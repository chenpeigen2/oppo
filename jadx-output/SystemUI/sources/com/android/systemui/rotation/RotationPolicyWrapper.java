package com.android.systemui.rotation;

import com.android.internal.view.RotationPolicy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface RotationPolicyWrapper {
    int getRotationLockOrientation();

    void registerRotationPolicyListener(RotationPolicy.RotationPolicyListener rotationPolicyListener, int i);

    void setRotationAtAngleIfAllowed(int i, String str);

    void setRotationLock(boolean z, String str);

    void setRotationLockAtAngle(boolean z, int i, String str);

    void unregisterRotationPolicyListener(RotationPolicy.RotationPolicyListener rotationPolicyListener);
}
