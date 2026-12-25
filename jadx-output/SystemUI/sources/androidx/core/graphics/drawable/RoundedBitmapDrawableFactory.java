package androidx.core.graphics.drawable;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import com.heytap.accessory.constant.AFConstants;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class RoundedBitmapDrawableFactory {
    public static RoundedBitmapDrawable21 create(Resources resources, Bitmap bitmap) {
        RoundedBitmapDrawable21 roundedBitmapDrawable21 = new RoundedBitmapDrawable21();
        roundedBitmapDrawable21.mTargetDensity = 160;
        roundedBitmapDrawable21.mGravity = AFConstants.ACTION_DEVICE_ACCEPTED;
        roundedBitmapDrawable21.mPaint = new Paint(3);
        roundedBitmapDrawable21.mShaderMatrix = new Matrix();
        roundedBitmapDrawable21.mDstRect = new Rect();
        roundedBitmapDrawable21.mDstRectF = new RectF();
        roundedBitmapDrawable21.mApplyGravity = true;
        if (resources != null) {
            roundedBitmapDrawable21.mTargetDensity = resources.getDisplayMetrics().densityDpi;
        }
        roundedBitmapDrawable21.mBitmap = bitmap;
        if (bitmap == null) {
            roundedBitmapDrawable21.mBitmapHeight = -1;
            roundedBitmapDrawable21.mBitmapWidth = -1;
            roundedBitmapDrawable21.mBitmapShader = null;
            return roundedBitmapDrawable21;
        }
        roundedBitmapDrawable21.mBitmapWidth = bitmap.getScaledWidth(roundedBitmapDrawable21.mTargetDensity);
        roundedBitmapDrawable21.mBitmapHeight = bitmap.getScaledHeight(roundedBitmapDrawable21.mTargetDensity);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        roundedBitmapDrawable21.mBitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        return roundedBitmapDrawable21;
    }
}
