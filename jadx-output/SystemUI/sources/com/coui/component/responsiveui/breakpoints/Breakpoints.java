package com.coui.component.responsiveui.breakpoints;

import com.coui.component.responsiveui.unit.Dp;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class Breakpoints {
    public static final Breakpoints INSTANCE = new Breakpoints();
    public static final Dp BP_MEDIUM_WINDOW_BASE_WIDTH = new Dp(600.0f);
    public static final Dp BP_EXPANDED_WINDOW_BASE_WIDTH = new Dp(840.0f);
    public static final Dp BP_MEDIUM_WINDOW_BASE_HEIGHT = new Dp(480.0f);
    public static final Dp BP_EXPANDED_WINDOW_BASE_HEIGHT = new Dp(900.0f);
    public static final Dp BP_EXPANDED_WINDOW_MAXIMUM_WIDTH = new Dp(960.0f);

    public String toString() {
        return "BreakPoints Base-Width (" + BP_MEDIUM_WINDOW_BASE_WIDTH + ", " + BP_EXPANDED_WINDOW_BASE_WIDTH + "), Base-Height (" + BP_MEDIUM_WINDOW_BASE_HEIGHT + ", " + BP_EXPANDED_WINDOW_BASE_HEIGHT + "), Limited-Width (" + BP_EXPANDED_WINDOW_MAXIMUM_WIDTH + ')';
    }
}
