package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import androidx.appcompat.widget.AppCompatDrawableManager;
import androidx.collection.LruCache;
import androidx.collection.SparseArrayCompat;
import androidx.collection.SparseArrayCompatKt;
import androidx.collection.internal.ContainerHelpersKt;
import androidx.vectordrawable.graphics.drawable.VectorDrawableCompat;
import com.android.systemui.R;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.WeakHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ResourceManagerInternal {
    public static ResourceManagerInternal INSTANCE;
    public WeakHashMap mDrawableCaches;
    public boolean mHasCheckedVectorDrawableSetup;
    public ResourceManagerHooks mHooks;
    public WeakHashMap mTintLists;
    public TypedValue mTypedValue;
    public static final PorterDuff.Mode DEFAULT_MODE = PorterDuff.Mode.SRC_IN;
    public static final ColorFilterLruCache COLOR_FILTER_CACHE = new ColorFilterLruCache(6);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class ColorFilterLruCache extends LruCache {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface ResourceManagerHooks {
    }

    public static synchronized ResourceManagerInternal get() {
        try {
            if (INSTANCE == null) {
                ResourceManagerInternal resourceManagerInternal = new ResourceManagerInternal();
                resourceManagerInternal.mDrawableCaches = new WeakHashMap(0);
                VarHandle.storeStoreFence();
                INSTANCE = resourceManagerInternal;
            }
        } catch (Throwable th) {
            throw th;
        }
        return INSTANCE;
    }

    public static synchronized PorterDuffColorFilter getPorterDuffColorFilter(int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        ColorFilterLruCache colorFilterLruCache = COLOR_FILTER_CACHE;
        colorFilterLruCache.getClass();
        int i2 = (31 + i) * 31;
        porterDuffColorFilter = (PorterDuffColorFilter) colorFilterLruCache.get(Integer.valueOf(mode.hashCode() + i2));
        if (porterDuffColorFilter == null) {
            porterDuffColorFilter = new PorterDuffColorFilter(i, mode);
        }
        return porterDuffColorFilter;
    }

    public final void addTintListToCache(Context context, int i, ColorStateList colorStateList) {
        if (this.mTintLists == null) {
            this.mTintLists = new WeakHashMap();
        }
        SparseArrayCompat sparseArrayCompat = (SparseArrayCompat) this.mTintLists.get(context);
        if (sparseArrayCompat == null) {
            sparseArrayCompat = new SparseArrayCompat(0);
            this.mTintLists.put(context, sparseArrayCompat);
        }
        int i2 = sparseArrayCompat.size;
        if (i2 != 0 && i <= sparseArrayCompat.keys[i2 - 1]) {
            sparseArrayCompat.put(i, colorStateList);
            return;
        }
        if (sparseArrayCompat.garbage && i2 >= sparseArrayCompat.keys.length) {
            SparseArrayCompatKt.access$gc(sparseArrayCompat);
        }
        int i3 = sparseArrayCompat.size;
        if (i3 >= sparseArrayCompat.keys.length) {
            int iIdealIntArraySize = ContainerHelpersKt.idealIntArraySize(i3 + 1);
            sparseArrayCompat.keys = Arrays.copyOf(sparseArrayCompat.keys, iIdealIntArraySize);
            sparseArrayCompat.values = Arrays.copyOf(sparseArrayCompat.values, iIdealIntArraySize);
        }
        sparseArrayCompat.keys[i3] = i;
        sparseArrayCompat.values[i3] = colorStateList;
        sparseArrayCompat.size = i3 + 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.drawable.Drawable createDrawableIfNeeded(int r9, android.content.Context r10) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 214
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ResourceManagerInternal.createDrawableIfNeeded(int, android.content.Context):android.graphics.drawable.Drawable");
    }

    public final synchronized Drawable getDrawable(Context context, int i, boolean z) {
        Drawable drawableCreateDrawableIfNeeded;
        try {
            if (!this.mHasCheckedVectorDrawableSetup) {
                this.mHasCheckedVectorDrawableSetup = true;
                Drawable drawable = getDrawable(context, R.drawable.abc_vector_test);
                if (drawable == null || (!(drawable instanceof VectorDrawableCompat) && !"android.graphics.drawable.VectorDrawable".equals(drawable.getClass().getName()))) {
                    this.mHasCheckedVectorDrawableSetup = false;
                    throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
                }
            }
            drawableCreateDrawableIfNeeded = createDrawableIfNeeded(i, context);
            if (drawableCreateDrawableIfNeeded == null) {
                drawableCreateDrawableIfNeeded = context.getDrawable(i);
            }
            if (drawableCreateDrawableIfNeeded != null) {
                drawableCreateDrawableIfNeeded = tintDrawable(context, i, z, drawableCreateDrawableIfNeeded);
            }
            if (drawableCreateDrawableIfNeeded != null) {
                Rect rect = DrawableUtils.INSETS_NONE;
            }
        } catch (Throwable th) {
            throw th;
        }
        return drawableCreateDrawableIfNeeded;
    }

    public final synchronized ColorStateList getTintList(int i, Context context) {
        ColorStateList colorStateList;
        SparseArrayCompat sparseArrayCompat;
        WeakHashMap weakHashMap = this.mTintLists;
        ColorStateList tintListForDrawableRes = null;
        colorStateList = (weakHashMap == null || (sparseArrayCompat = (SparseArrayCompat) weakHashMap.get(context)) == null) ? null : (ColorStateList) sparseArrayCompat.get(i);
        if (colorStateList == null) {
            ResourceManagerHooks resourceManagerHooks = this.mHooks;
            if (resourceManagerHooks != null) {
                tintListForDrawableRes = ((AppCompatDrawableManager.AnonymousClass1) resourceManagerHooks).getTintListForDrawableRes(i, context);
            }
            if (tintListForDrawableRes != null) {
                addTintListToCache(context, i, tintListForDrawableRes);
            }
            colorStateList = tintListForDrawableRes;
        }
        return colorStateList;
    }

    public synchronized void setHooks(ResourceManagerHooks resourceManagerHooks) {
        this.mHooks = resourceManagerHooks;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.drawable.Drawable tintDrawable(android.content.Context r8, int r9, boolean r10, android.graphics.drawable.Drawable r11) {
        /*
            r7 = this;
            android.content.res.ColorStateList r0 = r7.getTintList(r9, r8)
            r1 = 0
            if (r0 == 0) goto L20
            android.graphics.drawable.Drawable r8 = r11.mutate()
            r8.setTintList(r0)
            androidx.appcompat.widget.ResourceManagerInternal$ResourceManagerHooks r7 = r7.mHooks
            if (r7 != 0) goto L13
            goto L1a
        L13:
            r7 = 2131232401(0x7f080691, float:1.808091E38)
            if (r9 != r7) goto L1a
            android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.MULTIPLY
        L1a:
            if (r1 == 0) goto L1f
            r8.setTintMode(r1)
        L1f:
            return r8
        L20:
            androidx.appcompat.widget.ResourceManagerInternal$ResourceManagerHooks r7 = r7.mHooks
            r0 = 2130969010(0x7f0401b2, float:1.754669E38)
            r2 = 2130969008(0x7f0401b0, float:1.7546686E38)
            if (r7 == 0) goto L94
            r3 = 2131232392(0x7f080688, float:1.8080892E38)
            r4 = 16908301(0x102000d, float:2.3877265E-38)
            r5 = 16908303(0x102000f, float:2.387727E-38)
            r6 = 16908288(0x1020000, float:2.387723E-38)
            if (r9 != r3) goto L5e
            r7 = r11
            android.graphics.drawable.LayerDrawable r7 = (android.graphics.drawable.LayerDrawable) r7
            android.graphics.drawable.Drawable r9 = r7.findDrawableByLayerId(r6)
            int r10 = androidx.appcompat.widget.ThemeUtils.getThemeAttrColor(r0, r8)
            android.graphics.PorterDuff$Mode r1 = androidx.appcompat.widget.AppCompatDrawableManager.DEFAULT_MODE
            androidx.appcompat.widget.AppCompatDrawableManager.AnonymousClass1.setPorterDuffColorFilter(r9, r10, r1)
            android.graphics.drawable.Drawable r9 = r7.findDrawableByLayerId(r5)
            int r10 = androidx.appcompat.widget.ThemeUtils.getThemeAttrColor(r0, r8)
            androidx.appcompat.widget.AppCompatDrawableManager.AnonymousClass1.setPorterDuffColorFilter(r9, r10, r1)
            android.graphics.drawable.Drawable r7 = r7.findDrawableByLayerId(r4)
            int r8 = androidx.appcompat.widget.ThemeUtils.getThemeAttrColor(r2, r8)
            androidx.appcompat.widget.AppCompatDrawableManager.AnonymousClass1.setPorterDuffColorFilter(r7, r8, r1)
            return r11
        L5e:
            r3 = 2131232383(0x7f08067f, float:1.8080874E38)
            if (r9 == r3) goto L6d
            r3 = 2131232382(0x7f08067e, float:1.8080872E38)
            if (r9 == r3) goto L6d
            r3 = 2131232384(0x7f080680, float:1.8080876E38)
            if (r9 != r3) goto L94
        L6d:
            r7 = r11
            android.graphics.drawable.LayerDrawable r7 = (android.graphics.drawable.LayerDrawable) r7
            android.graphics.drawable.Drawable r9 = r7.findDrawableByLayerId(r6)
            int r10 = androidx.appcompat.widget.ThemeUtils.getDisabledThemeAttrColor(r0, r8)
            android.graphics.PorterDuff$Mode r0 = androidx.appcompat.widget.AppCompatDrawableManager.DEFAULT_MODE
            androidx.appcompat.widget.AppCompatDrawableManager.AnonymousClass1.setPorterDuffColorFilter(r9, r10, r0)
            android.graphics.drawable.Drawable r9 = r7.findDrawableByLayerId(r5)
            int r10 = androidx.appcompat.widget.ThemeUtils.getThemeAttrColor(r2, r8)
            androidx.appcompat.widget.AppCompatDrawableManager.AnonymousClass1.setPorterDuffColorFilter(r9, r10, r0)
            android.graphics.drawable.Drawable r7 = r7.findDrawableByLayerId(r4)
            int r8 = androidx.appcompat.widget.ThemeUtils.getThemeAttrColor(r2, r8)
            androidx.appcompat.widget.AppCompatDrawableManager.AnonymousClass1.setPorterDuffColorFilter(r7, r8, r0)
            return r11
        L94:
            if (r7 == 0) goto Lee
            androidx.appcompat.widget.AppCompatDrawableManager$1 r7 = (androidx.appcompat.widget.AppCompatDrawableManager.AnonymousClass1) r7
            android.graphics.PorterDuff$Mode r3 = androidx.appcompat.widget.AppCompatDrawableManager.DEFAULT_MODE
            int[] r4 = r7.COLORFILTER_TINT_COLOR_CONTROL_NORMAL
            boolean r4 = androidx.appcompat.widget.AppCompatDrawableManager.AnonymousClass1.arrayContains(r9, r4)
            r5 = 1
            r6 = -1
            if (r4 == 0) goto La6
        La4:
            r7 = r6
            goto Ld7
        La6:
            int[] r0 = r7.COLORFILTER_COLOR_CONTROL_ACTIVATED
            boolean r0 = androidx.appcompat.widget.AppCompatDrawableManager.AnonymousClass1.arrayContains(r9, r0)
            if (r0 == 0) goto Lb0
            r0 = r2
            goto La4
        Lb0:
            int[] r7 = r7.COLORFILTER_COLOR_BACKGROUND_MULTIPLY
            boolean r7 = androidx.appcompat.widget.AppCompatDrawableManager.AnonymousClass1.arrayContains(r9, r7)
            r0 = 16842801(0x1010031, float:2.3693695E-38)
            if (r7 == 0) goto Lbe
            android.graphics.PorterDuff$Mode r3 = android.graphics.PorterDuff.Mode.MULTIPLY
            goto La4
        Lbe:
            r7 = 2131232369(0x7f080671, float:1.8080845E38)
            if (r9 != r7) goto Lce
            r7 = 1109603123(0x42233333, float:40.8)
            int r7 = java.lang.Math.round(r7)
            r0 = 16842800(0x1010030, float:2.3693693E-38)
            goto Ld7
        Lce:
            r7 = 2131232348(0x7f08065c, float:1.8080803E38)
            if (r9 != r7) goto Ld4
            goto La4
        Ld4:
            r0 = 0
            r5 = r0
            goto La4
        Ld7:
            if (r5 == 0) goto Lee
            android.graphics.drawable.Drawable r9 = r11.mutate()
            int r8 = androidx.appcompat.widget.ThemeUtils.getThemeAttrColor(r0, r8)
            android.graphics.PorterDuffColorFilter r8 = androidx.appcompat.widget.AppCompatDrawableManager.getPorterDuffColorFilter(r8, r3)
            r9.setColorFilter(r8)
            if (r7 == r6) goto Lf1
            r9.setAlpha(r7)
            return r11
        Lee:
            if (r10 == 0) goto Lf1
            return r1
        Lf1:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ResourceManagerInternal.tintDrawable(android.content.Context, int, boolean, android.graphics.drawable.Drawable):android.graphics.drawable.Drawable");
    }

    public final synchronized Drawable getDrawable(Context context, int i) {
        return getDrawable(context, i, false);
    }
}
