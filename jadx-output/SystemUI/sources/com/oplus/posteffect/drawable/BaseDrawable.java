package com.oplus.posteffect.drawable;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.recordissue.IssueRecordingState;
import com.oplus.graphics.OplusPath;
import com.oplus.posteffect.BaseParam;
import com.oplus.posteffect.BlurParam;
import com.oplus.posteffect.ForegroundBlurParam;
import com.oplus.posteffect.agsl.DrawableShader;
import com.oplus.posteffect.config.ConfigurationObserver;
import com.oplus.posteffect.config.ConfigurationObserverImpl;
import com.oplus.posteffect.image.ContentImage;
import com.oplus.posteffect.interfaces.IBase;
import com.oplus.posteffect.params.CornerParams;
import com.oplus.posteffect.params.CornerType;
import com.oplus.posteffect.params.GradientStrokeLineParams;
import com.oplus.posteffect.params.InnerShadowParams;
import com.oplus.posteffect.params.OpticsParams;
import com.oplus.posteffect.path.BaseRoundRectPathProvider;
import com.oplus.posteffect.path.BlurDrawablePathProvider;
import com.oplus.posteffect.path.RoundRectPathProvider;
import com.oplus.posteffect.path.SmoothRoundRectPathProvider;
import com.oplus.posteffect.util.Log;
import com.oplus.posteffect.util.OplusPathAdapterCompatUtils;
import com.oplus.posteffect.util.OsdkUtilsKt;
import com.oplus.posteffect.util.PointUtilKt;
import com.oplus.posteffect.util.TraceUtilsKt;
import com.oplus.wrapper.app.WindowConfiguration;
import com.oplus.wrapper.graphics.RenderNode;
import java.lang.invoke.VarHandle;
import java.lang.reflect.InvocationTargetException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class BaseDrawable extends Drawable implements IBase {
    public static final Companion Companion = new Companion();
    public static final String TAG = "BaseDrawable";
    private final Context appContext;
    private final RectF bitmapDst;
    private final Matrix bitmapMatrix;
    private final ConfigurationObserver configurationChangeObserver;
    public boolean contentDirty;
    private final Rect curPosition;
    private PositionState curPositionState;
    private final Object dataLock;
    private final Lazy disableScaleWhenRotating$delegate;
    public final int drawableId;
    private final Path drawablePath;
    private final DrawableShader drawableShader;
    private final Paint drawableShaderPaint;
    private final Rect drawingBounds;
    private final RectF drawingBoundsF;
    private final Rect drawingCaptureRegion;
    private ImageInfo drawingImageInfo;
    private final RectF drawingLayerBoundsF;
    private BlurParam drawingParam;
    public int drawingPlaceHolderColor;
    public boolean enableHardwareDrawing;
    public boolean enableShader;
    private ForegroundBlurParam foregroundBlurParams;
    public boolean hasReceivedFirstUpdate;
    public long lastDirtyPositionFrame;
    private final Rect lastDrawnPosition = new Rect();
    private final Handler mainHandler;
    public boolean matrixDirty;
    public boolean newSmoothCornerType;
    private final OplusPath oplusPendingDrawablePath;
    private final Lazy oplusPendingDrawablePathAdapter$delegate;
    private final int[] ownerLocationInSurface;
    private final int[] ownerLocationOnScreen;
    private final Paint paint;
    public int paintAlpha;
    private BlurDrawablePathProvider pathProvider;
    public int pathType;
    private final Path pendingDrawablePath;
    private ImageInfo pendingImageInfo;
    public int placeHolderColor;
    public boolean positionDirty;
    public int positionDrawThresholdPx;
    private final RenderNode renderNode;
    public boolean rotatedImage;
    public int rotation;
    public int screenHeight;
    public int screenWidth;
    public float smoothCornerWeight;
    private final Lazy softwareDrawingPaint$delegate;
    public boolean viewAxisRemapEnabled;
    public int viewAxisRemapRotation;
    private final int[] windowOffsetOnScreen;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.posteffect.drawable.BaseDrawable$2, reason: invalid class name */
    public final class AnonymousClass2 implements RenderNode.PositionUpdateListener {
        public /* synthetic */ BaseDrawable this$0;

        public final void positionChanged(long j, int i, int i2, int i3, int i4) {
            Object dataLock = this.this$0.getDataLock();
            BaseDrawable baseDrawable = this.this$0;
            synchronized (dataLock) {
                BaseDrawable.access$updatePosition(baseDrawable, new Rect(i, i2, i3, i4), j);
                int positionDrawThresholdPx = baseDrawable.getPositionDrawThresholdPx();
                boolean z = true;
                if (positionDrawThresholdPx > 0 && !baseDrawable.lastDrawnPosition.isEmpty()) {
                    int iAbs = Math.abs(i - baseDrawable.lastDrawnPosition.left);
                    int iAbs2 = Math.abs(i2 - baseDrawable.lastDrawnPosition.top);
                    if (iAbs < positionDrawThresholdPx && iAbs2 < positionDrawThresholdPx) {
                        z = false;
                    }
                    if (!z && !baseDrawable.getContentDirty()) {
                        return;
                    }
                }
                BaseDrawable.access$drawContent(baseDrawable);
                if (z) {
                    baseDrawable.lastDrawnPosition.set(i, i2, i3, i4);
                }
            }
        }

        public final void positionLost(long j) {
            BaseDrawable baseDrawable = this.this$0;
            if (Log.DEBUG) {
                Log.d(BaseDrawable.TAG, "[positionLost] " + baseDrawable.getDrawableId());
            }
            Object dataLock = this.this$0.getDataLock();
            BaseDrawable baseDrawable2 = this.this$0;
            synchronized (dataLock) {
                BaseDrawable.access$updatePosition(baseDrawable2, BaseDrawableKt.getLOST_POSITION_RECT(), j);
                BaseDrawable.access$drawContent(baseDrawable2);
                baseDrawable2.lastDrawnPosition.setEmpty();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class ImageInfo {
        private final Rect captureRegion;
        private final ContentImage image;
        public final int rotation;
        public final float scale;

        public ImageInfo(ContentImage contentImage, int i, float f, Rect rect) {
            this.image = contentImage;
            this.rotation = i;
            this.scale = f;
            this.captureRegion = rect != null ? new Rect(rect) : new Rect();
        }

        public final Rect getCaptureRegion() {
            return this.captureRegion;
        }

        public final ContentImage getImage() {
            return this.image;
        }

        public final int getRotation() {
            return this.rotation;
        }

        public final float getScale() {
            return this.scale;
        }

        public final boolean isBitmapChanged(ImageInfo imageInfo) {
            return imageInfo == null || this.image != imageInfo.image;
        }

        public final boolean isPropChanged(ImageInfo imageInfo) {
            return (imageInfo != null && this.rotation == imageInfo.rotation && this.scale == imageInfo.scale && Intrinsics.areEqual(this.captureRegion, imageInfo.captureRegion) && this.image.getWidth() == imageInfo.image.getWidth() && this.image.getHeight() == imageInfo.image.getHeight()) ? false : true;
        }

        public final boolean isRelease() {
            return this.image.isRecycled;
        }

        public final void release() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
            this.image.recycle();
        }
    }

    public BaseDrawable(Context context, boolean z) {
        this.enableShader = z;
        Context applicationContext = context.getApplicationContext();
        this.appContext = applicationContext;
        this.curPosition = new Rect();
        this.curPositionState = PositionState.LOST;
        Paint paint = new Paint(1);
        this.paint = paint;
        int iHashCode = hashCode();
        this.drawableId = iHashCode;
        this.mainHandler = new Handler(Looper.getMainLooper());
        android.graphics.RenderNode renderNode = new android.graphics.RenderNode(BaseDrawableKt.NAME_RENDER_NODE);
        this.renderNode = renderNode;
        this.drawablePath = new Path();
        Path path = new Path();
        this.pendingDrawablePath = path;
        this.oplusPendingDrawablePath = new OplusPath(path);
        this.oplusPendingDrawablePathAdapter$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.posteffect.drawable.BaseDrawable$oplusPendingDrawablePathAdapter$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return OplusPathAdapterCompatUtils.INSTANCE.create(this.this$0.pendingDrawablePath);
            }
        });
        this.bitmapMatrix = new Matrix();
        this.bitmapDst = new RectF();
        this.drawingCaptureRegion = new Rect();
        this.drawingBounds = new Rect();
        this.drawingBoundsF = new RectF();
        this.drawingLayerBoundsF = new RectF();
        this.windowOffsetOnScreen = new int[2];
        this.ownerLocationOnScreen = new int[2];
        this.ownerLocationInSurface = new int[2];
        this.softwareDrawingPaint$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0() { // from class: com.oplus.posteffect.drawable.BaseDrawable$softwareDrawingPaint$2
            @Override // kotlin.jvm.functions.Function0
            public final Paint invoke() {
                Paint paint2 = new Paint();
                paint2.setAntiAlias(true);
                paint2.setStyle(Paint.Style.FILL);
                return paint2;
            }
        });
        this.dataLock = new Object();
        this.disableScaleWhenRotating$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.posteffect.drawable.BaseDrawable$disableScaleWhenRotating$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(!"com.android.launcher".equals(this.this$0.getAppContext().getPackageName()));
            }
        });
        this.configurationChangeObserver = new ConfigurationObserverImpl(applicationContext, new BaseDrawable$configurationChangeObserver$1(1, this, BaseDrawable.class, "onConfigurationChanged", "onConfigurationChanged(Landroid/content/res/Configuration;)V", 0));
        this.pathType = 1;
        this.smoothCornerWeight = 1.0f;
        this.drawingParam = new BlurParam(0, 63);
        this.paintAlpha = 255;
        this.rotation = -1;
        this.enableHardwareDrawing = true;
        this.drawableShader = new DrawableShader(iHashCode);
        this.drawableShaderPaint = new Paint(1);
        WindowConfiguration winConfig = getWinConfig();
        if (winConfig != null) {
            this.rotation = winConfig.getRotation();
            Rect maxBounds = winConfig.getMaxBounds();
            if (maxBounds != null) {
                this.screenWidth = maxBounds.width();
                this.screenHeight = maxBounds.height();
            }
        }
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        OsdkUtilsKt.addPositionUpdateListenerByOSDK(renderNode, anonymousClass2);
        paint.setAntiAlias(true);
        if (Log.DEBUG) {
            StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(iHashCode, "[init] ", " rotation=");
            sbM.append(this.rotation);
            sbM.append(" screenSize=[");
            sbM.append(this.screenWidth);
            sbM.append(", ");
            sbM.append(this.screenHeight);
            sbM.append("] positionDrawThresholdPx=");
            sbM.append(this.positionDrawThresholdPx);
            Log.d(TAG, sbM.toString());
        }
    }

    public static final void access$drawContent(BaseDrawable baseDrawable) {
        if (baseDrawable.preDrawContent() && baseDrawable.contentDirty) {
            baseDrawable.contentDirty = false;
            baseDrawable.onDrawContent(baseDrawable.renderNode.beginRecording());
            baseDrawable.renderNode.endRecording();
        }
    }

    public static final void access$onConfigurationChanged(BaseDrawable baseDrawable, Configuration configuration) {
        boolean z;
        synchronized (baseDrawable.dataLock) {
            try {
                WindowConfiguration windowConfiguration = new com.oplus.wrapper.content.res.Configuration(configuration).getWindowConfiguration();
                if (windowConfiguration != null) {
                    baseDrawable.updateWindowConfiguration(windowConfiguration);
                }
                z = baseDrawable.positionDirty;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            baseDrawable.invalidate();
        }
    }

    public static final void access$updatePosition(final BaseDrawable baseDrawable, Rect rect, long j) {
        boolean zAreEqual = Intrinsics.areEqual(rect, baseDrawable.curPosition);
        boolean z = rect == BaseDrawableKt.getLOST_POSITION_RECT() || rect.width() == 0 || rect.height() == 0;
        if (!zAreEqual || baseDrawable.positionDirty) {
            baseDrawable.positionDirty = false;
            if (j == baseDrawable.lastDirtyPositionFrame && !z) {
                Log.w(TAG, "[updatePosition] multiple changes in frame " + j + ", maybe attached to multiple views!");
            }
            if (!zAreEqual) {
                baseDrawable.curPosition.set(rect);
            }
            Rect rect2 = baseDrawable.curPosition;
            boolean z2 = rect2.right < 0 || rect2.bottom < 0 || rect2.left > baseDrawable.screenWidth || rect2.top > baseDrawable.screenHeight;
            boolean zEquals = rect2.equals(BaseDrawableKt.getLOST_POSITION_RECT());
            PositionState positionState = PositionState.LOST;
            PositionState positionState2 = (zEquals || baseDrawable.curPosition.width() == 0 || baseDrawable.curPosition.height() == 0) ? positionState : z2 ? PositionState.OUT_SCREEN : PositionState.IN_SCREEN;
            final PositionState positionState3 = baseDrawable.curPositionState;
            final boolean z3 = positionState2 != positionState3;
            baseDrawable.curPositionState = positionState2;
            final String str = baseDrawable.drawableId + IssueRecordingState.TAG_TITLE_DELIMITER + baseDrawable.curPosition + " positionState=" + positionState2;
            TraceUtilsKt.addDebugTrace(8L, str, new Function0() { // from class: com.oplus.posteffect.drawable.BaseDrawable$updatePositionState$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    if (z3) {
                        String str2 = str;
                        if (Log.DEBUG) {
                            Log.d(BaseDrawable.TAG, "[updatePositionState] " + str2);
                        }
                        BaseDrawable baseDrawable2 = baseDrawable;
                        baseDrawable2.onPositionStateChanged(positionState3, baseDrawable2.getCurPositionState());
                    }
                    return Unit.INSTANCE;
                }
            });
            if (baseDrawable.curPositionState != positionState) {
                baseDrawable.lastDirtyPositionFrame = j;
                baseDrawable.matrixDirty = true;
                if (z3) {
                    baseDrawable.contentDirty = true;
                }
            }
        }
        baseDrawable.configurationChangeObserver.setEnable(!z);
    }

    private final boolean getDisableScaleWhenRotating() {
        return ((Boolean) this.disableScaleWhenRotating$delegate.getValue()).booleanValue();
    }

    private final Object getOplusPendingDrawablePathAdapter() {
        return this.oplusPendingDrawablePathAdapter$delegate.getValue();
    }

    private final Paint getSoftwareDrawingPaint() {
        return (Paint) this.softwareDrawingPaint$delegate.getValue();
    }

    private final WindowConfiguration getWinConfig() {
        return new com.oplus.wrapper.content.res.Configuration(this.appContext.getResources().getConfiguration()).getWindowConfiguration();
    }

    public final void clearContent() {
        if (this.renderNode.hasDisplayList()) {
            this.renderNode.discardDisplayList();
        }
    }

    public final void doRotation(Matrix matrix, int i, float f, float f2) {
        matrix.postRotate(i * 90.0f);
        if (i == 1) {
            matrix.postTranslate(f2, 0.0f);
        } else if (i == 2) {
            matrix.postTranslate(f, f2);
        } else {
            if (i != 3) {
                return;
            }
            matrix.postTranslate(0.0f, f);
        }
    }

    public final void doScalingForRotation(Matrix matrix, int i, int i2, int i3, PointF pointF) {
        float f;
        float f2;
        if (i2 != i3) {
            if (i == 1 || i == 3) {
                float f3 = 0.0f;
                float f4 = 1.0f;
                if (i2 > i3) {
                    float f5 = i2 / i3;
                    f2 = (i3 - i2) / 2.0f;
                    f4 = f5;
                    f = 1.0f;
                } else {
                    f = i3 / i2;
                    f3 = (i2 - i3) / 2.0f;
                    f2 = 0.0f;
                }
                matrix.postScale(f4, f);
                PointUtilKt.scale(pointF, f4, f);
                matrix.postTranslate(f3, f2);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        View windowOwnerView = getWindowOwnerView();
        Unit unit = null;
        if (windowOwnerView != null) {
            if (!windowOwnerView.isAttachedToWindow()) {
                windowOwnerView = null;
            }
            if (windowOwnerView != null) {
                Looper looperMyLooper = Looper.myLooper();
                Handler handler = windowOwnerView.getHandler();
                if (looperMyLooper == (handler != null ? handler.getLooper() : null)) {
                    View rootView = windowOwnerView.getRootView();
                    rootView.getLocationOnScreen(this.ownerLocationOnScreen);
                    rootView.getLocationInSurface(this.ownerLocationInSurface);
                    int[] iArr = this.ownerLocationOnScreen;
                    boolean z = false;
                    int i = iArr[0];
                    int[] iArr2 = this.ownerLocationInSurface;
                    int i2 = i - iArr2[0];
                    int i3 = iArr[1] - iArr2[1];
                    synchronized (this.dataLock) {
                        try {
                            int[] iArr3 = this.windowOffsetOnScreen;
                            if (iArr3[0] != i2 || iArr3[1] != i3) {
                                iArr3[0] = i2;
                                iArr3[1] = i3;
                                this.matrixDirty = true;
                                this.contentDirty = true;
                                z = true;
                            }
                        } finally {
                        }
                    }
                    if (z && Log.DEBUG) {
                        StringBuilder sb = new StringBuilder("[windowOffset] drawable=");
                        RectList$$ExternalSyntheticOutline0.m(this.drawableId, i2, " offset=[", ", ", sb);
                        sb.append(i3);
                        sb.append(']');
                        Log.d(TAG, sb.toString());
                    }
                }
            }
        }
        synchronized (this.dataLock) {
            try {
                boolean zIsHardwareAccelerated = canvas.isHardwareAccelerated();
                if (this.enableHardwareDrawing != zIsHardwareAccelerated) {
                    this.enableHardwareDrawing = zIsHardwareAccelerated;
                    Log.w(TAG, "[draw] drawable=" + this.drawableId + ", enableHardwareDrawing change to be " + this.enableHardwareDrawing);
                }
                if (this.enableHardwareDrawing) {
                    canvas.drawRenderNode(this.renderNode);
                    WindowConfiguration winConfig = getWinConfig();
                    if (winConfig != null) {
                        updateWindowConfiguration(winConfig);
                        unit = Unit.INSTANCE;
                    }
                    if (unit == null) {
                        Log.e(TAG, "[draw] " + this.drawableId + " fail to get window configuration");
                    }
                    this.contentDirty = true;
                } else {
                    getSoftwareDrawingPaint().setColor(this.drawingPlaceHolderColor);
                    canvas.save();
                    canvas.translate(getBounds().left, getBounds().top);
                    canvas.drawPath(this.drawablePath, getSoftwareDrawingPaint());
                    canvas.restore();
                }
            } finally {
            }
        }
    }

    public final void drawBitmapContent(Canvas canvas, Paint paint, Bitmap bitmap, ForegroundBlurParam foregroundBlurParam) {
        int iSaveLayer;
        if (this.pathType != 1) {
            iSaveLayer = canvas.saveLayer(this.drawingLayerBoundsF, null);
            paint.setColor(-16777216);
            canvas.drawPath(this.drawablePath, paint);
            paint.setBlendMode(BlendMode.SRC_IN);
        } else {
            iSaveLayer = -1;
        }
        paint.setAlpha(this.paintAlpha);
        canvas.drawBitmap(bitmap, this.bitmapMatrix, paint);
        paint.setBlendMode(null);
        if (foregroundBlurParam != null) {
            this.paint.setColor(foregroundBlurParam.getBlendColorA());
            this.paint.setBlendMode(foregroundBlurParam.getBlendModeA());
            canvas.drawPath(this.drawablePath, this.paint);
            this.paint.setColor(foregroundBlurParam.getBlendColorB());
            this.paint.setBlendMode(foregroundBlurParam.getBlendModeB());
            canvas.drawPath(this.drawablePath, this.paint);
            this.paint.setBlendMode(null);
        }
        if (iSaveLayer != -1) {
            canvas.restoreToCount(iSaveLayer);
        }
    }

    public final void drawBlurShader(Canvas canvas) {
        this.drawableShaderPaint.setAlpha(this.paintAlpha);
        canvas.drawPath(this.drawablePath, this.drawableShaderPaint);
    }

    public final void drawPlaceholder(Canvas canvas, Paint paint) {
        int i = this.drawingPlaceHolderColor;
        if (i == 0) {
            return;
        }
        paint.setColor(i);
        canvas.drawPath(this.drawablePath, paint);
    }

    public final Context getAppContext() {
        return this.appContext;
    }

    @Override // com.oplus.posteffect.interfaces.IBase
    public BaseParam getBaseParams() {
        BaseParam baseParamCopy;
        synchronized (this.dataLock) {
            BaseParam baseParam = this.drawingParam.getBaseParam();
            baseParamCopy = baseParam.copy(baseParam.zoomScale, baseParam.wrappingType, baseParam.rotation);
        }
        return baseParamCopy;
    }

    public final RectF getBitmapDst() {
        return this.bitmapDst;
    }

    public final Matrix getBitmapMatrix() {
        return this.bitmapMatrix;
    }

    public final boolean getContentDirty() {
        return this.contentDirty;
    }

    public final Rect getCurPosition() {
        return this.curPosition;
    }

    public final PositionState getCurPositionState() {
        return this.curPositionState;
    }

    public final Object getDataLock() {
        return this.dataLock;
    }

    public final int getDrawableId() {
        return this.drawableId;
    }

    public final DrawableShader getDrawableShader() {
        return this.drawableShader;
    }

    public final Paint getDrawableShaderPaint() {
        return this.drawableShaderPaint;
    }

    public final Rect getDrawingBounds() {
        return this.drawingBounds;
    }

    public final RectF getDrawingBoundsF() {
        return this.drawingBoundsF;
    }

    public final ImageInfo getDrawingImageInfo() {
        return this.drawingImageInfo;
    }

    public final RectF getDrawingLayerBoundsF() {
        return this.drawingLayerBoundsF;
    }

    public final BlurParam getDrawingParam() {
        return this.drawingParam;
    }

    public final int getDrawingRotation(ImageInfo imageInfo) {
        int i = this.rotation;
        boolean z = true;
        boolean z2 = i == 1 || i == 3;
        int i2 = imageInfo.rotation;
        if (i2 != 1 && i2 != 3) {
            z = false;
        }
        if (z2 == z) {
            return 0;
        }
        return ((imageInfo.getRotation() - this.rotation) + 4) % 4;
    }

    public final boolean getEnableHardwareDrawing() {
        return this.enableHardwareDrawing;
    }

    public final boolean getEnableShader() {
        return this.enableShader;
    }

    public final ForegroundBlurParam getForegroundBlurParams() {
        return this.foregroundBlurParams;
    }

    public final Handler getMainHandler() {
        return this.mainHandler;
    }

    public final boolean getMatrixDirty() {
        return this.matrixDirty;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public final Paint getPaint() {
        return this.paint;
    }

    public final int getPaintAlpha() {
        return this.paintAlpha;
    }

    public final int getPathType() {
        return this.pathType;
    }

    public final ImageInfo getPendingImageInfo() {
        return this.pendingImageInfo;
    }

    public final int getPlaceHolderColor() {
        return this.placeHolderColor;
    }

    public final boolean getPositionDirty() {
        return this.positionDirty;
    }

    public final int getPositionDrawThresholdPx() {
        return this.positionDrawThresholdPx;
    }

    public final int getScreenHeight() {
        return this.screenHeight;
    }

    public final int getScreenWidth() {
        return this.screenWidth;
    }

    public final float getSmoothCornerWeight() {
        return this.smoothCornerWeight;
    }

    public final int getViewAxisRemapRotation() {
        int i;
        synchronized (this.dataLock) {
            i = this.viewAxisRemapRotation;
        }
        return i;
    }

    public View getWindowOwnerView() {
        Drawable.Callback callback = getCallback();
        if (callback instanceof View) {
            return (View) callback;
        }
        return null;
    }

    public final void invalidate() {
        if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            invalidateSelf();
        } else {
            this.contentDirty = true;
        }
    }

    public void onDrawContent(Canvas canvas) {
    }

    public void onPositionStateChanged(PositionState positionState, PositionState positionState2) {
    }

    public boolean preDrawContent() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        float f;
        float f2;
        if (this.curPositionState == PositionState.OUT_SCREEN && !this.contentDirty) {
            return false;
        }
        ImageInfo imageInfo = this.pendingImageInfo;
        if (imageInfo != null) {
            BitmapShader bitmapShaderRequireShader = null;
            this.pendingImageInfo = null;
            if (imageInfo.isBitmapChanged(this.drawingImageInfo) && !imageInfo.isRelease()) {
                boolean zIsPropChanged = imageInfo.isPropChanged(this.drawingImageInfo);
                ImageInfo imageInfo2 = this.drawingImageInfo;
                if (imageInfo2 != null) {
                    imageInfo.getRotation();
                    imageInfo2.getRotation();
                }
                releaseDrawingBitmap();
                this.drawingImageInfo = imageInfo;
                DrawableShader drawableShader = this.drawableShader;
                if (this.enableShader) {
                    boolean z = !drawableShader.isValid;
                    ContentImage image = imageInfo.getImage();
                    if (image != null) {
                        bitmapShaderRequireShader = image.requireShader(this.drawingParam.getBaseParam().getWrappingType().toShaderTileMode(), z);
                    }
                }
                drawableShader.setBitmapShader(bitmapShaderRequireShader);
                if (zIsPropChanged) {
                    this.matrixDirty = true;
                }
                ImageInfo imageInfo3 = this.drawingImageInfo;
                if (imageInfo3 != null) {
                    int rotation = imageInfo3.getRotation();
                    boolean z2 = rotation != this.rotation;
                    if (z2 != this.rotatedImage) {
                        if (Log.DEBUG) {
                            StringBuilder sb = new StringBuilder("[updateIsImageRotated] ");
                            KeyguardLogger$$ExternalSyntheticOutline0.m(" -> ", " imageRotation=", sb, this.rotatedImage, z2);
                            sb.append(rotation);
                            Log.d(TAG, sb.toString());
                        }
                        this.rotatedImage = z2;
                    }
                }
                if (!this.hasReceivedFirstUpdate) {
                    this.hasReceivedFirstUpdate = true;
                    updatePath(false);
                    if (Log.DEBUG) {
                        Log.d(TAG, "[onUpdateDrawingBitmapContent] hasReceivedFirstUpdate = true");
                    }
                }
            }
        }
        if (this.matrixDirty) {
            this.matrixDirty = false;
            ImageInfo imageInfo4 = this.drawingImageInfo;
            if (imageInfo4 != null) {
                float width = imageInfo4.getImage().getWidth();
                float height = imageInfo4.getImage().getHeight();
                PointF pointF = new PointF(1.0f, 1.0f);
                Matrix matrix = this.bitmapMatrix;
                matrix.reset();
                int drawingRotation = getDrawingRotation(imageInfo4);
                Rect captureRegion = imageInfo4.getCaptureRegion();
                if (captureRegion.isEmpty() || drawingRotation == 0 || this.viewAxisRemapEnabled) {
                    f = 1.0f;
                    this.drawingCaptureRegion.set(captureRegion);
                } else {
                    int i = drawingRotation % 2;
                    int i2 = i == 0 ? this.screenWidth : this.screenHeight;
                    int i3 = i == 0 ? this.screenHeight : this.screenWidth;
                    Rect rect = this.drawingCaptureRegion;
                    if (drawingRotation == 1) {
                        f = 1.0f;
                        rect.set(i3 - captureRegion.bottom, captureRegion.left, i3 - captureRegion.top, captureRegion.right);
                    } else if (drawingRotation != 2) {
                        if (drawingRotation != 3) {
                            rect.set(captureRegion);
                        } else {
                            rect.set(captureRegion.top, i2 - captureRegion.right, captureRegion.bottom, i2 - captureRegion.left);
                        }
                        f = 1.0f;
                    } else {
                        f = 1.0f;
                        rect.set(i2 - captureRegion.right, i3 - captureRegion.bottom, i2 - captureRegion.left, i3 - captureRegion.top);
                    }
                }
                boolean z3 = getDisableScaleWhenRotating() || this.rotatedImage;
                if (!this.viewAxisRemapEnabled && drawingRotation != 0 && z3) {
                    doRotation(this.bitmapMatrix, drawingRotation, width, height);
                }
                if (imageInfo4.getScale() != f) {
                    int iMax = Math.max(this.screenWidth, this.screenHeight);
                    float fMax = Math.max(width, height);
                    if ((this.drawingCaptureRegion.isEmpty() || imageInfo4.getScale() <= 0.0f) && iMax > 0 && fMax > 0.0f) {
                        f2 = iMax / fMax;
                        matrix.postScale(f2, f2);
                        PointUtilKt.scale(pointF, f2, f2);
                    } else {
                        float scale = imageInfo4.getScale();
                        f2 = f / scale;
                        matrix.postScale(f2, f2);
                        PointUtilKt.scale(pointF, f2, f2);
                    }
                }
                CaptureRegionMatrixKt.postTranslateCaptureOrigin(matrix, this.drawingCaptureRegion);
                if (!this.viewAxisRemapEnabled && drawingRotation != 0 && !z3) {
                    doScalingForRotation(this.bitmapMatrix, drawingRotation, this.screenWidth, this.screenHeight, pointF);
                }
                if (this.enableShader) {
                    matrix.postScale(this.drawingParam.getBaseParam().getZoomScale(), this.drawingParam.getBaseParam().getZoomScale(), this.screenWidth / 2.0f, this.screenHeight / 2.0f);
                    PointUtilKt.scale(pointF, this.drawingParam.getBaseParam().getZoomScale(), this.drawingParam.getBaseParam().getZoomScale());
                }
                Rect rect2 = this.curPosition;
                int[] iArr = this.windowOffsetOnScreen;
                CaptureRegionMatrixKt.postTranslateToDrawable(matrix, rect2, iArr[0], iArr[1]);
                if (!this.viewAxisRemapEnabled && (this.drawingBounds.width() != this.curPosition.width() || this.drawingBounds.height() != this.curPosition.height())) {
                    float fWidth = this.drawingBounds.width() / this.curPosition.width();
                    float fHeight = this.drawingBounds.height() / this.curPosition.height();
                    matrix.postScale(fWidth, fHeight);
                    PointUtilKt.scale(pointF, fWidth, fHeight);
                }
                if (this.enableShader) {
                    DrawableShader drawableShader2 = this.drawableShader;
                    if (this.viewAxisRemapEnabled) {
                        int i4 = this.viewAxisRemapRotation;
                        drawableShader2.viewAxisRemapEnabled = true;
                        drawableShader2.viewAxisRemapRotation = i4;
                        drawableShader2.drawingBitmapNeedRotate = z3;
                        drawableShader2.imageWidth = width;
                        drawableShader2.imageHeight = height;
                    } else {
                        drawableShader2.viewAxisRemapEnabled = false;
                        drawableShader2.viewAxisRemapRotation = 0;
                        drawableShader2.drawingBitmapNeedRotate = z3;
                        drawableShader2.imageWidth = width;
                        drawableShader2.imageHeight = height;
                    }
                    drawableShader2.setSize(getBounds().width(), getBounds().height());
                    drawableShader2.setMatrix(this.bitmapMatrix, pointF);
                }
                this.bitmapDst.set(0.0f, 0.0f, width, height);
                this.bitmapMatrix.mapRect(this.bitmapDst);
                this.drawingLayerBoundsF.set(Math.max(this.bitmapDst.left, this.drawingBoundsF.left), Math.max(this.bitmapDst.top, this.drawingBoundsF.top), Math.min(this.bitmapDst.right, this.drawingBoundsF.right), Math.min(this.bitmapDst.bottom, this.drawingBoundsF.bottom));
                this.contentDirty = true;
                return true;
            }
        }
        return true;
    }

    public final void releaseDrawableBitmapShader() {
        this.drawableShaderPaint.setShader(null);
        this.drawableShader.setBitmapShader(null);
    }

    public final void releaseDrawingBitmap() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        ImageInfo imageInfo = this.drawingImageInfo;
        if (imageInfo != null) {
            imageInfo.release();
            this.drawableShader.setValid(false);
        }
        this.drawingImageInfo = null;
    }

    public final void releasePendingBitmap() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        ImageInfo imageInfo = this.pendingImageInfo;
        if (imageInfo != null) {
            imageInfo.release();
            this.pendingImageInfo = null;
        }
    }

    public final void resetBlurUpdateFlagForPath() {
        synchronized (this.dataLock) {
            if (this.hasReceivedFirstUpdate) {
                this.hasReceivedFirstUpdate = false;
                updatePath(false);
                if (Log.DEBUG) {
                    Log.d(TAG, "[resetBlurUpdateFlagForPath] hasReceivedFirstUpdate = false");
                }
            }
        }
    }

    public final void resetDrawablePath() {
        if (this.pathProvider != null) {
            this.pathProvider = null;
            updatePath(false);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        synchronized (this.dataLock) {
            if (i != this.paintAlpha) {
                this.paintAlpha = i;
                updatePlaceHolderColor();
                invalidate();
            }
        }
    }

    @Override // com.oplus.posteffect.interfaces.IBase
    public void setBaseParams(BaseParam baseParam) {
        synchronized (this.dataLock) {
            try {
                if (!Intrinsics.areEqual(this.drawingParam.getBaseParam(), baseParam) && this.enableShader) {
                    if (this.drawingParam.getBaseParam().getZoomScale() != baseParam.getZoomScale()) {
                        this.matrixDirty = true;
                    }
                    invalidate();
                }
                this.drawingParam.getBaseParam().copyFrom(baseParam);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int i, int i2, int i3, int i4) {
        boolean z = (getBounds().width() == i3 - i && getBounds().height() == i4 - i2) ? false : true;
        super.setBounds(i, i2, i3, i4);
        this.renderNode.setPosition(i, i2, i3, i4);
        if (z) {
            updatePath(true);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        throw new IllegalArgumentException("not implemented");
    }

    public final void setContentDirty(boolean z) {
        this.contentDirty = z;
    }

    public boolean setCornerParams(CornerParams cornerParams) {
        synchronized (this.dataLock) {
            if (!this.enableHardwareDrawing) {
                Log.w(TAG, "[setCornerParams] " + this.drawableId + " failed to set gradient stroke cause by software drawing.");
                return false;
            }
            if (!this.drawableShader.setCorner(cornerParams)) {
                return false;
            }
            if (Log.DEBUG) {
                Log.d(TAG, "[setCornerParams] " + this.drawableId + ' ' + cornerParams);
            }
            this.matrixDirty = true;
            updatePath(false);
            invalidate();
            return true;
        }
    }

    public final void setCornerRadius(float f) {
        BaseRoundRectPathProvider.Companion.getClass();
        if (f <= 0.0f && f <= 0.0f) {
            resetDrawablePath();
            return;
        }
        BlurDrawablePathProvider blurDrawablePathProvider = this.pathProvider;
        if (blurDrawablePathProvider instanceof RoundRectPathProvider) {
            ((RoundRectPathProvider) blurDrawablePathProvider).setRadius(this, f, f);
        } else {
            setPathProvider(new RoundRectPathProvider(f, f));
        }
        BaseRoundRectPathProvider baseRoundRectPathProvider = blurDrawablePathProvider instanceof BaseRoundRectPathProvider ? (BaseRoundRectPathProvider) blurDrawablePathProvider : null;
        if (baseRoundRectPathProvider != null) {
            setCornerParams(new CornerParams(CornerType.FULL, baseRoundRectPathProvider.getMaxRadius(), baseRoundRectPathProvider.getWeight()));
        }
    }

    public final void setCurPositionState(PositionState positionState) {
        this.curPositionState = positionState;
    }

    public final void setDrawingImageInfo(ImageInfo imageInfo) {
        this.drawingImageInfo = imageInfo;
    }

    public final void setDrawingParam(BlurParam blurParam) {
        this.drawingParam = blurParam;
    }

    public final void setEnableBlurShader(boolean z) {
        synchronized (this.dataLock) {
            try {
                if (z != this.enableShader) {
                    this.enableShader = z;
                    if (z) {
                        this.drawableShader.setBgAndFgBlendParams(this.drawingParam.getBlendParam(), this.foregroundBlurParams);
                    }
                    this.matrixDirty = true;
                    invalidate();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void setEnableHardwareDrawing(boolean z) {
        this.enableHardwareDrawing = z;
    }

    public final void setEnableShader(boolean z) {
        this.enableShader = z;
    }

    public final void setForegroundBlurParams(ForegroundBlurParam foregroundBlurParam) {
        this.foregroundBlurParams = foregroundBlurParam;
    }

    public final boolean setGradientStrokeLineParams(GradientStrokeLineParams gradientStrokeLineParams) {
        synchronized (this.dataLock) {
            if (!this.enableHardwareDrawing) {
                Log.w(TAG, "[setGradientStrokeLineParams] failed to set gradient stroke cause by software drawing.");
                return false;
            }
            if (!this.drawableShader.setGradientStrokeParams(gradientStrokeLineParams)) {
                return false;
            }
            if (Log.DEBUG) {
                Log.d(TAG, "[setGradientStrokeLineParams] " + this.drawableId + ' ' + gradientStrokeLineParams);
            }
            this.matrixDirty = true;
            updatePath(false);
            invalidate();
            return true;
        }
    }

    public final boolean setInnerShadowParams(InnerShadowParams innerShadowParams) {
        synchronized (this.dataLock) {
            if (!this.enableHardwareDrawing) {
                Log.w(TAG, "[setInnerShadowParams] " + this.drawableId + " failed to set inner shadow cause by software drawing.");
                return false;
            }
            if (!this.drawableShader.setInnerShadowParams(innerShadowParams)) {
                return false;
            }
            if (Log.DEBUG) {
                Log.d(TAG, "[setInnerShadowParams] " + this.drawableId + ' ' + innerShadowParams);
            }
            this.matrixDirty = true;
            updatePath(false);
            invalidate();
            return true;
        }
    }

    public final void setMatrixDirty(boolean z) {
        this.matrixDirty = z;
    }

    public final boolean setOpticsParams(OpticsParams opticsParams) {
        synchronized (this.dataLock) {
            if (!this.enableHardwareDrawing) {
                Log.w(TAG, "[setOpticsParams] " + this.drawableId + " failed to set optics cause by software drawing.");
                return false;
            }
            if (!this.drawableShader.setOpticsParams(opticsParams)) {
                return false;
            }
            if (Log.DEBUG) {
                Log.d(TAG, "[setOpticsParams] " + this.drawableId + ' ' + opticsParams);
            }
            this.matrixDirty = true;
            updatePath(false);
            invalidate();
            return true;
        }
    }

    public final void setPaintAlpha(int i) {
        this.paintAlpha = i;
    }

    public final void setPathProvider(BlurDrawablePathProvider blurDrawablePathProvider) {
        if (blurDrawablePathProvider == null) {
            resetDrawablePath();
        } else if (blurDrawablePathProvider != this.pathProvider) {
            this.pathProvider = blurDrawablePathProvider;
            updatePath(false);
        }
    }

    public final void setPathType(int i) {
        this.pathType = i;
    }

    public final void setPendingImageInfo(ImageInfo imageInfo) {
        this.pendingImageInfo = imageInfo;
    }

    public final void setPlaceHolderColor(int i) {
        if (i != this.placeHolderColor) {
            this.placeHolderColor = i;
            synchronized (this.dataLock) {
                updatePlaceHolderColor();
                invalidate();
            }
        }
    }

    public final void setPositionDirty(boolean z) {
        this.positionDirty = z;
    }

    public final void setPositionDrawThresholdPx(int i) {
        if (i != this.positionDrawThresholdPx) {
            this.positionDrawThresholdPx = i;
            if (Log.DEBUG) {
                Log.d(TAG, "[positionDrawThresholdPx] drawable=" + this.drawableId + " threshold=" + i);
            }
        }
    }

    public final void setScreenHeight(int i) {
        this.screenHeight = i;
    }

    public final void setScreenWidth(int i) {
        this.screenWidth = i;
    }

    public final void setSmoothCorner(float f, float f2, float f3, boolean z) {
        this.newSmoothCornerType = z;
        BaseRoundRectPathProvider.Companion.getClass();
        if (f <= 0.0f && f2 <= 0.0f) {
            resetDrawablePath();
            return;
        }
        BlurDrawablePathProvider blurDrawablePathProvider = this.pathProvider;
        if (blurDrawablePathProvider instanceof SmoothRoundRectPathProvider) {
            ((SmoothRoundRectPathProvider) blurDrawablePathProvider).setRadius(this, f, f2, f3);
        } else {
            setPathProvider(new SmoothRoundRectPathProvider(f, f2, f3));
        }
        BaseRoundRectPathProvider baseRoundRectPathProvider = blurDrawablePathProvider instanceof BaseRoundRectPathProvider ? (BaseRoundRectPathProvider) blurDrawablePathProvider : null;
        if (baseRoundRectPathProvider != null) {
            setCornerParams(new CornerParams(CornerType.CONIC, baseRoundRectPathProvider.getMaxRadius(), f3));
        }
    }

    public final void setSmoothCornerWeight(float f) {
        this.smoothCornerWeight = f;
    }

    public final void setViewAxisRemapEnabled(boolean z) {
        synchronized (this.dataLock) {
            if (this.viewAxisRemapEnabled != z) {
                this.viewAxisRemapEnabled = z;
                if (this.enableShader) {
                    this.matrixDirty = true;
                    invalidate();
                }
            }
        }
    }

    public final void setViewAxisRemapRotation(int i) {
        synchronized (this.dataLock) {
            if (this.viewAxisRemapEnabled) {
                if (this.viewAxisRemapRotation != i) {
                    this.viewAxisRemapRotation = i;
                    if (this.enableShader) {
                        this.matrixDirty = true;
                        invalidate();
                    }
                }
                return;
            }
            Log.e(TAG, "[setViewAxisRemapRotation] drawable=" + this.drawableId + " ignored: viewAxisRemapEnabled=false, call setViewAxisRemapEnabled(true) first, rotation=" + i);
        }
    }

    public final void updatePath(boolean z) {
        BaseDrawable baseDrawable;
        synchronized (this.dataLock) {
            try {
                this.pendingDrawablePath.reset();
                boolean z2 = this.enableShader && this.drawableShader.getGradientStrokeLineParams().isValid() && this.drawableShader.getCornerParams().radius > 0.0f;
                BlurDrawablePathProvider blurDrawablePathProvider = this.pathProvider;
                boolean z3 = blurDrawablePathProvider instanceof BaseRoundRectPathProvider;
                if (this.hasReceivedFirstUpdate && this.enableHardwareDrawing && z2 && z3) {
                    blurDrawablePathProvider = null;
                }
                if (blurDrawablePathProvider != null) {
                    baseDrawable = this;
                    blurDrawablePathProvider.getPath(baseDrawable, this.pendingDrawablePath, this.oplusPendingDrawablePath, getOplusPendingDrawablePathAdapter(), this.newSmoothCornerType);
                } else {
                    baseDrawable = this;
                }
                if (z) {
                    baseDrawable.drawingBounds.set(0, 0, baseDrawable.getBounds().width(), baseDrawable.getBounds().height());
                    baseDrawable.drawingBoundsF.set(baseDrawable.drawingBounds);
                }
                baseDrawable.drawablePath.reset();
                if (baseDrawable.pendingDrawablePath.isEmpty()) {
                    baseDrawable.pathType = 1;
                    baseDrawable.drawablePath.addRect(baseDrawable.drawingBoundsF, Path.Direction.CW);
                    if (blurDrawablePathProvider != null) {
                        Log.e(TAG, "[updatePath] " + baseDrawable.drawableId + " got empty path from provider");
                    }
                } else {
                    baseDrawable.pathType = blurDrawablePathProvider instanceof RoundRectPathProvider ? 2 : blurDrawablePathProvider instanceof SmoothRoundRectPathProvider ? 3 : 4;
                    baseDrawable.drawablePath.set(baseDrawable.pendingDrawablePath);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        baseDrawable.invalidate();
    }

    public final void updatePlaceHolderColor() {
        int i = this.placeHolderColor;
        if (i == 0 || this.paintAlpha == 0) {
            this.drawingPlaceHolderColor = 0;
            return;
        }
        int iAlpha = Color.alpha(i);
        if (iAlpha == 0) {
            this.drawingPlaceHolderColor = 0;
        } else {
            this.drawingPlaceHolderColor = Color.argb((iAlpha * this.paintAlpha) / 255, Color.red(this.placeHolderColor), Color.green(this.placeHolderColor), Color.blue(this.placeHolderColor));
        }
    }

    public final void updateWindowConfiguration(WindowConfiguration windowConfiguration) {
        boolean z;
        boolean z2 = false;
        if (this.rotation == windowConfiguration.getRotation() || windowConfiguration.getRotation() == WindowConfiguration.ROTATION_UNDEFINED) {
            z = false;
        } else {
            this.rotation = windowConfiguration.getRotation();
            z = true;
        }
        Rect maxBounds = windowConfiguration.getMaxBounds();
        int iWidth = maxBounds.width();
        int iHeight = maxBounds.height();
        if (this.screenWidth != iWidth || this.screenHeight != iHeight) {
            this.screenWidth = iWidth;
            this.screenHeight = iHeight;
            z2 = true;
        }
        if (z || z2) {
            if (Log.DEBUG) {
                Log.d(TAG, "[updateWindowConfiguration] " + this.drawableId + " rotation=" + windowConfiguration.getRotation() + " change=" + z + " screenSize=[" + this.screenWidth + ", " + this.screenHeight + "] change=" + z2);
            }
            this.positionDirty = true;
        }
    }

    public final void setCornerRadius(float[] fArr) {
        if (BaseRoundRectPathProvider.Companion.isInvalidRadii(fArr)) {
            resetDrawablePath();
            return;
        }
        BlurDrawablePathProvider blurDrawablePathProvider = this.pathProvider;
        if (blurDrawablePathProvider instanceof RoundRectPathProvider) {
            ((RoundRectPathProvider) blurDrawablePathProvider).setRadius(this, fArr);
        } else {
            setPathProvider(new RoundRectPathProvider(fArr));
        }
        BaseRoundRectPathProvider baseRoundRectPathProvider = blurDrawablePathProvider instanceof BaseRoundRectPathProvider ? (BaseRoundRectPathProvider) blurDrawablePathProvider : null;
        if (baseRoundRectPathProvider != null) {
            setCornerParams(new CornerParams(CornerType.FULL, baseRoundRectPathProvider.getMaxRadius(), baseRoundRectPathProvider.getWeight()));
        }
    }

    public final void setSmoothCorner(float[] fArr, float f) {
        setSmoothCorner(fArr, f, false);
    }

    public final void setSmoothCorner(float[] fArr, float f, boolean z) {
        this.newSmoothCornerType = z;
        if (BaseRoundRectPathProvider.Companion.isInvalidRadii(fArr)) {
            resetDrawablePath();
            return;
        }
        BlurDrawablePathProvider blurDrawablePathProvider = this.pathProvider;
        if (blurDrawablePathProvider instanceof SmoothRoundRectPathProvider) {
            ((SmoothRoundRectPathProvider) blurDrawablePathProvider).setRadius(this, fArr, f);
        } else {
            setPathProvider(new SmoothRoundRectPathProvider(fArr, f));
        }
        BaseRoundRectPathProvider baseRoundRectPathProvider = blurDrawablePathProvider instanceof BaseRoundRectPathProvider ? (BaseRoundRectPathProvider) blurDrawablePathProvider : null;
        if (baseRoundRectPathProvider != null) {
            setCornerParams(new CornerParams(CornerType.CONIC, baseRoundRectPathProvider.getMaxRadius(), f));
        }
    }
}
