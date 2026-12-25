package androidx.vectordrawable.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.util.AttributeSet;
import androidx.collection.ArrayMap;
import androidx.core.content.res.ComplexColorCompat;
import androidx.core.content.res.TypedArrayUtils;
import androidx.core.graphics.PathParser;
import com.oplus.systemui.notification.log.OplusNotifiEventLog;
import com.oplus.systemui.plugins.qs.customize.view.animation.drag.animator.MultiAnimViewDelegate;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.util.ArrayDeque;
import java.util.ArrayList;
import okio.Path$$ExternalSyntheticBUOutline0;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class VectorDrawableCompat extends VectorDrawableCommon {
    public static final PorterDuff.Mode DEFAULT_TINT_MODE = PorterDuff.Mode.SRC_IN;
    public boolean mAllowCaching;
    public ColorFilter mColorFilter;
    public boolean mMutated;
    public PorterDuffColorFilter mTintFilter;
    public final Rect mTmpBounds;
    public final float[] mTmpFloats;
    public final Matrix mTmpMatrix;
    public VectorDrawableCompatState mVectorState;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class VClipPath extends VPath {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class VFullPath extends VPath {
        public float mFillAlpha;
        public ComplexColorCompat mFillColor;
        public float mStrokeAlpha;
        public ComplexColorCompat mStrokeColor;
        public Paint.Cap mStrokeLineCap;
        public Paint.Join mStrokeLineJoin;
        public float mStrokeMiterlimit;
        public float mStrokeWidth;
        public float mTrimPathEnd;
        public float mTrimPathOffset;
        public float mTrimPathStart;

        public float getFillAlpha() {
            return this.mFillAlpha;
        }

        public int getFillColor() {
            return this.mFillColor.getColor();
        }

        public float getStrokeAlpha() {
            return this.mStrokeAlpha;
        }

        public int getStrokeColor() {
            return this.mStrokeColor.getColor();
        }

        public float getStrokeWidth() {
            return this.mStrokeWidth;
        }

        public float getTrimPathEnd() {
            return this.mTrimPathEnd;
        }

        public float getTrimPathOffset() {
            return this.mTrimPathOffset;
        }

        public float getTrimPathStart() {
            return this.mTrimPathStart;
        }

        @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.VObject
        public final boolean isStateful() {
            return this.mFillColor.isStateful() || this.mStrokeColor.isStateful();
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x0036  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
        @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.VObject
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean onStateChanged(int[] r6) {
            /*
                r5 = this;
                androidx.core.content.res.ComplexColorCompat r0 = r5.mFillColor
                boolean r1 = r0.isStateful()
                r2 = 1
                r3 = 0
                if (r1 == 0) goto L1c
                android.content.res.ColorStateList r1 = r0.mColorStateList
                int r4 = r1.getDefaultColor()
                int r1 = r1.getColorForState(r6, r4)
                int r4 = r0.mColor
                if (r1 == r4) goto L1c
                r0.mColor = r1
                r0 = r2
                goto L1d
            L1c:
                r0 = r3
            L1d:
                androidx.core.content.res.ComplexColorCompat r5 = r5.mStrokeColor
                boolean r1 = r5.isStateful()
                if (r1 == 0) goto L36
                android.content.res.ColorStateList r1 = r5.mColorStateList
                int r4 = r1.getDefaultColor()
                int r6 = r1.getColorForState(r6, r4)
                int r1 = r5.mColor
                if (r6 == r1) goto L36
                r5.mColor = r6
                goto L37
            L36:
                r2 = r3
            L37:
                r5 = r0 | r2
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.VFullPath.onStateChanged(int[]):boolean");
        }

        public void setFillAlpha(float f) {
            this.mFillAlpha = f;
        }

        public void setFillColor(int i) {
            this.mFillColor.setColor(i);
        }

        public void setStrokeAlpha(float f) {
            this.mStrokeAlpha = f;
        }

        public void setStrokeColor(int i) {
            this.mStrokeColor.setColor(i);
        }

        public void setStrokeWidth(float f) {
            this.mStrokeWidth = f;
        }

        public void setTrimPathEnd(float f) {
            this.mTrimPathEnd = f;
        }

        public void setTrimPathOffset(float f) {
            this.mTrimPathOffset = f;
        }

        public void setTrimPathStart(float f) {
            this.mTrimPathStart = f;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public abstract class VObject {
        public boolean isStateful() {
            return false;
        }

        public boolean onStateChanged(int[] iArr) {
            return false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class VPathRenderer {
        public static final Matrix IDENTITY_MATRIX = new Matrix();
        public Paint mFillPaint;
        public PathMeasure mPathMeasure;
        public Paint mStrokePaint;
        public Matrix mFinalPathMatrix = new Matrix();
        public float mBaseWidth = 0.0f;
        public float mBaseHeight = 0.0f;
        public float mViewportWidth = 0.0f;
        public float mViewportHeight = 0.0f;
        public int mRootAlpha = 255;
        public String mRootName = null;
        public Boolean mIsStateful = null;
        public ArrayMap mVGTargetsMap = new ArrayMap(0);
        public VGroup mRootGroup = new VGroup();
        public Path mPath = new Path();
        public Path mRenderPath = new Path();

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r7v0 */
        /* JADX WARN: Type inference failed for: r7v1, types: [boolean] */
        /* JADX WARN: Type inference failed for: r7v16 */
        public final void drawGroupTree(VGroup vGroup, Matrix matrix, Canvas canvas, int i, int i2) {
            vGroup.mStackedMatrix.set(matrix);
            vGroup.mStackedMatrix.preConcat(vGroup.mLocalMatrix);
            canvas.save();
            ?? r7 = 0;
            int i3 = 0;
            while (i3 < vGroup.mChildren.size()) {
                VObject vObject = (VObject) vGroup.mChildren.get(i3);
                if (vObject instanceof VGroup) {
                    drawGroupTree((VGroup) vObject, vGroup.mStackedMatrix, canvas, i, i2);
                } else if (vObject instanceof VPath) {
                    VPath vPath = (VPath) vObject;
                    float f = i / this.mViewportWidth;
                    float f2 = i2 / this.mViewportHeight;
                    float fMin = Math.min(f, f2);
                    Matrix matrix2 = vGroup.mStackedMatrix;
                    this.mFinalPathMatrix.set(matrix2);
                    this.mFinalPathMatrix.postScale(f, f2);
                    float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
                    matrix2.mapVectors(fArr);
                    float fHypot = (float) Math.hypot(fArr[r7], fArr[1]);
                    float fHypot2 = (float) Math.hypot(fArr[2], fArr[3]);
                    float f3 = (fArr[r7] * fArr[3]) - (fArr[1] * fArr[2]);
                    float fMax = Math.max(fHypot, fHypot2);
                    float fAbs = fMax > 0.0f ? Math.abs(f3) / fMax : 0.0f;
                    if (fAbs != 0.0f) {
                        Path path = this.mPath;
                        path.reset();
                        PathParser.PathDataNode[] pathDataNodeArr = vPath.mNodes;
                        if (pathDataNodeArr != null) {
                            PathParser.nodesToPath(pathDataNodeArr, path);
                        }
                        Path path2 = this.mPath;
                        this.mRenderPath.reset();
                        if (vPath instanceof VClipPath) {
                            this.mRenderPath.setFillType(vPath.mFillRule == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                            this.mRenderPath.addPath(path2, this.mFinalPathMatrix);
                            canvas.clipPath(this.mRenderPath);
                        } else {
                            VFullPath vFullPath = (VFullPath) vPath;
                            float f4 = vFullPath.mTrimPathStart;
                            if (f4 != 0.0f || vFullPath.mTrimPathEnd != 1.0f) {
                                float f5 = vFullPath.mTrimPathOffset;
                                float f6 = (f4 + f5) % 1.0f;
                                float f7 = (vFullPath.mTrimPathEnd + f5) % 1.0f;
                                if (this.mPathMeasure == null) {
                                    this.mPathMeasure = new PathMeasure();
                                }
                                this.mPathMeasure.setPath(this.mPath, r7);
                                float length = this.mPathMeasure.getLength();
                                float f8 = f6 * length;
                                float f9 = f7 * length;
                                path2.reset();
                                PathMeasure pathMeasure = this.mPathMeasure;
                                if (f8 > f9) {
                                    pathMeasure.getSegment(f8, length, path2, true);
                                    this.mPathMeasure.getSegment(0.0f, f9, path2, true);
                                } else {
                                    pathMeasure.getSegment(f8, f9, path2, true);
                                }
                                path2.rLineTo(0.0f, 0.0f);
                            }
                            this.mRenderPath.addPath(path2, this.mFinalPathMatrix);
                            ComplexColorCompat complexColorCompat = vFullPath.mFillColor;
                            if (complexColorCompat.mShader != null || complexColorCompat.mColor != 0) {
                                if (this.mFillPaint == null) {
                                    Paint paint = new Paint(1);
                                    this.mFillPaint = paint;
                                    paint.setStyle(Paint.Style.FILL);
                                }
                                Paint paint2 = this.mFillPaint;
                                if (complexColorCompat.mShader != null) {
                                    Shader shader = complexColorCompat.getShader();
                                    shader.setLocalMatrix(this.mFinalPathMatrix);
                                    paint2.setShader(shader);
                                    paint2.setAlpha(Math.round(vFullPath.mFillAlpha * 255.0f));
                                } else {
                                    paint2.setShader(null);
                                    paint2.setAlpha(255);
                                    int color = complexColorCompat.getColor();
                                    float f10 = vFullPath.mFillAlpha;
                                    PorterDuff.Mode mode = VectorDrawableCompat.DEFAULT_TINT_MODE;
                                    paint2.setColor((color & 16777215) | (((int) (Color.alpha(color) * f10)) << 24));
                                }
                                paint2.setColorFilter(null);
                                this.mRenderPath.setFillType(vFullPath.mFillRule == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                                canvas.drawPath(this.mRenderPath, paint2);
                            }
                            ComplexColorCompat complexColorCompat2 = vFullPath.mStrokeColor;
                            if (complexColorCompat2.mShader != null || complexColorCompat2.mColor != 0) {
                                if (this.mStrokePaint == null) {
                                    Paint paint3 = new Paint(1);
                                    this.mStrokePaint = paint3;
                                    paint3.setStyle(Paint.Style.STROKE);
                                }
                                Paint paint4 = this.mStrokePaint;
                                Paint.Join join = vFullPath.mStrokeLineJoin;
                                if (join != null) {
                                    paint4.setStrokeJoin(join);
                                }
                                Paint.Cap cap = vFullPath.mStrokeLineCap;
                                if (cap != null) {
                                    paint4.setStrokeCap(cap);
                                }
                                paint4.setStrokeMiter(vFullPath.mStrokeMiterlimit);
                                if (complexColorCompat2.mShader != null) {
                                    Shader shader2 = complexColorCompat2.getShader();
                                    shader2.setLocalMatrix(this.mFinalPathMatrix);
                                    paint4.setShader(shader2);
                                    paint4.setAlpha(Math.round(vFullPath.mStrokeAlpha * 255.0f));
                                } else {
                                    paint4.setShader(null);
                                    paint4.setAlpha(255);
                                    int color2 = complexColorCompat2.getColor();
                                    float f11 = vFullPath.mStrokeAlpha;
                                    PorterDuff.Mode mode2 = VectorDrawableCompat.DEFAULT_TINT_MODE;
                                    paint4.setColor((color2 & 16777215) | (((int) (Color.alpha(color2) * f11)) << 24));
                                }
                                paint4.setColorFilter(null);
                                paint4.setStrokeWidth(vFullPath.mStrokeWidth * fAbs * fMin);
                                canvas.drawPath(this.mRenderPath, paint4);
                            }
                        }
                    }
                }
                i3++;
                r7 = 0;
            }
            canvas.restore();
        }

        public float getAlpha() {
            return getRootAlpha() / 255.0f;
        }

        public int getRootAlpha() {
            return this.mRootAlpha;
        }

        public void setAlpha(float f) {
            setRootAlpha((int) (f * 255.0f));
        }

        public void setRootAlpha(int i) {
            this.mRootAlpha = i;
        }
    }

    public VectorDrawableCompat() {
        this.mAllowCaching = true;
        this.mTmpFloats = new float[9];
        this.mTmpMatrix = new Matrix();
        this.mTmpBounds = new Rect();
        VectorDrawableCompatState vectorDrawableCompatState = new VectorDrawableCompatState();
        vectorDrawableCompatState.mTint = null;
        vectorDrawableCompatState.mTintMode = DEFAULT_TINT_MODE;
        vectorDrawableCompatState.mVPathRenderer = new VPathRenderer();
        this.mVectorState = vectorDrawableCompatState;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = this.mDelegateDrawable;
        if (drawable == null) {
            return false;
        }
        drawable.canApplyTheme();
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Paint paint;
        Drawable drawable = this.mDelegateDrawable;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        copyBounds(this.mTmpBounds);
        if (this.mTmpBounds.width() <= 0 || this.mTmpBounds.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.mColorFilter;
        if (colorFilter == null) {
            colorFilter = this.mTintFilter;
        }
        canvas.getMatrix(this.mTmpMatrix);
        this.mTmpMatrix.getValues(this.mTmpFloats);
        float fAbs = Math.abs(this.mTmpFloats[0]);
        float fAbs2 = Math.abs(this.mTmpFloats[4]);
        float fAbs3 = Math.abs(this.mTmpFloats[1]);
        float fAbs4 = Math.abs(this.mTmpFloats[3]);
        if (fAbs3 != 0.0f || fAbs4 != 0.0f) {
            fAbs = 1.0f;
            fAbs2 = 1.0f;
        }
        int iMin = Math.min(2048, (int) (this.mTmpBounds.width() * fAbs));
        int iMin2 = Math.min(2048, (int) (this.mTmpBounds.height() * fAbs2));
        if (iMin <= 0 || iMin2 <= 0) {
            return;
        }
        int iSave = canvas.save();
        Rect rect = this.mTmpBounds;
        canvas.translate(rect.left, rect.top);
        if (isAutoMirrored() && getLayoutDirection() == 1) {
            canvas.translate(this.mTmpBounds.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        this.mTmpBounds.offsetTo(0, 0);
        VectorDrawableCompatState vectorDrawableCompatState = this.mVectorState;
        Bitmap bitmap = vectorDrawableCompatState.mCachedBitmap;
        if (bitmap == null || iMin != bitmap.getWidth() || iMin2 != vectorDrawableCompatState.mCachedBitmap.getHeight()) {
            vectorDrawableCompatState.mCachedBitmap = Bitmap.createBitmap(iMin, iMin2, Bitmap.Config.ARGB_8888);
            vectorDrawableCompatState.mCacheDirty = true;
        }
        boolean z = this.mAllowCaching;
        VectorDrawableCompatState vectorDrawableCompatState2 = this.mVectorState;
        if (!z) {
            vectorDrawableCompatState2.mCachedBitmap.eraseColor(0);
            Canvas canvas2 = new Canvas(vectorDrawableCompatState2.mCachedBitmap);
            VPathRenderer vPathRenderer = vectorDrawableCompatState2.mVPathRenderer;
            vPathRenderer.drawGroupTree(vPathRenderer.mRootGroup, VPathRenderer.IDENTITY_MATRIX, canvas2, iMin, iMin2);
        } else if (vectorDrawableCompatState2.mCacheDirty || vectorDrawableCompatState2.mCachedTint != vectorDrawableCompatState2.mTint || vectorDrawableCompatState2.mCachedTintMode != vectorDrawableCompatState2.mTintMode || vectorDrawableCompatState2.mCachedAutoMirrored != vectorDrawableCompatState2.mAutoMirrored || vectorDrawableCompatState2.mCachedRootAlpha != vectorDrawableCompatState2.mVPathRenderer.getRootAlpha()) {
            VectorDrawableCompatState vectorDrawableCompatState3 = this.mVectorState;
            vectorDrawableCompatState3.mCachedBitmap.eraseColor(0);
            Canvas canvas3 = new Canvas(vectorDrawableCompatState3.mCachedBitmap);
            VPathRenderer vPathRenderer2 = vectorDrawableCompatState3.mVPathRenderer;
            vPathRenderer2.drawGroupTree(vPathRenderer2.mRootGroup, VPathRenderer.IDENTITY_MATRIX, canvas3, iMin, iMin2);
            VectorDrawableCompatState vectorDrawableCompatState4 = this.mVectorState;
            vectorDrawableCompatState4.mCachedTint = vectorDrawableCompatState4.mTint;
            vectorDrawableCompatState4.mCachedTintMode = vectorDrawableCompatState4.mTintMode;
            vectorDrawableCompatState4.mCachedRootAlpha = vectorDrawableCompatState4.mVPathRenderer.getRootAlpha();
            vectorDrawableCompatState4.mCachedAutoMirrored = vectorDrawableCompatState4.mAutoMirrored;
            vectorDrawableCompatState4.mCacheDirty = false;
        }
        VectorDrawableCompatState vectorDrawableCompatState5 = this.mVectorState;
        Rect rect2 = this.mTmpBounds;
        if (vectorDrawableCompatState5.mVPathRenderer.getRootAlpha() >= 255 && colorFilter == null) {
            paint = null;
        } else {
            if (vectorDrawableCompatState5.mTempPaint == null) {
                Paint paint2 = new Paint();
                vectorDrawableCompatState5.mTempPaint = paint2;
                paint2.setFilterBitmap(true);
            }
            vectorDrawableCompatState5.mTempPaint.setAlpha(vectorDrawableCompatState5.mVPathRenderer.getRootAlpha());
            vectorDrawableCompatState5.mTempPaint.setColorFilter(colorFilter);
            paint = vectorDrawableCompatState5.mTempPaint;
        }
        canvas.drawBitmap(vectorDrawableCompatState5.mCachedBitmap, (Rect) null, rect2, paint);
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.mDelegateDrawable;
        return drawable != null ? drawable.getAlpha() : this.mVectorState.mVPathRenderer.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.mDelegateDrawable;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        return this.mVectorState.getChangingConfigurations() | super.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.mDelegateDrawable;
        return drawable != null ? drawable.getColorFilter() : this.mColorFilter;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.mDelegateDrawable == null) {
            this.mVectorState.mChangingConfigurations = getChangingConfigurations();
            return this.mVectorState;
        }
        Drawable.ConstantState constantState = this.mDelegateDrawable.getConstantState();
        VectorDrawableDelegateState vectorDrawableDelegateState = new VectorDrawableDelegateState();
        vectorDrawableDelegateState.mDelegateState = constantState;
        VarHandle.storeStoreFence();
        return vectorDrawableDelegateState;
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.mDelegateDrawable;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.mVectorState.mVPathRenderer.mBaseHeight;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.mDelegateDrawable;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.mVectorState.mVPathRenderer.mBaseWidth;
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.mDelegateDrawable;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    public float getPixelSize() {
        VPathRenderer vPathRenderer;
        VectorDrawableCompatState vectorDrawableCompatState = this.mVectorState;
        if (vectorDrawableCompatState == null || (vPathRenderer = vectorDrawableCompatState.mVPathRenderer) == null) {
            return 1.0f;
        }
        float f = vPathRenderer.mBaseWidth;
        if (f == 0.0f) {
            return 1.0f;
        }
        float f2 = vPathRenderer.mBaseHeight;
        if (f2 == 0.0f) {
            return 1.0f;
        }
        float f3 = vPathRenderer.mViewportHeight;
        if (f3 == 0.0f) {
            return 1.0f;
        }
        float f4 = vPathRenderer.mViewportWidth;
        if (f4 == 0.0f) {
            return 1.0f;
        }
        return Math.min(f4 / f, f3 / f2);
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        ArrayMap arrayMap;
        ArrayDeque arrayDeque;
        int i;
        boolean z;
        int i2;
        int i3;
        int i4;
        ArrayDeque arrayDeque2;
        ArrayMap arrayMap2;
        char c;
        int i5;
        XmlPullParser xmlPullParser2 = xmlPullParser;
        Resources.Theme theme2 = theme;
        Drawable drawable = this.mDelegateDrawable;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser2, attributeSet, theme2);
            return;
        }
        VectorDrawableCompatState vectorDrawableCompatState = this.mVectorState;
        vectorDrawableCompatState.mVPathRenderer = new VPathRenderer();
        TypedArray typedArrayObtainAttributes = TypedArrayUtils.obtainAttributes(resources, theme2, attributeSet, AndroidResources.STYLEABLE_VECTOR_DRAWABLE_TYPE_ARRAY);
        VectorDrawableCompatState vectorDrawableCompatState2 = this.mVectorState;
        VPathRenderer vPathRenderer = vectorDrawableCompatState2.mVPathRenderer;
        int namedInt = TypedArrayUtils.getNamedInt(typedArrayObtainAttributes, xmlPullParser2, "tintMode", 6, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        int i6 = 3;
        if (namedInt == 3) {
            mode = PorterDuff.Mode.SRC_OVER;
        } else if (namedInt != 5) {
            if (namedInt != 9) {
                switch (namedInt) {
                    case 14:
                        mode = PorterDuff.Mode.MULTIPLY;
                        break;
                    case 15:
                        mode = PorterDuff.Mode.SCREEN;
                        break;
                    case 16:
                        mode = PorterDuff.Mode.ADD;
                        break;
                }
            } else {
                mode = PorterDuff.Mode.SRC_ATOP;
            }
        }
        vectorDrawableCompatState2.mTintMode = mode;
        int i7 = 1;
        ColorStateList namedColorStateList = TypedArrayUtils.getNamedColorStateList(typedArrayObtainAttributes, xmlPullParser2, theme2, "tint", 1);
        if (namedColorStateList != null) {
            vectorDrawableCompatState2.mTint = namedColorStateList;
        }
        boolean z2 = vectorDrawableCompatState2.mAutoMirrored;
        if (xmlPullParser2.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null) {
            z2 = typedArrayObtainAttributes.getBoolean(5, z2);
        }
        vectorDrawableCompatState2.mAutoMirrored = z2;
        float f = vPathRenderer.mViewportWidth;
        if (xmlPullParser2.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportWidth") != null) {
            f = typedArrayObtainAttributes.getFloat(7, f);
        }
        vPathRenderer.mViewportWidth = f;
        float f2 = vPathRenderer.mViewportHeight;
        if (xmlPullParser2.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportHeight") != null) {
            f2 = typedArrayObtainAttributes.getFloat(8, f2);
        }
        vPathRenderer.mViewportHeight = f2;
        boolean z3 = false;
        if (vPathRenderer.mViewportWidth <= 0.0f) {
            throw new XmlPullParserException(typedArrayObtainAttributes.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (f2 <= 0.0f) {
            throw new XmlPullParserException(typedArrayObtainAttributes.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        vPathRenderer.mBaseWidth = typedArrayObtainAttributes.getDimension(3, vPathRenderer.mBaseWidth);
        int i8 = 2;
        float dimension = typedArrayObtainAttributes.getDimension(2, vPathRenderer.mBaseHeight);
        vPathRenderer.mBaseHeight = dimension;
        if (vPathRenderer.mBaseWidth <= 0.0f) {
            throw new XmlPullParserException(typedArrayObtainAttributes.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (dimension <= 0.0f) {
            throw new XmlPullParserException(typedArrayObtainAttributes.getPositionDescription() + "<vector> tag requires height > 0");
        }
        float alpha = vPathRenderer.getAlpha();
        if (xmlPullParser2.getAttributeValue("http://schemas.android.com/apk/res/android", "alpha") != null) {
            alpha = typedArrayObtainAttributes.getFloat(4, alpha);
        }
        vPathRenderer.setAlpha(alpha);
        String string = typedArrayObtainAttributes.getString(0);
        if (string != null) {
            vPathRenderer.mRootName = string;
            vPathRenderer.mVGTargetsMap.put(string, vPathRenderer);
        }
        typedArrayObtainAttributes.recycle();
        vectorDrawableCompatState.mChangingConfigurations = getChangingConfigurations();
        vectorDrawableCompatState.mCacheDirty = true;
        VectorDrawableCompatState vectorDrawableCompatState3 = this.mVectorState;
        VPathRenderer vPathRenderer2 = vectorDrawableCompatState3.mVPathRenderer;
        ArrayDeque arrayDeque3 = new ArrayDeque();
        VGroup vGroup = vPathRenderer2.mRootGroup;
        ArrayMap arrayMap3 = vPathRenderer2.mVGTargetsMap;
        arrayDeque3.push(vGroup);
        int eventType = xmlPullParser2.getEventType();
        int depth = xmlPullParser2.getDepth() + 1;
        int next = eventType;
        boolean z4 = true;
        while (next != i7 && (xmlPullParser2.getDepth() >= depth || next != i6)) {
            if (next == i8) {
                String name = xmlPullParser2.getName();
                VGroup vGroup2 = (VGroup) arrayDeque3.peek();
                if (vGroup2 != null) {
                    i = depth;
                    if ("path".equals(name)) {
                        VFullPath vFullPath = new VFullPath();
                        vFullPath.mStrokeWidth = 0.0f;
                        vFullPath.mStrokeAlpha = 1.0f;
                        vFullPath.mFillAlpha = 1.0f;
                        vFullPath.mTrimPathStart = 0.0f;
                        vFullPath.mTrimPathEnd = 1.0f;
                        vFullPath.mTrimPathOffset = 0.0f;
                        Paint.Cap cap = Paint.Cap.BUTT;
                        vFullPath.mStrokeLineCap = cap;
                        Paint.Join join = Paint.Join.MITER;
                        vFullPath.mStrokeLineJoin = join;
                        ArrayMap arrayMap4 = arrayMap3;
                        vFullPath.mStrokeMiterlimit = 4.0f;
                        TypedArray typedArrayObtainAttributes2 = TypedArrayUtils.obtainAttributes(resources, theme2, attributeSet, AndroidResources.STYLEABLE_VECTOR_DRAWABLE_PATH);
                        if (xmlPullParser2.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                            String string2 = typedArrayObtainAttributes2.getString(0);
                            if (string2 != null) {
                                vFullPath.mPathName = string2;
                            }
                            String string3 = typedArrayObtainAttributes2.getString(2);
                            if (string3 != null) {
                                vFullPath.mNodes = PathParser.createNodesFromPathData(string3);
                            }
                            arrayDeque2 = arrayDeque3;
                            arrayMap2 = arrayMap4;
                            xmlPullParser2 = xmlPullParser;
                            vFullPath.mFillColor = TypedArrayUtils.getNamedComplexColor(typedArrayObtainAttributes2, xmlPullParser2, theme2, "fillColor", 1, 0);
                            float f3 = vFullPath.mFillAlpha;
                            if (xmlPullParser2.getAttributeValue("http://schemas.android.com/apk/res/android", "fillAlpha") != null) {
                                f3 = typedArrayObtainAttributes2.getFloat(12, f3);
                            }
                            vFullPath.mFillAlpha = f3;
                            int i9 = xmlPullParser2.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineCap") != null ? typedArrayObtainAttributes2.getInt(8, -1) : -1;
                            Paint.Cap cap2 = vFullPath.mStrokeLineCap;
                            if (i9 == 0) {
                                cap2 = cap;
                            } else if (i9 == 1) {
                                cap2 = Paint.Cap.ROUND;
                            } else if (i9 == 2) {
                                cap2 = Paint.Cap.SQUARE;
                            }
                            vFullPath.mStrokeLineCap = cap2;
                            if (xmlPullParser2.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineJoin") != null) {
                                c = '\t';
                                i5 = typedArrayObtainAttributes2.getInt(9, -1);
                            } else {
                                c = '\t';
                                i5 = -1;
                            }
                            Paint.Join join2 = vFullPath.mStrokeLineJoin;
                            if (i5 != 0) {
                                join = i5 != 1 ? i5 != 2 ? join2 : Paint.Join.BEVEL : Paint.Join.ROUND;
                            }
                            vFullPath.mStrokeLineJoin = join;
                            float f4 = vFullPath.mStrokeMiterlimit;
                            if (xmlPullParser2.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeMiterLimit") != null) {
                                f4 = typedArrayObtainAttributes2.getFloat(10, f4);
                            }
                            vFullPath.mStrokeMiterlimit = f4;
                            theme2 = theme;
                            vFullPath.mStrokeColor = TypedArrayUtils.getNamedComplexColor(typedArrayObtainAttributes2, xmlPullParser2, theme2, "strokeColor", 3, 0);
                            float f5 = vFullPath.mStrokeAlpha;
                            if (xmlPullParser2.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeAlpha") != null) {
                                f5 = typedArrayObtainAttributes2.getFloat(11, f5);
                            }
                            vFullPath.mStrokeAlpha = f5;
                            float f6 = vFullPath.mStrokeWidth;
                            if (xmlPullParser2.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeWidth") != null) {
                                f6 = typedArrayObtainAttributes2.getFloat(4, f6);
                            }
                            vFullPath.mStrokeWidth = f6;
                            float f7 = vFullPath.mTrimPathEnd;
                            if (xmlPullParser2.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathEnd") != null) {
                                f7 = typedArrayObtainAttributes2.getFloat(6, f7);
                            }
                            vFullPath.mTrimPathEnd = f7;
                            float f8 = vFullPath.mTrimPathOffset;
                            if (xmlPullParser2.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathOffset") != null) {
                                f8 = typedArrayObtainAttributes2.getFloat(7, f8);
                            }
                            vFullPath.mTrimPathOffset = f8;
                            float f9 = vFullPath.mTrimPathStart;
                            if (xmlPullParser2.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathStart") != null) {
                                f9 = typedArrayObtainAttributes2.getFloat(5, f9);
                            }
                            vFullPath.mTrimPathStart = f9;
                            int i10 = vFullPath.mFillRule;
                            if (xmlPullParser2.getAttributeValue("http://schemas.android.com/apk/res/android", "fillType") != null) {
                                i10 = typedArrayObtainAttributes2.getInt(13, i10);
                            }
                            vFullPath.mFillRule = i10;
                        } else {
                            arrayDeque2 = arrayDeque3;
                            arrayMap2 = arrayMap4;
                        }
                        typedArrayObtainAttributes2.recycle();
                        vGroup2.mChildren.add(vFullPath);
                        if (vFullPath.getPathName() != null) {
                            arrayMap2.put(vFullPath.getPathName(), vFullPath);
                        }
                        vectorDrawableCompatState3.mChangingConfigurations = vectorDrawableCompatState3.mChangingConfigurations;
                        arrayMap = arrayMap2;
                        arrayDeque = arrayDeque2;
                        i4 = 1;
                        z4 = false;
                        z = false;
                    } else {
                        ArrayDeque arrayDeque4 = arrayDeque3;
                        ArrayMap arrayMap5 = arrayMap3;
                        arrayDeque = arrayDeque4;
                        z = false;
                        if ("clip-path".equals(name)) {
                            VClipPath vClipPath = new VClipPath();
                            if (xmlPullParser2.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                TypedArray typedArrayObtainAttributes3 = TypedArrayUtils.obtainAttributes(resources, theme2, attributeSet, AndroidResources.STYLEABLE_VECTOR_DRAWABLE_CLIP_PATH);
                                String string4 = typedArrayObtainAttributes3.getString(0);
                                if (string4 != null) {
                                    vClipPath.mPathName = string4;
                                }
                                String string5 = typedArrayObtainAttributes3.getString(1);
                                if (string5 != null) {
                                    vClipPath.mNodes = PathParser.createNodesFromPathData(string5);
                                }
                                vClipPath.mFillRule = !TypedArrayUtils.hasAttribute(xmlPullParser2, "fillType") ? 0 : typedArrayObtainAttributes3.getInt(2, 0);
                                typedArrayObtainAttributes3.recycle();
                            }
                            vGroup2.mChildren.add(vClipPath);
                            if (vClipPath.getPathName() != null) {
                                arrayMap5.put(vClipPath.getPathName(), vClipPath);
                            }
                            vectorDrawableCompatState3.mChangingConfigurations = vectorDrawableCompatState3.mChangingConfigurations;
                        } else if (OplusNotifiEventLog.TYPE_GROUP.equals(name)) {
                            VGroup vGroup3 = new VGroup();
                            TypedArray typedArrayObtainAttributes4 = TypedArrayUtils.obtainAttributes(resources, theme2, attributeSet, AndroidResources.STYLEABLE_VECTOR_DRAWABLE_GROUP);
                            float f10 = vGroup3.mRotate;
                            if (TypedArrayUtils.hasAttribute(xmlPullParser2, "rotation")) {
                                f10 = typedArrayObtainAttributes4.getFloat(5, f10);
                            }
                            vGroup3.mRotate = f10;
                            i4 = 1;
                            vGroup3.mPivotX = typedArrayObtainAttributes4.getFloat(1, vGroup3.mPivotX);
                            vGroup3.mPivotY = typedArrayObtainAttributes4.getFloat(2, vGroup3.mPivotY);
                            float f11 = vGroup3.mScaleX;
                            if (xmlPullParser2.getAttributeValue("http://schemas.android.com/apk/res/android", MultiAnimViewDelegate.PROPERTY_SCALE_X) != null) {
                                f11 = typedArrayObtainAttributes4.getFloat(3, f11);
                            }
                            vGroup3.mScaleX = f11;
                            float f12 = vGroup3.mScaleY;
                            if (xmlPullParser2.getAttributeValue("http://schemas.android.com/apk/res/android", MultiAnimViewDelegate.PROPERTY_SCALE_Y) != null) {
                                f12 = typedArrayObtainAttributes4.getFloat(4, f12);
                            }
                            vGroup3.mScaleY = f12;
                            float f13 = vGroup3.mTranslateX;
                            if (xmlPullParser2.getAttributeValue("http://schemas.android.com/apk/res/android", "translateX") != null) {
                                f13 = typedArrayObtainAttributes4.getFloat(6, f13);
                            }
                            vGroup3.mTranslateX = f13;
                            float f14 = vGroup3.mTranslateY;
                            if (xmlPullParser2.getAttributeValue("http://schemas.android.com/apk/res/android", "translateY") != null) {
                                f14 = typedArrayObtainAttributes4.getFloat(7, f14);
                            }
                            vGroup3.mTranslateY = f14;
                            String string6 = typedArrayObtainAttributes4.getString(0);
                            if (string6 != null) {
                                vGroup3.mGroupName = string6;
                            }
                            vGroup3.updateLocalMatrix();
                            typedArrayObtainAttributes4.recycle();
                            vGroup2.mChildren.add(vGroup3);
                            arrayDeque.push(vGroup3);
                            if (vGroup3.getGroupName() != null) {
                                arrayMap5.put(vGroup3.getGroupName(), vGroup3);
                            }
                            vectorDrawableCompatState3.mChangingConfigurations = vectorDrawableCompatState3.mChangingConfigurations;
                            arrayMap = arrayMap5;
                        }
                        i4 = 1;
                        arrayMap = arrayMap5;
                    }
                } else {
                    ArrayDeque arrayDeque5 = arrayDeque3;
                    arrayMap = arrayMap3;
                    arrayDeque = arrayDeque5;
                    i = depth;
                    z = z3;
                    i4 = 1;
                }
                i3 = i4;
                i2 = 3;
            } else {
                ArrayDeque arrayDeque6 = arrayDeque3;
                arrayMap = arrayMap3;
                arrayDeque = arrayDeque6;
                i = depth;
                z = z3;
                i2 = i6;
                i3 = 1;
                if (next == i2 && OplusNotifiEventLog.TYPE_GROUP.equals(xmlPullParser2.getName())) {
                    arrayDeque.pop();
                }
            }
            next = xmlPullParser2.next();
            ArrayMap arrayMap6 = arrayMap;
            arrayDeque3 = arrayDeque;
            arrayMap3 = arrayMap6;
            i6 = i2;
            i7 = i3;
            depth = i;
            z3 = z;
            i8 = 2;
        }
        if (z4) {
            throw new XmlPullParserException("no path defined");
        }
        this.mTintFilter = updateTintFilter(vectorDrawableCompatState.mTint, vectorDrawableCompatState.mTintMode);
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        Drawable drawable = this.mDelegateDrawable;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = this.mDelegateDrawable;
        return drawable != null ? drawable.isAutoMirrored() : this.mVectorState.mAutoMirrored;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        Drawable drawable = this.mDelegateDrawable;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (super.isStateful()) {
            return true;
        }
        VectorDrawableCompatState vectorDrawableCompatState = this.mVectorState;
        if (vectorDrawableCompatState == null) {
            return false;
        }
        VPathRenderer vPathRenderer = vectorDrawableCompatState.mVPathRenderer;
        if (vPathRenderer.mIsStateful == null) {
            vPathRenderer.mIsStateful = Boolean.valueOf(vPathRenderer.mRootGroup.isStateful());
        }
        if (vPathRenderer.mIsStateful.booleanValue()) {
            return true;
        }
        ColorStateList colorStateList = this.mVectorState.mTint;
        return colorStateList != null && colorStateList.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = this.mDelegateDrawable;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.mMutated && super.mutate() == this) {
            VectorDrawableCompatState vectorDrawableCompatState = this.mVectorState;
            VectorDrawableCompatState vectorDrawableCompatState2 = new VectorDrawableCompatState();
            vectorDrawableCompatState2.mTint = null;
            vectorDrawableCompatState2.mTintMode = DEFAULT_TINT_MODE;
            if (vectorDrawableCompatState != null) {
                vectorDrawableCompatState2.mChangingConfigurations = vectorDrawableCompatState.mChangingConfigurations;
                VPathRenderer vPathRenderer = vectorDrawableCompatState.mVPathRenderer;
                VPathRenderer vPathRenderer2 = new VPathRenderer();
                vPathRenderer2.mFinalPathMatrix = new Matrix();
                vPathRenderer2.mBaseWidth = 0.0f;
                vPathRenderer2.mBaseHeight = 0.0f;
                vPathRenderer2.mViewportWidth = 0.0f;
                vPathRenderer2.mViewportHeight = 0.0f;
                vPathRenderer2.mRootAlpha = 255;
                vPathRenderer2.mRootName = null;
                vPathRenderer2.mIsStateful = null;
                ArrayMap arrayMap = new ArrayMap(0);
                vPathRenderer2.mVGTargetsMap = arrayMap;
                vPathRenderer2.mRootGroup = new VGroup(vPathRenderer.mRootGroup, arrayMap);
                vPathRenderer2.mPath = new Path(vPathRenderer.mPath);
                vPathRenderer2.mRenderPath = new Path(vPathRenderer.mRenderPath);
                vPathRenderer2.mBaseWidth = vPathRenderer.mBaseWidth;
                vPathRenderer2.mBaseHeight = vPathRenderer.mBaseHeight;
                vPathRenderer2.mViewportWidth = vPathRenderer.mViewportWidth;
                vPathRenderer2.mViewportHeight = vPathRenderer.mViewportHeight;
                vPathRenderer2.mRootAlpha = vPathRenderer.mRootAlpha;
                vPathRenderer2.mRootName = vPathRenderer.mRootName;
                String str = vPathRenderer.mRootName;
                if (str != null) {
                    arrayMap.put(str, vPathRenderer2);
                }
                vPathRenderer2.mIsStateful = vPathRenderer.mIsStateful;
                VarHandle.storeStoreFence();
                vectorDrawableCompatState2.mVPathRenderer = vPathRenderer2;
                if (vectorDrawableCompatState.mVPathRenderer.mFillPaint != null) {
                    vPathRenderer2.mFillPaint = new Paint(vectorDrawableCompatState.mVPathRenderer.mFillPaint);
                }
                if (vectorDrawableCompatState.mVPathRenderer.mStrokePaint != null) {
                    vectorDrawableCompatState2.mVPathRenderer.mStrokePaint = new Paint(vectorDrawableCompatState.mVPathRenderer.mStrokePaint);
                }
                vectorDrawableCompatState2.mTint = vectorDrawableCompatState.mTint;
                vectorDrawableCompatState2.mTintMode = vectorDrawableCompatState.mTintMode;
                vectorDrawableCompatState2.mAutoMirrored = vectorDrawableCompatState.mAutoMirrored;
            }
            this.mVectorState = vectorDrawableCompatState2;
            this.mMutated = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.mDelegateDrawable;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean z;
        PorterDuff.Mode mode;
        Drawable drawable = this.mDelegateDrawable;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        VectorDrawableCompatState vectorDrawableCompatState = this.mVectorState;
        ColorStateList colorStateList = vectorDrawableCompatState.mTint;
        if (colorStateList == null || (mode = vectorDrawableCompatState.mTintMode) == null) {
            z = false;
        } else {
            this.mTintFilter = updateTintFilter(colorStateList, mode);
            invalidateSelf();
            z = true;
        }
        VPathRenderer vPathRenderer = vectorDrawableCompatState.mVPathRenderer;
        if (vPathRenderer.mIsStateful == null) {
            vPathRenderer.mIsStateful = Boolean.valueOf(vPathRenderer.mRootGroup.isStateful());
        }
        if (vPathRenderer.mIsStateful.booleanValue()) {
            boolean zOnStateChanged = vectorDrawableCompatState.mVPathRenderer.mRootGroup.onStateChanged(iArr);
            vectorDrawableCompatState.mCacheDirty |= zOnStateChanged;
            if (zOnStateChanged) {
                invalidateSelf();
                return true;
            }
        }
        return z;
    }

    @Override // android.graphics.drawable.Drawable
    public final void scheduleSelf(Runnable runnable, long j) {
        Drawable drawable = this.mDelegateDrawable;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j);
        } else {
            super.scheduleSelf(runnable, j);
        }
    }

    public void setAllowCaching(boolean z) {
        this.mAllowCaching = z;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        Drawable drawable = this.mDelegateDrawable;
        if (drawable != null) {
            drawable.setAlpha(i);
        } else if (this.mVectorState.mVPathRenderer.getRootAlpha() != i) {
            this.mVectorState.mVPathRenderer.setRootAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        Drawable drawable = this.mDelegateDrawable;
        if (drawable != null) {
            drawable.setAutoMirrored(z);
        } else {
            this.mVectorState.mAutoMirrored = z;
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i) {
        super.setChangingConfigurations(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.mDelegateDrawable;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.mColorFilter = colorFilter;
            invalidateSelf();
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z) {
        super.setFilterBitmap(z);
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTint(int i) {
        Drawable drawable = this.mDelegateDrawable;
        if (drawable != null) {
            drawable.setTint(i);
        } else {
            setTintList(ColorStateList.valueOf(i));
        }
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.mDelegateDrawable;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
            return;
        }
        VectorDrawableCompatState vectorDrawableCompatState = this.mVectorState;
        if (vectorDrawableCompatState.mTint != colorStateList) {
            vectorDrawableCompatState.mTint = colorStateList;
            this.mTintFilter = updateTintFilter(colorStateList, vectorDrawableCompatState.mTintMode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.mDelegateDrawable;
        if (drawable != null) {
            drawable.setTintMode(mode);
            return;
        }
        VectorDrawableCompatState vectorDrawableCompatState = this.mVectorState;
        if (vectorDrawableCompatState.mTintMode != mode) {
            vectorDrawableCompatState.mTintMode = mode;
            this.mTintFilter = updateTintFilter(vectorDrawableCompatState.mTint, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = this.mDelegateDrawable;
        return drawable != null ? drawable.setVisible(z, z2) : super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.mDelegateDrawable;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    public final PorterDuffColorFilter updateTintFilter(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class VectorDrawableCompatState extends Drawable.ConstantState {
        public boolean mAutoMirrored;
        public boolean mCacheDirty;
        public boolean mCachedAutoMirrored;
        public Bitmap mCachedBitmap;
        public int mCachedRootAlpha;
        public ColorStateList mCachedTint;
        public PorterDuff.Mode mCachedTintMode;
        public int mChangingConfigurations;
        public Paint mTempPaint;
        public ColorStateList mTint;
        public PorterDuff.Mode mTintMode;
        public VPathRenderer mVPathRenderer;

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.mChangingConfigurations;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable() {
            return new VectorDrawableCompat(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable(Resources resources) {
            return new VectorDrawableCompat(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class VectorDrawableDelegateState extends Drawable.ConstantState {
        public Drawable.ConstantState mDelegateState;

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final boolean canApplyTheme() {
            return this.mDelegateState.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.mDelegateState.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable() {
            VectorDrawableCompat vectorDrawableCompat = new VectorDrawableCompat();
            vectorDrawableCompat.mDelegateDrawable = (VectorDrawable) this.mDelegateState.newDrawable();
            return vectorDrawableCompat;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable(Resources resources) {
            VectorDrawableCompat vectorDrawableCompat = new VectorDrawableCompat();
            vectorDrawableCompat.mDelegateDrawable = (VectorDrawable) this.mDelegateState.newDrawable(resources);
            return vectorDrawableCompat;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
            VectorDrawableCompat vectorDrawableCompat = new VectorDrawableCompat();
            vectorDrawableCompat.mDelegateDrawable = (VectorDrawable) this.mDelegateState.newDrawable(resources, theme);
            return vectorDrawableCompat;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public abstract class VPath extends VObject {
        public int mFillRule;
        public PathParser.PathDataNode[] mNodes;
        public String mPathName;

        public VPath(VPath vPath) {
            this.mNodes = null;
            this.mFillRule = 0;
            this.mPathName = vPath.mPathName;
            this.mNodes = PathParser.deepCopyNodes(vPath.mNodes);
        }

        public PathParser.PathDataNode[] getPathData() {
            return this.mNodes;
        }

        public String getPathName() {
            return this.mPathName;
        }

        public void setPathData(PathParser.PathDataNode[] pathDataNodeArr) {
            PathParser.PathDataNode[] pathDataNodeArr2 = this.mNodes;
            if (pathDataNodeArr2 != null && pathDataNodeArr != null && pathDataNodeArr2.length == pathDataNodeArr.length) {
                for (int i = 0; i < pathDataNodeArr2.length; i++) {
                    PathParser.PathDataNode pathDataNode = pathDataNodeArr2[i];
                    char c = pathDataNode.mType;
                    PathParser.PathDataNode pathDataNode2 = pathDataNodeArr[i];
                    if (c == pathDataNode2.mType && pathDataNode.mParams.length == pathDataNode2.mParams.length) {
                    }
                }
                PathParser.PathDataNode[] pathDataNodeArr3 = this.mNodes;
                for (int i2 = 0; i2 < pathDataNodeArr.length; i2++) {
                    pathDataNodeArr3[i2].mType = pathDataNodeArr[i2].mType;
                    int i3 = 0;
                    while (true) {
                        float[] fArr = pathDataNodeArr[i2].mParams;
                        if (i3 < fArr.length) {
                            pathDataNodeArr3[i2].mParams[i3] = fArr[i3];
                            i3++;
                        }
                    }
                }
                return;
            }
            this.mNodes = PathParser.deepCopyNodes(pathDataNodeArr);
        }

        public VPath() {
            this.mNodes = null;
            this.mFillRule = 0;
        }
    }

    public VectorDrawableCompat(VectorDrawableCompatState vectorDrawableCompatState) {
        this.mAllowCaching = true;
        this.mTmpFloats = new float[9];
        this.mTmpMatrix = new Matrix();
        this.mTmpBounds = new Rect();
        this.mVectorState = vectorDrawableCompatState;
        this.mTintFilter = updateTintFilter(vectorDrawableCompatState.mTint, vectorDrawableCompatState.mTintMode);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class VGroup extends VObject {
        public final ArrayList mChildren;
        public String mGroupName;
        public final Matrix mLocalMatrix;
        public float mPivotX;
        public float mPivotY;
        public float mRotate;
        public float mScaleX;
        public float mScaleY;
        public final Matrix mStackedMatrix;
        public float mTranslateX;
        public float mTranslateY;

        /* JADX WARN: Multi-variable type inference failed */
        public VGroup(VGroup vGroup, ArrayMap arrayMap) {
            VClipPath vClipPath;
            this.mStackedMatrix = new Matrix();
            this.mChildren = new ArrayList();
            this.mRotate = 0.0f;
            this.mPivotX = 0.0f;
            this.mPivotY = 0.0f;
            this.mScaleX = 1.0f;
            this.mScaleY = 1.0f;
            this.mTranslateX = 0.0f;
            this.mTranslateY = 0.0f;
            Matrix matrix = new Matrix();
            this.mLocalMatrix = matrix;
            this.mGroupName = null;
            this.mRotate = vGroup.mRotate;
            this.mPivotX = vGroup.mPivotX;
            this.mPivotY = vGroup.mPivotY;
            this.mScaleX = vGroup.mScaleX;
            this.mScaleY = vGroup.mScaleY;
            this.mTranslateX = vGroup.mTranslateX;
            this.mTranslateY = vGroup.mTranslateY;
            String str = vGroup.mGroupName;
            this.mGroupName = str;
            if (str != null) {
                arrayMap.put(str, this);
            }
            matrix.set(vGroup.mLocalMatrix);
            ArrayList arrayList = vGroup.mChildren;
            for (int i = 0; i < arrayList.size(); i++) {
                Object obj = arrayList.get(i);
                if (obj instanceof VGroup) {
                    this.mChildren.add(new VGroup((VGroup) obj, arrayMap));
                } else {
                    if (obj instanceof VFullPath) {
                        VFullPath vFullPath = (VFullPath) obj;
                        VFullPath vFullPath2 = new VFullPath(vFullPath);
                        vFullPath2.mStrokeWidth = 0.0f;
                        vFullPath2.mStrokeAlpha = 1.0f;
                        vFullPath2.mFillAlpha = 1.0f;
                        vFullPath2.mTrimPathStart = 0.0f;
                        vFullPath2.mTrimPathEnd = 1.0f;
                        vFullPath2.mTrimPathOffset = 0.0f;
                        vFullPath2.mStrokeLineCap = Paint.Cap.BUTT;
                        vFullPath2.mStrokeLineJoin = Paint.Join.MITER;
                        vFullPath2.mStrokeMiterlimit = 4.0f;
                        vFullPath2.mStrokeColor = vFullPath.mStrokeColor;
                        vFullPath2.mStrokeWidth = vFullPath.mStrokeWidth;
                        vFullPath2.mStrokeAlpha = vFullPath.mStrokeAlpha;
                        vFullPath2.mFillColor = vFullPath.mFillColor;
                        vFullPath2.mFillRule = vFullPath.mFillRule;
                        vFullPath2.mFillAlpha = vFullPath.mFillAlpha;
                        vFullPath2.mTrimPathStart = vFullPath.mTrimPathStart;
                        vFullPath2.mTrimPathEnd = vFullPath.mTrimPathEnd;
                        vFullPath2.mTrimPathOffset = vFullPath.mTrimPathOffset;
                        vFullPath2.mStrokeLineCap = vFullPath.mStrokeLineCap;
                        vFullPath2.mStrokeLineJoin = vFullPath.mStrokeLineJoin;
                        vFullPath2.mStrokeMiterlimit = vFullPath.mStrokeMiterlimit;
                        vClipPath = vFullPath2;
                    } else {
                        if (!(obj instanceof VClipPath)) {
                            Path$$ExternalSyntheticBUOutline0.m$1("Unknown object in the tree!");
                            throw null;
                        }
                        vClipPath = new VClipPath((VClipPath) obj);
                    }
                    this.mChildren.add(vClipPath);
                    Object obj2 = vClipPath.mPathName;
                    if (obj2 != null) {
                        arrayMap.put(obj2, vClipPath);
                    }
                }
            }
        }

        public String getGroupName() {
            return this.mGroupName;
        }

        public Matrix getLocalMatrix() {
            return this.mLocalMatrix;
        }

        public float getPivotX() {
            return this.mPivotX;
        }

        public float getPivotY() {
            return this.mPivotY;
        }

        public float getRotation() {
            return this.mRotate;
        }

        public float getScaleX() {
            return this.mScaleX;
        }

        public float getScaleY() {
            return this.mScaleY;
        }

        public float getTranslateX() {
            return this.mTranslateX;
        }

        public float getTranslateY() {
            return this.mTranslateY;
        }

        @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.VObject
        public final boolean isStateful() {
            for (int i = 0; i < this.mChildren.size(); i++) {
                if (((VObject) this.mChildren.get(i)).isStateful()) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.VObject
        public final boolean onStateChanged(int[] iArr) {
            boolean zOnStateChanged = false;
            for (int i = 0; i < this.mChildren.size(); i++) {
                zOnStateChanged |= ((VObject) this.mChildren.get(i)).onStateChanged(iArr);
            }
            return zOnStateChanged;
        }

        public void setPivotX(float f) {
            if (f != this.mPivotX) {
                this.mPivotX = f;
                updateLocalMatrix();
            }
        }

        public void setPivotY(float f) {
            if (f != this.mPivotY) {
                this.mPivotY = f;
                updateLocalMatrix();
            }
        }

        public void setRotation(float f) {
            if (f != this.mRotate) {
                this.mRotate = f;
                updateLocalMatrix();
            }
        }

        public void setScaleX(float f) {
            if (f != this.mScaleX) {
                this.mScaleX = f;
                updateLocalMatrix();
            }
        }

        public void setScaleY(float f) {
            if (f != this.mScaleY) {
                this.mScaleY = f;
                updateLocalMatrix();
            }
        }

        public void setTranslateX(float f) {
            if (f != this.mTranslateX) {
                this.mTranslateX = f;
                updateLocalMatrix();
            }
        }

        public void setTranslateY(float f) {
            if (f != this.mTranslateY) {
                this.mTranslateY = f;
                updateLocalMatrix();
            }
        }

        public final void updateLocalMatrix() {
            this.mLocalMatrix.reset();
            this.mLocalMatrix.postTranslate(-this.mPivotX, -this.mPivotY);
            this.mLocalMatrix.postScale(this.mScaleX, this.mScaleY);
            this.mLocalMatrix.postRotate(this.mRotate, 0.0f, 0.0f);
            this.mLocalMatrix.postTranslate(this.mTranslateX + this.mPivotX, this.mTranslateY + this.mPivotY);
        }

        public VGroup() {
            this.mStackedMatrix = new Matrix();
            this.mChildren = new ArrayList();
            this.mRotate = 0.0f;
            this.mPivotX = 0.0f;
            this.mPivotY = 0.0f;
            this.mScaleX = 1.0f;
            this.mScaleY = 1.0f;
            this.mTranslateX = 0.0f;
            this.mTranslateY = 0.0f;
            this.mLocalMatrix = new Matrix();
            this.mGroupName = null;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        Drawable drawable = this.mDelegateDrawable;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }
}
