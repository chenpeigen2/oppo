package androidx.window.layout.util;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.StrictMode;
import android.util.Log;
import android.view.Display;
import android.view.DisplayCutout;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class BoundsHelperApi28Impl implements BoundsHelper {
    public static final BoundsHelperApi28Impl INSTANCE = new BoundsHelperApi28Impl();

    private BoundsHelperApi28Impl() {
    }

    @Override // androidx.window.layout.util.BoundsHelper
    @SuppressLint({"BanUncheckedReflection", "BlockedPrivateApi"})
    public Rect currentWindowBounds(Activity activity) {
        Rect rect = new Rect();
        Configuration configuration = activity.getResources().getConfiguration();
        StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
        DisplayCutout displayCutout = null;
        try {
            try {
                StrictMode.setVmPolicy(StrictMode.VmPolicy.LAX);
                Field declaredField = Configuration.class.getDeclaredField("windowConfiguration");
                declaredField.setAccessible(true);
                Object obj = declaredField.get(configuration);
                if (ActivityCompatHelperApi24.INSTANCE.isInMultiWindowMode(activity)) {
                    Class[] clsArr = new Class[0];
                    rect.set((Rect) obj.getClass().getDeclaredMethod("getBounds", null).invoke(obj, null));
                } else {
                    Class[] clsArr2 = new Class[0];
                    rect.set((Rect) obj.getClass().getDeclaredMethod("getAppBounds", null).invoke(obj, null));
                }
            } catch (Exception e) {
                if (!(e instanceof NoSuchFieldException) && !(e instanceof NoSuchMethodException) && !(e instanceof IllegalAccessException) && !(e instanceof InvocationTargetException)) {
                    throw e;
                }
                Log.w(BoundsHelper.Companion.getTAG(), e);
                activity.getWindowManager().getDefaultDisplay().getRectSize(rect);
            }
            Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            ActivityCompatHelperApi24 activityCompatHelperApi24 = ActivityCompatHelperApi24.INSTANCE;
            if (!activityCompatHelperApi24.isInMultiWindowMode(activity)) {
                Resources resources = activity.getResources();
                int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
                int dimensionPixelSize = identifier > 0 ? resources.getDimensionPixelSize(identifier) : 0;
                int i = rect.bottom + dimensionPixelSize;
                if (i == point.y) {
                    rect.bottom = i;
                } else {
                    int i2 = rect.right + dimensionPixelSize;
                    if (i2 == point.x) {
                        rect.right = i2;
                    } else if (rect.left == dimensionPixelSize) {
                        rect.left = 0;
                    }
                }
            }
            if ((rect.width() < point.x || rect.height() < point.y) && !activityCompatHelperApi24.isInMultiWindowMode(activity)) {
                vmPolicy = StrictMode.getVmPolicy();
                try {
                    try {
                        StrictMode.setVmPolicy(StrictMode.VmPolicy.LAX);
                        Class[] clsArr3 = new Class[0];
                        Constructor<?> constructor = Class.forName("android.view.DisplayInfo").getConstructor(null);
                        constructor.setAccessible(true);
                        Object objNewInstance = constructor.newInstance(null);
                        Method declaredMethod = defaultDisplay.getClass().getDeclaredMethod("getDisplayInfo", objNewInstance.getClass());
                        declaredMethod.setAccessible(true);
                        declaredMethod.invoke(defaultDisplay, objNewInstance);
                        Field declaredField2 = objNewInstance.getClass().getDeclaredField("displayCutout");
                        declaredField2.setAccessible(true);
                        Object obj2 = declaredField2.get(objNewInstance);
                        if (obj2 instanceof DisplayCutout) {
                            displayCutout = (DisplayCutout) obj2;
                        }
                    } catch (Exception e2) {
                        if (!(e2 instanceof ClassNotFoundException) && !(e2 instanceof NoSuchMethodException) && !(e2 instanceof NoSuchFieldException) && !(e2 instanceof IllegalAccessException) && !(e2 instanceof InvocationTargetException) && !(e2 instanceof InstantiationException)) {
                            throw e2;
                        }
                        Log.w(BoundsHelper.Companion.getTAG(), e2);
                    }
                    if (displayCutout != null) {
                        int i3 = rect.left;
                        DisplayCompatHelperApi28 displayCompatHelperApi28 = DisplayCompatHelperApi28.INSTANCE;
                        if (i3 == displayCompatHelperApi28.safeInsetLeft(displayCutout)) {
                            rect.left = 0;
                        }
                        if (point.x - rect.right == displayCompatHelperApi28.safeInsetRight(displayCutout)) {
                            rect.right = displayCompatHelperApi28.safeInsetRight(displayCutout) + rect.right;
                        }
                        if (rect.top == displayCompatHelperApi28.safeInsetTop(displayCutout)) {
                            rect.top = 0;
                        }
                        if (point.y - rect.bottom == displayCompatHelperApi28.safeInsetBottom(displayCutout)) {
                            rect.bottom = displayCompatHelperApi28.safeInsetBottom(displayCutout) + rect.bottom;
                        }
                    }
                } finally {
                    StrictMode.setVmPolicy(vmPolicy);
                }
            }
            return rect;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // androidx.window.layout.util.BoundsHelper
    public Rect maximumWindowBounds(Context context) {
        return BoundsHelperApi24Impl.INSTANCE.maximumWindowBounds(context);
    }
}
