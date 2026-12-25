package com.oplus.systemui.accessibility;

import android.content.Context;
import com.android.systemui.accessibility.AccessibilityDependencyEx;
import com.android.systemui.accessibility.OplusMagnificationSettingsEx;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusAccessibilityDependencyExImpl extends AccessibilityDependencyEx {
    private final Context context;
    private final Lazy oplusMagnificationSettingsEx$delegate;

    public OplusAccessibilityDependencyExImpl(Context context) {
        super(context);
        this.context = context;
        this.oplusMagnificationSettingsEx$delegate = LazyKt__LazyJVMKt.lazy(new OplusAccessibilityDependencyExImpl$$ExternalSyntheticLambda0());
    }

    public final Context getContext() {
        return this.context;
    }

    @Override // com.android.systemui.accessibility.AccessibilityDependencyEx
    public OplusMagnificationSettingsEx getOplusMagnificationSettingsEx() {
        return (OplusMagnificationSettingsEx) this.oplusMagnificationSettingsEx$delegate.getValue();
    }
}
