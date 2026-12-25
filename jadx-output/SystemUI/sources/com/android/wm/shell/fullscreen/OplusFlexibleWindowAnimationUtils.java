package com.android.wm.shell.fullscreen;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorSpace;
import android.graphics.Paint;
import android.graphics.Picture;
import android.graphics.Rect;
import android.hardware.HardwareBuffer;
import android.os.SystemProperties;
import android.util.Log;
import android.util.TypedValue;
import android.view.Display;
import android.view.RoundedCorner;
import android.view.SurfaceControl;
import android.view.SurfaceSession;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import com.android.app.displaylib.PerDisplayInstanceRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class OplusFlexibleWindowAnimationUtils {
    private static final String DARK_PANLE_COLOR = "#FF191919";
    private static final float DIVIDE_HALF = 0.5f;
    public static final float GAUSS_SCALE = 0.1f;
    public static final int ICON_SIZE = 64;
    public static final int LEFT = 1;
    public static final int NORMAL = 0;
    private static final String NORMAL_PANLE_COLOR = "#FFF0F8F5";
    public static final int RIGHT = 2;
    public static final int SBLUR_RADIUS_60 = 60;
    private static final String TAG = "OplusFlexibleWindowAnimationUtils";
    public static final int SBLUR_RADIUS = SystemProperties.getInt("persist.sys.drag.blur", 200);
    public static final float DAMPING_RATIO_FROM_BOUNCE = getDampingRatioFromBounce(0.0f);
    public static final float STIFFNESS_FROM_RESPONSE = getStiffnessFromResponse(0.15f);
    private static String RESPONSE_X_TO_STIFFNESS = System.getProperty("persist.sys.full_task_anim_response", "0.3");

    public static SurfaceControl buildBufferSurface(SurfaceControl surfaceControl, int i, int i2, SurfaceSession surfaceSession, String str, String str2) {
        return new SurfaceControl.Builder(surfaceSession).setParent(surfaceControl).setBufferSize(i, i2).setFormat(-3).setName(str).setCallsite(str2).setHidden(false).build();
    }

    public static SurfaceControl buildContainerSurface(SurfaceSession surfaceSession, String str, String str2) {
        return new SurfaceControl.Builder(surfaceSession).setContainerLayer().setName(str).setHidden(false).setCallsite(str2).build();
    }

    public static float calculationStep(float f, float f2, float f3) {
        return DrawerArrowDrawable$$ExternalSyntheticOutline0.m(f2, f3, f, f3);
    }

    public static int dpToPx(float f, Resources resources) {
        return (int) TypedValue.applyDimension(1, f, resources.getDisplayMetrics());
    }

    public static final void drawBlurSurface(SurfaceControl surfaceControl, Bitmap bitmap, SurfaceControl.Transaction transaction, Rect rect, int i, int i2, int i3) {
        if (surfaceControl == null || bitmap == null) {
            return;
        }
        Picture picture = new Picture();
        drawContentSource(bitmap, picture.beginRecording(i, i2), rect.width(), rect.height(), i, i2, i3);
        picture.endRecording();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(picture);
        transaction.setBuffer(surfaceControl, bitmapCreateBitmap.getHardwareBuffer()).setColorSpace(surfaceControl, ColorSpace.get(ColorSpace.Named.SRGB));
        bitmapCreateBitmap.recycle();
    }

    public static final HardwareBuffer drawBlurSurfaceForIndicator(SurfaceControl surfaceControl, Bitmap bitmap, SurfaceControl.Transaction transaction, Rect rect, int i, int i2, int i3) {
        if (surfaceControl == null || bitmap == null) {
            return null;
        }
        Picture picture = new Picture();
        picture.beginRecording(i, i2).drawBitmap(bitmap, (Rect) null, new Rect(0, 0, i, i2), (Paint) null);
        picture.endRecording();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(picture);
        HardwareBuffer hardwareBuffer = bitmapCreateBitmap.getHardwareBuffer();
        bitmapCreateBitmap.recycle();
        return hardwareBuffer;
    }

    public static void drawContentSource(Bitmap bitmap, Canvas canvas, int i, int i2, int i3, int i4, int i5) {
        if (bitmap != null) {
            if (i5 == 0) {
                canvas.drawBitmap(bitmap, (i3 - i) * 0.5f, (i4 - i2) * 0.5f, (Paint) null);
            } else if (i5 == 1) {
                canvas.drawBitmap(bitmap, 0.0f, (i4 - i2) * 0.5f, (Paint) null);
            } else {
                if (i5 != 2) {
                    return;
                }
                canvas.drawBitmap(bitmap, i3 - i, (i4 - i2) * 0.5f, (Paint) null);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0197 A[Catch: all -> 0x01ad, TryCatch #5 {all -> 0x01ad, blocks: (B:63:0x018d, B:65:0x0197, B:67:0x019d), top: B:78:0x018d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void drawSurface(int r16, java.lang.String r17, android.view.SurfaceControl r18, android.graphics.Rect r19, android.graphics.Rect r20, int r21, int r22, android.view.SurfaceControl.Transaction r23, android.view.SurfaceControl r24, android.content.Context r25, int r26, android.view.SurfaceControl r27) {
        /*
            Method dump skipped, instructions count: 461
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.fullscreen.OplusFlexibleWindowAnimationUtils.drawSurface(int, java.lang.String, android.view.SurfaceControl, android.graphics.Rect, android.graphics.Rect, int, int, android.view.SurfaceControl$Transaction, android.view.SurfaceControl, android.content.Context, int, android.view.SurfaceControl):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01bb A[DONT_GENERATE] */
    /* JADX WARN: Type inference failed for: r10v16, types: [int] */
    /* JADX WARN: Type inference failed for: r11v3, types: [android.graphics.Picture] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.hardware.HardwareBuffer drawSurfaceForIndicator(int r20, java.lang.String r21, android.view.SurfaceControl r22, android.graphics.Rect r23, int r24, int r25, android.view.SurfaceControl.Transaction r26, android.view.SurfaceControl r27, android.content.Context r28, int r29, android.view.SurfaceControl r30) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 525
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.fullscreen.OplusFlexibleWindowAnimationUtils.drawSurfaceForIndicator(int, java.lang.String, android.view.SurfaceControl, android.graphics.Rect, int, int, android.view.SurfaceControl$Transaction, android.view.SurfaceControl, android.content.Context, int, android.view.SurfaceControl):android.hardware.HardwareBuffer");
    }

    public static String generateSurfacePkgNameByUserId(String str, int i) {
        return i != 0 ? PerDisplayInstanceRepositoryImpl$$ExternalSyntheticOutline0.m(i, str, UserA11yQsShortcutsRepository.SETTING_SEPARATOR) : str;
    }

    public static int getBackColor(int i) {
        return (i & 32) != 0 ? Color.parseColor(DARK_PANLE_COLOR) : Color.parseColor(NORMAL_PANLE_COLOR);
    }

    public static float getDampingRatioFromBounce(float f) {
        float f2 = 1.0f - f;
        Log.d(TAG, "dampingRatio bounce: " + f + ", dampingRatio " + f2);
        if (f2 <= 0.0f) {
            return 1.0f;
        }
        return f2;
    }

    public static int getDisplayCornerRadius(Display display) {
        RoundedCorner roundedCorner = display.getRoundedCorner(0);
        int iMax = roundedCorner != null ? Math.max(0, roundedCorner.getRadius()) : 0;
        RoundedCorner roundedCorner2 = display.getRoundedCorner(1);
        if (roundedCorner2 != null) {
            iMax = Math.max(iMax, roundedCorner2.getRadius());
        }
        RoundedCorner roundedCorner3 = display.getRoundedCorner(2);
        if (roundedCorner3 != null) {
            iMax = Math.max(iMax, roundedCorner3.getRadius());
        }
        RoundedCorner roundedCorner4 = display.getRoundedCorner(3);
        return roundedCorner4 != null ? Math.max(iMax, roundedCorner4.getRadius()) : iMax;
    }

    public static float getStiffnessFromResponse(float f) {
        float fPow = (float) Math.pow(6.283185307179586d / (f == 0.0f ? 1.0f : f), 2.0d);
        Log.d(TAG, "stiffness response: " + f + ", stiffness:" + fPow);
        if (fPow <= 0.0f) {
            return 1500.0f;
        }
        return fPow;
    }
}
