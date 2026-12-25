package com.android.keyguard;

import androidx.slice.widget.SliceContent;
import com.android.systemui.keyguard.KeyguardSliceProvider;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class KeyguardSliceViewController$$ExternalSyntheticLambda2 implements Predicate {
    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        return !KeyguardSliceProvider.KEYGUARD_ACTION_URI.equals(((SliceContent) obj).getSliceItem().getSlice().getUri().toString());
    }
}
