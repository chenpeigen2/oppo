package com.oplus.systemui.qs.slider;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.Log;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.oplus.systemui.navigationbar.observer.SwipeSideGestureBarTypeObserver;
import com.oplus.systemui.navigationbar.utils.NavBarUtils;
import com.oplus.systemui.qs.base.util.DeviceUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.IntIterator;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQsDetailLayoutHelper {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusQsDetailLayoutHelper";
    public int contentHeight;
    public int contentWidth;
    private final Context context;
    public boolean isLandscapeLayout;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusQsDetailLayoutHelper(Context context) {
        this.context = context;
    }

    public final int getLandscapeSliderHeight() throws Resources.NotFoundException {
        return this.contentHeight - (this.context.getResources().getDimensionPixelSize(R.dimen.qs_detail_view_24dp) * 2);
    }

    public final int getPortraitTemporarilyTipsMaxLine(int i) {
        return i >= this.context.getResources().getDimensionPixelSize(R.dimen.qs_detail_view_temporarily_tips_min_height) * 2 ? 2 : 1;
    }

    public final List<Integer> landscapeCalculateTilesLayout(int i) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        int dimensionPixelSize = this.context.getResources().getDimensionPixelSize(R.dimen.qs_detail_tile_view_height);
        int i2 = i * dimensionPixelSize;
        int i3 = this.contentHeight - i2;
        int dimensionPixelSize2 = this.context.getResources().getDimensionPixelSize(R.dimen.qs_detail_view_8dp);
        if (i3 > 0) {
            if (i == 1) {
                dimensionPixelSize2 = MathKt.roundToInt(i3 * 0.5d);
            } else {
                dimensionPixelSize2 = Math.max(MathKt.roundToInt((i3 - ((i - 1) * (i != 2 ? i != 3 ? Math.max(0, (i3 - (dimensionPixelSize2 * 2)) / (i - 1)) : this.context.getResources().getDimensionPixelSize(R.dimen.qs_detail_view_20dp) : this.context.getResources().getDimensionPixelSize(R.dimen.qs_detail_view_60dp)))) * 0.5d), dimensionPixelSize2);
            }
        }
        int iMax = i > 1 ? Math.max(((this.contentHeight - i2) - (dimensionPixelSize2 * 2)) / (i - 1), 0) : 0;
        Iterator it = new IntRange(1, i, 1).iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((dimensionPixelSize + iMax) * (((IntIterator) it).nextInt() - 1)) + dimensionPixelSize2));
        }
        return arrayList;
    }

    public final PortraitHeightInfo portraitCalculateLayout() throws Resources.NotFoundException {
        int dimensionPixelSize;
        int i;
        int i2;
        int i3;
        int i4;
        int dimensionPixelSize2 = this.context.getResources().getDimensionPixelSize(R.dimen.qs_detail_view_temporarily_tips_min_height);
        int dimensionPixelSize3 = this.context.getResources().getDimensionPixelSize(R.dimen.qs_detail_view_slider_height);
        int dimensionPixelSize4 = this.context.getResources().getDimensionPixelSize(R.dimen.qs_detail_view_spaceB_min_height);
        int dimensionPixelSize5 = this.context.getResources().getDimensionPixelSize(R.dimen.qs_detail_view_spaceD_min_height);
        int dimensionPixelSize6 = this.context.getResources().getDimensionPixelSize(R.dimen.qs_detail_view_height_level_one);
        int dimensionPixelSize7 = this.context.getResources().getDimensionPixelSize(R.dimen.qs_detail_view_height_level_two);
        int dimensionPixelSize8 = this.context.getResources().getDimensionPixelSize(R.dimen.qs_detail_view_height_level_three);
        int dimensionPixelSize9 = this.context.getResources().getDimensionPixelSize(R.dimen.qs_detail_view_height_level_four);
        int dimensionPixelSize10 = this.context.getResources().getDimensionPixelSize(R.dimen.qs_detail_view_height_level_five);
        int i5 = this.contentHeight;
        if (i5 <= dimensionPixelSize6) {
            dimensionPixelSize3 -= dimensionPixelSize6 - i5;
            i4 = 0;
        } else if (i5 <= dimensionPixelSize7) {
            i4 = i5 - dimensionPixelSize6;
        } else if (i5 <= dimensionPixelSize8) {
            int i6 = (i5 - dimensionPixelSize7) / 2;
            i4 = (dimensionPixelSize7 - dimensionPixelSize6) + i6;
            dimensionPixelSize5 += i6;
        } else if (i5 <= dimensionPixelSize9) {
            int i7 = dimensionPixelSize7 - dimensionPixelSize6;
            int i8 = (dimensionPixelSize8 - dimensionPixelSize7) / 2;
            int i9 = (i5 - dimensionPixelSize8) / 3;
            i4 = i7 + i8 + i9;
            dimensionPixelSize5 += i8 + i9;
            dimensionPixelSize2 += i9;
        } else {
            if (i5 > dimensionPixelSize10) {
                int i10 = (i5 - dimensionPixelSize10) / 2;
                int dimensionPixelSize11 = this.context.getResources().getDimensionPixelSize(R.dimen.qs_detail_view_spaceF_height) + i10;
                dimensionPixelSize5 = this.context.getResources().getDimensionPixelSize(R.dimen.qs_detail_view_spaceD_max_height);
                int dimensionPixelSize12 = dimensionPixelSize2 + this.context.getResources().getDimensionPixelSize(R.dimen.qs_detail_view_spaceA_height) + i10;
                dimensionPixelSize = this.context.getResources().getDimensionPixelSize(R.dimen.qs_detail_view_spaceB_max_height);
                i = dimensionPixelSize12;
                i2 = dimensionPixelSize3;
                i3 = dimensionPixelSize11;
                return new PortraitHeightInfo(i, i2, dimensionPixelSize, dimensionPixelSize5, i3);
            }
            int i11 = dimensionPixelSize7 - dimensionPixelSize6;
            int i12 = (dimensionPixelSize8 - dimensionPixelSize7) / 2;
            int i13 = (dimensionPixelSize9 - dimensionPixelSize8) / 3;
            int i14 = (i5 - dimensionPixelSize9) / 4;
            i4 = i11 + i12 + i13 + i14;
            dimensionPixelSize5 += i12 + i13 + i14;
            dimensionPixelSize2 += i13 + i14;
            dimensionPixelSize4 += i14;
        }
        i3 = i4;
        i = dimensionPixelSize2;
        i2 = dimensionPixelSize3;
        dimensionPixelSize = dimensionPixelSize4;
        return new PortraitHeightInfo(i, i2, dimensionPixelSize, dimensionPixelSize5, i3);
    }

    public final List<Integer> portraitCalculateTilesLayout(int i) throws Resources.NotFoundException {
        int iMax;
        int dimensionPixelSize;
        ArrayList arrayList = new ArrayList();
        int dimensionPixelSize2 = this.context.getResources().getDimensionPixelSize(R.dimen.qs_detail_tile_view_width);
        int i2 = i * dimensionPixelSize2;
        int i3 = this.contentWidth - i2;
        if (i3 <= 0) {
            iMax = 0;
        } else if (i == 1) {
            iMax = MathKt.roundToInt(i3 * 0.5d);
        } else {
            int dimensionPixelSize3 = this.context.getResources().getDimensionPixelSize(R.dimen.qs_detail_view_10dp);
            if (i3 <= dimensionPixelSize3 * 2) {
                iMax = MathKt.roundToInt(i3 * 0.5d);
            } else {
                if (i != 2) {
                    Context context = this.context;
                    dimensionPixelSize = i != 3 ? context.getResources().getDimensionPixelSize(R.dimen.qs_detail_view_8dp) : context.getResources().getDimensionPixelSize(R.dimen.qs_detail_view_36dp);
                } else {
                    dimensionPixelSize = this.context.getResources().getDimensionPixelSize(R.dimen.qs_detail_view_88dp);
                }
                iMax = Math.max(MathKt.roundToInt((i3 - ((i - 1) * dimensionPixelSize)) * 0.5d), dimensionPixelSize3);
            }
        }
        int iMax2 = i > 1 ? Math.max(((this.contentWidth - i2) - (iMax * 2)) / (i - 1), 0) : 0;
        Iterator it = new IntRange(1, i, 1).iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((dimensionPixelSize2 + iMax2) * (((IntIterator) it).nextInt() - 1)) + iMax));
        }
        return arrayList;
    }

    public final void prepareLayoutInfo() {
        boolean z = this.context.getResources().getConfiguration().orientation == 2;
        int i = this.context.getResources().getConfiguration().smallestScreenWidthDp;
        this.isLandscapeLayout = z && i < 600;
        Rect bounds = this.context.getResources().getConfiguration().windowConfiguration.getBounds();
        int navigationBarHeight = ((NavBarUtils.getNavState() == 3) && (SwipeSideGestureBarTypeObserver.INSTANCE.getSwipeSideGestureBarType() == 1)) ? 0 : NavBarUtils.getNavigationBarHeight(this.context);
        boolean z2 = NavBarUtils.getNavType() == 0;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            boolean z3 = this.isLandscapeLayout;
            StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m("prepareLayoutInfo: isLandscape = ", i, ", swDp = ", ", isLandscapeLayout = ", z);
            sbM.append(z3);
            sbM.append(", rect = ");
            sbM.append(bounds);
            sbM.append(", navBarHeight = ");
            sbM.append(navigationBarHeight);
            sbM.append(", isVirtualKeyNav = ");
            sbM.append(z2);
            Log.d("SystemUi--QuickSettings", "OplusQsDetailLayoutHelper-->".concat(sbM.toString()));
        }
        if (z && z2) {
            FeatureOption.INSTANCE.getClass();
            if ((!FeatureOption.isFoldDevice() || !DeviceUtil.shouldUseLargeFoldConfig(this.context.getResources())) && !FeatureOption.isTablet()) {
                this.contentWidth = (bounds.right - bounds.left) - navigationBarHeight;
                this.contentHeight = bounds.bottom - bounds.top;
                return;
            }
        }
        this.contentWidth = bounds.right - bounds.left;
        this.contentHeight = (bounds.bottom - bounds.top) - navigationBarHeight;
    }
}
