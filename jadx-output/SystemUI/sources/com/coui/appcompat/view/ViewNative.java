package com.coui.appcompat.view;

import android.util.Log;
import android.view.View;
import com.coui.appcompat.version.COUICompatUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class ViewNative {
    public static void setScrollX(int i, View view) {
        String viewNativeName = "com.oplus.inner.view.ViewWrapper";
        try {
            Class.forName("com.oplus.inner.view.ViewWrapper");
        } catch (Exception e) {
            Log.d("ViewNative", e.toString());
            viewNativeName = COUICompatUtil.getInstance().getViewNativeName();
        }
        try {
            Class.forName(viewNativeName).getDeclaredMethod("setScrollXForColor", View.class, Integer.TYPE).invoke(null, view, Integer.valueOf(i));
        } catch (Exception e2) {
            Log.d("ViewNative", e2.toString());
        }
    }

    public static void setScrollY(int i, View view) {
        String viewNativeName = "com.oplus.inner.view.ViewWrapper";
        try {
            Class.forName("com.oplus.inner.view.ViewWrapper");
        } catch (Exception e) {
            Log.d("ViewNative", e.toString());
            viewNativeName = COUICompatUtil.getInstance().getViewNativeName();
        }
        try {
            Class.forName(viewNativeName).getDeclaredMethod("setScrollYForColor", View.class, Integer.TYPE).invoke(null, view, Integer.valueOf(i));
        } catch (Exception e2) {
            Log.d("ViewNative", e2.toString());
        }
    }
}
