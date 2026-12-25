package com.oplus.wm.shell.util;

import _COROUTINE.CoroutineDebuggingKt$$ExternalSyntheticOutline0;
import android.content.res.Resources;
import androidx.window.reflection.WindowExtensionsConstants;
import com.oplus.systemui.keyguard.helper.LauncherMessenger;
import com.oplus.systemui.keyguard.presentation.view.PresentationLockIconView;
import com.oplus.systemui.keyguard.wallpaper.pictorial.app.PictorialAppInfo;
import java.util.HashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class FwkResIdLoader {
    private static final String PACKAGE = "android";
    private static final HashMap<String, Integer> sMap = new HashMap<>();

    public static int anim(Resources resources, String str) {
        return getResId(resources, "anim", str);
    }

    public static int animator(Resources resources, String str) {
        return getResId(resources, "animator", str);
    }

    public static int array(Resources resources, String str) {
        return getResId(resources, "array", str);
    }

    public static int attr(Resources resources, String str) {
        return getResId(resources, "attr", str);
    }

    public static int bool(Resources resources, String str) {
        return getResId(resources, "bool", str);
    }

    public static int color(Resources resources, String str) {
        return getResId(resources, LauncherMessenger.KEY_COLOR, str);
    }

    public static int dimen(Resources resources, String str) {
        return getResId(resources, "dimen", str);
    }

    public static int drawable(Resources resources, String str) {
        return getResId(resources, PresentationLockIconView.DRAWABLE_DEF_TYPE, str);
    }

    public static int fraction(Resources resources, String str) {
        return getResId(resources, "fraction", str);
    }

    private static int getResId(Resources resources, String str, String str2) {
        String strM = CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(str, "_", str2);
        HashMap<String, Integer> map = sMap;
        synchronized (map) {
            try {
                if (map.containsKey(strM)) {
                    return map.get(strM).intValue();
                }
                int identifier = resources.getIdentifier(str2, str, "android");
                synchronized (map) {
                    map.put(strM, Integer.valueOf(identifier));
                }
                return identifier;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static int id(Resources resources, String str) {
        return getResId(resources, PictorialAppInfo.ID, str);
    }

    public static int integer(Resources resources, String str) {
        return getResId(resources, "integer", str);
    }

    public static int interpolator(Resources resources, String str) {
        return getResId(resources, "interpolator", str);
    }

    public static int layout(Resources resources, String str) {
        return getResId(resources, WindowExtensionsConstants.LAYOUT_PACKAGE, str);
    }

    public static int mipmap(Resources resources, String str) {
        return getResId(resources, "mipmap", str);
    }

    public static int raw(Resources resources, String str) {
        return getResId(resources, "raw", str);
    }

    public static int string(Resources resources, String str) {
        return getResId(resources, "string", str);
    }

    public static int style(Resources resources, String str) {
        return getResId(resources, PictorialAppInfo.STYLE, str);
    }

    public static int styleable(Resources resources, String str) {
        return getResId(resources, "styleable", str);
    }

    public static int[] styleableArray(Resources resources, String str) {
        return resources.getIntArray(getResId(resources, "styleable", str));
    }

    public static int xml(Resources resources, String str) {
        return getResId(resources, "xml", str);
    }
}
