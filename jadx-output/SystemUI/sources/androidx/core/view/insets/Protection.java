package androidx.core.view.insets;

import android.graphics.drawable.Drawable;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.core.graphics.Insets;
import androidx.core.view.insets.ProtectionLayout;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class Protection {
    public final Attributes mAttributes;
    public Object mController;
    public Insets mInsets;
    public Insets mInsetsIgnoringVisibility;
    public final int mSide;
    public float mSystemAlpha;
    public float mSystemInsetAmount;
    public float mUserAlpha;
    public float mUserInsetAmount;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Attributes {
        public float mAlpha;
        public Callback mCallback;
        public Drawable mDrawable;
        public int mHeight;
        public Insets mMargin;
        public float mTranslationX;
        public float mTranslationY;
        public boolean mVisible;
        public int mWidth;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public interface Callback {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAlpha(float f) {
            if (this.mAlpha != f) {
                this.mAlpha = f;
                Callback callback = this.mCallback;
                if (callback != null) {
                    ((ProtectionLayout.AnonymousClass1) callback).val$view.setAlpha(f);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDrawable(Drawable drawable) {
            this.mDrawable = drawable;
            Callback callback = this.mCallback;
            if (callback != null) {
                ((ProtectionLayout.AnonymousClass1) callback).val$view.setBackground(drawable);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHeight(int i) {
            if (this.mHeight != i) {
                this.mHeight = i;
                Callback callback = this.mCallback;
                if (callback != null) {
                    ProtectionLayout.AnonymousClass1 anonymousClass1 = (ProtectionLayout.AnonymousClass1) callback;
                    FrameLayout.LayoutParams layoutParams = anonymousClass1.val$params;
                    layoutParams.height = i;
                    anonymousClass1.val$view.setLayoutParams(layoutParams);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMargin(Insets insets) {
            if (this.mMargin.equals(insets)) {
                return;
            }
            this.mMargin = insets;
            Callback callback = this.mCallback;
            if (callback != null) {
                ProtectionLayout.AnonymousClass1 anonymousClass1 = (ProtectionLayout.AnonymousClass1) callback;
                FrameLayout.LayoutParams layoutParams = anonymousClass1.val$params;
                layoutParams.leftMargin = insets.left;
                layoutParams.topMargin = insets.top;
                layoutParams.rightMargin = insets.right;
                layoutParams.bottomMargin = insets.bottom;
                anonymousClass1.val$view.setLayoutParams(layoutParams);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTranslationX(float f) {
            if (this.mTranslationX != f) {
                this.mTranslationX = f;
                Callback callback = this.mCallback;
                if (callback != null) {
                    ((ProtectionLayout.AnonymousClass1) callback).val$view.setTranslationX(f);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTranslationY(float f) {
            if (this.mTranslationY != f) {
                this.mTranslationY = f;
                Callback callback = this.mCallback;
                if (callback != null) {
                    ((ProtectionLayout.AnonymousClass1) callback).val$view.setTranslationY(f);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setVisible(boolean z) {
            if (this.mVisible != z) {
                this.mVisible = z;
                Callback callback = this.mCallback;
                if (callback != null) {
                    ((ProtectionLayout.AnonymousClass1) callback).val$view.setVisibility(z ? 0 : 8);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWidth(int i) {
            if (this.mWidth != i) {
                this.mWidth = i;
                Callback callback = this.mCallback;
                if (callback != null) {
                    ProtectionLayout.AnonymousClass1 anonymousClass1 = (ProtectionLayout.AnonymousClass1) callback;
                    FrameLayout.LayoutParams layoutParams = anonymousClass1.val$params;
                    layoutParams.width = i;
                    anonymousClass1.val$view.setLayoutParams(layoutParams);
                }
            }
        }

        public float getAlpha() {
            return this.mAlpha;
        }

        public Drawable getDrawable() {
            return this.mDrawable;
        }

        public int getHeight() {
            return this.mHeight;
        }

        public Insets getMargin() {
            return this.mMargin;
        }

        public float getTranslationX() {
            return this.mTranslationX;
        }

        public float getTranslationY() {
            return this.mTranslationY;
        }

        public int getWidth() {
            return this.mWidth;
        }

        public void setCallback(Callback callback) {
            if (this.mCallback == null || callback == null) {
                this.mCallback = callback;
            } else {
                Path$$ExternalSyntheticBUOutline0.m$1("Trying to overwrite the existing callback. Did you send one protection to multiple ProtectionLayouts?");
            }
        }
    }

    static {
        new PathInterpolator(0.0f, 0.0f, 0.0f, 1.0f);
        new PathInterpolator(0.6f, 0.0f, 1.0f, 1.0f);
        new PathInterpolator(0.0f, 0.0f, 0.2f, 1.0f);
        new PathInterpolator(0.4f, 0.0f, 1.0f, 1.0f);
    }

    public Protection(int i) {
        Attributes attributes = new Attributes();
        attributes.mWidth = -1;
        attributes.mHeight = -1;
        Insets insets = Insets.NONE;
        attributes.mMargin = insets;
        attributes.mVisible = false;
        attributes.mDrawable = null;
        attributes.mTranslationX = 0.0f;
        attributes.mTranslationY = 0.0f;
        attributes.mAlpha = 1.0f;
        this.mAttributes = attributes;
        this.mInsets = insets;
        this.mInsetsIgnoringVisibility = insets;
        this.mSystemAlpha = 1.0f;
        this.mUserAlpha = 1.0f;
        this.mSystemInsetAmount = 1.0f;
        this.mUserInsetAmount = 1.0f;
        this.mController = null;
        if (i == 1 || i == 2 || i == 4 || i == 8) {
            this.mSide = i;
        } else {
            Path$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Unexpected side: "));
            throw null;
        }
    }

    private void setAlphaInternal(float f) {
        this.mUserAlpha = f;
        this.mAttributes.setAlpha(this.mSystemAlpha * f);
    }

    private void setInsetAmountInternal(float f) {
        this.mUserInsetAmount = f;
        updateInsetAmount();
    }

    public abstract void dispatchColorHint(int i);

    public float getAlpha() {
        return this.mUserAlpha;
    }

    public Attributes getAttributes() {
        return this.mAttributes;
    }

    public Object getController() {
        return this.mController;
    }

    public float getInsetAmount() {
        return this.mUserInsetAmount;
    }

    public int getSide() {
        return this.mSide;
    }

    public int getThickness(int i) {
        return i;
    }

    public void setAlpha(float f) {
        if (f < 0.0f || f > 1.0f) {
            Path$$ExternalSyntheticBUOutline0.m(Protection$$ExternalSyntheticOutline0.m(f, "Alpha must in a range of [0, 1]. Got: "));
        } else {
            setAlphaInternal(f);
        }
    }

    public void setController(Object obj) {
        this.mController = obj;
    }

    public void setDrawable(Drawable drawable) {
        this.mAttributes.setDrawable(drawable);
    }

    public void setInsetAmount(float f) {
        if (f < 0.0f || f > 1.0f) {
            Path$$ExternalSyntheticBUOutline0.m(Protection$$ExternalSyntheticOutline0.m(f, "Inset amount must in a range of [0, 1]. Got: "));
        } else {
            setInsetAmountInternal(f);
        }
    }

    public void setSystemAlpha(float f) {
        this.mSystemAlpha = f;
        this.mAttributes.setAlpha(f * this.mUserAlpha);
    }

    public void setSystemInsetAmount(float f) {
        this.mSystemInsetAmount = f;
        updateInsetAmount();
    }

    public void setSystemVisible(boolean z) {
        this.mAttributes.setVisible(z);
    }

    public final void updateInsetAmount() {
        float f = this.mUserInsetAmount * this.mSystemInsetAmount;
        Attributes attributes = this.mAttributes;
        int i = this.mSide;
        if (i == 1) {
            attributes.setTranslationX((-(1.0f - f)) * attributes.mWidth);
            return;
        }
        if (i == 2) {
            attributes.setTranslationY((-(1.0f - f)) * attributes.mHeight);
        } else if (i == 4) {
            attributes.setTranslationX((1.0f - f) * attributes.mWidth);
        } else {
            if (i != 8) {
                return;
            }
            attributes.setTranslationY((1.0f - f) * attributes.mHeight);
        }
    }

    public final Insets updateLayout() {
        int i;
        Attributes attributes = this.mAttributes;
        Insets insetsOf = Insets.NONE;
        int i2 = this.mSide;
        if (i2 == 1) {
            i = this.mInsets.left;
            attributes.setWidth(getThickness(this.mInsetsIgnoringVisibility.left));
            if (this instanceof ColorProtection) {
                insetsOf = Insets.of(i, 0, 0, 0);
            }
        } else if (i2 == 2) {
            i = this.mInsets.top;
            attributes.setHeight(getThickness(this.mInsetsIgnoringVisibility.top));
            if (this instanceof ColorProtection) {
                insetsOf = Insets.of(0, i, 0, 0);
            }
        } else if (i2 == 4) {
            i = this.mInsets.right;
            attributes.setWidth(getThickness(this.mInsetsIgnoringVisibility.right));
            if (this instanceof ColorProtection) {
                insetsOf = Insets.of(0, 0, i, 0);
            }
        } else if (i2 != 8) {
            i = 0;
        } else {
            i = this.mInsets.bottom;
            attributes.setHeight(getThickness(this.mInsetsIgnoringVisibility.bottom));
            if (this instanceof ColorProtection) {
                insetsOf = Insets.of(0, 0, 0, i);
            }
        }
        setSystemVisible(i > 0);
        setSystemAlpha(i > 0 ? 1.0f : 0.0f);
        setSystemInsetAmount(i > 0 ? 1.0f : 0.0f);
        return insetsOf;
    }
}
