package com.airbnb.lottie;

import android.animation.Animator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import android.view.Choreographer;
import android.view.View;
import android.widget.ImageView;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.airbnb.lottie.animation.LPaint;
import com.airbnb.lottie.manager.FontAssetManager;
import com.airbnb.lottie.manager.ImageAssetManager;
import com.airbnb.lottie.model.Font;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.Marker;
import com.airbnb.lottie.model.MutablePair;
import com.airbnb.lottie.model.animatable.AnimatableTransform;
import com.airbnb.lottie.model.content.LBlendMode;
import com.airbnb.lottie.model.layer.CompositionLayer;
import com.airbnb.lottie.model.layer.Layer;
import com.airbnb.lottie.parser.LayerParser;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.utils.Logger;
import com.airbnb.lottie.utils.LottieThreadFactory;
import com.airbnb.lottie.utils.LottieValueAnimator;
import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.utils.Utils;
import com.airbnb.lottie.value.LottieValueCallback;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class LottieDrawable extends Drawable implements Drawable.Callback, Animatable {
    public static final List ALLOWED_REDUCED_MOTION_MARKERS = Arrays.asList("reduced motion", "reduced_motion", "reduced-motion", "reducedmotion");
    public static final Executor setProgressExecutor = new ThreadPoolExecutor(0, 2, 35, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new LottieThreadFactory());
    public int alpha;
    public final LottieValueAnimator animator;
    public AsyncUpdates asyncUpdates;
    public Rect canvasClipBounds;
    public RectF canvasClipBoundsRectF;
    public boolean clipTextToBoundingBox;
    public boolean clipToCompositionBounds;
    public LottieComposition composition;
    public CompositionLayer compositionLayer;
    public String defaultFontFileExtension;
    public FontAssetManager fontAssetManager;
    public Map fontMap;
    public boolean ignoreSystemAnimationsDisabled;
    public ImageAssetManager imageAssetManager;
    public String imageAssetsFolder;
    public boolean isApplyingOpacityToLayersEnabled;
    public boolean isDirty;
    public float lastDrawnProgress;
    public final ArrayList lazyCompositionTasks;
    public final LottieFeatureFlags lottieFeatureFlags;
    public boolean maintainOriginalImageBounds;
    public OnVisibleAction onVisibleAction;
    public boolean outlineMasksAndMattes;
    public boolean performanceTrackingEnabled;
    public final LottieDrawable$$ExternalSyntheticLambda5 progressUpdateListener;
    public RenderMode renderMode;
    public final Matrix renderingMatrix;
    public boolean safeMode;
    public final Semaphore setProgressDrawLock;
    public Bitmap softwareRenderingBitmap;
    public Canvas softwareRenderingCanvas;
    public Rect softwareRenderingDstBoundsRect;
    public RectF softwareRenderingDstBoundsRectF;
    public Matrix softwareRenderingOriginalCanvasMatrix;
    public Matrix softwareRenderingOriginalCanvasMatrixInverse;
    public LPaint softwareRenderingPaint;
    public Rect softwareRenderingSrcBoundsRect;
    public RectF softwareRenderingTransformedBounds;
    public boolean systemAnimationsEnabled;
    public final LottieDrawable$$ExternalSyntheticLambda6 updateProgressRunnable;
    public boolean useSoftwareRendering;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface LazyCompositionTask {
        void run();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    final class OnVisibleAction {
        public static final /* synthetic */ OnVisibleAction[] $VALUES;
        public static final OnVisibleAction NONE;
        public static final OnVisibleAction PLAY;
        public static final OnVisibleAction RESUME;

        static {
            OnVisibleAction onVisibleAction = new OnVisibleAction("NONE", 0);
            NONE = onVisibleAction;
            OnVisibleAction onVisibleAction2 = new OnVisibleAction("PLAY", 1);
            PLAY = onVisibleAction2;
            OnVisibleAction onVisibleAction3 = new OnVisibleAction("RESUME", 2);
            RESUME = onVisibleAction3;
            $VALUES = new OnVisibleAction[]{onVisibleAction, onVisibleAction2, onVisibleAction3};
        }

        public static OnVisibleAction valueOf(String str) {
            return (OnVisibleAction) Enum.valueOf(OnVisibleAction.class, str);
        }

        public static OnVisibleAction[] values() {
            return (OnVisibleAction[]) $VALUES.clone();
        }
    }

    public LottieDrawable() {
        LottieValueAnimator lottieValueAnimator = new LottieValueAnimator();
        lottieValueAnimator.updateListeners = new CopyOnWriteArraySet();
        lottieValueAnimator.listeners = new CopyOnWriteArraySet();
        lottieValueAnimator.pauseListeners = new CopyOnWriteArraySet();
        lottieValueAnimator.speed = 1.0f;
        lottieValueAnimator.speedReversedForRepeatMode = false;
        lottieValueAnimator.lastFrameTimeNs = 0L;
        lottieValueAnimator.frameRaw = 0.0f;
        lottieValueAnimator.frame = 0.0f;
        lottieValueAnimator.repeatCount = 0;
        lottieValueAnimator.minFrame = -2.1474836E9f;
        lottieValueAnimator.maxFrame = 2.1474836E9f;
        lottieValueAnimator.running = false;
        lottieValueAnimator.useCompositionFrameRate = false;
        this.animator = lottieValueAnimator;
        this.systemAnimationsEnabled = true;
        this.ignoreSystemAnimationsDisabled = false;
        this.safeMode = false;
        this.onVisibleAction = OnVisibleAction.NONE;
        this.lazyCompositionTasks = new ArrayList();
        LottieFeatureFlags lottieFeatureFlags = new LottieFeatureFlags();
        lottieFeatureFlags.enabledFlags = new HashSet();
        VarHandle.storeStoreFence();
        this.lottieFeatureFlags = lottieFeatureFlags;
        this.maintainOriginalImageBounds = false;
        this.clipToCompositionBounds = true;
        this.alpha = 255;
        this.clipTextToBoundingBox = false;
        this.renderMode = RenderMode.AUTOMATIC;
        this.useSoftwareRendering = false;
        this.renderingMatrix = new Matrix();
        this.isDirty = false;
        LottieDrawable$$ExternalSyntheticLambda5 lottieDrawable$$ExternalSyntheticLambda5 = new LottieDrawable$$ExternalSyntheticLambda5();
        lottieDrawable$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        this.progressUpdateListener = lottieDrawable$$ExternalSyntheticLambda5;
        this.setProgressDrawLock = new Semaphore(1);
        LottieDrawable$$ExternalSyntheticLambda6 lottieDrawable$$ExternalSyntheticLambda6 = new LottieDrawable$$ExternalSyntheticLambda6();
        lottieDrawable$$ExternalSyntheticLambda6.f$0 = this;
        VarHandle.storeStoreFence();
        this.updateProgressRunnable = lottieDrawable$$ExternalSyntheticLambda6;
        this.lastDrawnProgress = -3.4028235E38f;
        lottieValueAnimator.addUpdateListener(lottieDrawable$$ExternalSyntheticLambda5);
    }

    public static void convertRect(RectF rectF, Rect rect) {
        rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
    }

    private Context getContext() {
        Drawable.Callback callback = getCallback();
        if (callback != null && (callback instanceof View)) {
            return ((View) callback).getContext();
        }
        return null;
    }

    private FontAssetManager getFontAssetManager() {
        if (getCallback() == null) {
            return null;
        }
        if (this.fontAssetManager == null) {
            Drawable.Callback callback = getCallback();
            FontAssetManager fontAssetManager = new FontAssetManager();
            fontAssetManager.tempPair = new MutablePair();
            fontAssetManager.fontMap = new HashMap();
            fontAssetManager.fontFamilies = new HashMap();
            fontAssetManager.defaultFontFileExtension = ".ttf";
            if (callback instanceof View) {
                fontAssetManager.assetManager = ((View) callback).getContext().getAssets();
            } else {
                Logger.warning("LottieDrawable must be inside of a view for images to work.");
                fontAssetManager.assetManager = null;
            }
            VarHandle.storeStoreFence();
            this.fontAssetManager = fontAssetManager;
            String str = this.defaultFontFileExtension;
            if (str != null) {
                fontAssetManager.setDefaultFontFileExtension(str);
            }
        }
        return this.fontAssetManager;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.airbnb.lottie.manager.ImageAssetManager getImageAssetManager() {
        /*
            r7 = this;
            com.airbnb.lottie.manager.ImageAssetManager r0 = r7.imageAssetManager
            r1 = 0
            if (r0 == 0) goto L1f
            android.content.Context r2 = r7.getContext()
            android.content.Context r3 = r0.context
            if (r2 != 0) goto L10
            if (r3 != 0) goto L1d
            goto L1f
        L10:
            boolean r3 = r3 instanceof android.app.Application
            if (r3 == 0) goto L18
            android.content.Context r2 = r2.getApplicationContext()
        L18:
            android.content.Context r0 = r0.context
            if (r2 != r0) goto L1d
            goto L1f
        L1d:
            r7.imageAssetManager = r1
        L1f:
            com.airbnb.lottie.manager.ImageAssetManager r0 = r7.imageAssetManager
            if (r0 != 0) goto L71
            com.airbnb.lottie.manager.ImageAssetManager r0 = new com.airbnb.lottie.manager.ImageAssetManager
            android.graphics.drawable.Drawable$Callback r2 = r7.getCallback()
            java.lang.String r3 = r7.imageAssetsFolder
            com.airbnb.lottie.LottieComposition r4 = r7.composition
            java.util.Map r4 = r4.getImages()
            r0.<init>()
            boolean r5 = android.text.TextUtils.isEmpty(r3)
            if (r5 != 0) goto L51
            int r5 = r3.length()
            int r5 = r5 + (-1)
            char r5 = r3.charAt(r5)
            r6 = 47
            if (r5 == r6) goto L51
            java.lang.String r5 = "/"
            java.lang.String r3 = r3.concat(r5)
            r0.imagesFolder = r3
            goto L53
        L51:
            r0.imagesFolder = r3
        L53:
            r0.imageAssets = r4
            r0.setDelegate(r1)
            boolean r3 = r2 instanceof android.view.View
            if (r3 != 0) goto L62
            r0.context = r1
        L5e:
            java.lang.invoke.VarHandle.storeStoreFence()
            goto L6f
        L62:
            android.view.View r2 = (android.view.View) r2
            android.content.Context r1 = r2.getContext()
            android.content.Context r1 = r1.getApplicationContext()
            r0.context = r1
            goto L5e
        L6f:
            r7.imageAssetManager = r0
        L71:
            com.airbnb.lottie.manager.ImageAssetManager r7 = r7.imageAssetManager
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.LottieDrawable.getImageAssetManager():com.airbnb.lottie.manager.ImageAssetManager");
    }

    public final void addValueCallback(KeyPath keyPath, Object obj, LottieValueCallback lottieValueCallback) {
        CompositionLayer compositionLayer = this.compositionLayer;
        if (compositionLayer == null) {
            ArrayList arrayList = this.lazyCompositionTasks;
            LottieDrawable$$ExternalSyntheticLambda15 lottieDrawable$$ExternalSyntheticLambda15 = new LottieDrawable$$ExternalSyntheticLambda15();
            lottieDrawable$$ExternalSyntheticLambda15.f$0 = this;
            lottieDrawable$$ExternalSyntheticLambda15.f$1 = keyPath;
            lottieDrawable$$ExternalSyntheticLambda15.f$2 = obj;
            lottieDrawable$$ExternalSyntheticLambda15.f$3 = lottieValueCallback;
            VarHandle.storeStoreFence();
            arrayList.add(lottieDrawable$$ExternalSyntheticLambda15);
            return;
        }
        boolean zIsEmpty = true;
        if (keyPath == KeyPath.COMPOSITION) {
            compositionLayer.addValueCallback(lottieValueCallback, obj);
        } else if (keyPath.getResolvedElement() != null) {
            keyPath.getResolvedElement().addValueCallback(lottieValueCallback, obj);
        } else {
            List listResolveKeyPath = resolveKeyPath(keyPath);
            for (int i = 0; i < listResolveKeyPath.size(); i++) {
                ((KeyPath) listResolveKeyPath.get(i)).getResolvedElement().addValueCallback(lottieValueCallback, obj);
            }
            zIsEmpty = true ^ listResolveKeyPath.isEmpty();
        }
        if (zIsEmpty) {
            invalidateSelf();
            if (obj == LottieProperty.TIME_REMAP) {
                setProgress(getProgress());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean animationsEnabled(android.content.Context r3) {
        /*
            r2 = this;
            boolean r0 = r2.ignoreSystemAnimationsDisabled
            if (r0 == 0) goto L5
            goto L30
        L5:
            boolean r2 = r2.systemAnimationsEnabled
            if (r2 == 0) goto L32
            com.airbnb.lottie.configurations.reducemotion.ReducedMotionOption r2 = com.airbnb.lottie.L.getReducedMotionOption()
            com.airbnb.lottie.configurations.reducemotion.SystemReducedMotionOption r2 = (com.airbnb.lottie.configurations.reducemotion.SystemReducedMotionOption) r2
            r2.getClass()
            com.airbnb.lottie.configurations.reducemotion.ReducedMotionMode r2 = com.airbnb.lottie.configurations.reducemotion.ReducedMotionMode.STANDARD_MOTION
            if (r3 == 0) goto L2d
            com.airbnb.lottie.utils.Utils$1 r0 = com.airbnb.lottie.utils.Utils.threadLocalPathMeasure
            android.content.ContentResolver r3 = r3.getContentResolver()
            java.lang.String r0 = "animator_duration_scale"
            r1 = 1065353216(0x3f800000, float:1.0)
            float r3 = android.provider.Settings.Global.getFloat(r3, r0, r1)
            r0 = 0
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 == 0) goto L2a
            goto L2d
        L2a:
            com.airbnb.lottie.configurations.reducemotion.ReducedMotionMode r3 = com.airbnb.lottie.configurations.reducemotion.ReducedMotionMode.REDUCED_MOTION
            goto L2e
        L2d:
            r3 = r2
        L2e:
            if (r3 != r2) goto L32
        L30:
            r2 = 1
            return r2
        L32:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.LottieDrawable.animationsEnabled(android.content.Context):boolean");
    }

    public final void buildCompositionLayer() {
        LottieComposition lottieComposition = this.composition;
        if (lottieComposition == null) {
            return;
        }
        JsonReader.Options options = LayerParser.NAMES;
        Rect bounds = lottieComposition.getBounds();
        List list = Collections.EMPTY_LIST;
        CompositionLayer compositionLayer = new CompositionLayer(this, new Layer(list, lottieComposition, "__container", -1L, Layer.LayerType.PRE_COMP, -1L, null, list, new AnimatableTransform(), 0, 0, 0, 0.0f, 0.0f, bounds.width(), bounds.height(), null, null, list, Layer.MatteType.NONE, null, false, null, null, LBlendMode.NORMAL), lottieComposition.getLayers(), lottieComposition);
        this.compositionLayer = compositionLayer;
        if (this.outlineMasksAndMattes) {
            compositionLayer.setOutlineMasksAndMattes(true);
        }
        this.compositionLayer.setClipToCompositionBounds(this.clipToCompositionBounds);
    }

    public final void clearComposition() {
        LottieValueAnimator lottieValueAnimator = this.animator;
        if (lottieValueAnimator.running) {
            lottieValueAnimator.cancel();
            if (!isVisible()) {
                this.onVisibleAction = OnVisibleAction.NONE;
            }
        }
        this.composition = null;
        this.compositionLayer = null;
        this.imageAssetManager = null;
        this.lastDrawnProgress = -3.4028235E38f;
        LottieValueAnimator lottieValueAnimator2 = this.animator;
        lottieValueAnimator2.composition = null;
        lottieValueAnimator2.minFrame = -2.1474836E9f;
        lottieValueAnimator2.maxFrame = 2.1474836E9f;
        invalidateSelf();
    }

    public final void computeRenderMode() {
        LottieComposition lottieComposition = this.composition;
        if (lottieComposition == null) {
            return;
        }
        RenderMode renderMode = this.renderMode;
        int maskAndMatteCount = lottieComposition.getMaskAndMatteCount();
        int iOrdinal = renderMode.ordinal();
        boolean z = false;
        if (iOrdinal != 1 && (iOrdinal == 2 || maskAndMatteCount > 4)) {
            z = true;
        }
        this.useSoftwareRendering = z;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        CompositionLayer compositionLayer = this.compositionLayer;
        if (compositionLayer == null) {
            return;
        }
        boolean asyncUpdatesEnabled = getAsyncUpdatesEnabled();
        if (asyncUpdatesEnabled) {
            try {
                this.setProgressDrawLock.acquire();
            } catch (InterruptedException unused) {
                if (L.traceEnabled) {
                    L.endSection("Drawable#draw");
                }
                if (!asyncUpdatesEnabled) {
                    return;
                }
                this.setProgressDrawLock.release();
                if (compositionLayer.getProgress() == this.animator.getAnimatedValueAbsolute()) {
                    return;
                }
            } catch (Throwable th) {
                if (L.traceEnabled) {
                    L.endSection("Drawable#draw");
                }
                if (asyncUpdatesEnabled) {
                    this.setProgressDrawLock.release();
                    if (compositionLayer.getProgress() != this.animator.getAnimatedValueAbsolute()) {
                        ((ThreadPoolExecutor) setProgressExecutor).execute(this.updateProgressRunnable);
                    }
                }
                throw th;
            }
        }
        if (L.traceEnabled) {
            L.beginSection("Drawable#draw");
        }
        if (asyncUpdatesEnabled && shouldSetProgressBeforeDrawing()) {
            setProgress(this.animator.getAnimatedValueAbsolute());
        }
        boolean z = this.safeMode;
        boolean z2 = this.useSoftwareRendering;
        if (z) {
            try {
                if (z2) {
                    renderAndDrawAsBitmap(canvas, compositionLayer);
                } else {
                    drawDirectlyToCanvas(canvas);
                }
            } catch (Throwable unused2) {
                Logger.INSTANCE.getClass();
            }
        } else if (z2) {
            renderAndDrawAsBitmap(canvas, compositionLayer);
        } else {
            drawDirectlyToCanvas(canvas);
        }
        this.isDirty = false;
        if (L.traceEnabled) {
            L.endSection("Drawable#draw");
        }
        if (asyncUpdatesEnabled) {
            this.setProgressDrawLock.release();
            if (compositionLayer.getProgress() == this.animator.getAnimatedValueAbsolute()) {
                return;
            }
            ((ThreadPoolExecutor) setProgressExecutor).execute(this.updateProgressRunnable);
        }
    }

    public final void drawDirectlyToCanvas(Canvas canvas) {
        CompositionLayer compositionLayer = this.compositionLayer;
        LottieComposition lottieComposition = this.composition;
        if (compositionLayer == null || lottieComposition == null) {
            return;
        }
        this.renderingMatrix.reset();
        if (!getBounds().isEmpty()) {
            this.renderingMatrix.preScale(r2.width() / lottieComposition.getBounds().width(), r2.height() / lottieComposition.getBounds().height());
            this.renderingMatrix.preTranslate(r2.left, r2.top);
        }
        compositionLayer.draw(canvas, this.renderingMatrix, this.alpha);
    }

    public final void enableFeatureFlag(LottieFeatureFlag lottieFeatureFlag, boolean z) {
        boolean zRemove;
        LottieFeatureFlags lottieFeatureFlags = this.lottieFeatureFlags;
        if (z) {
            lottieFeatureFlags.getClass();
            if (Build.VERSION.SDK_INT < lottieFeatureFlag.minRequiredSdkVersion) {
                Logger.warning(String.format("%s is not supported pre SDK %d", lottieFeatureFlag.name(), Integer.valueOf(lottieFeatureFlag.minRequiredSdkVersion)));
                zRemove = false;
            } else {
                zRemove = lottieFeatureFlags.enabledFlags.add(lottieFeatureFlag);
            }
        } else {
            zRemove = lottieFeatureFlags.enabledFlags.remove(lottieFeatureFlag);
        }
        if (this.composition == null || !zRemove) {
            return;
        }
        buildCompositionLayer();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.alpha;
    }

    public AsyncUpdates getAsyncUpdates() {
        AsyncUpdates asyncUpdates = this.asyncUpdates;
        return asyncUpdates != null ? asyncUpdates : L.getDefaultAsyncUpdates();
    }

    public boolean getAsyncUpdatesEnabled() {
        return getAsyncUpdates() == AsyncUpdates.ENABLED;
    }

    public final Bitmap getBitmapForId(String str) {
        ImageAssetManager imageAssetManager = getImageAssetManager();
        if (imageAssetManager != null) {
            String str2 = imageAssetManager.imagesFolder;
            LottieImageAsset lottieImageAsset = (LottieImageAsset) imageAssetManager.imageAssets.get(str);
            if (lottieImageAsset != null) {
                Bitmap bitmap = lottieImageAsset.getBitmap();
                if (bitmap != null) {
                    return bitmap;
                }
                Context context = imageAssetManager.context;
                if (context != null) {
                    String fileName = lottieImageAsset.getFileName();
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inScaled = true;
                    options.inDensity = 160;
                    if (!fileName.startsWith("data:") || fileName.indexOf("base64,") <= 0) {
                        try {
                            if (TextUtils.isEmpty(str2)) {
                                throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
                            }
                            try {
                                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(context.getAssets().open(str2 + fileName), null, options);
                                if (bitmapDecodeStream != null) {
                                    Bitmap bitmapResizeBitmapIfNeeded = Utils.resizeBitmapIfNeeded(bitmapDecodeStream, lottieImageAsset.getWidth(), lottieImageAsset.getHeight());
                                    imageAssetManager.putBitmap(bitmapResizeBitmapIfNeeded, str);
                                    return bitmapResizeBitmapIfNeeded;
                                }
                                Logger.warning("Decoded image `" + str + "` is null.");
                                return null;
                            } catch (IllegalArgumentException e) {
                                Logger.warning("Unable to decode image `" + str + "`.", e);
                            }
                        } catch (IOException e2) {
                            Logger.warning("Unable to open asset.", e2);
                        }
                    } else {
                        try {
                            byte[] bArrDecode = Base64.decode(fileName.substring(fileName.indexOf(44) + 1), 0);
                            Bitmap bitmapResizeBitmapIfNeeded2 = Utils.resizeBitmapIfNeeded(BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options), lottieImageAsset.getWidth(), lottieImageAsset.getHeight());
                            imageAssetManager.putBitmap(bitmapResizeBitmapIfNeeded2, str);
                            return bitmapResizeBitmapIfNeeded2;
                        } catch (IllegalArgumentException e3) {
                            Logger.warning("data URL did not have correct base64 format.", e3);
                        }
                    }
                }
            }
        }
        return null;
    }

    public boolean getClipTextToBoundingBox() {
        return this.clipTextToBoundingBox;
    }

    public boolean getClipToCompositionBounds() {
        return this.clipToCompositionBounds;
    }

    public LottieComposition getComposition() {
        return this.composition;
    }

    public int getFrame() {
        return (int) this.animator.getFrame();
    }

    public String getImageAssetsFolder() {
        return this.imageAssetsFolder;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        LottieComposition lottieComposition = this.composition;
        if (lottieComposition == null) {
            return -1;
        }
        return lottieComposition.getBounds().height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        LottieComposition lottieComposition = this.composition;
        if (lottieComposition == null) {
            return -1;
        }
        return lottieComposition.getBounds().width();
    }

    public boolean getMaintainOriginalImageBounds() {
        return this.maintainOriginalImageBounds;
    }

    public Marker getMarkerForAnimationsDisabled() {
        Iterator it = ALLOWED_REDUCED_MOTION_MARKERS.iterator();
        Marker marker = null;
        while (it.hasNext()) {
            marker = this.composition.getMarker((String) it.next());
            if (marker != null) {
                break;
            }
        }
        return marker;
    }

    public float getMaxFrame() {
        return this.animator.getMaxFrame();
    }

    public float getMinFrame() {
        return this.animator.getMinFrame();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public PerformanceTracker getPerformanceTracker() {
        LottieComposition lottieComposition = this.composition;
        if (lottieComposition != null) {
            return lottieComposition.getPerformanceTracker();
        }
        return null;
    }

    public float getProgress() {
        return this.animator.getAnimatedValueAbsolute();
    }

    public RenderMode getRenderMode() {
        return this.useSoftwareRendering ? RenderMode.SOFTWARE : RenderMode.HARDWARE;
    }

    public int getRepeatCount() {
        return this.animator.getRepeatCount();
    }

    @SuppressLint({"WrongConstant"})
    public int getRepeatMode() {
        return this.animator.getRepeatMode();
    }

    public float getSpeed() {
        return this.animator.getSpeed();
    }

    public TextDelegate getTextDelegate() {
        return null;
    }

    public final Typeface getTypeface(Font font) {
        Map map = this.fontMap;
        if (map != null) {
            String family = font.getFamily();
            if (map.containsKey(family)) {
                return (Typeface) map.get(family);
            }
            String name = font.getName();
            if (map.containsKey(name)) {
                return (Typeface) map.get(name);
            }
            String str = font.getFamily() + "-" + font.getStyle();
            if (map.containsKey(str)) {
                return (Typeface) map.get(str);
            }
        }
        FontAssetManager fontAssetManager = getFontAssetManager();
        if (fontAssetManager == null) {
            return null;
        }
        MutablePair mutablePair = fontAssetManager.tempPair;
        String family2 = font.getFamily();
        String style = font.getStyle();
        mutablePair.first = family2;
        mutablePair.second = style;
        Typeface typeface = (Typeface) fontAssetManager.fontMap.get(mutablePair);
        if (typeface != null) {
            return typeface;
        }
        String family3 = font.getFamily();
        Typeface typefaceCreate = (Typeface) fontAssetManager.fontFamilies.get(family3);
        if (typefaceCreate == null) {
            font.getStyle();
            font.getName();
            if (font.getTypeface() != null) {
                typefaceCreate = font.getTypeface();
            } else {
                typefaceCreate = Typeface.createFromAsset(fontAssetManager.assetManager, "fonts/" + family3 + fontAssetManager.defaultFontFileExtension);
                fontAssetManager.fontFamilies.put(family3, typefaceCreate);
            }
        }
        String style2 = font.getStyle();
        boolean zContains = style2.contains("Italic");
        boolean zContains2 = style2.contains("Bold");
        int i = (zContains && zContains2) ? 3 : zContains ? 2 : zContains2 ? 1 : 0;
        if (typefaceCreate.getStyle() != i) {
            typefaceCreate = Typeface.create(typefaceCreate, i);
        }
        fontAssetManager.fontMap.put(mutablePair, typefaceCreate);
        return typefaceCreate;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        if (this.isDirty) {
            return;
        }
        this.isDirty = true;
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        LottieValueAnimator lottieValueAnimator = this.animator;
        if (lottieValueAnimator == null) {
            return false;
        }
        return lottieValueAnimator.running;
    }

    public final void pauseAnimation() {
        this.lazyCompositionTasks.clear();
        LottieValueAnimator lottieValueAnimator = this.animator;
        lottieValueAnimator.removeFrameCallback(true);
        Iterator it = ((CopyOnWriteArraySet) lottieValueAnimator.pauseListeners).iterator();
        while (it.hasNext()) {
            ((Animator.AnimatorPauseListener) it.next()).onAnimationPause(lottieValueAnimator);
        }
        if (isVisible()) {
            return;
        }
        this.onVisibleAction = OnVisibleAction.NONE;
    }

    public final void playAnimation() {
        if (this.compositionLayer == null) {
            ArrayList arrayList = this.lazyCompositionTasks;
            LottieDrawable$$ExternalSyntheticLambda1 lottieDrawable$$ExternalSyntheticLambda1 = new LottieDrawable$$ExternalSyntheticLambda1(1);
            lottieDrawable$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            arrayList.add(lottieDrawable$$ExternalSyntheticLambda1);
            return;
        }
        computeRenderMode();
        boolean zAnimationsEnabled = animationsEnabled(getContext());
        OnVisibleAction onVisibleAction = OnVisibleAction.NONE;
        if (zAnimationsEnabled || getRepeatCount() == 0) {
            if (isVisible()) {
                LottieValueAnimator lottieValueAnimator = this.animator;
                lottieValueAnimator.running = true;
                boolean zIsReversed = lottieValueAnimator.isReversed();
                Iterator it = ((CopyOnWriteArraySet) lottieValueAnimator.listeners).iterator();
                while (it.hasNext()) {
                    ((Animator.AnimatorListener) it.next()).onAnimationStart(lottieValueAnimator, zIsReversed);
                }
                lottieValueAnimator.setFrame((int) (lottieValueAnimator.isReversed() ? lottieValueAnimator.getMaxFrame() : lottieValueAnimator.getMinFrame()));
                lottieValueAnimator.lastFrameTimeNs = 0L;
                lottieValueAnimator.repeatCount = 0;
                if (lottieValueAnimator.running) {
                    lottieValueAnimator.removeFrameCallback(false);
                    Choreographer.getInstance().postFrameCallback(lottieValueAnimator);
                }
                this.onVisibleAction = onVisibleAction;
            } else {
                this.onVisibleAction = OnVisibleAction.PLAY;
            }
        }
        if (animationsEnabled(getContext())) {
            return;
        }
        Marker markerForAnimationsDisabled = getMarkerForAnimationsDisabled();
        if (markerForAnimationsDisabled != null) {
            setFrame((int) markerForAnimationsDisabled.startFrame);
        } else {
            setFrame((int) (getSpeed() < 0.0f ? getMinFrame() : getMaxFrame()));
        }
        LottieValueAnimator lottieValueAnimator2 = this.animator;
        lottieValueAnimator2.removeFrameCallback(true);
        lottieValueAnimator2.notifyEnd(lottieValueAnimator2.isReversed());
        if (isVisible()) {
            return;
        }
        this.onVisibleAction = onVisibleAction;
    }

    public final void removeAnimatorListener(Animator.AnimatorListener animatorListener) {
        this.animator.removeListener(animatorListener);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void renderAndDrawAsBitmap(android.graphics.Canvas r10, com.airbnb.lottie.model.layer.CompositionLayer r11) {
        /*
            Method dump skipped, instructions count: 430
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.LottieDrawable.renderAndDrawAsBitmap(android.graphics.Canvas, com.airbnb.lottie.model.layer.CompositionLayer):void");
    }

    public final List resolveKeyPath(KeyPath keyPath) {
        if (this.compositionLayer == null) {
            Logger.warning("Cannot resolve KeyPath. Composition is not set yet.");
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        this.compositionLayer.resolveKeyPath(keyPath, 0, arrayList, new KeyPath(new String[0]));
        return arrayList;
    }

    public final void resumeAnimation() {
        if (this.compositionLayer == null) {
            ArrayList arrayList = this.lazyCompositionTasks;
            LottieDrawable$$ExternalSyntheticLambda1 lottieDrawable$$ExternalSyntheticLambda1 = new LottieDrawable$$ExternalSyntheticLambda1(0);
            lottieDrawable$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            arrayList.add(lottieDrawable$$ExternalSyntheticLambda1);
            return;
        }
        computeRenderMode();
        boolean zAnimationsEnabled = animationsEnabled(getContext());
        OnVisibleAction onVisibleAction = OnVisibleAction.NONE;
        if (zAnimationsEnabled || getRepeatCount() == 0) {
            if (isVisible()) {
                LottieValueAnimator lottieValueAnimator = this.animator;
                lottieValueAnimator.running = true;
                lottieValueAnimator.removeFrameCallback(false);
                Choreographer.getInstance().postFrameCallback(lottieValueAnimator);
                lottieValueAnimator.lastFrameTimeNs = 0L;
                if (lottieValueAnimator.isReversed() && lottieValueAnimator.getFrame() == lottieValueAnimator.getMinFrame()) {
                    lottieValueAnimator.setFrame(lottieValueAnimator.getMaxFrame());
                } else if (!lottieValueAnimator.isReversed() && lottieValueAnimator.getFrame() == lottieValueAnimator.getMaxFrame()) {
                    lottieValueAnimator.setFrame(lottieValueAnimator.getMinFrame());
                }
                Iterator it = ((CopyOnWriteArraySet) lottieValueAnimator.pauseListeners).iterator();
                while (it.hasNext()) {
                    ((Animator.AnimatorPauseListener) it.next()).onAnimationResume(lottieValueAnimator);
                }
                this.onVisibleAction = onVisibleAction;
            } else {
                this.onVisibleAction = OnVisibleAction.RESUME;
            }
        }
        if (animationsEnabled(getContext())) {
            return;
        }
        setFrame((int) (getSpeed() < 0.0f ? getMinFrame() : getMaxFrame()));
        LottieValueAnimator lottieValueAnimator2 = this.animator;
        lottieValueAnimator2.removeFrameCallback(true);
        lottieValueAnimator2.notifyEnd(lottieValueAnimator2.isReversed());
        if (isVisible()) {
            return;
        }
        this.onVisibleAction = onVisibleAction;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.scheduleDrawable(this, runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.alpha = i;
        invalidateSelf();
    }

    public void setApplyingOpacityToLayersEnabled(boolean z) {
        this.isApplyingOpacityToLayersEnabled = z;
    }

    public void setAsyncUpdates(AsyncUpdates asyncUpdates) {
        this.asyncUpdates = asyncUpdates;
    }

    public void setClipTextToBoundingBox(boolean z) {
        if (z != this.clipTextToBoundingBox) {
            this.clipTextToBoundingBox = z;
            invalidateSelf();
        }
    }

    public void setClipToCompositionBounds(boolean z) {
        if (z != this.clipToCompositionBounds) {
            this.clipToCompositionBounds = z;
            CompositionLayer compositionLayer = this.compositionLayer;
            if (compositionLayer != null) {
                compositionLayer.setClipToCompositionBounds(z);
            }
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Logger.warning("Use addColorFilter instead.");
    }

    public boolean setComposition(LottieComposition lottieComposition) {
        if (this.composition == lottieComposition) {
            return false;
        }
        this.isDirty = true;
        clearComposition();
        this.composition = lottieComposition;
        buildCompositionLayer();
        this.animator.setComposition(lottieComposition);
        setProgress(this.animator.getAnimatedFraction());
        Iterator it = new ArrayList(this.lazyCompositionTasks).iterator();
        while (it.hasNext()) {
            LazyCompositionTask lazyCompositionTask = (LazyCompositionTask) it.next();
            if (lazyCompositionTask != null) {
                lazyCompositionTask.run();
            }
            it.remove();
        }
        this.lazyCompositionTasks.clear();
        lottieComposition.setPerformanceTrackingEnabled(this.performanceTrackingEnabled);
        computeRenderMode();
        Drawable.Callback callback = getCallback();
        if (callback instanceof ImageView) {
            ImageView imageView = (ImageView) callback;
            imageView.setImageDrawable(null);
            imageView.setImageDrawable(this);
        }
        return true;
    }

    public void setDefaultFontFileExtension(String str) {
        this.defaultFontFileExtension = str;
        FontAssetManager fontAssetManager = getFontAssetManager();
        if (fontAssetManager != null) {
            fontAssetManager.setDefaultFontFileExtension(str);
        }
    }

    public void setFontAssetDelegate(FontAssetDelegate fontAssetDelegate) {
        FontAssetManager fontAssetManager = this.fontAssetManager;
        if (fontAssetManager != null) {
            fontAssetManager.setDelegate(fontAssetDelegate);
        }
    }

    public void setFontMap(Map<String, Typeface> map) {
        if (map == this.fontMap) {
            return;
        }
        this.fontMap = map;
        invalidateSelf();
    }

    public void setFrame(int i) {
        if (this.composition != null) {
            this.animator.setFrame(i);
            return;
        }
        ArrayList arrayList = this.lazyCompositionTasks;
        LottieDrawable$$ExternalSyntheticLambda10 lottieDrawable$$ExternalSyntheticLambda10 = new LottieDrawable$$ExternalSyntheticLambda10(0);
        lottieDrawable$$ExternalSyntheticLambda10.f$0 = this;
        lottieDrawable$$ExternalSyntheticLambda10.f$1 = i;
        VarHandle.storeStoreFence();
        arrayList.add(lottieDrawable$$ExternalSyntheticLambda10);
    }

    @Deprecated
    public void setIgnoreDisabledSystemAnimations(boolean z) {
        this.ignoreSystemAnimationsDisabled = z;
    }

    public void setImageAssetDelegate(ImageAssetDelegate imageAssetDelegate) {
        ImageAssetManager imageAssetManager = this.imageAssetManager;
        if (imageAssetManager != null) {
            imageAssetManager.setDelegate(imageAssetDelegate);
        }
    }

    public void setImagesAssetsFolder(String str) {
        this.imageAssetsFolder = str;
    }

    public void setMaintainOriginalImageBounds(boolean z) {
        this.maintainOriginalImageBounds = z;
    }

    public void setMaxFrame(String str) {
        LottieComposition lottieComposition = this.composition;
        if (lottieComposition != null) {
            Marker marker = lottieComposition.getMarker(str);
            if (marker != null) {
                setMaxFrame((int) (marker.startFrame + marker.durationFrames));
                return;
            } else {
                Path$$ExternalSyntheticBUOutline0.m(Bundler$$ExternalSyntheticOutline0.m("Cannot find marker with name ", str, "."));
                return;
            }
        }
        ArrayList arrayList = this.lazyCompositionTasks;
        LottieDrawable$$ExternalSyntheticLambda0 lottieDrawable$$ExternalSyntheticLambda0 = new LottieDrawable$$ExternalSyntheticLambda0(1);
        lottieDrawable$$ExternalSyntheticLambda0.f$0 = this;
        lottieDrawable$$ExternalSyntheticLambda0.f$1 = str;
        VarHandle.storeStoreFence();
        arrayList.add(lottieDrawable$$ExternalSyntheticLambda0);
    }

    public void setMaxProgress(float f) {
        LottieComposition lottieComposition = this.composition;
        if (lottieComposition != null) {
            this.animator.setMaxFrame(MiscUtils.lerp(lottieComposition.getStartFrame(), this.composition.getEndFrame(), f));
            return;
        }
        ArrayList arrayList = this.lazyCompositionTasks;
        LottieDrawable$$ExternalSyntheticLambda8 lottieDrawable$$ExternalSyntheticLambda8 = new LottieDrawable$$ExternalSyntheticLambda8(1);
        lottieDrawable$$ExternalSyntheticLambda8.f$0 = this;
        lottieDrawable$$ExternalSyntheticLambda8.f$1 = f;
        VarHandle.storeStoreFence();
        arrayList.add(lottieDrawable$$ExternalSyntheticLambda8);
    }

    public final void setMinAndMaxFrame(String str, String str2, boolean z) {
        LottieComposition lottieComposition = this.composition;
        if (lottieComposition == null) {
            ArrayList arrayList = this.lazyCompositionTasks;
            LottieDrawable$$ExternalSyntheticLambda2 lottieDrawable$$ExternalSyntheticLambda2 = new LottieDrawable$$ExternalSyntheticLambda2();
            lottieDrawable$$ExternalSyntheticLambda2.f$0 = this;
            lottieDrawable$$ExternalSyntheticLambda2.f$1 = str;
            lottieDrawable$$ExternalSyntheticLambda2.f$2 = str2;
            lottieDrawable$$ExternalSyntheticLambda2.f$3 = z;
            VarHandle.storeStoreFence();
            arrayList.add(lottieDrawable$$ExternalSyntheticLambda2);
            return;
        }
        Marker marker = lottieComposition.getMarker(str);
        if (marker == null) {
            Path$$ExternalSyntheticBUOutline0.m(Bundler$$ExternalSyntheticOutline0.m("Cannot find marker with name ", str, "."));
            return;
        }
        int i = (int) marker.startFrame;
        Marker marker2 = this.composition.getMarker(str2);
        if (marker2 != null) {
            setMinAndMaxFrame(i, (int) (marker2.startFrame + (z ? 1.0f : 0.0f)));
        } else {
            Path$$ExternalSyntheticBUOutline0.m(Bundler$$ExternalSyntheticOutline0.m("Cannot find marker with name ", str2, "."));
        }
    }

    public final void setMinAndMaxProgress(float f, float f2) {
        LottieComposition lottieComposition = this.composition;
        if (lottieComposition != null) {
            setMinAndMaxFrame((int) MiscUtils.lerp(lottieComposition.getStartFrame(), this.composition.getEndFrame(), f), (int) MiscUtils.lerp(this.composition.getStartFrame(), this.composition.getEndFrame(), f2));
            return;
        }
        ArrayList arrayList = this.lazyCompositionTasks;
        LottieDrawable$$ExternalSyntheticLambda11 lottieDrawable$$ExternalSyntheticLambda11 = new LottieDrawable$$ExternalSyntheticLambda11();
        lottieDrawable$$ExternalSyntheticLambda11.f$0 = this;
        lottieDrawable$$ExternalSyntheticLambda11.f$1 = f;
        lottieDrawable$$ExternalSyntheticLambda11.f$2 = f2;
        VarHandle.storeStoreFence();
        arrayList.add(lottieDrawable$$ExternalSyntheticLambda11);
    }

    public void setMinFrame(String str) {
        LottieComposition lottieComposition = this.composition;
        if (lottieComposition != null) {
            Marker marker = lottieComposition.getMarker(str);
            if (marker != null) {
                setMinFrame((int) marker.startFrame);
                return;
            } else {
                Path$$ExternalSyntheticBUOutline0.m(Bundler$$ExternalSyntheticOutline0.m("Cannot find marker with name ", str, "."));
                return;
            }
        }
        ArrayList arrayList = this.lazyCompositionTasks;
        LottieDrawable$$ExternalSyntheticLambda0 lottieDrawable$$ExternalSyntheticLambda0 = new LottieDrawable$$ExternalSyntheticLambda0(2);
        lottieDrawable$$ExternalSyntheticLambda0.f$0 = this;
        lottieDrawable$$ExternalSyntheticLambda0.f$1 = str;
        VarHandle.storeStoreFence();
        arrayList.add(lottieDrawable$$ExternalSyntheticLambda0);
    }

    public void setMinProgress(float f) {
        LottieComposition lottieComposition = this.composition;
        if (lottieComposition != null) {
            setMinFrame((int) MiscUtils.lerp(lottieComposition.getStartFrame(), this.composition.getEndFrame(), f));
            return;
        }
        ArrayList arrayList = this.lazyCompositionTasks;
        LottieDrawable$$ExternalSyntheticLambda8 lottieDrawable$$ExternalSyntheticLambda8 = new LottieDrawable$$ExternalSyntheticLambda8(0);
        lottieDrawable$$ExternalSyntheticLambda8.f$0 = this;
        lottieDrawable$$ExternalSyntheticLambda8.f$1 = f;
        VarHandle.storeStoreFence();
        arrayList.add(lottieDrawable$$ExternalSyntheticLambda8);
    }

    public void setOutlineMasksAndMattes(boolean z) {
        if (this.outlineMasksAndMattes == z) {
            return;
        }
        this.outlineMasksAndMattes = z;
        CompositionLayer compositionLayer = this.compositionLayer;
        if (compositionLayer != null) {
            compositionLayer.setOutlineMasksAndMattes(z);
        }
    }

    public void setPerformanceTrackingEnabled(boolean z) {
        this.performanceTrackingEnabled = z;
        LottieComposition lottieComposition = this.composition;
        if (lottieComposition != null) {
            lottieComposition.setPerformanceTrackingEnabled(z);
        }
    }

    public void setProgress(float f) {
        if (this.composition == null) {
            ArrayList arrayList = this.lazyCompositionTasks;
            LottieDrawable$$ExternalSyntheticLambda8 lottieDrawable$$ExternalSyntheticLambda8 = new LottieDrawable$$ExternalSyntheticLambda8(2);
            lottieDrawable$$ExternalSyntheticLambda8.f$0 = this;
            lottieDrawable$$ExternalSyntheticLambda8.f$1 = f;
            VarHandle.storeStoreFence();
            arrayList.add(lottieDrawable$$ExternalSyntheticLambda8);
            return;
        }
        if (L.traceEnabled) {
            L.beginSection("Drawable#setProgress");
        }
        LottieValueAnimator lottieValueAnimator = this.animator;
        LottieComposition lottieComposition = this.composition;
        lottieValueAnimator.setFrame(MiscUtils.lerp(lottieComposition.startFrame, lottieComposition.endFrame, f));
        if (L.traceEnabled) {
            L.endSection("Drawable#setProgress");
        }
    }

    public void setRenderMode(RenderMode renderMode) {
        this.renderMode = renderMode;
        computeRenderMode();
    }

    public void setRepeatCount(int i) {
        this.animator.setRepeatCount(i);
    }

    public void setRepeatMode(int i) {
        this.animator.setRepeatMode(i);
    }

    public void setSafeMode(boolean z) {
        this.safeMode = z;
    }

    public void setSpeed(float f) {
        this.animator.setSpeed(f);
    }

    @Deprecated
    public void setSystemAnimationsAreEnabled(Boolean bool) {
        this.systemAnimationsEnabled = bool.booleanValue();
    }

    public void setTextDelegate(TextDelegate textDelegate) {
    }

    public void setUseCompositionFrameRate(boolean z) {
        this.animator.setUseCompositionFrameRate(z);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        boolean zIsVisible = isVisible();
        boolean visible = super.setVisible(z, z2);
        OnVisibleAction onVisibleAction = OnVisibleAction.RESUME;
        if (z) {
            OnVisibleAction onVisibleAction2 = this.onVisibleAction;
            if (onVisibleAction2 == OnVisibleAction.PLAY) {
                playAnimation();
                return visible;
            }
            if (onVisibleAction2 == onVisibleAction) {
                resumeAnimation();
                return visible;
            }
        } else {
            if (this.animator.running) {
                pauseAnimation();
                this.onVisibleAction = onVisibleAction;
                return visible;
            }
            if (zIsVisible) {
                this.onVisibleAction = OnVisibleAction.NONE;
            }
        }
        return visible;
    }

    public final boolean shouldSetProgressBeforeDrawing() {
        LottieComposition lottieComposition = this.composition;
        if (lottieComposition == null) {
            return false;
        }
        float f = this.lastDrawnProgress;
        float animatedValueAbsolute = this.animator.getAnimatedValueAbsolute();
        this.lastDrawnProgress = animatedValueAbsolute;
        return Math.abs(animatedValueAbsolute - f) * lottieComposition.getDuration() >= 50.0f;
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        Drawable.Callback callback = getCallback();
        if ((callback instanceof View) && ((View) callback).isInEditMode()) {
            return;
        }
        playAnimation();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.lazyCompositionTasks.clear();
        LottieValueAnimator lottieValueAnimator = this.animator;
        lottieValueAnimator.removeFrameCallback(true);
        lottieValueAnimator.notifyEnd(lottieValueAnimator.isReversed());
        if (isVisible()) {
            return;
        }
        this.onVisibleAction = OnVisibleAction.NONE;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.unscheduleDrawable(this, runnable);
    }

    public final Bitmap updateBitmap(String str, Bitmap bitmap) {
        Bitmap bitmap2;
        ImageAssetManager imageAssetManager = getImageAssetManager();
        if (imageAssetManager == null) {
            Logger.warning("Cannot update bitmap. Most likely the drawable is not added to a View which prevents Lottie from getting a Context.");
            return null;
        }
        Map map = imageAssetManager.imageAssets;
        if (bitmap == null) {
            LottieImageAsset lottieImageAsset = (LottieImageAsset) map.get(str);
            bitmap2 = lottieImageAsset.getBitmap();
            lottieImageAsset.setBitmap(null);
        } else {
            Bitmap bitmap3 = ((LottieImageAsset) map.get(str)).getBitmap();
            imageAssetManager.putBitmap(bitmap, str);
            bitmap2 = bitmap3;
        }
        invalidateSelf();
        return bitmap2;
    }

    public void setMinFrame(int i) {
        if (this.composition == null) {
            ArrayList arrayList = this.lazyCompositionTasks;
            LottieDrawable$$ExternalSyntheticLambda10 lottieDrawable$$ExternalSyntheticLambda10 = new LottieDrawable$$ExternalSyntheticLambda10(2);
            lottieDrawable$$ExternalSyntheticLambda10.f$0 = this;
            lottieDrawable$$ExternalSyntheticLambda10.f$1 = i;
            VarHandle.storeStoreFence();
            arrayList.add(lottieDrawable$$ExternalSyntheticLambda10);
            return;
        }
        this.animator.setMinFrame(i);
    }

    public void setMaxFrame(int i) {
        if (this.composition == null) {
            ArrayList arrayList = this.lazyCompositionTasks;
            LottieDrawable$$ExternalSyntheticLambda10 lottieDrawable$$ExternalSyntheticLambda10 = new LottieDrawable$$ExternalSyntheticLambda10(1);
            lottieDrawable$$ExternalSyntheticLambda10.f$0 = this;
            lottieDrawable$$ExternalSyntheticLambda10.f$1 = i;
            VarHandle.storeStoreFence();
            arrayList.add(lottieDrawable$$ExternalSyntheticLambda10);
            return;
        }
        this.animator.setMaxFrame(i + 0.99f);
    }

    public void setMinAndMaxFrame(String str) {
        LottieComposition lottieComposition = this.composition;
        if (lottieComposition == null) {
            ArrayList arrayList = this.lazyCompositionTasks;
            LottieDrawable$$ExternalSyntheticLambda0 lottieDrawable$$ExternalSyntheticLambda0 = new LottieDrawable$$ExternalSyntheticLambda0(0);
            lottieDrawable$$ExternalSyntheticLambda0.f$0 = this;
            lottieDrawable$$ExternalSyntheticLambda0.f$1 = str;
            VarHandle.storeStoreFence();
            arrayList.add(lottieDrawable$$ExternalSyntheticLambda0);
            return;
        }
        Marker marker = lottieComposition.getMarker(str);
        if (marker != null) {
            int i = (int) marker.startFrame;
            setMinAndMaxFrame(i, ((int) marker.durationFrames) + i);
        } else {
            Path$$ExternalSyntheticBUOutline0.m(Bundler$$ExternalSyntheticOutline0.m("Cannot find marker with name ", str, "."));
        }
    }

    public final void setMinAndMaxFrame(int i, int i2) {
        if (this.composition == null) {
            ArrayList arrayList = this.lazyCompositionTasks;
            LottieDrawable$$ExternalSyntheticLambda12 lottieDrawable$$ExternalSyntheticLambda12 = new LottieDrawable$$ExternalSyntheticLambda12();
            lottieDrawable$$ExternalSyntheticLambda12.f$0 = this;
            lottieDrawable$$ExternalSyntheticLambda12.f$1 = i;
            lottieDrawable$$ExternalSyntheticLambda12.f$2 = i2;
            VarHandle.storeStoreFence();
            arrayList.add(lottieDrawable$$ExternalSyntheticLambda12);
            return;
        }
        this.animator.setMinAndMaxFrames(i, i2 + 0.99f);
    }
}
