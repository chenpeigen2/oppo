package com.android.systemui.shared.rotation;

import android.content.Context;
import android.util.Log;
import com.android.internal.view.RotationPolicy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class RotationPolicyUtil {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final Boolean isRotationLocked(Context context) {
            try {
                return Boolean.valueOf(RotationPolicy.isRotationLocked(context));
            } catch (SecurityException e) {
                Log.e("RotationPolicy", "Failed to get isRotationLocked", e);
                return null;
            }
        }
    }

    public static final Boolean isRotationLocked(Context context) {
        return Companion.isRotationLocked(context);
    }
}
