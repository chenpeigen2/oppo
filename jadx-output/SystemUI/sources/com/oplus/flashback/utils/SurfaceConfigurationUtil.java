package com.oplus.flashback.utils;

import android.graphics.Point;
import androidx.collection.SparseArrayCompat;
import com.oplus.flashback.FlashBackDisplay;
import com.oplus.flashback.manager.panel.FlashViewsWindowManager;
import com.oplus.onehanded.OneHandedConstant;
import com.oplus.zoom.common.ZoomParameterHelper;
import java.lang.reflect.Method;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class SurfaceConfigurationUtil {
    public static final Companion Companion = new Companion();
    private static final String TAG = "SurfaceConfigurationUtil";
    private static final SparseArrayCompat WIDTH_DENSITY;
    private static final int[] WIDTH_DENSITY_ASTON;
    private static final int[] WIDTH_DENSITY_BLUEY;
    private static final int[] WIDTH_DENSITY_CAIHONG;
    private static final int[] WIDTH_DENSITY_ERHAI;
    private static final int[] WIDTH_DENSITY_FHD_PLUS;
    private static final int[] WIDTH_DENSITY_FOLD;
    private static final int[] WIDTH_DENSITY_FOLD_SMALL;
    private static final int[] WIDTH_DENSITY_PETREL_INNER;
    private static final int[] WIDTH_DENSITY_PETREL_OUTER;
    private static final int[] WIDTH_DENSITY_SNOW_EAGLE;
    private static final int[] WIDTH_DENSITY_SNOW_EAGLE_FOLDING;
    private static final int[] WIDTH_DENSITY_TABLET;
    private static final int[] WIDTH_DENSITY_TABLET_QHD;
    private static final int[] WIDTH_DENSITY_TABLET_QHD_PLUS;
    private static final int[] WIDTH_DENSITY_YALA;
    private static InitialSizes sCachedSize;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static void checkDensity(InitialSizes initialSizes) {
            int density = (initialSizes.getDensity() / 160) * initialSizes.getWidth();
            if (SurfaceConfigurationUtil.WIDTH_DENSITY.indexOfKey(density) >= 0) {
                int density2 = initialSizes.getDensity();
                Object obj = SurfaceConfigurationUtil.WIDTH_DENSITY.get(density);
                obj.getClass();
                if (density2 != ((Number) obj).intValue()) {
                    Object obj2 = SurfaceConfigurationUtil.WIDTH_DENSITY.get(density);
                    obj2.getClass();
                    initialSizes.setDensity(((Number) obj2).intValue());
                    initialSizes.setWidth((density * 160) / initialSizes.getDensity());
                    initialSizes.setHeight((int) (((initialSizes.getHeight() * (initialSizes.getDensity() / 160)) * 160.0f) / initialSizes.getDensity()));
                }
            }
        }

        public final synchronized InitialSizes getDefaultDisplayDensity() {
            if (SurfaceConfigurationUtil.sCachedSize == null) {
                return resetDisplayDensity();
            }
            InitialSizes initialSizes = SurfaceConfigurationUtil.sCachedSize;
            initialSizes.getClass();
            return initialSizes;
        }

        public final InitialSizes resetDisplayDensity() {
            try {
                Class<?> cls = Class.forName("android.view.WindowManagerGlobal");
                Class[] clsArr = new Class[0];
                Method method = cls.getMethod("getWindowManagerService", null);
                method.setAccessible(true);
                Object objInvoke = method.invoke(cls, null);
                Method method2 = objInvoke.getClass().getMethod("getInitialDisplaySize", Integer.TYPE, Point.class);
                method2.setAccessible(true);
                Point point = new Point();
                method2.invoke(objInvoke, 0, point);
                LogUtils.d(SurfaceConfigurationUtil.TAG, "sys density is: 160");
                LogUtils.d(SurfaceConfigurationUtil.TAG, "sys screen size is: " + point.x + ' ' + point.y);
                if (SurfaceConfigurationUtil.sCachedSize != null) {
                    InitialSizes initialSizes = SurfaceConfigurationUtil.sCachedSize;
                    initialSizes.getClass();
                    if (initialSizes.getWidth() == point.x) {
                        InitialSizes initialSizes2 = SurfaceConfigurationUtil.sCachedSize;
                        initialSizes2.getClass();
                        if (initialSizes2.getHeight() != point.y) {
                            LogUtils.d(SurfaceConfigurationUtil.TAG, "resetDisplayDensity to call FlashViewsWindowManager.onScreenSizeChanged !");
                            FlashViewsWindowManager flashViewsWindowManager = FlashViewsWindowManager.getInstance(FlashBackDisplay.getInstance().getContext());
                            flashViewsWindowManager.getClass();
                            LogUtils.d("FlashViewsWindowManager", "onScreenSizeChanged");
                            flashViewsWindowManager.recalculatePanelPosition();
                        }
                    } else {
                        LogUtils.d(SurfaceConfigurationUtil.TAG, "resetDisplayDensity to call FlashViewsWindowManager.onScreenSizeChanged !");
                        FlashViewsWindowManager flashViewsWindowManager2 = FlashViewsWindowManager.getInstance(FlashBackDisplay.getInstance().getContext());
                        flashViewsWindowManager2.getClass();
                        LogUtils.d("FlashViewsWindowManager", "onScreenSizeChanged");
                        flashViewsWindowManager2.recalculatePanelPosition();
                    }
                }
                SurfaceConfigurationUtil.sCachedSize = new InitialSizes(160, (point.x * 160) / 160, (point.y * 160) / 160);
                InitialSizes initialSizes3 = SurfaceConfigurationUtil.sCachedSize;
                initialSizes3.getClass();
                checkDensity(initialSizes3);
                InitialSizes initialSizes4 = SurfaceConfigurationUtil.sCachedSize;
                initialSizes4.getClass();
                return initialSizes4;
            } catch (Throwable th) {
                LogUtils.e(SurfaceConfigurationUtil.TAG, "getDefaultDisplayDensity" + th);
                return new InitialSizes(-1, -1, -1);
            }
        }
    }

    static {
        SparseArrayCompat sparseArrayCompat = new SparseArrayCompat(0);
        WIDTH_DENSITY = sparseArrayCompat;
        int[] iArr = {1200, 280};
        WIDTH_DENSITY_TABLET = iArr;
        int[] iArr2 = {1920, 460};
        WIDTH_DENSITY_FOLD = iArr2;
        int[] iArr3 = {988, 440};
        WIDTH_DENSITY_FOLD_SMALL = iArr3;
        int[] iArr4 = {1240, 460};
        WIDTH_DENSITY_FHD_PLUS = iArr4;
        int[] iArr5 = {2000, 400};
        WIDTH_DENSITY_TABLET_QHD_PLUS = iArr5;
        int[] iArr6 = {1600, 360};
        WIDTH_DENSITY_TABLET_QHD = iArr6;
        int[] iArr7 = {2268, ZoomParameterHelper.SMALL_SCREEN_HEIGHT_THRESHOLD_DP};
        WIDTH_DENSITY_SNOW_EAGLE = iArr7;
        int[] iArr8 = {1116, ZoomParameterHelper.SMALL_SCREEN_HEIGHT_THRESHOLD_DP};
        WIDTH_DENSITY_SNOW_EAGLE_FOLDING = iArr8;
        int[] iArr9 = {1720, 360};
        WIDTH_DENSITY_BLUEY = iArr9;
        int[] iArr10 = {1264, 560};
        WIDTH_DENSITY_ASTON = iArr10;
        int[] iArr11 = {1256, 560};
        WIDTH_DENSITY_YALA = iArr11;
        int[] iArr12 = {2248, 520};
        WIDTH_DENSITY_PETREL_INNER = iArr12;
        int[] iArr13 = {1140, 520};
        WIDTH_DENSITY_PETREL_OUTER = iArr13;
        int[] iArr14 = {2120, 420};
        WIDTH_DENSITY_CAIHONG = iArr14;
        int[] iArr15 = {2400, 420};
        WIDTH_DENSITY_ERHAI = iArr15;
        sparseArrayCompat.put(OneHandedConstant.DEFAULT_SCREEN_WIDTH, Integer.valueOf(ZoomParameterHelper.SMALL_SCREEN_HEIGHT_THRESHOLD_DP));
        sparseArrayCompat.put(1440, 640);
        sparseArrayCompat.put(720, 320);
        sparseArrayCompat.put(iArr[0], Integer.valueOf(iArr[1]));
        sparseArrayCompat.put(iArr2[0], Integer.valueOf(iArr2[1]));
        sparseArrayCompat.put(iArr3[0], Integer.valueOf(iArr3[1]));
        sparseArrayCompat.put(iArr4[0], Integer.valueOf(iArr4[1]));
        sparseArrayCompat.put(iArr5[0], Integer.valueOf(iArr5[1]));
        sparseArrayCompat.put(iArr6[0], Integer.valueOf(iArr6[1]));
        sparseArrayCompat.put(iArr7[0], Integer.valueOf(iArr7[1]));
        sparseArrayCompat.put(iArr8[0], Integer.valueOf(iArr8[1]));
        sparseArrayCompat.put(iArr9[0], Integer.valueOf(iArr9[1]));
        sparseArrayCompat.put(iArr10[0], Integer.valueOf(iArr10[1]));
        sparseArrayCompat.put(iArr11[0], Integer.valueOf(iArr11[1]));
        sparseArrayCompat.put(iArr12[0], Integer.valueOf(iArr12[1]));
        sparseArrayCompat.put(iArr13[0], Integer.valueOf(iArr13[1]));
        sparseArrayCompat.put(iArr14[0], Integer.valueOf(iArr14[1]));
        sparseArrayCompat.put(iArr15[0], Integer.valueOf(iArr15[1]));
    }
}
