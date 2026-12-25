package com.android.wm.shell.splitscreen;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.UserHandle;
import android.util.Slog;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class OplusMultiWindowUtils {
    private static final float BITMAP_CORNER = 30.0f;
    private static final int ICON_DIMEN = 50;
    public static final int MULTI_WINDOW_DIM_NIGHT_CORLOR = -15792374;
    public static final int MULTI_WINDOW_DIM_NORMAL_CORLOR = -984843;
    public static final int MULTI_WINDOW_SPLIT_DIM_NIGHT_CORLOR = -15792374;
    public static final int MULTI_WINDOW_SPLIT_DIM_NORMAL_CORLOR = -984843;
    public static final int MULTI_WINDOW_SPLIT_DRAG_DIM_NIGHT_CORLOR = -9868951;
    public static final int MULTI_WINDOW_SPLIT_DRAG_DIM_NORMAL_CORLOR = -1;
    public static final int MULTI_WINDOW_ZOOM_DIM_NIGHT_CORLOR = -9868951;
    public static final int MULTI_WINDOW_ZOOM_DIM_NORMAL_CORLOR = -16777216;
    public static final int MULTI_WINDOW_ZOOM_ICON_DIM_NIGHT_CORLOR = -9868951;
    public static final int MULTI_WINDOW_ZOOM_ICON_DIM_NORMAL_CORLOR = -1;
    public static final int MULTI_WINDOW_ZOOM_TOTAL_DIM_NORMAL_CORLOR = -16777216;
    private static final String TAG = "OplusMultiWindowUtils";

    public static Bitmap getCornerBitmap(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        RectF rectF = new RectF(rect);
        canvas.drawARGB(0, 0, 0, 0);
        canvas.drawRoundRect(rectF, BITMAP_CORNER, BITMAP_CORNER, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, rect, rect, paint);
        return bitmapCreateBitmap;
    }

    public static Bitmap getDefaultPackageIcon(Context context, String str) throws PackageManager.NameNotFoundException {
        Drawable packageIconDrawableByPkgName = getPackageIconDrawableByPkgName(context, str);
        int i = (int) (context.getResources().getDisplayMetrics().density * 50.0f);
        Slog.i(TAG, "### getDefaultPackageIcon w:" + i + " h:" + i);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i, Bitmap.Config.ARGB_8888);
        if (packageIconDrawableByPkgName != null) {
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            packageIconDrawableByPkgName.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            packageIconDrawableByPkgName.draw(canvas);
        }
        return bitmapCreateBitmap;
    }

    public static Bitmap getPackageIcon(Context context, String str, int i, int i2) throws PackageManager.NameNotFoundException {
        Drawable packageIconDrawableByPkgName = getPackageIconDrawableByPkgName(context, str);
        Slog.i(TAG, "### getPackageIcon w:" + i + " h:" + i2);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        if (packageIconDrawableByPkgName != null) {
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            packageIconDrawableByPkgName.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            packageIconDrawableByPkgName.draw(canvas);
        }
        return bitmapCreateBitmap;
    }

    public static Drawable getPackageIconDrawableByPkgName(Context context, String str) throws PackageManager.NameNotFoundException {
        String str2;
        String str3;
        PackageManager packageManager = context.getPackageManager();
        Drawable applicationIcon = null;
        try {
            if (str == null) {
                Slog.w(TAG, "packageName is null");
                return null;
            }
            String[] strArrSplit = str.split(UserA11yQsShortcutsRepository.SETTING_SEPARATOR);
            if (strArrSplit.length > 0 && (str3 = strArrSplit[0]) != null) {
                applicationIcon = packageManager.getApplicationIcon(str3);
            }
            return (strArrSplit.length <= 1 || (str2 = strArrSplit[1]) == null) ? applicationIcon : packageManager.getUserBadgedIcon(applicationIcon, UserHandle.of(Integer.parseInt(str2)));
        } catch (Exception unused) {
            Slog.w(TAG, "getApplicationIcon or getUserBadgedIcon error");
            return null;
        }
    }

    public static Bitmap getSpecifySizePackageIcon(Context context, String str, int i, int i2) throws PackageManager.NameNotFoundException {
        Drawable packageIconDrawableByPkgName = getPackageIconDrawableByPkgName(context, str);
        int i3 = (int) (i * context.getResources().getDisplayMetrics().density);
        int i4 = (int) (i2 * context.getResources().getDisplayMetrics().density);
        Slog.i(TAG, "### getSpecifySizePackageIcon w:" + i3 + " h:" + i4);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i3, i4, Bitmap.Config.ARGB_8888);
        if (packageIconDrawableByPkgName != null) {
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            packageIconDrawableByPkgName.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            packageIconDrawableByPkgName.draw(canvas);
        }
        return bitmapCreateBitmap;
    }
}
