package com.android.systemui.customization.clocks.utils;

import android.content.Context;
import android.view.Display;
import com.android.internal.policy.SystemBarUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ContextUtils {
    public static final ContextUtils INSTANCE = new ContextUtils();

    public final int getSafeStatusBarHeight(Context context) {
        Display displayNoVerify = context.getDisplayNoVerify();
        return displayNoVerify != null ? SystemBarUtils.getStatusBarHeight(context.getResources(), displayNoVerify.getCutout()) : context.getResources().getDimensionPixelSize(17105798);
    }
}
