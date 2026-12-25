package com.android.systemui.statusbar;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.Display;
import android.view.DisplayInfo;
import android.view.ViewGroup;
import com.android.systemui.R;
import com.android.systemui.decor.CutoutDecorProviderFactory;
import com.android.systemui.decor.DecorProvider;
import com.android.systemui.decor.DecorProviderFactory;
import com.android.systemui.decor.RoundedCornerDecorProviderFactory;
import com.android.systemui.decor.RoundedCornerResDelegate;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class ScreenDecorationsEx {
    public static final Companion Companion = new Companion();
    private final Context context;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public ScreenDecorationsEx(Context context) {
        this.context = context;
    }

    public final Context getContext() {
        return this.context;
    }

    public CutoutDecorProviderFactory getCutoutDecorProviderFactory(Resources resources, Display display, RoundedCornerResDelegate roundedCornerResDelegate) {
        return new CutoutDecorProviderFactory(resources, display);
    }

    public Drawable getCutoutDrawable(int i) {
        return null;
    }

    public List<DecorProvider> getOplusProviders(RoundedCornerResDelegate roundedCornerResDelegate) {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public DecorProviderFactory getRoundedCornerDecorProviderFactory(RoundedCornerResDelegate roundedCornerResDelegate) {
        return new RoundedCornerDecorProviderFactory(roundedCornerResDelegate);
    }

    public Drawable getRoundedCornerDrawable(int i, int i2) {
        return (i2 == 0 || i2 == 1) ? this.context.getResources().getDrawable(R.drawable.rounded_corner_top, null) : this.context.getResources().getDrawable(R.drawable.rounded_corner_bottom, null);
    }

    public boolean isCenterHole(DisplayInfo displayInfo) {
        return false;
    }

    public void setupDecorationsInner(int i) {
    }

    public void startOnScreenDecorationsThread(boolean z) {
    }

    public void temporarilyHide(ViewGroup viewGroup, boolean z) {
    }

    public void updateColorInversion(int i) {
    }

    public void updateLayoutParams(int i) {
    }
}
