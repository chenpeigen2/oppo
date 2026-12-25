package com.oplus.systemui.keyguard.wallpaper;

import android.app.WallpaperInfo;
import android.app.WallpaperManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapFactoryAddon$Options;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Point;
import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import android.os.ServiceManager;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.IWindowManager;
import android.view.WindowManager;
import android.view.WindowManagerGlobal;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger$$ExternalSyntheticOutline0;
import com.heytap.accessory.bean.BtDirectAdvertiseSetting;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.blurability.ext.BitmapExtKt;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.Predicate;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.internal.ProgressionUtilKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusWallpaperBitmapUtil {
    private static final String BITMAP_PIXEL_DATA_PREFIX = "pixelsdata_";
    private static final String BITMAP_PIXEL_SIZE_SPLIT = "x";
    private static final String CACHE_DIR = "wallpaper";
    private static final String CACHE_FILE_NAME = "wallpaperCache.dat";
    private static final String CACHE_FILE_NAME_FP = "wallpaperCacheFp.dat";
    private static final String CACHE_FILE_NAME_SECOND = "wallpaperCacheSecond.dat";
    private static final String CACHE_FILE_NAME_SECOND_FP = "wallpaperCacheSecondFp.dat";
    private static final String IMMERSIVE_CACHE_MASK_FILE_NAME = "ImmersiveWallpaperMaskCache.dat";
    private static final String PICTORIAL_CACHE_FILE_NAME = "pictorialWallpaperCache.dat";
    private static final String TAG = "OplusWallpaperBitmapUtil";
    private static final String WALLPAPER_BITMAP = "wallpaper_bitmap";
    private static final String WALLPAPER_BLUR_BITMAP = "wallpaper_blur_bitmap";
    public static boolean hasSave;
    private static final Lazy immersivelLock$delegate;
    private static final Lazy pictorialLock$delegate;
    private static final Lazy wallpaperBlurLock$delegate;
    public static final OplusWallpaperBitmapUtil INSTANCE = new OplusWallpaperBitmapUtil();
    private static final ConcurrentHashMap<String, Bitmap> bitmapCache = new ConcurrentHashMap<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.wallpaper.OplusWallpaperBitmapUtil$saveBitmap$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements Predicate {
        public /* synthetic */ String $keyPrefix;

        @Override // java.util.function.Predicate
        public final boolean test(Object obj) {
            String str = (String) obj;
            str.getClass();
            return StringsKt__StringsJVMKt.startsWith(str, this.$keyPrefix, false);
        }
    }

    static {
        final int i = 0;
        pictorialLock$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.keyguard.wallpaper.OplusWallpaperBitmapUtil$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i) {
                }
                return new ReentrantLock();
            }
        });
        final int i2 = 1;
        immersivelLock$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.keyguard.wallpaper.OplusWallpaperBitmapUtil$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i2) {
                }
                return new ReentrantLock();
            }
        });
        final int i3 = 2;
        wallpaperBlurLock$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.keyguard.wallpaper.OplusWallpaperBitmapUtil$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i3) {
                }
                return new ReentrantLock();
            }
        });
    }

    public static void clearBitmapCache() {
        ConcurrentHashMap<String, Bitmap> concurrentHashMap = bitmapCache;
        KgdLogUtil.i(TAG, "clearBitmapCache, size=" + concurrentHashMap.size());
        concurrentHashMap.clear();
    }

    public static final Bitmap createCenterCropBitmapIfNeed(Bitmap bitmap, int i, int i2, Bitmap.Config config) {
        if (bitmap == null || bitmap.isRecycled()) {
            KgdLogUtil.w(TAG, "source is null or recycled");
            return bitmap;
        }
        if (i <= 0 || i2 <= 0) {
            KgdLogUtil.w(TAG, "target width or height can not expected");
            return bitmap;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width == i && height == i2) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "OplusWallpaperBitmapUtil-->same width and height");
            }
            return bitmap;
        }
        float f = i;
        float f2 = width;
        float f3 = i2;
        float f4 = height;
        float fMax = Math.max(f / f2, f3 / f4);
        int i3 = (int) ((f - (f2 * fMax)) / 2.0f);
        int i4 = (int) ((f3 - (f4 * fMax)) / 2.0f);
        Matrix matrix = new Matrix();
        matrix.postScale(fMax, fMax);
        matrix.postTranslate(i3, i4);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, config);
        new Canvas(bitmapCreateBitmap).drawBitmap(bitmap, matrix, null);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            StringBuilder sb = new StringBuilder("center crop bitmap: matrix=");
            sb.append(matrix);
            sb.append(" sw=");
            sb.append(width);
            sb.append(" sh=");
            RectList$$ExternalSyntheticOutline0.m(height, i, " tw=", " th=", sb);
            MobileInputLogger$$ExternalSyntheticOutline0.m(i2, "OplusWallpaperBitmapUtil-->", "SystemUi--Keyguard", sb);
        }
        return bitmapCreateBitmap;
    }

    public static final Bitmap createCenterCropBitmapIfNeedForPhone(Context context, Bitmap bitmap, Bitmap.Config config) {
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isLargeScreenFolding() || FeatureOption.isTablet()) {
            return createCenterCropBitmapIfNeed(bitmap, 2248, 2480, config);
        }
        KeyguardUtils.Companion companion = KeyguardUtils.Companion;
        int realScreenWidth = companion.getRealScreenWidth();
        int realScreenHeight = companion.getRealScreenHeight();
        Object systemService = context.getSystemService("window");
        WindowManager windowManager = systemService instanceof WindowManager ? (WindowManager) systemService : null;
        if (windowManager != null) {
            Point point = new Point();
            windowManager.getDefaultDisplay().getRealSize(point);
            realScreenWidth = Math.min(point.x, point.y);
            realScreenHeight = Math.max(point.x, point.y);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0.m("createCenterCropBitmap sW=", realScreenWidth, realScreenHeight, " sH=", "OplusWallpaperBitmapUtil-->"));
            }
        }
        return createCenterCropBitmapIfNeed(bitmap, realScreenWidth, realScreenHeight, config);
    }

    public static final Bitmap darkenBitmap(Bitmap bitmap, float f) {
        float fCoerceIn = 1.0f - RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f);
        Bitmap.Config config = bitmap.getConfig();
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        Bitmap bitmapCopy = bitmap.copy(config, true);
        int width = bitmapCopy.getWidth();
        int height = bitmapCopy.getHeight();
        int i = width * height;
        int[] iArr = new int[i];
        bitmapCopy.getPixels(iArr, 0, width, 0, 0, width, height);
        for (int i2 = 0; i2 < i; i2++) {
            iArr[i2] = RangesKt___RangesKt.coerceIn((int) ((r4 & 255) * fCoerceIn), 0, 255) | (((iArr[i2] >>> 24) & 255) << 24) | (RangesKt___RangesKt.coerceIn((int) (((r4 >>> 16) & 255) * fCoerceIn), 0, 255) << 16) | (RangesKt___RangesKt.coerceIn((int) (((r4 >>> 8) & 255) * fCoerceIn), 0, 255) << 8);
        }
        bitmapCopy.setPixels(iArr, 0, width, 0, 0, width, height);
        return bitmapCopy;
    }

    public static final File getCacheFile(Context context, int i, boolean z) {
        File file = new File(context.getFilesDir().getAbsolutePath(), "wallpaper");
        if (!file.exists()) {
            file.mkdirs();
        }
        if (i == -1 || i == 0) {
            return new File(file, z ? CACHE_FILE_NAME_FP : CACHE_FILE_NAME);
        }
        return new File(file, z ? CACHE_FILE_NAME_SECOND_FP : CACHE_FILE_NAME_SECOND);
    }

    public static final File getImmersiveMaskCacheFile(Context context) {
        File file = new File(context.getFilesDir().getAbsolutePath(), "wallpaper");
        if (!file.exists()) {
            file.mkdirs();
        }
        return new File(file, IMMERSIVE_CACHE_MASK_FILE_NAME);
    }

    private final ReentrantLock getImmersivelLock() {
        return (ReentrantLock) immersivelLock$delegate.getValue();
    }

    public static final File getPictorialCacheFile(Context context) {
        File file = new File(context.getFilesDir().getAbsolutePath(), "wallpaper");
        if (!file.exists()) {
            file.mkdirs();
        }
        return new File(file, PICTORIAL_CACHE_FILE_NAME);
    }

    private final ReentrantLock getPictorialLock() {
        return (ReentrantLock) pictorialLock$delegate.getValue();
    }

    private final ReentrantLock getWallpaperBlurLock() {
        return (ReentrantLock) wallpaperBlurLock$delegate.getValue();
    }

    public static final Bitmap loadDesktopWallpaperBitmap(Context context, int i, boolean z, Function0 function0) {
        Object objM10817constructorimpl;
        WallpaperManager wallpaperManager = WallpaperManager.getInstance(context);
        if (wallpaperManager != null) {
            INSTANCE.getClass();
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            int iMax = Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels) / 4;
            if (iMax < 1) {
                iMax = 1;
            }
            try {
                objM10817constructorimpl = Result.m10817constructorimpl(wallpaperManager.getWallpaperInfo(1, i));
            } catch (Throwable th) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
            if (thM10818exceptionOrNullimpl != null) {
                KgdLogUtil.w(TAG, "getWallpaperInfo FLAG_SYSTEM fail: " + thM10818exceptionOrNullimpl.getMessage());
            }
            if (objM10817constructorimpl instanceof Result.Failure) {
                objM10817constructorimpl = null;
            }
            WallpaperInfo wallpaperInfo = (WallpaperInfo) objM10817constructorimpl;
            if (wallpaperInfo == null) {
                return loadStaticDesktopWallpaperBitmap(wallpaperManager, i, iMax);
            }
            KeyguardVFXController$$ExternalSyntheticOutline0.m("loadDesktopWallpaperBitmap live=", wallpaperInfo.getServiceName(), TAG);
            if (!z) {
                KgdLogUtil.i(TAG, "loadDesktopWallpaperBitmap skip screenshot, immersive surface attached");
                return null;
            }
            Bitmap bitmapScreenshotDesktopWallpaper = screenshotDesktopWallpaper();
            if (bitmapScreenshotDesktopWallpaper != null) {
                if (!((Boolean) function0.invoke()).booleanValue()) {
                    INSTANCE.getClass();
                    return toRgb565Underlay(bitmapScreenshotDesktopWallpaper, iMax, true);
                }
                if (!bitmapScreenshotDesktopWallpaper.isRecycled()) {
                    bitmapScreenshotDesktopWallpaper.recycle();
                }
                KgdLogUtil.i(TAG, "loadDesktopWallpaperBitmap discard screenshot, immersive surface attached");
                return null;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final android.graphics.Bitmap loadStaticDesktopWallpaperBitmap(android.app.WallpaperManager r5, int r6, int r7) {
        /*
            Method dump skipped, instructions count: 234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.wallpaper.OplusWallpaperBitmapUtil.loadStaticDesktopWallpaperBitmap(android.app.WallpaperManager, int, int):android.graphics.Bitmap");
    }

    public static final Bitmap loadWallpaperBitmap(Context context, String str) {
        Object objM10817constructorimpl;
        ReentrantLock wallpaperBlurLock = INSTANCE.getWallpaperBlurLock();
        wallpaperBlurLock.lock();
        try {
            File file = new File(context.getFilesDir(), str);
            Object obj = null;
            if (!file.exists() || file.length() <= 0) {
                wallpaperBlurLock.unlock();
                return null;
            }
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(fileInputStream);
                    CloseableKt.closeFinally(fileInputStream, null);
                    objM10817constructorimpl = Result.m10817constructorimpl(bitmapDecodeStream);
                } finally {
                }
            } catch (Throwable th) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
            if (thM10818exceptionOrNullimpl != null) {
                KgdLogUtil.w(TAG, "loadWallpaperBitmap, error=" + thM10818exceptionOrNullimpl.getMessage());
            }
            if (!(objM10817constructorimpl instanceof Result.Failure)) {
                obj = objM10817constructorimpl;
            }
            Bitmap bitmap = (Bitmap) obj;
            wallpaperBlurLock.unlock();
            return bitmap;
        } catch (Throwable th2) {
            wallpaperBlurLock.unlock();
            throw th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Bitmap loadWallpaperBlurBitmap(Context context) {
        Object objM10817constructorimpl;
        try {
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            int displayIdSetting = OplusWallpaperColorManager.getDisplayIdSetting(context);
            OplusWallpaperBitmapUtil$$ExternalSyntheticLambda0 oplusWallpaperBitmapUtil$$ExternalSyntheticLambda0 = new OplusWallpaperBitmapUtil$$ExternalSyntheticLambda0();
            oplusWallpaperBitmapUtil$$ExternalSyntheticLambda0.f$0 = ref$ObjectRef;
            VarHandle.storeStoreFence();
            readBitmap$default(context, displayIdSetting, false, oplusWallpaperBitmapUtil$$ExternalSyntheticLambda0, 116);
            try {
                Bitmap bitmap = (Bitmap) ref$ObjectRef.element;
                Bitmap bitmapScaleAndBlurBitmap = bitmap != null ? scaleAndBlurBitmap(bitmap, 1) : null;
                Bitmap bitmap2 = (Bitmap) ref$ObjectRef.element;
                if (bitmap2 != null) {
                    Collection<Bitmap> collectionValues = bitmapCache.values();
                    if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                        Iterator<T> it = collectionValues.iterator();
                        while (it.hasNext()) {
                            if (((Bitmap) it.next()) == bitmap2) {
                                break;
                            }
                        }
                    }
                    if (!bitmap2.isRecycled()) {
                        bitmap2.recycle();
                    }
                }
                objM10817constructorimpl = Result.m10817constructorimpl(bitmapScaleAndBlurBitmap);
            } catch (Throwable th) {
                Bitmap bitmap3 = (Bitmap) ref$ObjectRef.element;
                if (bitmap3 != null) {
                    Collection<Bitmap> collectionValues2 = bitmapCache.values();
                    if (!(collectionValues2 instanceof Collection) || !collectionValues2.isEmpty()) {
                        Iterator<T> it2 = collectionValues2.iterator();
                        while (it2.hasNext()) {
                            if (((Bitmap) it2.next()) == bitmap3) {
                                break;
                            }
                        }
                    }
                    if (!bitmap3.isRecycled()) {
                        bitmap3.recycle();
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            KgdLogUtil.w(TAG, "loadWallpaperBlurBitmap, error=" + thM10818exceptionOrNullimpl.getMessage());
        }
        return (Bitmap) (objM10817constructorimpl instanceof Result.Failure ? null : objM10817constructorimpl);
    }

    public static final Bitmap readBitmap(Context context, int i, boolean z, int i2, boolean z2, boolean z3, String str, Function1 function1) {
        Object objM10817constructorimpl;
        int i3 = i2 >= 1 ? i2 : 1;
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        sb.append("_");
        sb.append(z);
        sb.append("_");
        sb.append(i3);
        String strM = DebugInfo$$ExternalSyntheticOutline0.m(sb, "_", str);
        ConcurrentHashMap<String, Bitmap> concurrentHashMap = bitmapCache;
        Bitmap bitmap = concurrentHashMap.get(strM);
        if (bitmap != null) {
            if (!bitmap.isRecycled()) {
                StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("readBitmap: hit cache, displayId=", i, ", forFp=", ", inSampleSize=", z);
                sbM.append(i3);
                sbM.append(", readReason=");
                sbM.append(str);
                KgdLogUtil.i(TAG, sbM.toString());
                if (function1 != null) {
                    function1.invoke(bitmap);
                }
                return bitmap;
            }
            concurrentHashMap.remove(strM);
        }
        File cacheFile = getCacheFile(context, i, z);
        if (!hasSave && cacheFile.length() == 0) {
            KgdLogUtil.i(TAG, "readBitmap-null");
            if (function1 != null) {
                function1.invoke(null);
            }
            return null;
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            FileInputStream fileInputStream = new FileInputStream(cacheFile);
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inSampleSize = i3;
                BitmapFactoryAddon$Options.setDisableMT(options, z3);
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(fileInputStream, null, options);
                KgdLogUtil.i(TAG, "readBitmap: displayId=" + i + ", cost=" + (System.currentTimeMillis() - jCurrentTimeMillis) + ", inSampleSize=" + i3 + ", bitmap=" + bitmapDecodeStream);
                if (bitmapDecodeStream != null && !bitmapDecodeStream.isRecycled() && z2) {
                    concurrentHashMap.put(strM, bitmapDecodeStream);
                }
                CloseableKt.closeFinally(fileInputStream, null);
                objM10817constructorimpl = Result.m10817constructorimpl(bitmapDecodeStream);
            } finally {
            }
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            KgdLogUtil.w(TAG, "readBitmap: displayId=" + i + ", error=" + thM10818exceptionOrNullimpl.getMessage());
        }
        Bitmap bitmap2 = (Bitmap) (objM10817constructorimpl instanceof Result.Failure ? null : objM10817constructorimpl);
        if (function1 != null) {
            function1.invoke(bitmap2);
        }
        return bitmap2;
    }

    public static /* synthetic */ Bitmap readBitmap$default(Context context, int i, boolean z, Function1 function1, int i2) {
        boolean z2 = (i2 & 4) == 0;
        int i3 = (i2 & 8) != 0 ? 1 : 4;
        boolean z3 = (i2 & 16) == 0;
        boolean z4 = (i2 & 32) != 0 ? false : z;
        String str = (i2 & 64) != 0 ? "" : "addWallpaperCallback";
        if ((i2 & 128) != 0) {
            function1 = null;
        }
        return readBitmap(context, i, z2, i3, z3, z4, str, function1);
    }

    public static final Bitmap readBitmapFromPixelStream(File file) {
        Object objM10817constructorimpl;
        ZipFile zipFile;
        try {
            zipFile = new ZipFile(file);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        try {
            Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
            do {
                ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                if (StringsKt__StringsJVMKt.startsWith(zipEntryNextElement.getName(), BITMAP_PIXEL_DATA_PREFIX, false)) {
                    List listSplit$default = StringsKt__StringsKt.split$default(StringsKt__StringsJVMKt.replace(zipEntryNextElement.getName(), BITMAP_PIXEL_DATA_PREFIX, "", false), new String[]{"x"}, 0, 6);
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
                    Iterator it = listSplit$default.iterator();
                    while (it.hasNext()) {
                        arrayList.add(Integer.valueOf(Integer.parseInt((String) it.next())));
                    }
                    int[] iArr = new int[((Number) arrayList.get(0)).intValue() * ((Number) arrayList.get(1)).intValue()];
                    InputStream inputStream = zipFile.getInputStream(zipEntryNextElement);
                    try {
                        byte[] allBytes = inputStream.readAllBytes();
                        inputStream.close();
                        int progressionLastElement = ProgressionUtilKt.getProgressionLastElement(0, allBytes.length - 1, 4);
                        if (progressionLastElement >= 0) {
                            int i = 0;
                            while (true) {
                                iArr[i / 4] = (allBytes[i] << 24) | ((allBytes[i + 1] << BtDirectAdvertiseSetting.FLAG_DEVICE_BATTERY) & 16711680) | ((allBytes[i + 2] << 8) & 65280) | (allBytes[i + 3] & FastPairConstants.GO_INTENT_NOT_SET);
                                if (i == progressionLastElement) {
                                    break;
                                }
                                i += 4;
                            }
                        }
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArr, ((Number) arrayList.get(0)).intValue(), ((Number) arrayList.get(1)).intValue(), Bitmap.Config.ARGB_8888);
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                            Log.d(LogUtil.TAG + "Keyguard", TAG + LogUtil.SEPARATOR + "get bitmap from pixel flow");
                        }
                        CloseableKt.closeFinally(inputStream, null);
                        CloseableKt.closeFinally(zipFile, null);
                        return bitmapCreateBitmap;
                    } finally {
                    }
                }
            } while (enumerationEntries.hasMoreElements());
            CloseableKt.closeFinally(zipFile, null);
            objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
            Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
            if (thM10818exceptionOrNullimpl != null && LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("can not get bitmap from pixel flow err=", thM10818exceptionOrNullimpl.getMessage(), "OplusWallpaperBitmapUtil-->", "SystemUi--Keyguard");
            }
            return null;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                CloseableKt.closeFinally(zipFile, th2);
                throw th3;
            }
        }
    }

    public static final Bitmap readImmersiveMaskBitmap(Context context) {
        ReentrantLock immersivelLock = INSTANCE.getImmersivelLock();
        immersivelLock.lock();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            FileInputStream fileInputStream = new FileInputStream(getImmersiveMaskCacheFile(context));
            try {
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(fileInputStream);
                KgdLogUtil.i(TAG, "readImmersiveMaskBitmap,cost=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "-bitmap=" + bitmapDecodeStream);
                CloseableKt.closeFinally(fileInputStream, null);
                return bitmapDecodeStream;
            } finally {
            }
        } catch (Throwable th) {
            Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(Result.m10817constructorimpl(ResultKt.createFailure(th)));
            if (thM10818exceptionOrNullimpl != null) {
                KgdLogUtil.w(TAG, "readImmersiveMaskBitmap, error=" + thM10818exceptionOrNullimpl.getMessage());
            }
            return null;
        } finally {
            immersivelLock.unlock();
        }
    }

    public static final Bitmap readPictorialBitmap(Context context) {
        ReentrantLock pictorialLock = INSTANCE.getPictorialLock();
        pictorialLock.lock();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            FileInputStream fileInputStream = new FileInputStream(getPictorialCacheFile(context));
            try {
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(fileInputStream);
                KgdLogUtil.i(TAG, "readBitmap,cost=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "-bitmap=" + bitmapDecodeStream);
                CloseableKt.closeFinally(fileInputStream, null);
                return bitmapDecodeStream;
            } finally {
            }
        } catch (Throwable th) {
            Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(Result.m10817constructorimpl(ResultKt.createFailure(th)));
            if (thM10818exceptionOrNullimpl != null) {
                KgdLogUtil.w(TAG, "readBitmap, error=" + thM10818exceptionOrNullimpl.getMessage());
            }
            return null;
        } finally {
            pictorialLock.unlock();
        }
    }

    public static final void saveBitmap(Context context, Bitmap bitmap, int i, boolean z) {
        Object objM10817constructorimpl;
        String str = i + "_" + z + "_1";
        ConcurrentHashMap<String, Bitmap> concurrentHashMap = bitmapCache;
        Set<String> setKeySet = concurrentHashMap.keySet();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$keyPrefix = i + "_" + z + "_";
        VarHandle.storeStoreFence();
        setKeySet.removeIf(anonymousClass1);
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            FileOutputStream fileOutputStream = new FileOutputStream(getCacheFile(context, i, z));
            try {
                bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                fileOutputStream.flush();
                CloseableKt.closeFinally(fileOutputStream, null);
                hasSave = true;
                if (!bitmap.isRecycled()) {
                    concurrentHashMap.put(str, bitmap);
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                KgdLogUtil.i(TAG, "saveBitmap start success " + bitmap.hashCode() + ",displayId=" + i + ",cost=" + (jCurrentTimeMillis2 - jCurrentTimeMillis));
                objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
            } finally {
            }
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            getCacheFile(context, i, z).delete();
            KgdLogUtil.w(TAG, "saveBitmap,displayId=" + i + " error=" + thM10818exceptionOrNullimpl.getMessage());
        }
    }

    public static final void saveImmersiveMaskBitmap(Context context, Bitmap bitmap) {
        Object objM10817constructorimpl;
        INSTANCE.getImmersivelLock().lock();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            FileOutputStream fileOutputStream = new FileOutputStream(getImmersiveMaskCacheFile(context));
            try {
                bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                fileOutputStream.flush();
                CloseableKt.closeFinally(fileOutputStream, null);
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                KgdLogUtil.i(TAG, "saveImmersiveMaskBitmap start success " + bitmap.hashCode() + ",cost=" + (jCurrentTimeMillis2 - jCurrentTimeMillis));
                objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
            } finally {
            }
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        } finally {
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            KgdLogUtil.w(TAG, "saveImmersiveMaskBitmap, error=" + thM10818exceptionOrNullimpl.getMessage());
        }
    }

    public static final void savePictorialBitmap(Context context, Bitmap bitmap) {
        Object objM10817constructorimpl;
        INSTANCE.getPictorialLock().lock();
        try {
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        } finally {
        }
        if (!bitmap.isRecycled() && bitmap.getWidth() > 0 && bitmap.getHeight() > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            FileOutputStream fileOutputStream = new FileOutputStream(getPictorialCacheFile(context));
            try {
                bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                fileOutputStream.flush();
                CloseableKt.closeFinally(fileOutputStream, null);
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                KgdLogUtil.i(TAG, "saveBitmap start success " + bitmap.hashCode() + ",cost=" + (jCurrentTimeMillis2 - jCurrentTimeMillis));
                objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
                Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
                if (thM10818exceptionOrNullimpl != null) {
                    KgdLogUtil.w(TAG, "saveBitmap, error=" + thM10818exceptionOrNullimpl.getMessage());
                }
                return;
            } finally {
            }
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusWallpaperBitmapUtil-->".concat("can not save invalid bitmap, recycled=" + bitmap.isRecycled()));
        }
    }

    public static final File saveWallpaperBitmap(Context context, Bitmap bitmap, String str) {
        ReentrantLock wallpaperBlurLock = INSTANCE.getWallpaperBlurLock();
        wallpaperBlurLock.lock();
        try {
            File file = new File(context.getFilesDir(), str);
            File file2 = new File(context.getFilesDir(), str + ".tmp");
            if (bitmap == null) {
                if (file2.exists()) {
                    file2.delete();
                }
                if (file.exists()) {
                    file.delete();
                }
                wallpaperBlurLock.unlock();
                return null;
            }
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                try {
                    if (!bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream)) {
                        KgdLogUtil.e(TAG, "compress wallpaper blur bitmap failed");
                    }
                    fileOutputStream.flush();
                    CloseableKt.closeFinally(fileOutputStream, null);
                    if (file.exists() && !file.delete()) {
                        KgdLogUtil.w(TAG, "saveWallpaperBlurBitmap, delete old file failed");
                    }
                    if (!file2.renameTo(file)) {
                        KgdLogUtil.e(TAG, "rename temp file failed");
                    }
                    wallpaperBlurLock.unlock();
                    return file;
                } finally {
                }
            } catch (Throwable th) {
                Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(Result.m10817constructorimpl(ResultKt.createFailure(th)));
                if (thM10818exceptionOrNullimpl != null) {
                    file2.delete();
                    KgdLogUtil.w(TAG, "saveWallpaperBlurBitmap, error=" + thM10818exceptionOrNullimpl.getMessage());
                }
                wallpaperBlurLock.unlock();
                return null;
            }
        } catch (Throwable th2) {
            wallpaperBlurLock.unlock();
            throw th2;
        }
    }

    public static final File saveWallpaperBlurBitmap(Context context, Bitmap bitmap, String str) {
        ReentrantLock wallpaperBlurLock = INSTANCE.getWallpaperBlurLock();
        wallpaperBlurLock.lock();
        try {
            File file = new File(context.getFilesDir(), str);
            File file2 = new File(context.getFilesDir(), str + ".tmp");
            if (bitmap == null) {
                if (file2.exists()) {
                    file2.delete();
                }
                if (file.exists()) {
                    file.delete();
                }
                wallpaperBlurLock.unlock();
                return null;
            }
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                try {
                    if (!bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream)) {
                        KgdLogUtil.e(TAG, "compress wallpaper blur bitmap failed");
                    }
                    fileOutputStream.flush();
                    CloseableKt.closeFinally(fileOutputStream, null);
                    if (file.exists() && !file.delete()) {
                        KgdLogUtil.w(TAG, "saveWallpaperBlurBitmap, delete old file failed");
                    }
                    if (!file2.renameTo(file)) {
                        KgdLogUtil.e(TAG, "rename temp file failed");
                    }
                    wallpaperBlurLock.unlock();
                    return file;
                } finally {
                }
            } catch (Throwable th) {
                Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(Result.m10817constructorimpl(ResultKt.createFailure(th)));
                if (thM10818exceptionOrNullimpl != null) {
                    file2.delete();
                    KgdLogUtil.w(TAG, "saveWallpaperBlurBitmap, error=" + thM10818exceptionOrNullimpl.getMessage());
                }
                wallpaperBlurLock.unlock();
                return null;
            }
        } catch (Throwable th2) {
            wallpaperBlurLock.unlock();
            throw th2;
        }
    }

    public static final Bitmap scaleAndBlurBitmap(Bitmap bitmap, int i) {
        Object objM10817constructorimpl;
        Bitmap bitmap2;
        Bitmap bitmapCreateScaledBitmap;
        Bitmap bitmapBlur;
        if (bitmap != null) {
            try {
                if (bitmap.isRecycled()) {
                    bitmapBlur = null;
                    objM10817constructorimpl = Result.m10817constructorimpl(bitmapBlur);
                } else {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (i < 1) {
                        i = 1;
                    }
                    try {
                        bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, Math.max(1, bitmap.getWidth() / i), Math.max(1, bitmap.getHeight() / i), false);
                        if (bitmapCreateScaledBitmap == bitmap) {
                            bitmapCreateScaledBitmap = null;
                        }
                        if (bitmapCreateScaledBitmap == null) {
                            Bitmap.Config config = bitmap.getConfig();
                            if (config == null) {
                                config = Bitmap.Config.ARGB_8888;
                            }
                            bitmapCreateScaledBitmap = bitmap.copy(config, false);
                        }
                    } catch (Throwable th) {
                        th = th;
                        bitmap2 = null;
                    }
                    try {
                        bitmapCreateScaledBitmap.getClass();
                        bitmapBlur = BitmapExtKt.blur(bitmapCreateScaledBitmap, 600);
                        KgdLogUtil.i(TAG, "cost=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
                        if (bitmapCreateScaledBitmap != null && bitmapCreateScaledBitmap != bitmap && bitmapCreateScaledBitmap != bitmapBlur && !bitmapCreateScaledBitmap.isRecycled()) {
                            bitmapCreateScaledBitmap.recycle();
                        }
                        objM10817constructorimpl = Result.m10817constructorimpl(bitmapBlur);
                    } catch (Throwable th2) {
                        bitmap2 = bitmapCreateScaledBitmap;
                        th = th2;
                        KgdLogUtil.i(TAG, "cost=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
                        if (bitmap2 == null || bitmap2 == bitmap || bitmap2.isRecycled()) {
                            throw th;
                        }
                        bitmap2.recycle();
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th3));
            }
        } else {
            bitmapBlur = null;
            objM10817constructorimpl = Result.m10817constructorimpl(bitmapBlur);
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            KgdLogUtil.w(TAG, "scaleAndBlurBitmap, error=" + thM10818exceptionOrNullimpl.getMessage());
        }
        return (Bitmap) (objM10817constructorimpl instanceof Result.Failure ? null : objM10817constructorimpl);
    }

    public static final Bitmap screenshotDesktopWallpaper() {
        Object objM10817constructorimpl;
        Bitmap bitmapScreenshotWallpaper;
        try {
            IWindowManager windowManagerService = WindowManagerGlobal.getWindowManagerService();
            if (windowManagerService == null) {
                windowManagerService = IWindowManager.Stub.asInterface(ServiceManager.getService("window"));
            }
            if (windowManagerService == null || (bitmapScreenshotWallpaper = windowManagerService.screenshotWallpaper()) == null || bitmapScreenshotWallpaper.isRecycled()) {
                bitmapScreenshotWallpaper = null;
            }
            objM10817constructorimpl = Result.m10817constructorimpl(bitmapScreenshotWallpaper);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            KgdLogUtil.w(TAG, "screenshotDesktopWallpaper fail: " + thM10818exceptionOrNullimpl.getMessage());
        }
        Bitmap bitmap = (Bitmap) (objM10817constructorimpl instanceof Result.Failure ? null : objM10817constructorimpl);
        KgdLogUtil.i(TAG, "screenshotDesktopWallpaper bmp=" + bitmap);
        return bitmap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Bitmap toRgb565Underlay(android.graphics.Bitmap r4, int r5, boolean r6) {
        /*
            boolean r0 = r4.isRecycled()
            r1 = 0
            if (r0 == 0) goto L8
            return r1
        L8:
            int r0 = r4.getWidth()
            int r2 = r4.getHeight()
            int r0 = java.lang.Math.max(r0, r2)
            if (r5 <= 0) goto L4b
            if (r0 <= r5) goto L4b
            float r5 = (float) r5
            float r0 = (float) r0
            float r5 = r5 / r0
            int r0 = r4.getWidth()
            float r0 = (float) r0
            float r0 = r0 * r5
            int r0 = (int) r0
            r2 = 1
            if (r0 >= r2) goto L26
            r0 = r2
        L26:
            int r3 = r4.getHeight()
            float r3 = (float) r3
            float r3 = r3 * r5
            int r5 = (int) r3
            if (r5 >= r2) goto L30
            r5 = r2
        L30:
            android.graphics.Bitmap r5 = android.graphics.Bitmap.createScaledBitmap(r4, r0, r5, r2)     // Catch: java.lang.Throwable -> L39
            java.lang.Object r5 = kotlin.Result.m10817constructorimpl(r5)     // Catch: java.lang.Throwable -> L39
            goto L42
        L39:
            r5 = move-exception
            java.lang.Object r5 = kotlin.ResultKt.createFailure(r5)
            java.lang.Object r5 = kotlin.Result.m10817constructorimpl(r5)
        L42:
            boolean r0 = r5 instanceof kotlin.Result.Failure
            if (r0 == 0) goto L47
            r5 = r1
        L47:
            android.graphics.Bitmap r5 = (android.graphics.Bitmap) r5
            if (r5 != 0) goto L4c
        L4b:
            r5 = r4
        L4c:
            android.graphics.Bitmap$Config r0 = r5.getConfig()
            android.graphics.Bitmap$Config r2 = android.graphics.Bitmap.Config.RGB_565
            if (r0 != r2) goto L59
            if (r5 != r4) goto La5
            if (r6 == 0) goto L59
            goto La5
        L59:
            r0 = 0
            android.graphics.Bitmap r2 = r5.copy(r2, r0)     // Catch: java.lang.Throwable -> L63
            java.lang.Object r2 = kotlin.Result.m10817constructorimpl(r2)     // Catch: java.lang.Throwable -> L63
            goto L6c
        L63:
            r2 = move-exception
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r2)
            java.lang.Object r2 = kotlin.Result.m10817constructorimpl(r2)
        L6c:
            boolean r3 = r2 instanceof kotlin.Result.Failure
            if (r3 == 0) goto L71
            r2 = r1
        L71:
            android.graphics.Bitmap r2 = (android.graphics.Bitmap) r2
            if (r2 != 0) goto L96
            android.graphics.Bitmap$Config r2 = r5.getConfig()
            if (r2 == 0) goto L97
            android.graphics.Bitmap r0 = r5.copy(r2, r0)     // Catch: java.lang.Throwable -> L84
            java.lang.Object r0 = kotlin.Result.m10817constructorimpl(r0)     // Catch: java.lang.Throwable -> L84
            goto L8d
        L84:
            r0 = move-exception
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            java.lang.Object r0 = kotlin.Result.m10817constructorimpl(r0)
        L8d:
            boolean r2 = r0 instanceof kotlin.Result.Failure
            if (r2 == 0) goto L92
            goto L93
        L92:
            r1 = r0
        L93:
            android.graphics.Bitmap r1 = (android.graphics.Bitmap) r1
            goto L97
        L96:
            r1 = r2
        L97:
            if (r5 == r4) goto La4
            if (r1 == r5) goto La4
            boolean r0 = r5.isRecycled()
            if (r0 != 0) goto La4
            r5.recycle()
        La4:
            r5 = r1
        La5:
            if (r6 == 0) goto Lb2
            if (r5 == r4) goto Lb2
            boolean r6 = r4.isRecycled()
            if (r6 != 0) goto Lb2
            r4.recycle()
        Lb2:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.wallpaper.OplusWallpaperBitmapUtil.toRgb565Underlay(android.graphics.Bitmap, int, boolean):android.graphics.Bitmap");
    }

    public static final Bitmap scaleAndBlurBitmap(Bitmap bitmap) {
        return scaleAndBlurBitmap(bitmap, 4);
    }
}
