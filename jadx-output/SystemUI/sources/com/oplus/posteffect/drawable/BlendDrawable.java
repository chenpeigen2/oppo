package com.oplus.posteffect.drawable;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import com.oplus.posteffect.BlendParam;
import com.oplus.posteffect.ForegroundBlurParam;
import com.oplus.posteffect.agsl.ShaderBlendParam;
import com.oplus.posteffect.drawable.BaseDrawable;
import com.oplus.posteffect.image.ContentImage;
import com.oplus.posteffect.interfaces.IBlendable;
import com.oplus.posteffect.util.Log;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class BlendDrawable extends BaseDrawable implements IBlendable {
    public static final Companion Companion = new Companion();
    public static final String TAG = "BlendDrawable";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public BlendDrawable(Context context, boolean z) {
        super(context, z);
    }

    public static /* synthetic */ void setBitmap$default(BlendDrawable blendDrawable, Bitmap bitmap, BlendParam blendParam, int i, int i2) {
        ForegroundBlurParam foregroundBlurParams = blendDrawable.getForegroundBlurParams();
        if ((i2 & 8) != 0) {
            i = blendDrawable.getDrawingParam().getBaseParam().getRotation();
        }
        blendDrawable.setBitmap(bitmap, blendParam, foregroundBlurParams, i, 0.05f);
    }

    private final boolean setForeColorParams(ForegroundBlurParam foregroundBlurParam) {
        boolean zAreEqual = Intrinsics.areEqual(getForegroundBlurParams(), foregroundBlurParam);
        boolean z = !zAreEqual;
        if (!zAreEqual) {
            setForegroundBlurParams(foregroundBlurParam);
            invalidate();
        }
        return z;
    }

    @Override // com.oplus.posteffect.interfaces.IBlendable
    public BlendParam getBlendParams() {
        BlendParam blendParamCopy$default;
        synchronized (getDataLock()) {
            blendParamCopy$default = BlendParam.copy$default(getDrawingParam().getBlendParam(), 0, 0, 0, 0, 63);
        }
        return blendParamCopy$default;
    }

    @Override // com.oplus.posteffect.drawable.BaseDrawable
    public void onDrawContent(Canvas canvas) {
        BaseDrawable.ImageInfo drawingImageInfo = getDrawingImageInfo();
        ContentImage image = drawingImageInfo != null ? drawingImageInfo.getImage() : null;
        if (image == null || image.isRecycled) {
            drawPlaceholder(canvas, getPaint());
        } else {
            getDrawableShaderPaint().setShader(getEnableShader() ? getDrawableShader().getShaderOrNull() : null);
            if (getDrawableShaderPaint().getShader() != null) {
                drawBlurShader(canvas);
            } else if (getPaintAlpha() != 0) {
                drawBitmapContent(canvas, getPaint(), image.require(), getForegroundBlurParams());
            }
        }
        getPaint().reset();
    }

    public final void setBitmap(final Bitmap bitmap, BlendParam blendParam, ForegroundBlurParam foregroundBlurParam, int i, float f) {
        synchronized (getDataLock()) {
            if (bitmap != null) {
                try {
                    if (!bitmap.isRecycled()) {
                        setBlendParams(blendParam, foregroundBlurParam);
                        ContentImage contentImage = new ContentImage(bitmap, new Function0() { // from class: com.oplus.posteffect.drawable.BlendDrawable$setBitmap$1$image$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                BlendDrawable blendDrawable = this.this$0;
                                Bitmap bitmap2 = bitmap;
                                if (Log.DEBUG) {
                                    Log.d(BlendDrawable.TAG, "[setBitmap] drawable=" + blendDrawable.getDrawableId() + ", BlurImage recycled for bitmap=" + bitmap2);
                                }
                                return Unit.INSTANCE;
                            }
                        });
                        releasePendingBitmap();
                        setPendingImageInfo(new BaseDrawable.ImageInfo(contentImage, i, f, null));
                        if (getEnableHardwareDrawing()) {
                            setContentDirty(true);
                        }
                        invalidate();
                        if (Log.DEBUG) {
                            Log.d(TAG, "[setBitmap] drawable=" + getDrawableId() + " bitmap=[" + bitmap.getWidth() + 'x' + bitmap.getHeight() + "] rotation=" + i + " scale=" + f);
                        }
                        return;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            Log.w(TAG, "[setBitmap] drawable=" + getDrawableId() + ", bitmap is null or recycled, release current bitmap");
            releasePendingBitmap();
            releaseDrawingBitmap();
            releaseDrawableBitmapShader();
            invalidate();
        }
    }

    public void setBlendParams(BlendParam blendParam, ForegroundBlurParam foregroundBlurParam) {
        synchronized (getDataLock()) {
            try {
                boolean foreColorParams = setForeColorParams(foregroundBlurParam);
                if (!Intrinsics.areEqual(getDrawingParam().getBlendParam(), blendParam) || foreColorParams) {
                    if (getEnableShader()) {
                        if (getDrawingParam().getBlendParam().isDiffBlend(blendParam) || foreColorParams) {
                            getDrawableShader().setBgAndFgBlendParams(blendParam, getForegroundBlurParams());
                        }
                        invalidate();
                    }
                    getDrawingParam().getBlendParam().copyFrom(blendParam);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void setShaderBlendParams(ArrayList<ShaderBlendParam> arrayList) {
        synchronized (getDataLock()) {
            try {
                if (getEnableShader()) {
                    getDrawableShader().setMultiBlendParams(arrayList);
                    invalidate();
                } else {
                    Log.w(BaseDrawable.TAG, "[setShaderBlendParams] failed to set shader blend params when enableBlurShader is false. ");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.oplus.posteffect.interfaces.IBlendable
    public void setBlendParams(BlendParam blendParam) {
        setBlendParams(blendParam, null);
    }
}
