package com.coui.component.responsiveui;

import android.content.Context;
import android.content.res.Configuration;
import android.util.Log;
import com.coui.component.responsiveui.layoutgrid.LayoutGridSystem;
import com.coui.component.responsiveui.layoutgrid.MarginType;
import com.coui.component.responsiveui.proxy.ResponsiveUIProxy;
import com.coui.component.responsiveui.status.WindowStatus;
import com.coui.component.responsiveui.unit.Dp;
import com.coui.component.responsiveui.unit.DpKt;
import com.coui.component.responsiveui.window.LayoutGridWindowSize;
import com.coui.component.responsiveui.window.WindowSizeClass;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ResponsiveUIModel {
    public static final Companion Companion = new Companion(null);
    public static final boolean DEBUG;
    private static final String TAG = "ResponsiveUIModel";
    private final Context mContext;
    private final ResponsiveUIProxy mResponsiveUIProxy;
    private LayoutGridWindowSize mWindowSize;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        ResponsiveUILog responsiveUILog = ResponsiveUILog.INSTANCE;
        DEBUG = responsiveUILog.getLOG_DEBUG() || responsiveUILog.isLoggable(TAG, 3);
    }

    public ResponsiveUIModel(Context context, LayoutGridWindowSize layoutGridWindowSize) {
        this.mContext = context;
        this.mWindowSize = layoutGridWindowSize;
        WindowStatus windowStatus = new WindowStatus(context.getResources().getConfiguration().orientation, WindowSizeClass.Companion.calculateFromSize(DpKt.pixel2Dp(this.mWindowSize.getWidth(), context), DpKt.pixel2Dp(this.mWindowSize.getHeight(), context)), new LayoutGridWindowSize(this.mWindowSize));
        LayoutGridSystem layoutGridSystem = new LayoutGridSystem(context, windowStatus.windowSizeClass(), this.mWindowSize.getWidth());
        if (DEBUG) {
            Log.d(TAG, "[init]: " + windowStatus);
            Log.d(TAG, "[init]: " + layoutGridSystem);
        }
        this.mResponsiveUIProxy = new ResponsiveUIProxy(layoutGridSystem, windowStatus);
    }

    public final int[][] allColumnWidth() {
        return this.mResponsiveUIProxy.allColumnWidth();
    }

    public final int[] allMargin() {
        return this.mResponsiveUIProxy.allMargin();
    }

    public final int calculateGridWidth(int i) {
        if (i > this.mResponsiveUIProxy.columnCount()) {
            if (DEBUG) {
                Log.w(TAG, "calculateGridWidth: requested grid number larger then current grid total number, fill the whole grid");
            }
            i = this.mResponsiveUIProxy.columnCount();
        }
        return this.mResponsiveUIProxy.width((this.mResponsiveUIProxy.columnCount() - i) / 2, (i + r0) - 1);
    }

    public final ResponsiveUIModel chooseMargin(MarginType marginType) {
        this.mResponsiveUIProxy.chooseMargin(marginType);
        return this;
    }

    public final int columnCount() {
        return this.mResponsiveUIProxy.columnCount();
    }

    public final int[] columnWidth() {
        return this.mResponsiveUIProxy.columnWidth();
    }

    public final Context getMContext() {
        return this.mContext;
    }

    public final LayoutGridWindowSize getMWindowSize() {
        return this.mWindowSize;
    }

    public final IResponsiveUI getResponsiveUI() {
        return this.mResponsiveUIProxy;
    }

    public final int gutter() {
        return this.mResponsiveUIProxy.gutter();
    }

    public final LayoutGridWindowSize layoutGridWindowSize() {
        return this.mResponsiveUIProxy.layoutGridWindowSize();
    }

    public final int layoutGridWindowWidth() {
        return this.mResponsiveUIProxy.layoutGridWindowWidth();
    }

    public final int margin() {
        return this.mResponsiveUIProxy.margin();
    }

    public final void onConfigurationChanged(Configuration configuration) {
        this.mWindowSize.setWidth((int) new Dp(configuration.screenWidthDp).toPixel(this.mContext));
        this.mWindowSize.setHeight((int) new Dp(configuration.screenWidthDp).toPixel(this.mContext));
        this.mResponsiveUIProxy.rebuild(this.mContext, this.mWindowSize);
    }

    public final ResponsiveUIModel rebuild(float f, float f2) {
        this.mWindowSize.setWidth((int) new Dp(f).toPixel(this.mContext));
        this.mWindowSize.setHeight((int) new Dp(f2).toPixel(this.mContext));
        this.mResponsiveUIProxy.rebuild(this.mContext, this.mWindowSize);
        return this;
    }

    public final void setMWindowSize(LayoutGridWindowSize layoutGridWindowSize) {
        this.mWindowSize = layoutGridWindowSize;
    }

    public final String showLayoutGridInfo() {
        return this.mResponsiveUIProxy.showLayoutGridInfo();
    }

    public final String showWindowStatusInfo() {
        return this.mResponsiveUIProxy.showWindowStatusInfo();
    }

    public final int width(int i, int i2) {
        return this.mResponsiveUIProxy.width(i, i2);
    }

    public final int windowOrientation() {
        return this.mResponsiveUIProxy.windowOrientation();
    }

    public final WindowSizeClass windowSizeClass() {
        return this.mResponsiveUIProxy.windowSizeClass();
    }

    public final ResponsiveUIModel rebuild(LayoutGridWindowSize layoutGridWindowSize) {
        this.mWindowSize = layoutGridWindowSize;
        this.mResponsiveUIProxy.rebuild(this.mContext, layoutGridWindowSize);
        return this;
    }

    public final ResponsiveUIModel rebuild(int i, int i2) {
        this.mWindowSize.setWidth(i);
        this.mWindowSize.setHeight(i2);
        this.mResponsiveUIProxy.rebuild(this.mContext, this.mWindowSize);
        return this;
    }

    public ResponsiveUIModel(Context context, float f, float f2) {
        this(context, new LayoutGridWindowSize(context, new Dp(f), new Dp(f2)));
    }

    public ResponsiveUIModel(Context context, int i, int i2) {
        this(context, new LayoutGridWindowSize(i, i2));
    }
}
