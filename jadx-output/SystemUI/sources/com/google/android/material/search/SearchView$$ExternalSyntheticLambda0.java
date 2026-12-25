package com.google.android.material.search;

import android.view.View;
import android.view.ViewGroup;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.WindowInsetsCompat;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SearchView$$ExternalSyntheticLambda0 implements OnApplyWindowInsetsListener {
    public /* synthetic */ ViewGroup.MarginLayoutParams f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;

    @Override // androidx.core.view.OnApplyWindowInsetsListener
    public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        ViewGroup.MarginLayoutParams marginLayoutParams = this.f$0;
        int i = this.f$1;
        int i2 = this.f$2;
        int i3 = SearchView.$r8$clinit;
        Insets insets = windowInsetsCompat.mImpl.getInsets(647);
        marginLayoutParams.leftMargin = i + insets.left;
        marginLayoutParams.rightMargin = i2 + insets.right;
        return windowInsetsCompat;
    }
}
