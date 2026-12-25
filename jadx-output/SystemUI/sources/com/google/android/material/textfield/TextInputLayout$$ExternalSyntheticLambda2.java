package com.google.android.material.textfield;

import android.text.StaticLayout;
import com.google.android.material.internal.StaticLayoutBuilderConfigurer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class TextInputLayout$$ExternalSyntheticLambda2 implements StaticLayoutBuilderConfigurer {
    public /* synthetic */ TextInputLayout f$0;

    @Override // com.google.android.material.internal.StaticLayoutBuilderConfigurer
    public final void configure(StaticLayout.Builder builder) {
        builder.setBreakStrategy(this.f$0.placeholderTextView.getBreakStrategy());
    }
}
