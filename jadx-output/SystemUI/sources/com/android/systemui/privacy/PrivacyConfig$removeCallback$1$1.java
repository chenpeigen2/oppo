package com.android.systemui.privacy;

import com.android.systemui.privacy.PrivacyConfig;
import java.lang.ref.WeakReference;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PrivacyConfig$removeCallback$1$1 implements Predicate {
    public /* synthetic */ WeakReference $callback;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        PrivacyConfig.Callback callback = (PrivacyConfig.Callback) ((WeakReference) obj).get();
        if (callback != null) {
            return callback.equals(this.$callback.get());
        }
        return true;
    }
}
