package com.android.systemui;

import android.animation.Animator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import java.util.HashSet;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class DessertCaseView extends FrameLayout {
    public static final float[] ALPHA_MASK;
    public static final float[] MASK;
    public static final int NUM_PASTRIES;
    public static final int[] PASTRIES;
    public static final int[] RARE_PASTRIES;
    public static final int[] XRARE_PASTRIES;
    public static final int[] XXRARE_PASTRIES;
    public final float[] hsv;
    public final int mCellSize;
    public View[] mCells;
    public int mColumns;
    public final SparseArray mDrawables;
    public final Set mFreeList;
    public final Handler mHandler;
    public int mHeight;
    public final AnonymousClass1 mJuggle;
    public int mRows;
    public boolean mStarted;
    public int mWidth;
    public final HashSet tmpSet;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.DessertCaseView$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Object this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    View childAt = ((DessertCaseView) this.this$0).getChildAt((int) (Math.random() * ((DessertCaseView) this.this$0).getChildCount()));
                    DessertCaseView dessertCaseView = (DessertCaseView) this.this$0;
                    dessertCaseView.place(childAt, new Point(DessertCaseView.irand(dessertCaseView.mColumns), DessertCaseView.irand(dessertCaseView.mRows)), true);
                    ((DessertCaseView) this.this$0).fillFreeList(500);
                    DessertCaseView dessertCaseView2 = (DessertCaseView) this.this$0;
                    if (dessertCaseView2.mStarted) {
                        dessertCaseView2.mHandler.postDelayed(dessertCaseView2.mJuggle, 2000L);
                        break;
                    }
                    break;
                default:
                    ((AnonymousClass2) this.this$0).this$0.fillFreeList(500);
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.DessertCaseView$2, reason: invalid class name */
    public final class AnonymousClass2 implements View.OnClickListener {
        public /* synthetic */ DessertCaseView this$0;
        public /* synthetic */ ImageView val$v;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            DessertCaseView dessertCaseView = this.this$0;
            ImageView imageView = this.val$v;
            dessertCaseView.getClass();
            dessertCaseView.place(imageView, new Point(DessertCaseView.irand(dessertCaseView.mColumns), DessertCaseView.irand(dessertCaseView.mRows)), true);
            DessertCaseView dessertCaseView2 = this.this$0;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(1);
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            dessertCaseView2.postDelayed(anonymousClass1, 250L);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.DessertCaseView$4, reason: invalid class name */
    public final class AnonymousClass4 implements Animator.AnimatorListener {
        public /* synthetic */ DessertCaseView this$0;
        public /* synthetic */ View val$squatter;

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            this.this$0.removeView(this.val$squatter);
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class RescalingContainer extends FrameLayout {
        public float mDarkness;
        public DessertCaseView mView;

        public RescalingContainer(Context context) {
            super(context);
            setSystemUiVisibility(5638);
        }

        public float getDarkness() {
            return this.mDarkness;
        }

        @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
        public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
            float f = i3 - i;
            float f2 = i4 - i2;
            int i5 = (int) ((f / 0.25f) / 2.0f);
            int i6 = (int) ((f2 / 0.25f) / 2.0f);
            int i7 = (int) ((f * 0.5f) + i);
            int i8 = (int) ((f2 * 0.5f) + i2);
            this.mView.layout(i7 - i5, i8 - i6, i7 + i5, i8 + i6);
        }

        public void setDarkness(float f) {
            this.mDarkness = f;
            getDarkness();
            setBackgroundColor((((int) (f * 255.0f)) << 24) & (-16777216));
        }

        public void setView(DessertCaseView dessertCaseView) {
            addView(dessertCaseView);
            this.mView = dessertCaseView;
        }
    }

    static {
        int[] iArr = {R.drawable.dessert_kitkat, R.drawable.dessert_android};
        PASTRIES = iArr;
        int[] iArr2 = {R.drawable.dessert_cupcake, R.drawable.dessert_donut, R.drawable.dessert_eclair, R.drawable.dessert_froyo, R.drawable.dessert_gingerbread, R.drawable.dessert_honeycomb, R.drawable.dessert_ics, R.drawable.dessert_jellybean};
        RARE_PASTRIES = iArr2;
        int[] iArr3 = {R.drawable.dessert_petitfour, R.drawable.dessert_donutburger, R.drawable.dessert_flan, R.drawable.dessert_keylimepie};
        XRARE_PASTRIES = iArr3;
        int[] iArr4 = {R.drawable.dessert_zombiegingerbread, R.drawable.dessert_dandroid, R.drawable.dessert_jandycane};
        XXRARE_PASTRIES = iArr4;
        NUM_PASTRIES = iArr.length + iArr2.length + iArr3.length + iArr4.length;
        MASK = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 255.0f, 0.0f, 0.0f, 0.0f, 0.0f, 255.0f, 0.0f, 0.0f, 0.0f, 0.0f, 255.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f};
        ALPHA_MASK = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 255.0f, 0.0f, 0.0f, 0.0f, 0.0f, 255.0f, 0.0f, 0.0f, 0.0f, 0.0f, 255.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f};
    }

    public DessertCaseView(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        this.mDrawables = new SparseArray(NUM_PASTRIES);
        this.mFreeList = new HashSet();
        this.mHandler = new Handler();
        int i2 = 0;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(i2);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mJuggle = anonymousClass1;
        this.hsv = new float[]{0.0f, 1.0f, 0.85f};
        this.tmpSet = new HashSet();
        Resources resources = getResources();
        this.mStarted = false;
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.dessert_case_cell_size);
        this.mCellSize = dimensionPixelSize;
        BitmapFactory.Options options = new BitmapFactory.Options();
        if (dimensionPixelSize < 512) {
            options.inSampleSize = 2;
        }
        options.inMutable = true;
        int[][] iArr = {PASTRIES, RARE_PASTRIES, XRARE_PASTRIES, XXRARE_PASTRIES};
        Bitmap bitmapDecodeResource = null;
        for (int i3 = 0; i3 < 4; i3++) {
            int[] iArr2 = iArr[i3];
            int length = iArr2.length;
            int i4 = i2;
            while (i4 < length) {
                int i5 = iArr2[i4];
                options.inBitmap = bitmapDecodeResource;
                bitmapDecodeResource = BitmapFactory.decodeResource(resources, i5, options);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeResource.getWidth(), bitmapDecodeResource.getHeight(), Bitmap.Config.ALPHA_8);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                Paint paint = new Paint();
                paint.setColorFilter(new ColorMatrixColorFilter(MASK));
                canvas.drawBitmap(bitmapDecodeResource, 0.0f, 0.0f, paint);
                BitmapDrawable bitmapDrawable = new BitmapDrawable(resources, bitmapCreateBitmap);
                bitmapDrawable.setColorFilter(new ColorMatrixColorFilter(ALPHA_MASK));
                int i6 = this.mCellSize;
                bitmapDrawable.setBounds(0, 0, i6, i6);
                this.mDrawables.append(i5, bitmapDrawable);
                i4++;
                i2 = 0;
            }
        }
    }

    public static Point[] getOccupied(View view) {
        int iIntValue = ((Integer) view.getTag(33554434)).intValue();
        Point point = (Point) view.getTag(33554433);
        if (point == null || iIntValue == 0) {
            return new Point[0];
        }
        Point[] pointArr = new Point[iIntValue * iIntValue];
        int i = 0;
        for (int i2 = 0; i2 < iIntValue; i2++) {
            int i3 = 0;
            while (i3 < iIntValue) {
                pointArr[i] = new Point(point.x + i2, point.y + i3);
                i3++;
                i++;
            }
        }
        return pointArr;
    }

    public static int irand(int i) {
        return (int) DrawerArrowDrawable$$ExternalSyntheticOutline0.m(i, 0.0f, (float) Math.random(), 0.0f);
    }

    public final synchronized void fillFreeList(int i) {
        try {
            Context context = getContext();
            int i2 = this.mCellSize;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i2, i2);
            while (!this.mFreeList.isEmpty()) {
                Point point = (Point) ((HashSet) this.mFreeList).iterator().next();
                this.mFreeList.remove(point);
                if (this.mCells[(point.y * this.mColumns) + point.x] == null) {
                    ImageView imageView = new ImageView(context);
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                    anonymousClass2.this$0 = this;
                    anonymousClass2.val$v = imageView;
                    VarHandle.storeStoreFence();
                    imageView.setOnClickListener(anonymousClass2);
                    this.hsv[0] = irand(12) * 30.0f;
                    imageView.setBackgroundColor(Color.HSVToColor(this.hsv));
                    float fRandom = (float) Math.random();
                    Drawable drawable = fRandom < 5.0E-4f ? (Drawable) this.mDrawables.get(XXRARE_PASTRIES[(int) (Math.random() * 3.0d)]) : fRandom < 0.005f ? (Drawable) this.mDrawables.get(XRARE_PASTRIES[(int) (Math.random() * 4.0d)]) : fRandom < 0.5f ? (Drawable) this.mDrawables.get(RARE_PASTRIES[(int) (Math.random() * 8.0d)]) : fRandom < 0.7f ? (Drawable) this.mDrawables.get(PASTRIES[(int) (Math.random() * 2.0d)]) : null;
                    if (drawable != null) {
                        imageView.getOverlay().add(drawable);
                    }
                    int i3 = this.mCellSize;
                    layoutParams.height = i3;
                    layoutParams.width = i3;
                    addView(imageView, layoutParams);
                    place(imageView, point, false);
                    if (i > 0) {
                        float fIntValue = ((Integer) imageView.getTag(33554434)).intValue();
                        float f = 0.5f * fIntValue;
                        imageView.setScaleX(f);
                        imageView.setScaleY(f);
                        imageView.setAlpha(0.0f);
                        imageView.animate().withLayer().scaleX(fIntValue).scaleY(fIntValue).alpha(1.0f).setDuration(i);
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public final synchronized void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.mWidth == i && this.mHeight == i2) {
            return;
        }
        boolean z = this.mStarted;
        if (z) {
            this.mStarted = false;
            this.mHandler.removeCallbacks(this.mJuggle);
        }
        this.mWidth = i;
        this.mHeight = i2;
        this.mCells = null;
        removeAllViewsInLayout();
        this.mFreeList.clear();
        int i5 = this.mHeight;
        int i6 = this.mCellSize;
        int i7 = i5 / i6;
        this.mRows = i7;
        int i8 = this.mWidth / i6;
        this.mColumns = i8;
        this.mCells = new View[i7 * i8];
        setScaleX(0.25f);
        setScaleY(0.25f);
        setTranslationX((this.mWidth - (this.mCellSize * this.mColumns)) * 0.5f * 0.25f);
        setTranslationY((this.mHeight - (this.mCellSize * this.mRows)) * 0.5f * 0.25f);
        for (int i9 = 0; i9 < this.mRows; i9++) {
            for (int i10 = 0; i10 < this.mColumns; i10++) {
                this.mFreeList.add(new Point(i10, i9));
            }
        }
        if (z) {
            start();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void place(final android.view.View r20, android.graphics.Point r21, boolean r22) {
        /*
            Method dump skipped, instructions count: 539
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.DessertCaseView.place(android.view.View, android.graphics.Point, boolean):void");
    }

    public final void start() {
        if (!this.mStarted) {
            this.mStarted = true;
            fillFreeList(2000);
        }
        this.mHandler.postDelayed(this.mJuggle, 5000L);
    }

    public DessertCaseView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DessertCaseView(Context context) {
        this(context, null);
    }
}
