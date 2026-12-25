package com.oplus.flashback.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.hardware.display.DisplayManager;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.Display;
import android.view.WindowManager;
import android.view.WindowMetrics;
import androidx.fragment.app.FragmentActivity;
import androidx.window.embedding.ActivityEmbeddingController;
import com.android.systemui.R;
import com.oplus.flashback.FlashBackDisplay;
import com.oplus.flashback.manager.panel.FlashViewsWindowManager;
import java.lang.reflect.Method;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class FlashViewUtil {
    public static List listAllowed;

    public static Bitmap blurBitmap(Context context, Bitmap bitmap) {
        int iRound = Math.round(context.getResources().getDimensionPixelSize(R.dimen.flash_item_background_radius) * 0.3f);
        int i = iRound * 2;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, iRound, iRound, bitmap.getWidth() - i, bitmap.getHeight() - i);
        RenderScript renderScriptCreate = RenderScript.create(context);
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(bitmapCreateBitmap);
        if (bitmapCreateBitmap == null || renderScriptCreate == null || bitmapCreateBitmap2 == null) {
            return null;
        }
        ScriptIntrinsicBlur scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
        Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(renderScriptCreate, bitmapCreateBitmap);
        Allocation allocationCreateFromBitmap2 = Allocation.createFromBitmap(renderScriptCreate, bitmapCreateBitmap2);
        scriptIntrinsicBlurCreate.setRadius(20.0f);
        scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
        scriptIntrinsicBlurCreate.forEach(allocationCreateFromBitmap2);
        allocationCreateFromBitmap2.copyTo(bitmapCreateBitmap2);
        bitmap.recycle();
        bitmapCreateBitmap.recycle();
        return bitmapCreateBitmap2;
    }

    public static int dipToPixel(int i, Context context) {
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        if (displayMetrics != null) {
            return (int) TypedValue.applyDimension(1, i, displayMetrics);
        }
        LogUtils.e("FlashViewUtil", "dipToPixel failed: DisplayMetrics is null");
        return 0;
    }

    public static Rect getDisplayBounds(WindowManager windowManager) {
        if (FlashBackDisplay.getInstance().getWindowManager() != null) {
            windowManager = FlashBackDisplay.getInstance().getWindowManager();
        }
        WindowMetrics maximumWindowMetrics = windowManager.getMaximumWindowMetrics();
        if (maximumWindowMetrics != null) {
            return maximumWindowMetrics.getBounds();
        }
        return null;
    }

    private static String getNavBarOverride() {
        try {
            Method declaredMethod = Class.forName("android.os.SystemProperties").getDeclaredMethod("get", String.class);
            declaredMethod.setAccessible(true);
            return (String) declaredMethod.invoke(null, "qemu.hw.mainkeys");
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Point getRealSize(Context context) {
        if (FlashBackDisplay.getInstance().getApplicationContext() != null) {
            context = FlashBackDisplay.getInstance().getApplicationContext();
        }
        Display display = ((DisplayManager) context.getSystemService("display")).getDisplay(0);
        Point point = new Point();
        if (display != null) {
            display.getRealSize(point);
        }
        return point;
    }

    public static boolean isActivityEmbedded(FragmentActivity fragmentActivity) {
        return fragmentActivity != null && ActivityEmbeddingController.getInstance(FlashBackDisplay.getInstance().getApplicationContext()).isActivityEmbedded(fragmentActivity);
    }

    public static int dipToPixel(int i) {
        DisplayMetrics displayMetrics = FlashViewsWindowManager.getDisplayMetrics();
        if (displayMetrics == null) {
            LogUtils.e("FlashViewUtil", "dipToPixel failed: DisplayMetrics is null");
            return 0;
        }
        return (int) TypedValue.applyDimension(1, i, displayMetrics);
    }
}
