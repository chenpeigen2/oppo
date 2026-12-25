package com.oplus.systemui.common.helper;

import android.content.Context;
import android.content.res.Configuration;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.systemui.DependencyEx;
import com.android.systemui.statusbar.notification.collection.NotificationCenterManagerEx;
import com.coui.appcompat.grid.COUIResponsiveUtils;
import com.coui.component.responsiveui.ResponsiveUIModel;
import com.coui.component.responsiveui.layoutgrid.MarginType;
import com.oplus.systemui.notification.notificationcenter.NotificationCenterManager;
import com.oplus.systemui.subdisplay.OplusSubDisplayUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ResponsiveUIModelHelper {
    public static final Companion Companion = new Companion();
    private static final String TAG = "ResponsiveUIModelUtil";
    public int density;
    public int mScreenWidth;
    public int mToastMaxWidth;
    public int orientation;
    private ResponsiveUIModel responsiveUIModel;
    public int smallestScreenWidth;
    public int mScreenSizeMode = -1;
    private Context mContext = ((NotificationCenterManager) DependencyEx.sDependency.getDependency(NotificationCenterManagerEx.class)).getContext();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    public ResponsiveUIModelHelper() {
        initResponsiveUIModel();
    }

    public final int calculateGridWidth(int i) {
        ResponsiveUIModel responsiveUIModel = this.responsiveUIModel;
        Integer numValueOf = responsiveUIModel != null ? Integer.valueOf(responsiveUIModel.calculateGridWidth(i)) : null;
        if (numValueOf == null) {
            numValueOf = 0;
        }
        return numValueOf.intValue();
    }

    public final int getToastMaxWidth() {
        OplusSubDisplayUtils.Companion companion = OplusSubDisplayUtils.Companion;
        if (companion.getInstance(this.mContext).getBaseSubDisplayShow()) {
            return companion.getInstance(this.mContext).getSecondaryDisplayWidth(1.0f);
        }
        if (this.mToastMaxWidth <= 0) {
            initResponsiveUIModel();
            ExifInterface$$ExternalSyntheticOutline1.m(this.mToastMaxWidth, "mToastMaxWidth:", TAG);
        }
        return this.mToastMaxWidth;
    }

    public final void initResponsiveUIModel() {
        Context context = this.mContext;
        this.mScreenWidth = context.getResources().getDisplayMetrics().widthPixels;
        this.responsiveUIModel = new ResponsiveUIModel(context, this.mScreenWidth, 0).chooseMargin(MarginType.MARGIN_SMALL);
        if (COUIResponsiveUtils.isLargeScreen(this.mContext, this.mScreenWidth)) {
            this.mScreenSizeMode = 2;
        } else if (COUIResponsiveUtils.isMediumScreen(this.mContext, this.mScreenWidth)) {
            this.mScreenSizeMode = 1;
        } else if (COUIResponsiveUtils.isSmallScreen(this.mContext, this.mScreenWidth)) {
            this.mScreenSizeMode = 0;
        }
        int i = this.mScreenSizeMode;
        if (i == 0) {
            this.mToastMaxWidth = calculateGridWidth(4);
        } else if (i == 1) {
            this.mToastMaxWidth = calculateGridWidth(6);
        } else {
            if (i != 2) {
                return;
            }
            this.mToastMaxWidth = calculateGridWidth(6);
        }
    }

    public final void onConfigChanged(Configuration configuration) {
        if (this.orientation == configuration.orientation && this.density == configuration.densityDpi && this.smallestScreenWidth == configuration.smallestScreenWidthDp) {
            return;
        }
        initResponsiveUIModel();
        this.orientation = configuration.orientation;
        this.density = configuration.densityDpi;
        this.smallestScreenWidth = configuration.smallestScreenWidthDp;
    }
}
