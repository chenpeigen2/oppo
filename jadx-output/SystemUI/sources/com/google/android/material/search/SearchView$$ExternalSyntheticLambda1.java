package com.google.android.material.search;

import android.view.View;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.material.internal.ViewUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SearchView$$ExternalSyntheticLambda1 implements ViewUtils.OnApplyWindowInsetsListener, OnApplyWindowInsetsListener {
    public /* synthetic */ SearchView f$0;

    @Override // com.google.android.material.internal.ViewUtils.OnApplyWindowInsetsListener
    public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat, ViewUtils.RelativePadding relativePadding) {
        SearchView searchView = this.f$0;
        boolean zIsLayoutRtl = ViewUtils.isLayoutRtl(searchView.toolbar);
        int i = zIsLayoutRtl ? relativePadding.end : relativePadding.start;
        int i2 = zIsLayoutRtl ? relativePadding.start : relativePadding.end;
        Insets insets = windowInsetsCompat.mImpl.getInsets(647);
        searchView.toolbar.setPadding(i + insets.left, relativePadding.top, i2 + insets.right, relativePadding.bottom);
        return windowInsetsCompat;
    }

    @Override // androidx.core.view.OnApplyWindowInsetsListener
    public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        SearchView.$r8$lambda$lg1Kf9luTqvuNNQuLqehlYyGOi8(this.f$0, windowInsetsCompat);
        return windowInsetsCompat;
    }
}
