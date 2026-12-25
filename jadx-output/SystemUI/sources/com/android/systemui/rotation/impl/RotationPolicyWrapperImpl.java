package com.android.systemui.rotation.impl;

import android.content.Context;
import android.os.Trace;
import com.android.app.tracing.TraceUtilsKt;
import com.android.internal.view.RotationPolicy;
import com.android.systemui.rotation.RotationPolicyWrapper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class RotationPolicyWrapperImpl implements RotationPolicyWrapper {
    private final Context context;

    public RotationPolicyWrapperImpl(Context context) {
        this.context = context;
    }

    @Override // com.android.systemui.rotation.RotationPolicyWrapper
    public int getRotationLockOrientation() {
        return RotationPolicy.getRotationLockOrientation(this.context);
    }

    public final boolean isRotationLockToggleVisible() {
        return RotationPolicy.isRotationLockToggleVisible(this.context);
    }

    public final boolean isRotationLocked() {
        return RotationPolicy.isRotationLocked(this.context);
    }

    @Override // com.android.systemui.rotation.RotationPolicyWrapper
    public void registerRotationPolicyListener(RotationPolicy.RotationPolicyListener rotationPolicyListener, int i) {
        RotationPolicy.registerRotationPolicyListener(this.context, rotationPolicyListener, i);
    }

    @Override // com.android.systemui.rotation.RotationPolicyWrapper
    public void setRotationAtAngleIfAllowed(int i, String str) {
        String str2 = Trace.isTagEnabled(4096L) ? "RotationPolicyWrapperImpl#setRotationAtAngleIfAllowed" : null;
        boolean z = str2 != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, str2);
        }
        try {
            RotationPolicy.setRotationAtAngleIfAllowed(i, str);
        } finally {
            if (z) {
                Trace.traceEnd(4096L);
            }
        }
    }

    @Override // com.android.systemui.rotation.RotationPolicyWrapper
    public void setRotationLock(boolean z, String str) {
        String str2 = Trace.isTagEnabled(4096L) ? "RotationPolicyWrapperImpl#setRotationLock" : null;
        boolean z2 = str2 != null;
        if (z2) {
            TraceUtilsKt.beginSlice(4096L, str2);
        }
        try {
            RotationPolicy.setRotationLock(this.context, z, str);
        } finally {
            if (z2) {
                Trace.traceEnd(4096L);
            }
        }
    }

    @Override // com.android.systemui.rotation.RotationPolicyWrapper
    public void setRotationLockAtAngle(boolean z, int i, String str) {
        RotationPolicy.setRotationLockAtAngle(this.context, z, i, str);
    }

    @Override // com.android.systemui.rotation.RotationPolicyWrapper
    public void unregisterRotationPolicyListener(RotationPolicy.RotationPolicyListener rotationPolicyListener) {
        RotationPolicy.unregisterRotationPolicyListener(this.context, rotationPolicyListener);
    }
}
