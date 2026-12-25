package androidx.viewpager2.widget;

import android.view.View;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import androidx.viewpager2.widget.ViewPager2;
import java.util.Locale;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class PageTransformerAdapter extends ViewPager2.OnPageChangeCallback {
    public ViewPager2.LinearLayoutManagerImpl mLayoutManager;
    public ViewPager2.PageTransformer mPageTransformer;

    public ViewPager2.PageTransformer getPageTransformer() {
        return this.mPageTransformer;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageScrollStateChanged(int i) {
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageScrolled(int i, float f, int i2) {
        ViewPager2.LinearLayoutManagerImpl linearLayoutManagerImpl = this.mLayoutManager;
        if (this.mPageTransformer == null) {
            return;
        }
        float f2 = -f;
        for (int i3 = 0; i3 < linearLayoutManagerImpl.getChildCount(); i3++) {
            View childAt = linearLayoutManagerImpl.getChildAt(i3);
            if (childAt == null) {
                Locale locale = Locale.US;
                Path$$ExternalSyntheticBUOutline0.m$1(MutableVectorKt$$ExternalSyntheticOutline0.m("LayoutManager returned a null child at pos ", i3, linearLayoutManagerImpl.getChildCount(), "/", " while transforming pages"));
                return;
            }
            ((MarginPageTransformer) this.mPageTransformer).transformPage(childAt, (linearLayoutManagerImpl.getPosition(childAt) - i) + f2);
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageSelected(int i) {
    }

    public void setPageTransformer(ViewPager2.PageTransformer pageTransformer) {
        this.mPageTransformer = pageTransformer;
    }
}
