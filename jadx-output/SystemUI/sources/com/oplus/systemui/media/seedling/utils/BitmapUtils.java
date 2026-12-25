package com.oplus.systemui.media.seedling.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ImageDecoder;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.Log;
import android.util.Pair;
import com.oplus.systemui.media.seedling.OplusMediaSeedlingController$mediaDataUpdateListener$1$$ExternalSyntheticOutline0;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class BitmapUtils {
    public static final BitmapUtils INSTANCE = new BitmapUtils();
    private static final String TAG = "BitmapUtils";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.media.seedling.utils.BitmapUtils$loadBitmapFromUri$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements ImageDecoder.OnHeaderDecodedListener {
        public /* synthetic */ int $targetHeight;
        public /* synthetic */ int $targetWidth;

        @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
        public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
            int width = imageInfo.getSize().getWidth();
            int height = imageInfo.getSize().getHeight();
            Pair pair = new Pair(Integer.valueOf(width), Integer.valueOf(height));
            Pair pair2 = new Pair(Integer.valueOf(this.$targetWidth), Integer.valueOf(this.$targetHeight));
            float fIntValue = ((Number) pair.first).intValue();
            float fIntValue2 = ((Number) pair.second).intValue();
            float fIntValue3 = ((Number) pair2.first).intValue();
            float fIntValue4 = ((Number) pair2.second).intValue();
            float f = (fIntValue == 0.0f || fIntValue2 == 0.0f || fIntValue3 == 0.0f || fIntValue4 == 0.0f) ? 0.0f : fIntValue / fIntValue2 > fIntValue3 / fIntValue4 ? fIntValue4 / fIntValue2 : fIntValue3 / fIntValue;
            if (f != 0.0f && f < 1.0f) {
                imageDecoder.setTargetSize((int) (width * f), (int) (f * height));
            }
            imageDecoder.setAllocator(1);
        }
    }

    public static final boolean areBitmapsContentEqual(Bitmap bitmap, Bitmap bitmap2) {
        if (bitmap == bitmap2) {
            return true;
        }
        if (bitmap == null || bitmap2 == null || bitmap.isRecycled() || bitmap2.isRecycled() || bitmap.getWidth() != bitmap2.getWidth() || bitmap.getHeight() != bitmap2.getHeight() || bitmap.getConfig() != bitmap2.getConfig()) {
            return false;
        }
        return bitmap.sameAs(bitmap2);
    }

    public static final Bitmap createBitmapFromColor(String str, int i, int i2) {
        Object objM10817constructorimpl;
        if (str == null || StringsKt__StringsKt.isBlank(str)) {
            return null;
        }
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap.eraseColor(Color.parseColor(str));
            objM10817constructorimpl = Result.m10817constructorimpl(bitmapCreateBitmap);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            Log.e(TAG, "createBitmapFromColor onFailure " + thM10818exceptionOrNullimpl.getMessage());
        }
        return (Bitmap) (objM10817constructorimpl instanceof Result.Failure ? null : objM10817constructorimpl);
    }

    public static final Bitmap drawableToBitmap(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        try {
            Bitmap.Config config = drawable.getOpacity() == -1 ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888;
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            Bitmap bitmapCreateBitmap = (intrinsicWidth <= 0 || intrinsicHeight <= 0) ? Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888) : Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, config);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            drawable.draw(canvas);
            return bitmapCreateBitmap;
        } catch (IllegalArgumentException e) {
            OplusMediaSeedlingController$mediaDataUpdateListener$1$$ExternalSyntheticOutline0.m("drawable To Bitmap IllegalArgumentException error:", e.getMessage(), TAG);
            return null;
        } catch (IllegalStateException e2) {
            OplusMediaSeedlingController$mediaDataUpdateListener$1$$ExternalSyntheticOutline0.m("drawable To Bitmap IllegalStateException error: ", e2.getMessage(), TAG);
            return null;
        }
    }

    public static final Bitmap loadBitmapFromUri(Context context, Uri uri, int i, int i2) {
        if (uri.getScheme() == null) {
            return null;
        }
        if (!StringsKt__StringsJVMKt.equals(uri.getScheme(), "content", false) && !StringsKt__StringsJVMKt.equals(uri.getScheme(), "android.resource", false) && !StringsKt__StringsJVMKt.equals(uri.getScheme(), "file", false)) {
            return null;
        }
        ImageDecoder.Source sourceCreateSource = ImageDecoder.createSource(context.getContentResolver(), uri);
        try {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$targetWidth = i;
            anonymousClass1.$targetHeight = i2;
            VarHandle.storeStoreFence();
            return ImageDecoder.decodeBitmap(sourceCreateSource, anonymousClass1);
        } catch (IOException e) {
            OplusNotificationLogger.logMediaSeedling(TAG, "Unable to load bitmap " + e);
            return null;
        } catch (RuntimeException e2) {
            OplusNotificationLogger.logMediaSeedling(TAG, "Unable to load bitmap " + e2);
            return null;
        }
    }

    public static final Bitmap overlayColorAtBottom(Bitmap bitmap, int i) {
        if (bitmap == null) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width <= 0 || height <= 0) {
            return bitmap;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(1);
        paint.setColor(i);
        canvas.drawRect(0.0f, 0.0f, width, height, paint);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        return bitmapCreateBitmap;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002a A[Catch: all -> 0x0015, TryCatch #0 {all -> 0x0015, blocks: (B:5:0x0006, B:7:0x000d, B:17:0x002a, B:19:0x0030, B:21:0x0040, B:12:0x0017, B:14:0x001d, B:16:0x0023), top: B:33:0x0006 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final android.graphics.Bitmap toBitmapSafely(android.graphics.drawable.Icon r4, android.content.Context r5) {
        /*
            java.lang.String r0 = "BitmapUtils"
            r1 = 0
            if (r4 != 0) goto L6
            return r1
        L6:
            int r2 = r4.getType()     // Catch: java.lang.Throwable -> L15
            r3 = 1
            if (r2 == r3) goto L17
            int r2 = r4.getType()     // Catch: java.lang.Throwable -> L15
            r3 = 5
            if (r2 != r3) goto L2a
            goto L17
        L15:
            r4 = move-exception
            goto L45
        L17:
            android.graphics.Bitmap r2 = r4.getBitmap()     // Catch: java.lang.Throwable -> L15
            if (r2 == 0) goto L2a
            boolean r3 = r2.isRecycled()     // Catch: java.lang.Throwable -> L15
            if (r3 != 0) goto L2a
            java.lang.String r4 = "toBitmapSafely TYPE_BITMAP"
            com.oplusos.systemui.notification.logger.OplusNotificationLogger.logMediaSeedling(r0, r4)     // Catch: java.lang.Throwable -> L15
            goto L40
        L2a:
            android.graphics.drawable.Drawable r4 = r4.loadDrawable(r5)     // Catch: java.lang.Throwable -> L15
            if (r4 == 0) goto L3f
            int r5 = r4.getIntrinsicWidth()     // Catch: java.lang.Throwable -> L15
            int r2 = r4.getIntrinsicHeight()     // Catch: java.lang.Throwable -> L15
            r3 = 4
            android.graphics.Bitmap r4 = androidx.core.graphics.drawable.DrawableKt.toBitmap$default(r4, r5, r2, r3)     // Catch: java.lang.Throwable -> L15
            r2 = r4
            goto L40
        L3f:
            r2 = r1
        L40:
            java.lang.Object r4 = kotlin.Result.m10817constructorimpl(r2)     // Catch: java.lang.Throwable -> L15
            goto L4d
        L45:
            java.lang.Object r4 = kotlin.ResultKt.createFailure(r4)
            java.lang.Object r4 = kotlin.Result.m10817constructorimpl(r4)
        L4d:
            java.lang.Throwable r5 = kotlin.Result.m10818exceptionOrNullimpl(r4)
            if (r5 == 0) goto L64
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "icon to bitmap failed, "
            r2.<init>(r3)
            r2.append(r5)
            java.lang.String r5 = r2.toString()
            com.oplusos.systemui.notification.logger.OplusNotificationLogger.logMediaSeedling(r0, r5)
        L64:
            boolean r5 = r4 instanceof kotlin.Result.Failure
            if (r5 == 0) goto L69
            goto L6a
        L69:
            r1 = r4
        L6a:
            android.graphics.Bitmap r1 = (android.graphics.Bitmap) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.media.seedling.utils.BitmapUtils.toBitmapSafely(android.graphics.drawable.Icon, android.content.Context):android.graphics.Bitmap");
    }
}
