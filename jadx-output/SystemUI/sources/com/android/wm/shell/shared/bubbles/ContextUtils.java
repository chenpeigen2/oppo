package com.android.wm.shell.shared.bubbles;

import android.content.Context;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.internal.R$integer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ContextUtils {
    public static final ContextUtils INSTANCE = new ContextUtils();

    private ContextUtils() {
    }

    public static final int getNavigationMode(Context context) {
        return context.getResources().getInteger(R$integer.config_navBarInteractionMode);
    }

    public static /* synthetic */ void getNavigationMode$annotations(Context context) {
    }

    public static final boolean getSupportsNonResizableMultiWindowOnSmallScreen(Context context) {
        return context.getResources().getInteger(R$integer.config_supportsNonResizableMultiWindow) == 1;
    }

    public static /* synthetic */ void getSupportsNonResizableMultiWindowOnSmallScreen$annotations(Context context) {
    }

    public static final boolean isGestureNavigationMode(Context context) {
        return getNavigationMode(context) == 2;
    }

    public static /* synthetic */ void isGestureNavigationMode$annotations(Context context) {
    }

    public static final boolean isRtl(Context context) {
        return ListPopupWindow$$ExternalSyntheticOutline0.m(context) == 1;
    }

    public static /* synthetic */ void isRtl$annotations(Context context) {
    }
}
