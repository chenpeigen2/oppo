package com.android.systemui.flags;

import android.os.Build;
import android.util.Log;
import androidx.compose.material.ripple.Ripple_androidKt$$ExternalSyntheticOutline0;
import kotlin.Deprecated;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RefactorFlagUtils {
    private static final String ASSERT_TAG = "RefactorFlagAssert";
    public static final RefactorFlagUtils INSTANCE = new RefactorFlagUtils();
    private static final String STANDARD_TAG = "RefactorFlag";

    public final void assertInLegacyMode(boolean z, Object obj) {
        if (z) {
            Path$$ExternalSyntheticBUOutline0.m((Object) Ripple_androidKt$$ExternalSyntheticOutline0.m(obj, "Legacy code path not supported when ", " is enabled."));
        }
    }

    public final void assertOnEngBuild(String str) {
        if (Log.isLoggable(ASSERT_TAG, 7)) {
            Log.wtf(ASSERT_TAG, str, Build.isDebuggable() ? new IllegalStateException(str) : null);
        } else if (Log.isLoggable(STANDARD_TAG, 5)) {
            Log.w(STANDARD_TAG, str);
        }
    }

    public final boolean isUnexpectedlyInLegacyMode(boolean z, Object obj) {
        boolean z2 = !z;
        if (!z) {
            assertOnEngBuild("New code path expects " + obj + " to be enabled.");
        }
        return z2;
    }

    @Deprecated
    public final void unsafeAssertInNewMode(boolean z, Object obj) {
        if (z) {
            return;
        }
        Path$$ExternalSyntheticBUOutline0.m((Object) Ripple_androidKt$$ExternalSyntheticOutline0.m(obj, "New code path not supported when ", " is disabled."));
    }
}
