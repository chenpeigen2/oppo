package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.TextView;
import androidx.appcompat.R$styleable;
import androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper;
import androidx.collection.LruCache;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.util.Consumer;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class AppCompatTextHelper {
    public boolean mAsyncFontPending;
    public final AppCompatTextViewAutoSizeHelper mAutoSizeTextHelper;
    public TintInfo mDrawableBottomTint;
    public TintInfo mDrawableEndTint;
    public TintInfo mDrawableLeftTint;
    public TintInfo mDrawableRightTint;
    public TintInfo mDrawableStartTint;
    public TintInfo mDrawableTint;
    public TintInfo mDrawableTopTint;
    public Typeface mFontTypeface;
    public final TextView mView;
    public int mStyle = 0;
    public int mFontWeight = -1;
    public String mFontVariationSettings = null;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.appcompat.widget.AppCompatTextHelper$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass1 extends ResourcesCompat.FontCallback {
        public /* synthetic */ AppCompatTextHelper this$0;
        public /* synthetic */ int val$fontWeight;
        public /* synthetic */ int val$style;
        public /* synthetic */ WeakReference val$textViewWeak;

        @Override // androidx.core.content.res.ResourcesCompat.FontCallback
        public final void onFontRetrievalFailed(int i) {
        }

        @Override // androidx.core.content.res.ResourcesCompat.FontCallback
        public final void onFontRetrieved(Typeface typeface) {
            int i = this.val$fontWeight;
            if (i != -1) {
                typeface = Typeface.create(typeface, i, (this.val$style & 2) != 0);
            }
            AppCompatTextHelper appCompatTextHelper = this.this$0;
            WeakReference weakReference = this.val$textViewWeak;
            if (appCompatTextHelper.mAsyncFontPending) {
                appCompatTextHelper.mFontTypeface = typeface;
                TextView textView = (TextView) weakReference.get();
                if (textView != null) {
                    boolean zIsAttachedToWindow = textView.isAttachedToWindow();
                    int i2 = appCompatTextHelper.mStyle;
                    if (zIsAttachedToWindow) {
                        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                        anonymousClass2.val$textView = textView;
                        anonymousClass2.val$typeface = typeface;
                        anonymousClass2.val$style = i2;
                        VarHandle.storeStoreFence();
                        textView.post(anonymousClass2);
                        return;
                    }
                    LruCache lruCache = Api26Impl.sVariationsCache;
                    String fontVariationSettings = textView.getFontVariationSettings();
                    if (!TextUtils.isEmpty(fontVariationSettings)) {
                        Api26Impl.setFontVariationSettings(textView, null);
                    }
                    textView.setTypeface(typeface, i2);
                    if (TextUtils.isEmpty(fontVariationSettings)) {
                        return;
                    }
                    Api26Impl.setFontVariationSettings(textView, fontVariationSettings);
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.appcompat.widget.AppCompatTextHelper$2, reason: invalid class name */
    /* loaded from: classes5.dex */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ int val$style;
        public /* synthetic */ TextView val$textView;
        public /* synthetic */ Typeface val$typeface;

        @Override // java.lang.Runnable
        public final void run() {
            TextView textView = this.val$textView;
            Typeface typeface = this.val$typeface;
            int i = this.val$style;
            LruCache lruCache = Api26Impl.sVariationsCache;
            String fontVariationSettings = textView.getFontVariationSettings();
            if (!TextUtils.isEmpty(fontVariationSettings)) {
                Api26Impl.setFontVariationSettings(textView, null);
            }
            textView.setTypeface(typeface, i);
            if (TextUtils.isEmpty(fontVariationSettings)) {
                return;
            }
            Api26Impl.setFontVariationSettings(textView, fontVariationSettings);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public abstract class Api26Impl {
        public static Paint sPaint;
        public static final LruCache sVariationsCache = new LruCache(30);

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class VarCacheKey {
            public String mFontVariationSettings;
            public Typeface mTypeface;
            public int mWeightAdjustment;

            public final boolean equals(Object obj) {
                if (!(obj instanceof VarCacheKey)) {
                    return false;
                }
                VarCacheKey varCacheKey = (VarCacheKey) obj;
                return this.mWeightAdjustment == varCacheKey.mWeightAdjustment && Objects.equals(this.mTypeface, varCacheKey.mTypeface) && Objects.equals(this.mFontVariationSettings, varCacheKey.mFontVariationSettings);
            }

            public final int hashCode() {
                return Objects.hash(this.mTypeface, this.mFontVariationSettings, Integer.valueOf(this.mWeightAdjustment));
            }
        }

        public static void setFontVariationSettings(TextView textView, String str) {
            if (Objects.equals(textView.getFontVariationSettings(), str)) {
                textView.setFontVariationSettings("");
            }
            textView.setFontVariationSettings(str);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class FontVariationSettingsManager {
        public String mFontVariationSettings;
        public int mFontWeightAdjustmentForTesting = -1;
        public Typeface mLastKnownTypefaceSetOnPaint;
        public Typeface mOriginalTypeface;
        public final TextView mTextView;
        public final Consumer mTypefaceSetter;

        public FontVariationSettingsManager(TextView textView, Consumer consumer) {
            this.mTextView = textView;
            this.mTypefaceSetter = consumer;
        }

        private void setTypefaceInternal(Typeface typeface) {
            this.mLastKnownTypefaceSetOnPaint = typeface;
            this.mTypefaceSetter.accept(typeface);
        }

        public String getFontVariationSettings() {
            return this.mFontVariationSettings;
        }

        public int getFontWeightAdjustment() {
            int i = this.mFontWeightAdjustmentForTesting;
            if (i != -1) {
                return i;
            }
            int i2 = this.mTextView.getContext().getResources().getConfiguration().fontWeightAdjustment;
            if (i2 == Integer.MAX_VALUE) {
                return 0;
            }
            return i2;
        }

        public Typeface getTypeface() {
            return this.mOriginalTypeface;
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x0066  */
        /* JADX WARN: Removed duplicated region for block: B:44:0x00d0  */
        /* JADX WARN: Removed duplicated region for block: B:47:0x00dc  */
        /* JADX WARN: Removed duplicated region for block: B:48:0x00e4  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean setFontVariationSettings(java.lang.String r18) {
            /*
                Method dump skipped, instructions count: 238
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.AppCompatTextHelper.FontVariationSettingsManager.setFontVariationSettings(java.lang.String):boolean");
        }

        public void setFontWeightAdjustmentForTesting(int i) {
            this.mFontWeightAdjustmentForTesting = i;
        }

        public void setTypeface(Typeface typeface) {
            this.mOriginalTypeface = typeface;
            setTypefaceInternal(typeface);
        }
    }

    public AppCompatTextHelper(TextView textView) {
        this.mView = textView;
        AppCompatTextViewAutoSizeHelper appCompatTextViewAutoSizeHelper = new AppCompatTextViewAutoSizeHelper();
        appCompatTextViewAutoSizeHelper.mAutoSizeTextType = 0;
        appCompatTextViewAutoSizeHelper.mNeedsAutoSizeText = false;
        appCompatTextViewAutoSizeHelper.mAutoSizeStepGranularityInPx = -1.0f;
        appCompatTextViewAutoSizeHelper.mAutoSizeMinTextSizeInPx = -1.0f;
        appCompatTextViewAutoSizeHelper.mAutoSizeMaxTextSizeInPx = -1.0f;
        appCompatTextViewAutoSizeHelper.mAutoSizeTextSizesInPx = new int[0];
        appCompatTextViewAutoSizeHelper.mHasPresetAutoSizeValues = false;
        appCompatTextViewAutoSizeHelper.mTextView = textView;
        appCompatTextViewAutoSizeHelper.mContext = textView.getContext();
        appCompatTextViewAutoSizeHelper.mImpl = new AppCompatTextViewAutoSizeHelper.Impl29();
        VarHandle.storeStoreFence();
        this.mAutoSizeTextHelper = appCompatTextViewAutoSizeHelper;
    }

    public static TintInfo createTintInfo(Context context, AppCompatDrawableManager appCompatDrawableManager, int i) {
        ColorStateList tintList;
        synchronized (appCompatDrawableManager) {
            tintList = appCompatDrawableManager.mResourceManager.getTintList(i, context);
        }
        if (tintList == null) {
            return null;
        }
        TintInfo tintInfo = new TintInfo();
        tintInfo.mHasTintList = true;
        tintInfo.mTintList = tintList;
        return tintInfo;
    }

    public final void applyCompoundDrawableTint(Drawable drawable, TintInfo tintInfo) {
        if (drawable == null || tintInfo == null) {
            return;
        }
        AppCompatDrawableManager.tintDrawable(drawable, tintInfo, this.mView.getDrawableState());
    }

    public final void applyCompoundDrawablesTints() {
        if (this.mDrawableLeftTint != null || this.mDrawableTopTint != null || this.mDrawableRightTint != null || this.mDrawableBottomTint != null) {
            Drawable[] compoundDrawables = this.mView.getCompoundDrawables();
            applyCompoundDrawableTint(compoundDrawables[0], this.mDrawableLeftTint);
            applyCompoundDrawableTint(compoundDrawables[1], this.mDrawableTopTint);
            applyCompoundDrawableTint(compoundDrawables[2], this.mDrawableRightTint);
            applyCompoundDrawableTint(compoundDrawables[3], this.mDrawableBottomTint);
        }
        if (this.mDrawableStartTint == null && this.mDrawableEndTint == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = this.mView.getCompoundDrawablesRelative();
        applyCompoundDrawableTint(compoundDrawablesRelative[0], this.mDrawableStartTint);
        applyCompoundDrawableTint(compoundDrawablesRelative[2], this.mDrawableEndTint);
    }

    public final void applyFontAndVariationSettings(boolean z) {
        Typeface typeface = this.mFontTypeface;
        if (typeface != null) {
            int i = this.mFontWeight;
            TextView textView = this.mView;
            if (i == -1) {
                textView.setTypeface(typeface, this.mStyle);
            } else {
                textView.setTypeface(typeface);
            }
        } else if (z) {
            this.mView.setTypeface(null);
        }
        String str = this.mFontVariationSettings;
        if (str != null) {
            Api26Impl.setFontVariationSettings(this.mView, str);
        }
    }

    public int getAutoSizeMaxTextSize() {
        return this.mAutoSizeTextHelper.getAutoSizeMaxTextSize();
    }

    public int getAutoSizeMinTextSize() {
        return this.mAutoSizeTextHelper.getAutoSizeMinTextSize();
    }

    public int getAutoSizeStepGranularity() {
        return this.mAutoSizeTextHelper.getAutoSizeStepGranularity();
    }

    public int[] getAutoSizeTextAvailableSizes() {
        return this.mAutoSizeTextHelper.getAutoSizeTextAvailableSizes();
    }

    public int getAutoSizeTextType() {
        return this.mAutoSizeTextHelper.getAutoSizeTextType();
    }

    public ColorStateList getCompoundDrawableTintList() {
        TintInfo tintInfo = this.mDrawableTint;
        if (tintInfo != null) {
            return tintInfo.mTintList;
        }
        return null;
    }

    public PorterDuff.Mode getCompoundDrawableTintMode() {
        TintInfo tintInfo = this.mDrawableTint;
        if (tintInfo != null) {
            return tintInfo.mTintMode;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:143:0x0267  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void loadFromAttributes(android.util.AttributeSet r23, int r24) {
        /*
            Method dump skipped, instructions count: 798
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.AppCompatTextHelper.loadFromAttributes(android.util.AttributeSet, int):void");
    }

    public final void onSetTextAppearance(int i, Context context) throws Resources.NotFoundException {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, R$styleable.TextAppearance);
        TintTypedArray tintTypedArray = new TintTypedArray(context, typedArrayObtainStyledAttributes);
        if (typedArrayObtainStyledAttributes.hasValue(14)) {
            setAllCaps(typedArrayObtainStyledAttributes.getBoolean(14, false));
        }
        if (typedArrayObtainStyledAttributes.hasValue(0) && typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1) == 0) {
            this.mView.setTextSize(0, 0.0f);
        }
        boolean zUpdateTypefaceAndStyle = updateTypefaceAndStyle(context, tintTypedArray);
        tintTypedArray.recycle();
        applyFontAndVariationSettings(zUpdateTypefaceAndStyle);
    }

    public void setAllCaps(boolean z) {
        this.mView.setAllCaps(z);
    }

    public void setAutoSizeTextTypeWithDefaults(int i) {
        this.mAutoSizeTextHelper.setAutoSizeTextTypeWithDefaults(i);
    }

    public void setCompoundDrawableTintList(ColorStateList colorStateList) {
        if (this.mDrawableTint == null) {
            this.mDrawableTint = new TintInfo();
        }
        TintInfo tintInfo = this.mDrawableTint;
        tintInfo.mTintList = colorStateList;
        tintInfo.mHasTintList = colorStateList != null;
        this.mDrawableLeftTint = tintInfo;
        this.mDrawableTopTint = tintInfo;
        this.mDrawableRightTint = tintInfo;
        this.mDrawableBottomTint = tintInfo;
        this.mDrawableStartTint = tintInfo;
        this.mDrawableEndTint = tintInfo;
    }

    public void setCompoundDrawableTintMode(PorterDuff.Mode mode) {
        if (this.mDrawableTint == null) {
            this.mDrawableTint = new TintInfo();
        }
        TintInfo tintInfo = this.mDrawableTint;
        tintInfo.mTintMode = mode;
        tintInfo.mHasTintMode = mode != null;
        this.mDrawableLeftTint = tintInfo;
        this.mDrawableTopTint = tintInfo;
        this.mDrawableRightTint = tintInfo;
        this.mDrawableBottomTint = tintInfo;
        this.mDrawableStartTint = tintInfo;
        this.mDrawableEndTint = tintInfo;
    }

    public final boolean updateTypefaceAndStyle(Context context, TintTypedArray tintTypedArray) {
        String string;
        Typeface typeface;
        this.mStyle = tintTypedArray.mWrapped.getInt(2, this.mStyle);
        int i = tintTypedArray.mWrapped.getInt(11, -1);
        this.mFontWeight = i;
        if (i != -1) {
            this.mStyle &= 2;
        }
        if (tintTypedArray.mWrapped.hasValue(13)) {
            this.mFontVariationSettings = tintTypedArray.mWrapped.getString(13);
        }
        if (tintTypedArray.mWrapped.hasValue(10) || tintTypedArray.mWrapped.hasValue(12)) {
            this.mFontTypeface = null;
            int i2 = tintTypedArray.mWrapped.hasValue(12) ? 12 : 10;
            int i3 = this.mFontWeight;
            int i4 = this.mStyle;
            if (!context.isRestricted()) {
                WeakReference weakReference = new WeakReference(this.mView);
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.this$0 = this;
                anonymousClass1.val$fontWeight = i3;
                anonymousClass1.val$style = i4;
                anonymousClass1.val$textViewWeak = weakReference;
                VarHandle.storeStoreFence();
                try {
                    Typeface font = tintTypedArray.getFont(i2, this.mStyle, anonymousClass1);
                    if (font != null) {
                        if (this.mFontWeight != -1) {
                            this.mFontTypeface = Typeface.create(Typeface.create(font, 0), this.mFontWeight, (this.mStyle & 2) != 0);
                        } else {
                            this.mFontTypeface = font;
                        }
                    }
                    this.mAsyncFontPending = this.mFontTypeface == null;
                } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
                }
            }
            if (this.mFontTypeface == null && (string = tintTypedArray.mWrapped.getString(i2)) != null) {
                if (this.mFontWeight != -1) {
                    this.mFontTypeface = Typeface.create(Typeface.create(string, 0), this.mFontWeight, (this.mStyle & 2) != 0);
                } else {
                    this.mFontTypeface = Typeface.create(string, this.mStyle);
                }
            }
        } else {
            if (!tintTypedArray.mWrapped.hasValue(1)) {
                int i5 = this.mFontWeight;
                if (i5 == -1 || (typeface = this.mFontTypeface) == null) {
                    return false;
                }
                this.mFontTypeface = Typeface.create(typeface, i5, (this.mStyle & 2) != 0);
                return true;
            }
            this.mAsyncFontPending = false;
            int i6 = tintTypedArray.mWrapped.getInt(1, 1);
            if (i6 == 1) {
                this.mFontTypeface = Typeface.SANS_SERIF;
                return true;
            }
            if (i6 == 2) {
                this.mFontTypeface = Typeface.SERIF;
                return true;
            }
            if (i6 == 3) {
                this.mFontTypeface = Typeface.MONOSPACE;
                return true;
            }
        }
        return true;
    }
}
