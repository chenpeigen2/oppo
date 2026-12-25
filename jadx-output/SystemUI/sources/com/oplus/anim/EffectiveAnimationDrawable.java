package com.oplus.anim;

import android.animation.Animator;
import android.animation.ValueAnimator;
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
import android.text.TextUtils;
import android.util.Base64;
import android.view.Choreographer;
import android.view.View;
import android.widget.ImageView;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.oplus.anim.animation.LPaint;
import com.oplus.anim.manager.FontAssetManager;
import com.oplus.anim.manager.ImageAssetManager;
import com.oplus.anim.model.Font;
import com.oplus.anim.model.KeyPath;
import com.oplus.anim.model.Marker;
import com.oplus.anim.model.MutablePair;
import com.oplus.anim.model.animatable.AnimatableTransform;
import com.oplus.anim.model.layer.CompositionLayer;
import com.oplus.anim.model.layer.Layer;
import com.oplus.anim.parser.LayerParser;
import com.oplus.anim.parser.moshi.JsonReader;
import com.oplus.anim.utils.EffectiveValueAnimator;
import com.oplus.anim.utils.Logger;
import com.oplus.anim.utils.MiscUtils;
import com.oplus.anim.utils.Utils;
import com.oplus.anim.value.EffectiveValueCallback;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class EffectiveAnimationDrawable extends Drawable implements Drawable.Callback, Animatable {
    public int alpha;
    public final EffectiveValueAnimator animator;
    public Rect canvasClipBounds;
    public RectF canvasClipBoundsRectF;
    public boolean clipToCompositionBounds;
    public EffectiveAnimationComposition composition;
    public CompositionLayer compositionLayer;
    public String defaultFontFileExtension;
    public boolean enableMergePaths;
    public FontAssetManager fontAssetManager;
    public Map fontMap;
    public boolean ignoreSystemAnimationsDisabled;
    public ImageAssetManager imageAssetManager;
    public String imageAssetsFolder;
    public boolean isApplyingOpacityToLayersEnabled;
    public boolean isDirty;
    public final ArrayList lazyCompositionTasks;
    public boolean maintainOriginalImageBounds;
    public OnVisibleAction onVisibleAction;
    public boolean outlineMasksAndMattes;
    public boolean performanceTrackingEnabled;
    public final AnonymousClass1 progressUpdateListener;
    public RenderMode renderMode;
    public final Matrix renderingMatrix;
    public boolean safeMode;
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
    public boolean useSoftwareRendering;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.anim.EffectiveAnimationDrawable$1, reason: invalid class name */
    public final class AnonymousClass1 implements ValueAnimator.AnimatorUpdateListener {
        public /* synthetic */ EffectiveAnimationDrawable this$0;

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            EffectiveAnimationDrawable effectiveAnimationDrawable = this.this$0;
            CompositionLayer compositionLayer = effectiveAnimationDrawable.compositionLayer;
            if (compositionLayer != null) {
                compositionLayer.setProgress(effectiveAnimationDrawable.animator.getAnimatedValueAbsolute());
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface LazyCompositionTask {
        void run();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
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

    public EffectiveAnimationDrawable() {
        EffectiveValueAnimator effectiveValueAnimator = new EffectiveValueAnimator();
        effectiveValueAnimator.updateListeners = new CopyOnWriteArraySet();
        effectiveValueAnimator.listeners = new CopyOnWriteArraySet();
        effectiveValueAnimator.pauseListeners = new CopyOnWriteArraySet();
        effectiveValueAnimator.createCallers = "";
        effectiveValueAnimator.speed = 1.0f;
        effectiveValueAnimator.speedReversedForRepeatMode = false;
        effectiveValueAnimator.lastFrameTimeNs = 0L;
        effectiveValueAnimator.frameRaw = 0.0f;
        effectiveValueAnimator.frame = 0.0f;
        effectiveValueAnimator.repeatCount = 0;
        effectiveValueAnimator.minFrame = -2.1474836E9f;
        effectiveValueAnimator.maxFrame = 2.1474836E9f;
        effectiveValueAnimator.running = false;
        effectiveValueAnimator.useCompositionFrameRate = false;
        effectiveValueAnimator.createCallers = Utils.getCallers();
        this.animator = effectiveValueAnimator;
        this.systemAnimationsEnabled = true;
        this.ignoreSystemAnimationsDisabled = false;
        this.safeMode = false;
        this.onVisibleAction = OnVisibleAction.NONE;
        this.lazyCompositionTasks = new ArrayList();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.progressUpdateListener = anonymousClass1;
        this.maintainOriginalImageBounds = false;
        this.clipToCompositionBounds = true;
        this.alpha = 255;
        this.renderMode = RenderMode.AUTOMATIC;
        this.useSoftwareRendering = false;
        this.renderingMatrix = new Matrix();
        this.isDirty = false;
        effectiveValueAnimator.addUpdateListener(anonymousClass1);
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
                Logger.warning("EffectiveAnimationDrawable must be inside of a view for images to work.");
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

    private ImageAssetManager getImageAssetManager() {
        Context context;
        ImageAssetManager imageAssetManager = this.imageAssetManager;
        if (imageAssetManager != null && (((context = getContext()) != null || imageAssetManager.context != null) && !imageAssetManager.context.equals(context))) {
            this.imageAssetManager = null;
        }
        if (this.imageAssetManager == null) {
            Drawable.Callback callback = getCallback();
            String str = this.imageAssetsFolder;
            Map<String, EffectiveImageAsset> images = this.composition.getImages();
            ImageAssetManager imageAssetManager2 = new ImageAssetManager();
            if (TextUtils.isEmpty(str) || str.charAt(str.length() - 1) == '/') {
                imageAssetManager2.imagesFolder = str;
            } else {
                imageAssetManager2.imagesFolder = str.concat("/");
            }
            imageAssetManager2.imageAssets = images;
            imageAssetManager2.setDelegate(null);
            if (callback instanceof View) {
                imageAssetManager2.context = ((View) callback).getContext().getApplicationContext();
            } else {
                Logger.warning("EffectiveAnimationDrawable must be inside of a view for images to work.");
                imageAssetManager2.context = null;
            }
            VarHandle.storeStoreFence();
            this.imageAssetManager = imageAssetManager2;
        }
        return this.imageAssetManager;
    }

    public final void addValueCallback(KeyPath keyPath, Object obj, EffectiveValueCallback effectiveValueCallback) {
        List list;
        CompositionLayer compositionLayer = this.compositionLayer;
        if (compositionLayer == null) {
            ArrayList arrayList = this.lazyCompositionTasks;
            EffectiveAnimationDrawable$$ExternalSyntheticLambda3 effectiveAnimationDrawable$$ExternalSyntheticLambda3 = new EffectiveAnimationDrawable$$ExternalSyntheticLambda3();
            effectiveAnimationDrawable$$ExternalSyntheticLambda3.f$0 = this;
            effectiveAnimationDrawable$$ExternalSyntheticLambda3.f$1 = keyPath;
            effectiveAnimationDrawable$$ExternalSyntheticLambda3.f$2 = obj;
            effectiveAnimationDrawable$$ExternalSyntheticLambda3.f$3 = effectiveValueCallback;
            VarHandle.storeStoreFence();
            arrayList.add(effectiveAnimationDrawable$$ExternalSyntheticLambda3);
            return;
        }
        boolean zIsEmpty = true;
        if (keyPath == KeyPath.COMPOSITION) {
            compositionLayer.addValueCallback(effectiveValueCallback, obj);
        } else if (keyPath.getResolvedElement() != null) {
            keyPath.getResolvedElement().addValueCallback(effectiveValueCallback, obj);
        } else {
            if (this.compositionLayer == null) {
                Logger.warning("Cannot resolve KeyPath. Composition is not set yet.");
                list = Collections.EMPTY_LIST;
            } else {
                ArrayList arrayList2 = new ArrayList();
                this.compositionLayer.resolveKeyPath(keyPath, 0, arrayList2, new KeyPath(new String[0]));
                list = arrayList2;
            }
            for (int i = 0; i < list.size(); i++) {
                ((KeyPath) list.get(i)).getResolvedElement().addValueCallback(effectiveValueCallback, obj);
            }
            zIsEmpty = true ^ list.isEmpty();
        }
        if (zIsEmpty) {
            invalidateSelf();
            if (obj == EffectiveAnimationProperty.TIME_REMAP) {
                setProgress(getProgress());
            }
        }
    }

    public final boolean animationsEnabled() {
        return this.systemAnimationsEnabled || this.ignoreSystemAnimationsDisabled;
    }

    public final void buildCompositionLayer() {
        EffectiveAnimationComposition effectiveAnimationComposition = this.composition;
        if (effectiveAnimationComposition == null) {
            return;
        }
        JsonReader.Options options = LayerParser.NAMES;
        Rect bounds = effectiveAnimationComposition.getBounds();
        List list = Collections.EMPTY_LIST;
        CompositionLayer compositionLayer = new CompositionLayer(this, new Layer(list, effectiveAnimationComposition, "__container", -1L, Layer.LayerType.PRE_COMP, -1L, null, list, new AnimatableTransform(null, null, null, null, null, null, null, null, null), 0, 0, 0, 0.0f, 0.0f, bounds.width(), bounds.height(), null, null, list, Layer.MatteType.NONE, null, false, null, null), effectiveAnimationComposition.getLayers(), effectiveAnimationComposition);
        this.compositionLayer = compositionLayer;
        if (this.outlineMasksAndMattes) {
            compositionLayer.setOutlineMasksAndMattes(true);
        }
        this.compositionLayer.setClipToCompositionBounds(this.clipToCompositionBounds);
    }

    public final void clearComposition() {
        EffectiveValueAnimator effectiveValueAnimator = this.animator;
        if (effectiveValueAnimator.running) {
            effectiveValueAnimator.cancel();
            if (!isVisible()) {
                this.onVisibleAction = OnVisibleAction.NONE;
            }
        }
        this.composition = null;
        this.compositionLayer = null;
        this.imageAssetManager = null;
        EffectiveValueAnimator effectiveValueAnimator2 = this.animator;
        effectiveValueAnimator2.composition = null;
        effectiveValueAnimator2.minFrame = -2.1474836E9f;
        effectiveValueAnimator2.maxFrame = 2.1474836E9f;
        invalidateSelf();
    }

    public final void computeRenderMode() {
        EffectiveAnimationComposition effectiveAnimationComposition = this.composition;
        if (effectiveAnimationComposition == null) {
            return;
        }
        RenderMode renderMode = this.renderMode;
        int maskAndMatteCount = effectiveAnimationComposition.getMaskAndMatteCount();
        int iOrdinal = renderMode.ordinal();
        boolean z = false;
        if (iOrdinal != 1 && (iOrdinal == 2 || maskAndMatteCount > 4)) {
            z = true;
        }
        this.useSoftwareRendering = z;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        L.beginSection("Drawable#draw");
        boolean z = this.safeMode;
        boolean z2 = this.useSoftwareRendering;
        if (z) {
            try {
                if (z2) {
                    renderAndDrawAsBitmap(canvas, this.compositionLayer);
                } else {
                    drawDirectlyToCanvas(canvas);
                }
            } catch (Throwable unused) {
                Logger.INSTANCE.getClass();
            }
        } else if (z2) {
            renderAndDrawAsBitmap(canvas, this.compositionLayer);
        } else {
            drawDirectlyToCanvas(canvas);
        }
        this.isDirty = false;
        L.endSection("Drawable#draw");
    }

    public final void drawDirectlyToCanvas(Canvas canvas) {
        CompositionLayer compositionLayer = this.compositionLayer;
        EffectiveAnimationComposition effectiveAnimationComposition = this.composition;
        if (compositionLayer == null || effectiveAnimationComposition == null) {
            return;
        }
        this.renderingMatrix.reset();
        if (!getBounds().isEmpty()) {
            this.renderingMatrix.preScale(r2.width() / effectiveAnimationComposition.getBounds().width(), r2.height() / effectiveAnimationComposition.getBounds().height());
            this.renderingMatrix.preTranslate(r2.left, r2.top);
        }
        compositionLayer.draw(canvas, this.renderingMatrix, this.alpha);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.alpha;
    }

    public final Bitmap getBitmapForId(String str) {
        ImageAssetManager imageAssetManager = getImageAssetManager();
        if (imageAssetManager != null) {
            String str2 = imageAssetManager.imagesFolder;
            EffectiveImageAsset effectiveImageAsset = (EffectiveImageAsset) imageAssetManager.imageAssets.get(str);
            if (effectiveImageAsset != null) {
                Bitmap bitmap = effectiveImageAsset.getBitmap();
                if (bitmap != null) {
                    return bitmap;
                }
                Context context = imageAssetManager.context;
                if (context != null) {
                    String fileName = effectiveImageAsset.getFileName();
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inScaled = true;
                    options.inDensity = 160;
                    if (!fileName.startsWith("data:") || fileName.indexOf("base64,") <= 0) {
                        try {
                            if (TextUtils.isEmpty(str2)) {
                                Logger.warning("Set non folder.");
                                return null;
                            }
                            Logger.warning("bitmapForId filename = " + fileName + ";imagesFolder = " + str2);
                            try {
                                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(context.getAssets().open(str2 + fileName), null, options);
                                if (bitmapDecodeStream == null) {
                                    Logger.warning("Decoded image `" + str + "` is null.");
                                    return null;
                                }
                                int width = effectiveImageAsset.getWidth();
                                int height = effectiveImageAsset.getHeight();
                                Utils.AnonymousClass1 anonymousClass1 = Utils.threadLocalPathMeasure;
                                if (bitmapDecodeStream.getWidth() != width || bitmapDecodeStream.getHeight() != height) {
                                    Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeStream, width, height, true);
                                    bitmapDecodeStream.recycle();
                                    bitmapDecodeStream = bitmapCreateScaledBitmap;
                                }
                                imageAssetManager.putBitmap(bitmapDecodeStream, str);
                                return bitmapDecodeStream;
                            } catch (IllegalArgumentException e) {
                                Logger.warning("Unable to decode image `" + str + "`.", e);
                            }
                        } catch (IOException e2) {
                            Logger.warning("Unable to open asset.", e2);
                        }
                    } else {
                        try {
                            byte[] bArrDecode = Base64.decode(fileName.substring(fileName.indexOf(44) + 1), 0);
                            Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options);
                            imageAssetManager.putBitmap(bitmapDecodeByteArray, str);
                            return bitmapDecodeByteArray;
                        } catch (IllegalArgumentException e3) {
                            Logger.warning("data URL did not have correct base64 format.", e3);
                        }
                    }
                }
            }
        }
        return null;
    }

    public boolean getClipToCompositionBounds() {
        return this.clipToCompositionBounds;
    }

    public EffectiveAnimationComposition getComposition() {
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
        EffectiveAnimationComposition effectiveAnimationComposition = this.composition;
        if (effectiveAnimationComposition == null) {
            return -1;
        }
        return effectiveAnimationComposition.getBounds().height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        EffectiveAnimationComposition effectiveAnimationComposition = this.composition;
        if (effectiveAnimationComposition == null) {
            return -1;
        }
        return effectiveAnimationComposition.getBounds().width();
    }

    public boolean getMaintainOriginalImageBounds() {
        return this.maintainOriginalImageBounds;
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
        EffectiveAnimationComposition effectiveAnimationComposition = this.composition;
        if (effectiveAnimationComposition != null) {
            return effectiveAnimationComposition.getPerformanceTracker();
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

    public final boolean isAnimating() {
        EffectiveValueAnimator effectiveValueAnimator = this.animator;
        if (effectiveValueAnimator == null) {
            return false;
        }
        return effectiveValueAnimator.running;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return isAnimating();
    }

    public final void pauseAnimation() {
        this.lazyCompositionTasks.clear();
        EffectiveValueAnimator effectiveValueAnimator = this.animator;
        effectiveValueAnimator.removeFrameCallback(true);
        effectiveValueAnimator.markEnd();
        Iterator it = ((CopyOnWriteArraySet) effectiveValueAnimator.pauseListeners).iterator();
        while (it.hasNext()) {
            ((Animator.AnimatorPauseListener) it.next()).onAnimationPause(effectiveValueAnimator);
        }
        if (isVisible()) {
            return;
        }
        this.onVisibleAction = OnVisibleAction.NONE;
    }

    public final void playAnimation() {
        if (this.compositionLayer == null) {
            ArrayList arrayList = this.lazyCompositionTasks;
            EffectiveAnimationDrawable$$ExternalSyntheticLambda5 effectiveAnimationDrawable$$ExternalSyntheticLambda5 = new EffectiveAnimationDrawable$$ExternalSyntheticLambda5(0);
            effectiveAnimationDrawable$$ExternalSyntheticLambda5.f$0 = this;
            VarHandle.storeStoreFence();
            arrayList.add(effectiveAnimationDrawable$$ExternalSyntheticLambda5);
            return;
        }
        computeRenderMode();
        boolean zAnimationsEnabled = animationsEnabled();
        OnVisibleAction onVisibleAction = OnVisibleAction.NONE;
        if (zAnimationsEnabled || getRepeatCount() == 0) {
            if (isVisible()) {
                EffectiveValueAnimator effectiveValueAnimator = this.animator;
                effectiveValueAnimator.running = true;
                effectiveValueAnimator.markStart();
                boolean zIsReversed = effectiveValueAnimator.isReversed();
                Iterator it = ((CopyOnWriteArraySet) effectiveValueAnimator.listeners).iterator();
                while (it.hasNext()) {
                    ((Animator.AnimatorListener) it.next()).onAnimationStart(effectiveValueAnimator, zIsReversed);
                }
                effectiveValueAnimator.setFrame((int) (effectiveValueAnimator.isReversed() ? effectiveValueAnimator.getMaxFrame() : effectiveValueAnimator.getMinFrame()));
                effectiveValueAnimator.lastFrameTimeNs = 0L;
                effectiveValueAnimator.repeatCount = 0;
                if (effectiveValueAnimator.running) {
                    effectiveValueAnimator.removeFrameCallback(false);
                    Choreographer.getInstance().postFrameCallback(effectiveValueAnimator);
                }
                this.onVisibleAction = onVisibleAction;
            } else {
                this.onVisibleAction = OnVisibleAction.PLAY;
            }
        }
        if (animationsEnabled()) {
            return;
        }
        setFrame((int) (getSpeed() < 0.0f ? getMinFrame() : getMaxFrame()));
        EffectiveValueAnimator effectiveValueAnimator2 = this.animator;
        effectiveValueAnimator2.removeFrameCallback(true);
        effectiveValueAnimator2.markEnd();
        effectiveValueAnimator2.notifyEnd(effectiveValueAnimator2.isReversed());
        if (isVisible()) {
            return;
        }
        this.onVisibleAction = onVisibleAction;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void renderAndDrawAsBitmap(android.graphics.Canvas r10, com.oplus.anim.model.layer.CompositionLayer r11) {
        /*
            Method dump skipped, instructions count: 430
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.anim.EffectiveAnimationDrawable.renderAndDrawAsBitmap(android.graphics.Canvas, com.oplus.anim.model.layer.CompositionLayer):void");
    }

    public final void resumeAnimation() {
        if (this.compositionLayer == null) {
            ArrayList arrayList = this.lazyCompositionTasks;
            EffectiveAnimationDrawable$$ExternalSyntheticLambda5 effectiveAnimationDrawable$$ExternalSyntheticLambda5 = new EffectiveAnimationDrawable$$ExternalSyntheticLambda5(1);
            effectiveAnimationDrawable$$ExternalSyntheticLambda5.f$0 = this;
            VarHandle.storeStoreFence();
            arrayList.add(effectiveAnimationDrawable$$ExternalSyntheticLambda5);
            return;
        }
        computeRenderMode();
        boolean zAnimationsEnabled = animationsEnabled();
        OnVisibleAction onVisibleAction = OnVisibleAction.NONE;
        if (zAnimationsEnabled || getRepeatCount() == 0) {
            if (isVisible()) {
                EffectiveValueAnimator effectiveValueAnimator = this.animator;
                effectiveValueAnimator.running = true;
                effectiveValueAnimator.removeFrameCallback(false);
                Choreographer.getInstance().postFrameCallback(effectiveValueAnimator);
                effectiveValueAnimator.lastFrameTimeNs = 0L;
                if (effectiveValueAnimator.isReversed() && effectiveValueAnimator.getFrame() == effectiveValueAnimator.getMinFrame()) {
                    effectiveValueAnimator.setFrame(effectiveValueAnimator.getMaxFrame());
                } else if (!effectiveValueAnimator.isReversed() && effectiveValueAnimator.getFrame() == effectiveValueAnimator.getMaxFrame()) {
                    effectiveValueAnimator.setFrame(effectiveValueAnimator.getMinFrame());
                }
                effectiveValueAnimator.markStart();
                Iterator it = ((CopyOnWriteArraySet) effectiveValueAnimator.pauseListeners).iterator();
                while (it.hasNext()) {
                    ((Animator.AnimatorPauseListener) it.next()).onAnimationResume(effectiveValueAnimator);
                }
                this.onVisibleAction = onVisibleAction;
            } else {
                this.onVisibleAction = OnVisibleAction.RESUME;
            }
        }
        if (animationsEnabled()) {
            return;
        }
        setFrame((int) (getSpeed() < 0.0f ? getMinFrame() : getMaxFrame()));
        EffectiveValueAnimator effectiveValueAnimator2 = this.animator;
        effectiveValueAnimator2.removeFrameCallback(true);
        effectiveValueAnimator2.markEnd();
        effectiveValueAnimator2.notifyEnd(effectiveValueAnimator2.isReversed());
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

    public boolean setComposition(EffectiveAnimationComposition effectiveAnimationComposition) {
        if (this.composition == effectiveAnimationComposition) {
            return false;
        }
        this.isDirty = true;
        clearComposition();
        this.composition = effectiveAnimationComposition;
        buildCompositionLayer();
        this.animator.setComposition(effectiveAnimationComposition);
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
        effectiveAnimationComposition.setPerformanceTrackingEnabled(this.performanceTrackingEnabled);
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
        EffectiveAnimationDrawable$$ExternalSyntheticLambda4 effectiveAnimationDrawable$$ExternalSyntheticLambda4 = new EffectiveAnimationDrawable$$ExternalSyntheticLambda4(0);
        effectiveAnimationDrawable$$ExternalSyntheticLambda4.f$0 = this;
        effectiveAnimationDrawable$$ExternalSyntheticLambda4.f$1 = i;
        VarHandle.storeStoreFence();
        arrayList.add(effectiveAnimationDrawable$$ExternalSyntheticLambda4);
    }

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
        EffectiveAnimationComposition effectiveAnimationComposition = this.composition;
        if (effectiveAnimationComposition != null) {
            Marker marker = effectiveAnimationComposition.getMarker(str);
            if (marker != null) {
                setMaxFrame((int) (marker.startFrame + marker.durationFrames));
                return;
            } else {
                Path$$ExternalSyntheticBUOutline0.m(Bundler$$ExternalSyntheticOutline0.m("Cannot find marker with name ", str, "."));
                return;
            }
        }
        ArrayList arrayList = this.lazyCompositionTasks;
        EffectiveAnimationDrawable$$ExternalSyntheticLambda0 effectiveAnimationDrawable$$ExternalSyntheticLambda0 = new EffectiveAnimationDrawable$$ExternalSyntheticLambda0(0);
        effectiveAnimationDrawable$$ExternalSyntheticLambda0.f$0 = this;
        effectiveAnimationDrawable$$ExternalSyntheticLambda0.f$1 = str;
        VarHandle.storeStoreFence();
        arrayList.add(effectiveAnimationDrawable$$ExternalSyntheticLambda0);
    }

    public void setMaxProgress(float f) {
        EffectiveAnimationComposition effectiveAnimationComposition = this.composition;
        if (effectiveAnimationComposition != null) {
            this.animator.setMaxFrame(MiscUtils.lerp(effectiveAnimationComposition.getStartFrame(), this.composition.getEndFrame(), f));
            return;
        }
        ArrayList arrayList = this.lazyCompositionTasks;
        EffectiveAnimationDrawable$$ExternalSyntheticLambda1 effectiveAnimationDrawable$$ExternalSyntheticLambda1 = new EffectiveAnimationDrawable$$ExternalSyntheticLambda1(2);
        effectiveAnimationDrawable$$ExternalSyntheticLambda1.f$0 = this;
        effectiveAnimationDrawable$$ExternalSyntheticLambda1.f$1 = f;
        VarHandle.storeStoreFence();
        arrayList.add(effectiveAnimationDrawable$$ExternalSyntheticLambda1);
    }

    public void setMinAndMaxFrame(String str) {
        EffectiveAnimationComposition effectiveAnimationComposition = this.composition;
        if (effectiveAnimationComposition == null) {
            ArrayList arrayList = this.lazyCompositionTasks;
            EffectiveAnimationDrawable$$ExternalSyntheticLambda0 effectiveAnimationDrawable$$ExternalSyntheticLambda0 = new EffectiveAnimationDrawable$$ExternalSyntheticLambda0(1);
            effectiveAnimationDrawable$$ExternalSyntheticLambda0.f$0 = this;
            effectiveAnimationDrawable$$ExternalSyntheticLambda0.f$1 = str;
            VarHandle.storeStoreFence();
            arrayList.add(effectiveAnimationDrawable$$ExternalSyntheticLambda0);
            return;
        }
        Marker marker = effectiveAnimationComposition.getMarker(str);
        if (marker == null) {
            Path$$ExternalSyntheticBUOutline0.m(Bundler$$ExternalSyntheticOutline0.m("Cannot find marker with name ", str, "."));
        } else {
            int i = (int) marker.startFrame;
            setMinAndMaxFrame(i, ((int) marker.durationFrames) + i);
        }
    }

    public void setMinFrame(String str) {
        EffectiveAnimationComposition effectiveAnimationComposition = this.composition;
        if (effectiveAnimationComposition != null) {
            Marker marker = effectiveAnimationComposition.getMarker(str);
            if (marker != null) {
                setMinFrame((int) marker.startFrame);
                return;
            } else {
                Path$$ExternalSyntheticBUOutline0.m(Bundler$$ExternalSyntheticOutline0.m("Cannot find marker with name ", str, "."));
                return;
            }
        }
        ArrayList arrayList = this.lazyCompositionTasks;
        EffectiveAnimationDrawable$$ExternalSyntheticLambda0 effectiveAnimationDrawable$$ExternalSyntheticLambda0 = new EffectiveAnimationDrawable$$ExternalSyntheticLambda0(2);
        effectiveAnimationDrawable$$ExternalSyntheticLambda0.f$0 = this;
        effectiveAnimationDrawable$$ExternalSyntheticLambda0.f$1 = str;
        VarHandle.storeStoreFence();
        arrayList.add(effectiveAnimationDrawable$$ExternalSyntheticLambda0);
    }

    public void setMinProgress(float f) {
        EffectiveAnimationComposition effectiveAnimationComposition = this.composition;
        if (effectiveAnimationComposition != null) {
            setMinFrame((int) MiscUtils.lerp(effectiveAnimationComposition.getStartFrame(), this.composition.getEndFrame(), f));
            return;
        }
        ArrayList arrayList = this.lazyCompositionTasks;
        EffectiveAnimationDrawable$$ExternalSyntheticLambda1 effectiveAnimationDrawable$$ExternalSyntheticLambda1 = new EffectiveAnimationDrawable$$ExternalSyntheticLambda1(1);
        effectiveAnimationDrawable$$ExternalSyntheticLambda1.f$0 = this;
        effectiveAnimationDrawable$$ExternalSyntheticLambda1.f$1 = f;
        VarHandle.storeStoreFence();
        arrayList.add(effectiveAnimationDrawable$$ExternalSyntheticLambda1);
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
        EffectiveAnimationComposition effectiveAnimationComposition = this.composition;
        if (effectiveAnimationComposition != null) {
            effectiveAnimationComposition.setPerformanceTrackingEnabled(z);
        }
    }

    public void setProgress(float f) {
        if (this.composition != null) {
            L.beginSection("Drawable#setProgress");
            EffectiveValueAnimator effectiveValueAnimator = this.animator;
            EffectiveAnimationComposition effectiveAnimationComposition = this.composition;
            effectiveValueAnimator.setFrame(MiscUtils.lerp(effectiveAnimationComposition.startFrame, effectiveAnimationComposition.endFrame, f));
            L.endSection("Drawable#setProgress");
            return;
        }
        ArrayList arrayList = this.lazyCompositionTasks;
        EffectiveAnimationDrawable$$ExternalSyntheticLambda1 effectiveAnimationDrawable$$ExternalSyntheticLambda1 = new EffectiveAnimationDrawable$$ExternalSyntheticLambda1(0);
        effectiveAnimationDrawable$$ExternalSyntheticLambda1.f$0 = this;
        effectiveAnimationDrawable$$ExternalSyntheticLambda1.f$1 = f;
        VarHandle.storeStoreFence();
        arrayList.add(effectiveAnimationDrawable$$ExternalSyntheticLambda1);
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
        EffectiveValueAnimator effectiveValueAnimator = this.animator;
        effectiveValueAnimator.removeFrameCallback(true);
        effectiveValueAnimator.markEnd();
        effectiveValueAnimator.notifyEnd(effectiveValueAnimator.isReversed());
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

    public void setMinFrame(int i) {
        if (this.composition == null) {
            ArrayList arrayList = this.lazyCompositionTasks;
            EffectiveAnimationDrawable$$ExternalSyntheticLambda4 effectiveAnimationDrawable$$ExternalSyntheticLambda4 = new EffectiveAnimationDrawable$$ExternalSyntheticLambda4(2);
            effectiveAnimationDrawable$$ExternalSyntheticLambda4.f$0 = this;
            effectiveAnimationDrawable$$ExternalSyntheticLambda4.f$1 = i;
            VarHandle.storeStoreFence();
            arrayList.add(effectiveAnimationDrawable$$ExternalSyntheticLambda4);
            return;
        }
        this.animator.setMinFrame(i);
    }

    public void setMaxFrame(int i) {
        if (this.composition == null) {
            ArrayList arrayList = this.lazyCompositionTasks;
            EffectiveAnimationDrawable$$ExternalSyntheticLambda4 effectiveAnimationDrawable$$ExternalSyntheticLambda4 = new EffectiveAnimationDrawable$$ExternalSyntheticLambda4(1);
            effectiveAnimationDrawable$$ExternalSyntheticLambda4.f$0 = this;
            effectiveAnimationDrawable$$ExternalSyntheticLambda4.f$1 = i;
            VarHandle.storeStoreFence();
            arrayList.add(effectiveAnimationDrawable$$ExternalSyntheticLambda4);
            return;
        }
        this.animator.setMaxFrame(i + 0.99f);
    }

    public final void setMinAndMaxFrame(int i, int i2) {
        if (this.composition == null) {
            ArrayList arrayList = this.lazyCompositionTasks;
            EffectiveAnimationDrawable$$ExternalSyntheticLambda12 effectiveAnimationDrawable$$ExternalSyntheticLambda12 = new EffectiveAnimationDrawable$$ExternalSyntheticLambda12();
            effectiveAnimationDrawable$$ExternalSyntheticLambda12.f$0 = this;
            effectiveAnimationDrawable$$ExternalSyntheticLambda12.f$1 = i;
            effectiveAnimationDrawable$$ExternalSyntheticLambda12.f$2 = i2;
            VarHandle.storeStoreFence();
            arrayList.add(effectiveAnimationDrawable$$ExternalSyntheticLambda12);
            return;
        }
        this.animator.setMinAndMaxFrames(i, i2 + 0.99f);
    }
}
