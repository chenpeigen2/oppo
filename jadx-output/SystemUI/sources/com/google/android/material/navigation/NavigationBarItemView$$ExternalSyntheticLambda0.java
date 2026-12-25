package com.google.android.material.navigation;

import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.google.android.material.badge.BadgeDrawable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class NavigationBarItemView$$ExternalSyntheticLambda0 implements View.OnLayoutChangeListener {
    public /* synthetic */ NavigationBarItemView f$0;

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        boolean z;
        NavigationBarItemView navigationBarItemView = this.f$0;
        if (navigationBarItemView.icon.getVisibility() == 0) {
            ImageView imageView = navigationBarItemView.icon;
            BadgeDrawable badgeDrawable = navigationBarItemView.badgeDrawable;
            if (badgeDrawable != null) {
                Rect rect = new Rect();
                imageView.getDrawingRect(rect);
                badgeDrawable.setBounds(rect);
                badgeDrawable.updateBadgeCoordinates(imageView, null);
            }
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) navigationBarItemView.innerContentContainer.getLayoutParams();
        int i9 = (i3 - i) + layoutParams.rightMargin + layoutParams.leftMargin;
        int i10 = (i4 - i2) + layoutParams.topMargin + layoutParams.bottomMargin;
        boolean z2 = true;
        if (navigationBarItemView.itemIconGravity == 1 && navigationBarItemView.activeIndicatorExpandedDesiredWidth == -2) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) navigationBarItemView.activeIndicatorView.getLayoutParams();
            if (navigationBarItemView.activeIndicatorExpandedDesiredWidth != -2 || navigationBarItemView.activeIndicatorView.getMeasuredWidth() == i9) {
                z = false;
            } else {
                layoutParams2.width = Math.max(i9, Math.min(navigationBarItemView.activeIndicatorDesiredWidth, navigationBarItemView.getMeasuredWidth() - (navigationBarItemView.activeIndicatorMarginHorizontal * 2)));
                z = true;
            }
            if (navigationBarItemView.activeIndicatorView.getMeasuredHeight() < i10) {
                layoutParams2.height = i10;
            } else {
                z2 = z;
            }
            if (z2) {
                navigationBarItemView.activeIndicatorView.setLayoutParams(layoutParams2);
            }
        }
    }
}
