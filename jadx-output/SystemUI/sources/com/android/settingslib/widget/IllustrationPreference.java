package com.android.settingslib.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Animatable2;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.preference.Preference;
import androidx.preference.PreferenceViewHolder;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.R$styleable;
import com.android.systemui.R;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class IllustrationPreference extends Preference {
    public final AnonymousClass1 mAnimationCallback;
    public final AnonymousClass2 mAnimationCallbackCompat;
    public boolean mCacheComposition;
    public CharSequence mContentDescription;
    public Drawable mImageDrawable;
    public int mImageResId;
    public Uri mImageUri;
    public boolean mIsAnimatable;
    public boolean mIsAnimationPaused;
    public boolean mIsTablet;
    public boolean mLottieDynamicColor;
    public int mMaxHeight;
    public View mMiddleGroundView;
    public int mRepeatCount;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.widget.IllustrationPreference$1, reason: invalid class name */
    public final class AnonymousClass1 extends Animatable2.AnimationCallback {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.graphics.drawable.Animatable2.AnimationCallback
        public final void onAnimationEnd(Drawable drawable) {
            ((Animatable) drawable).start();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.widget.IllustrationPreference$2, reason: invalid class name */
    public final class AnonymousClass2 extends Animatable2Compat.AnimationCallback {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.vectordrawable.graphics.drawable.Animatable2Compat.AnimationCallback
        public final void onAnimationEnd(Drawable drawable) {
            ((Animatable) drawable).start();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.widget.IllustrationPreference$3, reason: invalid class name */
    public final class AnonymousClass3 extends View.AccessibilityDelegate {
        public AnonymousClass3() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, IllustrationPreference.this.getActionLabelForAnimation()));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnBindListener {
    }

    public IllustrationPreference(Context context) {
        super(context);
        this.mMaxHeight = -1;
        this.mCacheComposition = true;
        this.mRepeatCount = -1;
        this.mAnimationCallback = new AnonymousClass1();
        this.mAnimationCallbackCompat = new AnonymousClass2();
        init$2(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getActionLabelForAnimation() {
        return this.mIsAnimationPaused ? getContext().getString(R.string.settingslib_action_label_resume) : getContext().getString(R.string.settingslib_action_label_pause);
    }

    public static void resetAnimations(LottieAnimationView lottieAnimationView) {
        Object drawable = lottieAnimationView.getDrawable();
        if (drawable instanceof Animatable) {
            if (drawable instanceof Animatable2) {
                ((Animatable2) drawable).clearAnimationCallbacks();
            } else if (drawable instanceof Animatable2Compat) {
                ((Animatable2Compat) drawable).clearAnimationCallbacks();
            }
            ((Animatable) drawable).stop();
        }
        lottieAnimationView.cancelAnimation();
    }

    public CharSequence getContentDescription() {
        return this.mContentDescription;
    }

    public Drawable getImageDrawable() {
        return this.mImageDrawable;
    }

    public Uri getImageUri() {
        return this.mImageUri;
    }

    public int getLottieAnimationResId() {
        return this.mImageResId;
    }

    public final void init$2(Context context, AttributeSet attributeSet) {
        setLayoutResource(R.layout.illustration_preference);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.LottieAnimationView, 0, 0);
            this.mImageResId = typedArrayObtainStyledAttributes.getResourceId(14, 0);
            this.mCacheComposition = typedArrayObtainStyledAttributes.getBoolean(2, true);
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, com.android.settingslib.widget.preference.illustration.R$styleable.IllustrationPreference, 0, 0);
            this.mLottieDynamicColor = typedArrayObtainStyledAttributes2.getBoolean(0, false);
            typedArrayObtainStyledAttributes2.recycle();
        }
        boolean z = SettingsThemeHelper.isExpressiveTheme(context) && SettingsThemeHelper.isTablet(context);
        this.mIsTablet = z;
        if (z) {
            setMaxHeight(context.getResources().getDimensionPixelSize(R.dimen.settingslib_illustration_height_tablet));
        }
        setPersistent(false);
    }

    @Override // androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) throws Resources.NotFoundException, ClassNotFoundException, IOException {
        InputStream inputStreamOpenRawResource;
        InputStream inputStreamOpenInputStream;
        super.onBindViewHolder(preferenceViewHolder);
        FrameLayout frameLayout = (FrameLayout) preferenceViewHolder.findViewById(R.id.illustration_frame);
        ImageView imageView = (ImageView) preferenceViewHolder.findViewById(R.id.background_view);
        ImageView imageView2 = (ImageView) preferenceViewHolder.findViewById(R.id.background_view_tablet);
        boolean zIsExpressiveTheme = SettingsThemeHelper.isExpressiveTheme(getContext());
        if (imageView != null) {
            imageView.setVisibility(zIsExpressiveTheme ? 4 : this.mIsTablet ? 8 : 0);
        }
        if (imageView2 != null) {
            imageView2.setVisibility(zIsExpressiveTheme ? 4 : !this.mIsTablet ? 8 : 0);
        }
        if (this.mIsTablet) {
            imageView = imageView2;
        }
        FrameLayout frameLayout2 = (FrameLayout) preferenceViewHolder.findViewById(R.id.middleground_layout);
        LottieAnimationView lottieAnimationView = (LottieAnimationView) preferenceViewHolder.findViewById(R.id.lottie_view);
        if (lottieAnimationView != null && !TextUtils.isEmpty(this.mContentDescription)) {
            lottieAnimationView.setContentDescription(this.mContentDescription);
            lottieAnimationView.setImportantForAccessibility(1);
            ((View) frameLayout.getParent()).setImportantForAccessibility(1);
        }
        int i = getContext().getResources().getDisplayMetrics().widthPixels;
        int i2 = getContext().getResources().getDisplayMetrics().heightPixels;
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        if (i >= i2) {
            i = i2;
        }
        layoutParams.width = i;
        frameLayout.setLayoutParams(layoutParams);
        lottieAnimationView.setCacheComposition(this.mCacheComposition);
        if (this.mImageDrawable != null) {
            resetAnimations(lottieAnimationView);
            lottieAnimationView.setImageDrawable(this.mImageDrawable);
            Drawable drawable = lottieAnimationView.getDrawable();
            if (drawable != null) {
                startAnimation(drawable);
                this.mIsAnimatable = false;
            }
        }
        if (this.mImageUri != null) {
            resetAnimations(lottieAnimationView);
            lottieAnimationView.setImageURI(this.mImageUri);
            Drawable drawable2 = lottieAnimationView.getDrawable();
            if (drawable2 != null) {
                startAnimation(drawable2);
                this.mIsAnimatable = false;
            } else {
                Uri uri = this.mImageUri;
                int i3 = this.mRepeatCount;
                try {
                    inputStreamOpenInputStream = lottieAnimationView.getContext().getContentResolver().openInputStream(uri);
                } catch (FileNotFoundException e) {
                    Log.w("IllustrationPreference", "Cannot find content uri: " + uri, e);
                    inputStreamOpenInputStream = null;
                }
                IllustrationPreference$$ExternalSyntheticLambda1 illustrationPreference$$ExternalSyntheticLambda1 = new IllustrationPreference$$ExternalSyntheticLambda1();
                illustrationPreference$$ExternalSyntheticLambda1.f$0 = uri;
                VarHandle.storeStoreFence();
                lottieAnimationView.setFailureListener(illustrationPreference$$ExternalSyntheticLambda1);
                lottieAnimationView.setAnimation(inputStreamOpenInputStream, (String) null);
                lottieAnimationView.setRepeatCount(i3);
                lottieAnimationView.playAnimation();
                this.mIsAnimatable = true;
            }
        }
        if (this.mImageResId > 0) {
            try {
                inputStreamOpenRawResource = lottieAnimationView.getResources().openRawResource(this.mImageResId);
                try {
                } finally {
                }
            } catch (IOException e2) {
                Log.w("IllustrationPreference", "Unable to open Lottie raw resource", e2);
            }
            if (inputStreamOpenRawResource.read() == -1) {
                lottieAnimationView.setVisibility(8);
                frameLayout.setVisibility(8);
                inputStreamOpenRawResource.close();
            } else {
                inputStreamOpenRawResource.close();
                lottieAnimationView.setVisibility(0);
                frameLayout.setVisibility(0);
                resetAnimations(lottieAnimationView);
                lottieAnimationView.setImageResource(this.mImageResId);
                Drawable drawable3 = lottieAnimationView.getDrawable();
                if (drawable3 != null) {
                    startAnimation(drawable3);
                    this.mIsAnimatable = false;
                } else {
                    int i4 = this.mImageResId;
                    int i5 = this.mRepeatCount;
                    IllustrationPreference$$ExternalSyntheticLambda2 illustrationPreference$$ExternalSyntheticLambda2 = new IllustrationPreference$$ExternalSyntheticLambda2();
                    illustrationPreference$$ExternalSyntheticLambda2.f$0 = i4;
                    VarHandle.storeStoreFence();
                    lottieAnimationView.setFailureListener(illustrationPreference$$ExternalSyntheticLambda2);
                    lottieAnimationView.setAnimation(i4);
                    lottieAnimationView.setRepeatCount(i5);
                    lottieAnimationView.playAnimation();
                    this.mIsAnimatable = true;
                }
            }
        }
        if (this.mIsAnimatable) {
            if (TextUtils.isEmpty(this.mContentDescription)) {
                lottieAnimationView.setContentDescription(getContext().getString(R.string.settingslib_illustration_content_description));
                Log.w("IllustrationPreference", "Illustration should have a content description. preference key = " + getKey());
            }
            IllustrationPreference$$ExternalSyntheticLambda0 illustrationPreference$$ExternalSyntheticLambda0 = new IllustrationPreference$$ExternalSyntheticLambda0();
            illustrationPreference$$ExternalSyntheticLambda0.f$0 = this;
            illustrationPreference$$ExternalSyntheticLambda0.f$1 = lottieAnimationView;
            illustrationPreference$$ExternalSyntheticLambda0.f$2 = frameLayout;
            VarHandle.storeStoreFence();
            frameLayout.setOnClickListener(illustrationPreference$$ExternalSyntheticLambda0);
            frameLayout.setAccessibilityDelegate(new AnonymousClass3());
        }
        if (this.mMaxHeight != -1) {
            Resources resources = imageView.getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.settingslib_illustration_width);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.settingslib_illustration_height);
            int i6 = this.mMaxHeight;
            imageView.setMaxHeight(i6);
            lottieAnimationView.setMaxHeight(i6);
            lottieAnimationView.setMaxWidth((int) (i6 * (dimensionPixelSize / dimensionPixelSize2)));
        }
        frameLayout2.removeAllViews();
        View view = this.mMiddleGroundView;
        if (view != null) {
            frameLayout2.addView(view);
            frameLayout2.setVisibility(0);
        } else {
            frameLayout2.setVisibility(8);
        }
        if (this.mLottieDynamicColor) {
            LottieColorUtils.applyDynamicColors(getContext(), lottieAnimationView);
        }
        if (SettingsThemeHelper.isExpressiveTheme(getContext())) {
            LottieColorUtils.applyMaterialColor(getContext(), lottieAnimationView);
        }
    }

    public void setContentDescription(CharSequence charSequence) {
        if (TextUtils.equals(this.mContentDescription, charSequence)) {
            return;
        }
        this.mContentDescription = charSequence;
        notifyChanged();
    }

    public void setImageDrawable(Drawable drawable) {
        if (drawable != this.mImageDrawable) {
            this.mImageUri = null;
            this.mImageResId = 0;
            this.mImageDrawable = drawable;
            notifyChanged();
        }
    }

    public void setImageUri(Uri uri) {
        if (uri != this.mImageUri) {
            this.mImageDrawable = null;
            this.mImageResId = 0;
            this.mImageUri = uri;
            notifyChanged();
        }
    }

    public void setLottieAnimationResId(int i) {
        if (i != this.mImageResId) {
            this.mImageDrawable = null;
            this.mImageUri = null;
            this.mImageResId = i;
            notifyChanged();
        }
    }

    public void setMaxHeight(int i) {
        if (i != this.mMaxHeight) {
            this.mMaxHeight = i;
            notifyChanged();
        }
    }

    public void setMiddleGroundView(View view) {
        if (view != this.mMiddleGroundView) {
            this.mMiddleGroundView = view;
            notifyChanged();
        }
    }

    public void setOnBindListener(OnBindListener onBindListener) {
    }

    public void setRepeatCount(int i) {
        this.mRepeatCount = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void startAnimation(Drawable drawable) {
        if (drawable instanceof Animatable) {
            if (drawable instanceof Animatable2) {
                ((Animatable2) drawable).registerAnimationCallback(this.mAnimationCallback);
            } else if (drawable instanceof Animatable2Compat) {
                ((Animatable2Compat) drawable).registerAnimationCallback(this.mAnimationCallbackCompat);
            } else if (drawable instanceof AnimationDrawable) {
                ((AnimationDrawable) drawable).setOneShot(false);
            }
            ((Animatable) drawable).start();
        }
    }

    public void setContentDescription(int i) {
        setContentDescription(getContext().getText(i));
    }

    public IllustrationPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mMaxHeight = -1;
        this.mCacheComposition = true;
        this.mRepeatCount = -1;
        this.mAnimationCallback = new AnonymousClass1();
        this.mAnimationCallbackCompat = new AnonymousClass2();
        init$2(context, attributeSet);
    }

    public IllustrationPreference(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mMaxHeight = -1;
        this.mCacheComposition = true;
        this.mRepeatCount = -1;
        this.mAnimationCallback = new AnonymousClass1();
        this.mAnimationCallbackCompat = new AnonymousClass2();
        init$2(context, attributeSet);
    }

    public IllustrationPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mMaxHeight = -1;
        this.mCacheComposition = true;
        this.mRepeatCount = -1;
        this.mAnimationCallback = new AnonymousClass1();
        this.mAnimationCallbackCompat = new AnonymousClass2();
        init$2(context, attributeSet);
    }
}
