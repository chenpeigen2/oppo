package androidx.compose.ui.graphics.layer;

import android.graphics.Outline;
import android.graphics.RectF;
import android.os.Build;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RoundRectKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.ui.graphics.AndroidPaint_androidKt;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.BlendMode;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.ClipOp;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.Paint;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.RenderEffect;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScopeKt$asDrawTransform$1;
import androidx.compose.ui.graphics.drawscope.DrawContextKt;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import com.coe.expr.Expressions$28$$ExternalSyntheticBUOutline0;
import java.util.Locale;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ULong;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class GraphicsLayer {
    public static final Companion Companion = new Companion();
    private static final LayerSnapshotImpl SnapshotImpl;
    private Outline androidOutline;
    private final ChildLayerDependenciesTracker childDependenciesTracker;
    public boolean clip;
    private final GraphicsLayerImpl impl;
    private androidx.compose.ui.graphics.Outline internalOutline;
    public boolean isReleased;
    private Path outlinePath;
    public int parentLayerUsages;
    private RectF pathBounds;
    public long pivotOffset;
    private Path roundRectClipPath;
    public float roundRectCornerRadius;
    public long roundRectOutlineSize;
    public long roundRectOutlineTopLeft;
    public long size;
    private CanvasDrawScope softwareDrawScope;
    private Paint softwareLayerPaint;
    public long topLeft;
    public boolean usePathForClip;
    private Density density = DrawContextKt.getDefaultDensity();
    private LayoutDirection layoutDirection = LayoutDirection.Ltr;
    private Function1 drawBlock = new Function1() { // from class: androidx.compose.ui.graphics.layer.GraphicsLayer$drawBlock$1
        @Override // kotlin.jvm.functions.Function1
        public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return Unit.INSTANCE;
        }
    };
    private final Function1 clipDrawBlock = new Function1() { // from class: androidx.compose.ui.graphics.layer.GraphicsLayer$clipDrawBlock$1
        {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            DrawScope drawScope = (DrawScope) obj;
            Path path = this.this$0.outlinePath;
            GraphicsLayer graphicsLayer = this.this$0;
            if (graphicsLayer.usePathForClip && graphicsLayer.getClip() && path != null) {
                GraphicsLayer graphicsLayer2 = this.this$0;
                int iM2993getIntersectrtfAjoo = ClipOp.Companion.m2993getIntersectrtfAjoo();
                CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$1 = (CanvasDrawScope$drawContext$1) drawScope.getDrawContext();
                long jMo3235getSizeNHjbRc = canvasDrawScope$drawContext$1.mo3235getSizeNHjbRc();
                canvasDrawScope$drawContext$1.getCanvas().save();
                try {
                    ((CanvasDrawScopeKt$asDrawTransform$1) canvasDrawScope$drawContext$1.getTransform()).mo3237clipPathmtrdDE(path, iM2993getIntersectrtfAjoo);
                    graphicsLayer2.drawWithChildTracking(drawScope);
                } finally {
                    ChangeSize$$ExternalSyntheticOutline0.m(canvasDrawScope$drawContext$1, jMo3235getSizeNHjbRc);
                }
            } else {
                this.this$0.drawWithChildTracking(drawScope);
            }
            return Unit.INSTANCE;
        }
    };
    public boolean outlineDirty = true;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.ui.graphics.layer.GraphicsLayer$toImageBitmap$1, reason: invalid class name */
    /* loaded from: classes5.dex */
    final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GraphicsLayer.this.toImageBitmap(this);
        }
    }

    static {
        SnapshotImpl = Intrinsics.areEqual(Build.FINGERPRINT.toLowerCase(Locale.ROOT), "robolectric") ? LayerSnapshotV21.INSTANCE : LayerSnapshotV28.INSTANCE;
    }

    public GraphicsLayer(GraphicsLayerImpl graphicsLayerImpl) {
        this.impl = graphicsLayerImpl;
        Offset.Companion companion = Offset.Companion;
        this.roundRectOutlineTopLeft = companion.m2843getZeroF1C5BW0();
        this.roundRectOutlineSize = Size.Companion.m2878getUnspecifiedNHjbRc();
        this.childDependenciesTracker = new ChildLayerDependenciesTracker();
        graphicsLayerImpl.setClip(false);
        this.topLeft = IntOffset.Companion.m4554getZeronOccac();
        this.size = IntSize.Companion.m4577getZeroYbymL2g();
        this.pivotOffset = companion.m2842getUnspecifiedF1C5BW0();
    }

    public static /* synthetic */ void getClip$annotations() {
    }

    /* renamed from: setSize-ozmzZPI, reason: not valid java name */
    private final void m3267setSizeozmzZPI(long j) {
        if (IntSize.m4575equalsimpl0(this.size, j)) {
            return;
        }
        this.size = j;
        long j2 = this.topLeft;
        ((GraphicsLayerV29) this.impl).m3295setPositionH0pRuoY((int) (j2 >> 32), (int) (j2 & 4294967295L), j);
        if (this.roundRectOutlineSize == 9205357640488583168L) {
            this.outlineDirty = true;
            configureOutlineAndClip();
        }
    }

    public final void configureOutlineAndClip() {
        if (this.outlineDirty) {
            if (this.clip || getShadowElevation() > 0.0f) {
                Path path = this.outlinePath;
                if (path != null) {
                    RectF rectF = this.pathBounds;
                    if (rectF == null) {
                        rectF = new RectF();
                        this.pathBounds = rectF;
                    }
                    if (!(path instanceof AndroidPath)) {
                        Expressions$28$$ExternalSyntheticBUOutline0.m("Unable to obtain android.graphics.Path");
                        return;
                    }
                    ((AndroidPath) path).getInternalPath().computeBounds(rectF, false);
                    Outline outline = this.androidOutline;
                    if (outline == null) {
                        outline = new Outline();
                        this.androidOutline = outline;
                    }
                    OutlineVerificationHelper.INSTANCE.setPath(outline, path);
                    this.usePathForClip = !outline.canClip();
                    this.outlinePath = path;
                    outline.setAlpha(getAlpha());
                    this.impl.mo3291setOutlineO0kMr_c(outline, (4294967295L & Math.round(rectF.height())) | (Math.round(rectF.width()) << 32));
                    if (this.usePathForClip && this.clip) {
                        this.impl.setClip(false);
                        ((GraphicsLayerV29) this.impl).discardDisplayList();
                    } else {
                        this.impl.setClip(this.clip);
                    }
                } else {
                    this.impl.setClip(this.clip);
                    Size.Companion.m2879getZeroNHjbRc();
                    Outline outline2 = this.androidOutline;
                    if (outline2 == null) {
                        outline2 = new Outline();
                        this.androidOutline = outline2;
                    }
                    Outline outline3 = outline2;
                    long jM4581toSizeozmzZPI = IntSizeKt.m4581toSizeozmzZPI(this.size);
                    long j = this.roundRectOutlineTopLeft;
                    long j2 = this.roundRectOutlineSize;
                    long j3 = j2 == 9205357640488583168L ? jM4581toSizeozmzZPI : j2;
                    int i = (int) (j >> 32);
                    int i2 = (int) (j & 4294967295L);
                    outline3.setRoundRect(Math.round(Float.intBitsToFloat(i)), Math.round(Float.intBitsToFloat(i2)), Math.round(Float.intBitsToFloat((int) (j3 >> 32)) + Float.intBitsToFloat(i)), Math.round(Float.intBitsToFloat((int) (4294967295L & j3)) + Float.intBitsToFloat(i2)), this.roundRectCornerRadius);
                    outline3.setAlpha(getAlpha());
                    this.impl.mo3291setOutlineO0kMr_c(outline3, IntSizeKt.m4578roundToIntSizeuvyYCjk(j3));
                }
            } else {
                this.impl.setClip(false);
                this.impl.mo3291setOutlineO0kMr_c(null, IntSize.Companion.m4577getZeroYbymL2g());
            }
        }
        this.outlineDirty = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void discardContentIfReleasedAndHaveNoParentLayerUsages() {
        /*
            r15 = this;
            boolean r0 = r15.isReleased
            if (r0 == 0) goto L77
            int r0 = r15.parentLayerUsages
            if (r0 != 0) goto L77
            androidx.compose.ui.graphics.layer.ChildLayerDependenciesTracker r0 = r15.childDependenciesTracker
            androidx.compose.ui.graphics.layer.GraphicsLayer r1 = androidx.compose.ui.graphics.layer.ChildLayerDependenciesTracker.access$getDependency$p(r0)
            if (r1 == 0) goto L1c
            int r2 = r1.parentLayerUsages
            int r2 = r2 + (-1)
            r1.parentLayerUsages = r2
            r1.discardContentIfReleasedAndHaveNoParentLayerUsages()
            androidx.compose.ui.graphics.layer.ChildLayerDependenciesTracker.access$setDependency$p(r0)
        L1c:
            androidx.collection.MutableScatterSet r0 = androidx.compose.ui.graphics.layer.ChildLayerDependenciesTracker.access$getDependenciesSet$p(r0)
            if (r0 == 0) goto L70
            java.lang.Object[] r1 = r0.elements
            long[] r2 = r0.metadata
            int r3 = r2.length
            int r3 = r3 + (-2)
            if (r3 < 0) goto L6d
            r4 = 0
            r5 = r4
        L2d:
            r6 = r2[r5]
            long r8 = ~r6
            r10 = 7
            long r8 = r8 << r10
            long r8 = r8 & r6
            r10 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r8 = r8 & r10
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 == 0) goto L68
            int r8 = r5 - r3
            int r8 = ~r8
            int r8 = r8 >>> 31
            r9 = 8
            int r8 = 8 - r8
            r10 = r4
        L47:
            if (r10 >= r8) goto L66
            r11 = 255(0xff, double:1.26E-321)
            long r11 = r11 & r6
            r13 = 128(0x80, double:6.3E-322)
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 >= 0) goto L62
            int r11 = r5 << 3
            int r11 = r11 + r10
            r11 = r1[r11]
            androidx.compose.ui.graphics.layer.GraphicsLayer r11 = (androidx.compose.ui.graphics.layer.GraphicsLayer) r11
            int r12 = r11.parentLayerUsages
            int r12 = r12 + (-1)
            r11.parentLayerUsages = r12
            r11.discardContentIfReleasedAndHaveNoParentLayerUsages()
        L62:
            long r6 = r6 >> r9
            int r10 = r10 + 1
            goto L47
        L66:
            if (r8 != r9) goto L6d
        L68:
            if (r5 == r3) goto L6d
            int r5 = r5 + 1
            goto L2d
        L6d:
            r0.clear()
        L70:
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r15 = r15.impl
            androidx.compose.ui.graphics.layer.GraphicsLayerV29 r15 = (androidx.compose.ui.graphics.layer.GraphicsLayerV29) r15
            r15.discardDisplayList()
        L77:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.graphics.layer.GraphicsLayer.discardContentIfReleasedAndHaveNoParentLayerUsages():void");
    }

    public final void draw$ui_graphics(Canvas canvas, GraphicsLayer graphicsLayer) {
        int i;
        boolean z;
        int i2;
        float f;
        if (this.isReleased) {
            return;
        }
        configureOutlineAndClip();
        if (!this.impl.getHasDisplayList()) {
            try {
                this.impl.record(this.density, this.layoutDirection, this, this.clipDrawBlock);
            } catch (Throwable unused) {
            }
        }
        boolean z2 = getShadowElevation() > 0.0f;
        if (z2) {
            canvas.enableZ();
        }
        android.graphics.Canvas nativeCanvas = AndroidCanvas_androidKt.getNativeCanvas(canvas);
        boolean zIsHardwareAccelerated = nativeCanvas.isHardwareAccelerated();
        if (zIsHardwareAccelerated) {
            i = 1;
        } else {
            long j = this.topLeft;
            float f2 = (int) (j >> 32);
            float f3 = (int) (j & 4294967295L);
            i = 1;
            long j2 = this.size;
            float f4 = f2 + ((int) (j2 >> 32));
            float f5 = ((int) (j2 & 4294967295L)) + f3;
            float alpha = getAlpha();
            ColorFilter colorFilter = getColorFilter();
            int iM3269getBlendMode0nO6VwU = m3269getBlendMode0nO6VwU();
            if (alpha < 1.0f || iM3269getBlendMode0nO6VwU != BlendMode.Companion.m2966getSrcOver0nO6VwU() || colorFilter != null || m3270getCompositingStrategyke2Ky5w() == CompositingStrategy.Companion.m3266getOffscreenke2Ky5w()) {
                Paint Paint = this.softwareLayerPaint;
                if (Paint == null) {
                    Paint = AndroidPaint_androidKt.Paint();
                    this.softwareLayerPaint = Paint;
                }
                Paint.setAlpha(alpha);
                Paint.mo2911setBlendModes9anfk8(iM3269getBlendMode0nO6VwU);
                Paint.setColorFilter(colorFilter);
                f = f2;
                nativeCanvas.saveLayer(f, f3, f4, f5, AndroidPaint_androidKt.getNativePaint(Paint));
            } else {
                nativeCanvas.save();
                f = f2;
            }
            nativeCanvas.translate(f, f3);
            nativeCanvas.concat(this.impl.calculateMatrix());
        }
        int i3 = (zIsHardwareAccelerated || !this.clip) ? 0 : i;
        if (i3 != 0) {
            canvas.save();
            androidx.compose.ui.graphics.Outline outline = getOutline();
            if (outline instanceof Outline.Rectangle) {
                canvas.mo2887clipRectmtrdDE(((Outline.Rectangle) outline).getBounds(), ClipOp.Companion.m2993getIntersectrtfAjoo());
            } else if (outline instanceof Outline.Rounded) {
                Path Path = this.roundRectClipPath;
                if (Path != null) {
                    ((AndroidPath) Path).rewind();
                } else {
                    Path = AndroidPath_androidKt.Path();
                    this.roundRectClipPath = Path;
                }
                Path.addRoundRect(((Outline.Rounded) outline).getRoundRect(), Path.Direction.CounterClockwise);
                canvas.mo2885clipPathmtrdDE(Path, ClipOp.Companion.m2993getIntersectrtfAjoo());
            } else {
                if (!(outline instanceof Outline.Generic)) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return;
                }
                canvas.mo2885clipPathmtrdDE(((Outline.Generic) outline).getPath(), ClipOp.Companion.m2993getIntersectrtfAjoo());
            }
        }
        if (graphicsLayer != null && graphicsLayer.childDependenciesTracker.onDependencyAdded(this)) {
            this.parentLayerUsages += i;
        }
        if (AndroidCanvas_androidKt.getNativeCanvas(canvas).isHardwareAccelerated() || this.impl.getSupportsSoftwareRendering()) {
            z = z2;
            i2 = i3;
            this.impl.draw(canvas);
        } else {
            CanvasDrawScope canvasDrawScope = this.softwareDrawScope;
            if (canvasDrawScope == null) {
                canvasDrawScope = new CanvasDrawScope();
                this.softwareDrawScope = canvasDrawScope;
            }
            Density density = this.density;
            LayoutDirection layoutDirection = this.layoutDirection;
            long jM4581toSizeozmzZPI = IntSizeKt.m4581toSizeozmzZPI(this.size);
            Density density2 = ((CanvasDrawScope$drawContext$1) canvasDrawScope.getDrawContext()).getDensity();
            LayoutDirection layoutDirection2 = ((CanvasDrawScope$drawContext$1) canvasDrawScope.getDrawContext()).getLayoutDirection();
            Canvas canvas2 = ((CanvasDrawScope$drawContext$1) canvasDrawScope.getDrawContext()).getCanvas();
            long jMo3235getSizeNHjbRc = ((CanvasDrawScope$drawContext$1) canvasDrawScope.getDrawContext()).mo3235getSizeNHjbRc();
            z = z2;
            GraphicsLayer graphicsLayer2 = ((CanvasDrawScope$drawContext$1) canvasDrawScope.getDrawContext()).getGraphicsLayer();
            i2 = i3;
            CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$1 = (CanvasDrawScope$drawContext$1) canvasDrawScope.getDrawContext();
            canvasDrawScope$drawContext$1.setDensity(density);
            canvasDrawScope$drawContext$1.setLayoutDirection(layoutDirection);
            canvasDrawScope$drawContext$1.setCanvas(canvas);
            canvasDrawScope$drawContext$1.mo3236setSizeuvyYCjk(jM4581toSizeozmzZPI);
            canvasDrawScope$drawContext$1.setGraphicsLayer(this);
            canvas.save();
            try {
                drawWithChildTracking(canvasDrawScope);
            } finally {
                canvas.restore();
                CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$12 = (CanvasDrawScope$drawContext$1) canvasDrawScope.getDrawContext();
                canvasDrawScope$drawContext$12.setDensity(density2);
                canvasDrawScope$drawContext$12.setLayoutDirection(layoutDirection2);
                canvasDrawScope$drawContext$12.setCanvas(canvas2);
                canvasDrawScope$drawContext$12.mo3236setSizeuvyYCjk(jMo3235getSizeNHjbRc);
                canvasDrawScope$drawContext$12.setGraphicsLayer(graphicsLayer2);
            }
        }
        if (i2 != 0) {
            canvas.restore();
        }
        if (z) {
            canvas.disableZ();
        }
        if (zIsHardwareAccelerated) {
            return;
        }
        nativeCanvas.restore();
    }

    public final void drawForPersistence$ui_graphics(Canvas canvas) {
        if (AndroidCanvas_androidKt.getNativeCanvas(canvas).isHardwareAccelerated() || this.impl.getSupportsSoftwareRendering()) {
            if (!this.impl.getHasDisplayList()) {
                try {
                    this.impl.record(this.density, this.layoutDirection, this, this.clipDrawBlock);
                } catch (Throwable unused) {
                }
            }
            this.impl.draw(canvas);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void drawWithChildTracking(androidx.compose.ui.graphics.drawscope.DrawScope r14) {
        /*
            r13 = this;
            androidx.compose.ui.graphics.layer.ChildLayerDependenciesTracker r0 = r13.childDependenciesTracker
            androidx.compose.ui.graphics.layer.GraphicsLayer r1 = androidx.compose.ui.graphics.layer.ChildLayerDependenciesTracker.access$getDependency$p(r0)
            androidx.compose.ui.graphics.layer.ChildLayerDependenciesTracker.access$setOldDependency$p(r0, r1)
            androidx.collection.MutableScatterSet r1 = androidx.compose.ui.graphics.layer.ChildLayerDependenciesTracker.access$getDependenciesSet$p(r0)
            if (r1 == 0) goto L28
            boolean r2 = r1.isNotEmpty()
            if (r2 == 0) goto L28
            androidx.collection.MutableScatterSet r2 = androidx.compose.ui.graphics.layer.ChildLayerDependenciesTracker.access$getOldDependenciesSet$p(r0)
            if (r2 != 0) goto L22
            androidx.collection.MutableScatterSet r2 = androidx.collection.ScatterSetKt.mutableScatterSetOf()
            androidx.compose.ui.graphics.layer.ChildLayerDependenciesTracker.access$setOldDependenciesSet$p(r0, r2)
        L22:
            r2.addAll(r1)
            r1.clear()
        L28:
            r1 = 1
            r0.trackingInProgress = r1
            kotlin.jvm.functions.Function1 r13 = r13.drawBlock
            r13.invoke(r14)
            r13 = 0
            r0.trackingInProgress = r13
            androidx.compose.ui.graphics.layer.GraphicsLayer r14 = androidx.compose.ui.graphics.layer.ChildLayerDependenciesTracker.access$getOldDependency$p(r0)
            if (r14 == 0) goto L42
            int r1 = r14.parentLayerUsages
            int r1 = r1 + (-1)
            r14.parentLayerUsages = r1
            r14.discardContentIfReleasedAndHaveNoParentLayerUsages()
        L42:
            androidx.collection.MutableScatterSet r14 = androidx.compose.ui.graphics.layer.ChildLayerDependenciesTracker.access$getOldDependenciesSet$p(r0)
            if (r14 == 0) goto L9b
            boolean r0 = r14.isNotEmpty()
            if (r0 == 0) goto L9b
            java.lang.Object[] r0 = r14.elements
            long[] r1 = r14.metadata
            int r2 = r1.length
            int r2 = r2 + (-2)
            if (r2 < 0) goto L98
            r3 = r13
        L58:
            r4 = r1[r3]
            long r6 = ~r4
            r8 = 7
            long r6 = r6 << r8
            long r6 = r6 & r4
            r8 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r6 = r6 & r8
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 == 0) goto L93
            int r6 = r3 - r2
            int r6 = ~r6
            int r6 = r6 >>> 31
            r7 = 8
            int r6 = 8 - r6
            r8 = r13
        L72:
            if (r8 >= r6) goto L91
            r9 = 255(0xff, double:1.26E-321)
            long r9 = r9 & r4
            r11 = 128(0x80, double:6.3E-322)
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 >= 0) goto L8d
            int r9 = r3 << 3
            int r9 = r9 + r8
            r9 = r0[r9]
            androidx.compose.ui.graphics.layer.GraphicsLayer r9 = (androidx.compose.ui.graphics.layer.GraphicsLayer) r9
            int r10 = r9.parentLayerUsages
            int r10 = r10 + (-1)
            r9.parentLayerUsages = r10
            r9.discardContentIfReleasedAndHaveNoParentLayerUsages()
        L8d:
            long r4 = r4 >> r7
            int r8 = r8 + 1
            goto L72
        L91:
            if (r6 != r7) goto L98
        L93:
            if (r3 == r2) goto L98
            int r3 = r3 + 1
            goto L58
        L98:
            r14.clear()
        L9b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.graphics.layer.GraphicsLayer.drawWithChildTracking(androidx.compose.ui.graphics.drawscope.DrawScope):void");
    }

    public final void emulateTrimMemory$ui_graphics() {
        ((GraphicsLayerV29) this.impl).discardDisplayList();
    }

    public final float getAlpha() {
        return this.impl.getAlpha();
    }

    /* renamed from: getAmbientShadowColor-0d7_KjU, reason: not valid java name */
    public final long m3268getAmbientShadowColor0d7_KjU() {
        return this.impl.mo3283getAmbientShadowColor0d7_KjU();
    }

    /* renamed from: getBlendMode-0nO6VwU, reason: not valid java name */
    public final int m3269getBlendMode0nO6VwU() {
        return this.impl.mo3284getBlendMode0nO6VwU();
    }

    public final float getCameraDistance() {
        return this.impl.getCameraDistance();
    }

    public final boolean getClip() {
        return this.clip;
    }

    public final ColorFilter getColorFilter() {
        return this.impl.getColorFilter();
    }

    /* renamed from: getCompositingStrategy-ke2Ky5w, reason: not valid java name */
    public final int m3270getCompositingStrategyke2Ky5w() {
        return this.impl.mo3285getCompositingStrategyke2Ky5w();
    }

    public final GraphicsLayerImpl getImpl$ui_graphics() {
        return this.impl;
    }

    public final long getLayerId() {
        return this.impl.getLayerId();
    }

    public final androidx.compose.ui.graphics.Outline getOutline() {
        androidx.compose.ui.graphics.Outline rectangle;
        androidx.compose.ui.graphics.Outline outline = this.internalOutline;
        Path path = this.outlinePath;
        if (outline != null) {
            return outline;
        }
        if (path != null) {
            Outline.Generic generic = new Outline.Generic(path);
            this.internalOutline = generic;
            return generic;
        }
        long jM4581toSizeozmzZPI = IntSizeKt.m4581toSizeozmzZPI(this.size);
        long j = this.roundRectOutlineTopLeft;
        long j2 = this.roundRectOutlineSize;
        if (j2 != 9205357640488583168L) {
            jM4581toSizeozmzZPI = j2;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (jM4581toSizeozmzZPI >> 32)) + fIntBitsToFloat;
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (jM4581toSizeozmzZPI & 4294967295L)) + fIntBitsToFloat2;
        if (this.roundRectCornerRadius > 0.0f) {
            rectangle = new Outline.Rounded(RoundRectKt.m2868RoundRectgG7oq9Y(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat3, fIntBitsToFloat4, (Float.floatToRawIntBits(r0) << 32) | (4294967295L & Float.floatToRawIntBits(r0))));
        } else {
            rectangle = new Outline.Rectangle(new Rect(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat3, fIntBitsToFloat4));
        }
        this.internalOutline = rectangle;
        return rectangle;
    }

    public final long getOwnerViewId() {
        return this.impl.getOwnerId();
    }

    /* renamed from: getPivotOffset-F1C5BW0, reason: not valid java name */
    public final long m3271getPivotOffsetF1C5BW0() {
        return this.pivotOffset;
    }

    public final RenderEffect getRenderEffect() {
        return this.impl.getRenderEffect();
    }

    public final float getRotationX() {
        return this.impl.getRotationX();
    }

    public final float getRotationY() {
        return this.impl.getRotationY();
    }

    public final float getRotationZ() {
        return this.impl.getRotationZ();
    }

    public final float getScaleX() {
        return this.impl.getScaleX();
    }

    public final float getScaleY() {
        return this.impl.getScaleY();
    }

    public final float getShadowElevation() {
        return this.impl.getShadowElevation();
    }

    /* renamed from: getSize-YbymL2g, reason: not valid java name */
    public final long m3272getSizeYbymL2g() {
        return this.size;
    }

    /* renamed from: getSpotShadowColor-0d7_KjU, reason: not valid java name */
    public final long m3273getSpotShadowColor0d7_KjU() {
        return this.impl.mo3287getSpotShadowColor0d7_KjU();
    }

    /* renamed from: getTopLeft-nOcc-ac, reason: not valid java name */
    public final long m3274getTopLeftnOccac() {
        return this.topLeft;
    }

    public final float getTranslationX() {
        return this.impl.getTranslationX();
    }

    public final float getTranslationY() {
        return this.impl.getTranslationY();
    }

    /* renamed from: record-mL-hObY, reason: not valid java name */
    public final void m3275recordmLhObY(Density density, LayoutDirection layoutDirection, long j, Function1 function1) {
        m3267setSizeozmzZPI(j);
        this.density = density;
        this.layoutDirection = layoutDirection;
        this.drawBlock = function1;
        this.impl.setInvalidated(true);
        this.impl.record(this.density, this.layoutDirection, this, this.clipDrawBlock);
    }

    public final void resetOutlineParams() {
        this.internalOutline = null;
        this.outlinePath = null;
        this.roundRectOutlineSize = Size.Companion.m2878getUnspecifiedNHjbRc();
        this.roundRectOutlineTopLeft = Offset.Companion.m2843getZeroF1C5BW0();
        this.roundRectCornerRadius = 0.0f;
        this.outlineDirty = true;
        this.usePathForClip = false;
    }

    public final void setAlpha(float f) {
        if (this.impl.getAlpha() == f) {
            return;
        }
        this.impl.setAlpha(f);
    }

    /* renamed from: setAmbientShadowColor-8_81llA, reason: not valid java name */
    public final void m3276setAmbientShadowColor8_81llA(long j) {
        long jMo3283getAmbientShadowColor0d7_KjU = this.impl.mo3283getAmbientShadowColor0d7_KjU();
        Color.Companion companion = Color.Companion;
        if (ULong.m10838equalsimpl0(j, jMo3283getAmbientShadowColor0d7_KjU)) {
            return;
        }
        this.impl.mo3288setAmbientShadowColor8_81llA(j);
    }

    /* renamed from: setBlendMode-s9anfk8, reason: not valid java name */
    public final void m3277setBlendModes9anfk8(int i) {
        if (this.impl.mo3284getBlendMode0nO6VwU() == i) {
            return;
        }
        this.impl.mo3289setBlendModes9anfk8(i);
    }

    public final void setCameraDistance(float f) {
        if (this.impl.getCameraDistance() == f) {
            return;
        }
        this.impl.setCameraDistance(f);
    }

    public final void setClip(boolean z) {
        if (this.clip != z) {
            this.clip = z;
            this.outlineDirty = true;
            configureOutlineAndClip();
        }
    }

    public final void setColorFilter(ColorFilter colorFilter) {
        if (Intrinsics.areEqual(this.impl.getColorFilter(), colorFilter)) {
            return;
        }
        this.impl.setColorFilter(colorFilter);
    }

    /* renamed from: setCompositingStrategy-Wpw9cng, reason: not valid java name */
    public final void m3278setCompositingStrategyWpw9cng(int i) {
        if (this.impl.mo3285getCompositingStrategyke2Ky5w() == i) {
            return;
        }
        this.impl.mo3290setCompositingStrategyWpw9cng(i);
    }

    public final void setPathOutline(Path path) {
        resetOutlineParams();
        this.outlinePath = path;
        configureOutlineAndClip();
    }

    /* renamed from: setPivotOffset-k-4lQ0M, reason: not valid java name */
    public final void m3279setPivotOffsetk4lQ0M(long j) {
        if (Offset.m2831equalsimpl0(this.pivotOffset, j)) {
            return;
        }
        this.pivotOffset = j;
        this.impl.mo3292setPivotOffsetk4lQ0M(j);
    }

    public final void setRenderEffect(RenderEffect renderEffect) {
        if (Intrinsics.areEqual(this.impl.getRenderEffect(), renderEffect)) {
            return;
        }
        this.impl.setRenderEffect(renderEffect);
    }

    public final void setRotationX(float f) {
        if (this.impl.getRotationX() == f) {
            return;
        }
        this.impl.setRotationX(f);
    }

    public final void setRotationY(float f) {
        if (this.impl.getRotationY() == f) {
            return;
        }
        this.impl.setRotationY(f);
    }

    public final void setRotationZ(float f) {
        if (this.impl.getRotationZ() == f) {
            return;
        }
        this.impl.setRotationZ(f);
    }

    /* renamed from: setRoundRectOutline-TNW_H78, reason: not valid java name */
    public final void m3280setRoundRectOutlineTNW_H78(long j, long j2, float f) {
        if (Offset.m2831equalsimpl0(this.roundRectOutlineTopLeft, j) && Size.m2872equalsimpl0(this.roundRectOutlineSize, j2) && this.roundRectCornerRadius == f && this.outlinePath == null) {
            return;
        }
        resetOutlineParams();
        this.roundRectOutlineTopLeft = j;
        this.roundRectOutlineSize = j2;
        this.roundRectCornerRadius = f;
        configureOutlineAndClip();
    }

    public final void setScaleX(float f) {
        if (this.impl.getScaleX() == f) {
            return;
        }
        this.impl.setScaleX(f);
    }

    public final void setScaleY(float f) {
        if (this.impl.getScaleY() == f) {
            return;
        }
        this.impl.setScaleY(f);
    }

    public final void setShadowElevation(float f) {
        if (this.impl.getShadowElevation() == f) {
            return;
        }
        this.impl.setShadowElevation(f);
        this.outlineDirty = true;
        configureOutlineAndClip();
    }

    /* renamed from: setSpotShadowColor-8_81llA, reason: not valid java name */
    public final void m3281setSpotShadowColor8_81llA(long j) {
        long jMo3287getSpotShadowColor0d7_KjU = this.impl.mo3287getSpotShadowColor0d7_KjU();
        Color.Companion companion = Color.Companion;
        if (ULong.m10838equalsimpl0(j, jMo3287getSpotShadowColor0d7_KjU)) {
            return;
        }
        this.impl.mo3293setSpotShadowColor8_81llA(j);
    }

    /* renamed from: setTopLeft--gyyYBs, reason: not valid java name */
    public final void m3282setTopLeftgyyYBs(long j) {
        if (IntOffset.m4549equalsimpl0(this.topLeft, j)) {
            return;
        }
        this.topLeft = j;
        long j2 = this.size;
        ((GraphicsLayerV29) this.impl).m3295setPositionH0pRuoY((int) (j >> 32), (int) (j & 4294967295L), j2);
    }

    public final void setTranslationX(float f) {
        if (this.impl.getTranslationX() == f) {
            return;
        }
        this.impl.setTranslationX(f);
    }

    public final void setTranslationY(float f) {
        if (this.impl.getTranslationY() == f) {
            return;
        }
        this.impl.setTranslationY(f);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object toImageBitmap(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof androidx.compose.ui.graphics.layer.GraphicsLayer.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r5
            androidx.compose.ui.graphics.layer.GraphicsLayer$toImageBitmap$1 r0 = (androidx.compose.ui.graphics.layer.GraphicsLayer.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.ui.graphics.layer.GraphicsLayer$toImageBitmap$1 r0 = new androidx.compose.ui.graphics.layer.GraphicsLayer$toImageBitmap$1
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L30
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r5)
            goto L3e
        L29:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            r4 = 0
            return r4
        L30:
            kotlin.ResultKt.throwOnFailure(r5)
            androidx.compose.ui.graphics.layer.LayerSnapshotImpl r5 = androidx.compose.ui.graphics.layer.GraphicsLayer.SnapshotImpl
            r0.label = r3
            java.lang.Object r5 = r5.toBitmap(r4, r0)
            if (r5 != r1) goto L3e
            return r1
        L3e:
            android.graphics.Bitmap r5 = (android.graphics.Bitmap) r5
            androidx.compose.ui.graphics.ImageBitmap r4 = androidx.compose.ui.graphics.AndroidImageBitmap_androidKt.asImageBitmap(r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.graphics.layer.GraphicsLayer.toImageBitmap(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
