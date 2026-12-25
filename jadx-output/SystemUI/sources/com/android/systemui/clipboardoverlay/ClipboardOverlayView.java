package com.android.systemui.clipboardoverlay;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Insets;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.DisplayCutout;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.android.systemui.R;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.systemui.screenshot.DraggableConstraintLayout;
import com.android.systemui.screenshot.ui.binder.ActionButtonViewBinder;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class ClipboardOverlayView extends DraggableConstraintLayout {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final ArrayList mActionChips;
    public LinearLayout mActionContainer;
    public ClipboardOverlayWindow mClipboardOverlayWindow;
    public View mClipboardPreview;
    public final DisplayMetrics mDisplayMetrics;
    public TextView mHiddenPreview;
    public ImageView mImagePreview;
    public int mMaxLines;
    public View mPreviewBorder;
    public View mRemoteCopyChip;
    public View mShareChip;
    public View mShowingView;
    public TextView mTextPreview;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.clipboardoverlay.ClipboardOverlayView$1, reason: invalid class name */
    public final class AnonymousClass1 extends AnimatorListenerAdapter {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface ClipboardOverlayCallbacks extends DraggableConstraintLayout.SwipeDismissCallbacks {
    }

    public ClipboardOverlayView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mActionChips = new ArrayList();
        new ActionButtonViewBinder();
        this.mMaxLines = 0;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        this.mDisplayMetrics = displayMetrics;
        ((ViewGroup) this).mContext.getDisplay().getRealMetrics(displayMetrics);
    }

    public static boolean fitsInView(CharSequence charSequence, TextView textView, Paint paint, float f) {
        paint.setTextSize(f);
        return paint.measureText(charSequence.toString()) < ((float) ((textView.getWidth() - textView.getPaddingLeft()) - textView.getPaddingRight()));
    }

    private void setClipboardCallbacks(ClipboardOverlayCallbacks clipboardOverlayCallbacks) {
        if (clipboardOverlayCallbacks == null) {
            return;
        }
        View view = this.mShareChip;
        ClipboardOverlayView$$ExternalSyntheticLambda3 clipboardOverlayView$$ExternalSyntheticLambda3 = new ClipboardOverlayView$$ExternalSyntheticLambda3();
        clipboardOverlayView$$ExternalSyntheticLambda3.f$0 = clipboardOverlayCallbacks;
        VarHandle.storeStoreFence();
        view.setOnClickListener(clipboardOverlayView$$ExternalSyntheticLambda3);
        View view2 = this.mRemoteCopyChip;
        ClipboardOverlayView$$ExternalSyntheticLambda4 clipboardOverlayView$$ExternalSyntheticLambda4 = new ClipboardOverlayView$$ExternalSyntheticLambda4(0);
        clipboardOverlayView$$ExternalSyntheticLambda4.f$0 = this;
        clipboardOverlayView$$ExternalSyntheticLambda4.f$1 = clipboardOverlayCallbacks;
        VarHandle.storeStoreFence();
        view2.setOnClickListener(clipboardOverlayView$$ExternalSyntheticLambda4);
        View view3 = this.mClipboardPreview;
        ClipboardOverlayView$$ExternalSyntheticLambda4 clipboardOverlayView$$ExternalSyntheticLambda42 = new ClipboardOverlayView$$ExternalSyntheticLambda4(1);
        clipboardOverlayView$$ExternalSyntheticLambda42.f$0 = this;
        clipboardOverlayView$$ExternalSyntheticLambda42.f$1 = clipboardOverlayCallbacks;
        VarHandle.storeStoreFence();
        view3.setOnClickListener(clipboardOverlayView$$ExternalSyntheticLambda42);
    }

    public static void updateTextSize(TextView textView, CharSequence charSequence) {
        Paint paint = new Paint(textView.getPaint());
        Resources resources = textView.getResources();
        float dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.clipboard_overlay_min_font);
        ClipboardOverlayControllerEx clipboardOverlayControllerEx = ClipboardOverlayUtils.getClipboardOverlayControllerEx();
        resources.getDimensionPixelSize(R.dimen.clipboard_overlay_max_font);
        float maxFontSize = clipboardOverlayControllerEx.getMaxFontSize();
        if (charSequence.toString().split("\\s+", 2).length == 1 && fitsInView(charSequence, textView, paint, dimensionPixelSize)) {
            while (true) {
                float f = 4.0f + dimensionPixelSize;
                if (f >= maxFontSize || !fitsInView(charSequence, textView, paint, f)) {
                    break;
                } else {
                    dimensionPixelSize = f;
                }
            }
            LogUtil.i(LogUtil.TAG_COMMON, "ClipboardView", "updateTextSize=" + dimensionPixelSize);
            textView.setAutoSizeTextTypeWithDefaults(0);
            textView.setGravity(17);
            textView.setTextSize(0, (int) dimensionPixelSize);
            return;
        }
        LogUtil.i(LogUtil.TAG_COMMON, "ClipboardView", "updateTextSize autosize=" + dimensionPixelSize + UserA11yQsShortcutsRepository.SETTING_SEPARATOR + maxFontSize);
        int i = (int) maxFontSize;
        int i2 = (int) dimensionPixelSize;
        if (i > i2) {
            textView.setAutoSizeTextTypeUniformWithConfiguration(i2, i, 4, 0);
            textView.setGravity(8388627);
        } else {
            textView.setAutoSizeTextTypeWithDefaults(0);
            textView.setTextSize(0, i2);
            textView.setGravity(8388627);
        }
    }

    public Animator getEnterAnimation() {
        LinearInterpolator linearInterpolator = new LinearInterpolator();
        PathInterpolator pathInterpolator = new PathInterpolator(0.0f, 0.0f, 0.0f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(linearInterpolator);
        valueAnimatorOfFloat.setDuration(66L);
        ClipboardOverlayView$$ExternalSyntheticLambda1 clipboardOverlayView$$ExternalSyntheticLambda1 = new ClipboardOverlayView$$ExternalSyntheticLambda1(6);
        clipboardOverlayView$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(clipboardOverlayView$$ExternalSyntheticLambda1);
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.setInterpolator(pathInterpolator);
        valueAnimatorOfFloat2.setDuration(333L);
        ClipboardOverlayView$$ExternalSyntheticLambda1 clipboardOverlayView$$ExternalSyntheticLambda12 = new ClipboardOverlayView$$ExternalSyntheticLambda1(1);
        clipboardOverlayView$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat2.addUpdateListener(clipboardOverlayView$$ExternalSyntheticLambda12);
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat3.setInterpolator(linearInterpolator);
        valueAnimatorOfFloat3.setDuration(283L);
        ClipboardOverlayView$$ExternalSyntheticLambda1 clipboardOverlayView$$ExternalSyntheticLambda13 = new ClipboardOverlayView$$ExternalSyntheticLambda1(2);
        clipboardOverlayView$$ExternalSyntheticLambda13.f$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat3.addUpdateListener(clipboardOverlayView$$ExternalSyntheticLambda13);
        this.mActionContainer.setAlpha(0.0f);
        this.mPreviewBorder.setAlpha(0.0f);
        this.mClipboardPreview.setAlpha(0.0f);
        animatorSet.play(valueAnimatorOfFloat).with(valueAnimatorOfFloat2);
        animatorSet.play(valueAnimatorOfFloat3).after(50L).after(valueAnimatorOfFloat);
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.clipboardoverlay.ClipboardOverlayView.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                ClipboardOverlayView.this.setAlpha(1.0f);
                View viewPeekDecorView = ClipboardOverlayView.this.mClipboardOverlayWindow.peekDecorView();
                if (viewPeekDecorView == null || !viewPeekDecorView.isAttachedToWindow() || ClipboardOverlayView.this.mShowingView == null) {
                    return;
                }
                ClipboardOverlayUtils.getClipboardOverlayControllerEx().showTooltip(ClipboardOverlayView.this.mShowingView);
            }
        });
        return animatorSet;
    }

    public Animator getExitAnimation() {
        LinearInterpolator linearInterpolator = new LinearInterpolator();
        PathInterpolator pathInterpolator = new PathInterpolator(0.3f, 0.0f, 1.0f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(linearInterpolator);
        valueAnimatorOfFloat.setDuration(100L);
        ClipboardOverlayView$$ExternalSyntheticLambda1 clipboardOverlayView$$ExternalSyntheticLambda1 = new ClipboardOverlayView$$ExternalSyntheticLambda1(3);
        clipboardOverlayView$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(clipboardOverlayView$$ExternalSyntheticLambda1);
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.setInterpolator(pathInterpolator);
        valueAnimatorOfFloat2.setDuration(250L);
        ClipboardOverlayView$$ExternalSyntheticLambda1 clipboardOverlayView$$ExternalSyntheticLambda12 = new ClipboardOverlayView$$ExternalSyntheticLambda1(4);
        clipboardOverlayView$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat2.addUpdateListener(clipboardOverlayView$$ExternalSyntheticLambda12);
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat3.setInterpolator(linearInterpolator);
        valueAnimatorOfFloat3.setDuration(166L);
        ClipboardOverlayView$$ExternalSyntheticLambda1 clipboardOverlayView$$ExternalSyntheticLambda13 = new ClipboardOverlayView$$ExternalSyntheticLambda1(5);
        clipboardOverlayView$$ExternalSyntheticLambda13.f$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat3.addUpdateListener(clipboardOverlayView$$ExternalSyntheticLambda13);
        animatorSet.play(valueAnimatorOfFloat3).with(valueAnimatorOfFloat2);
        animatorSet.play(valueAnimatorOfFloat).after(150L).after(valueAnimatorOfFloat3);
        return animatorSet;
    }

    public Animator getFadeOutAnimation() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        ClipboardOverlayView$$ExternalSyntheticLambda1 clipboardOverlayView$$ExternalSyntheticLambda1 = new ClipboardOverlayView$$ExternalSyntheticLambda1(0);
        clipboardOverlayView$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(clipboardOverlayView$$ExternalSyntheticLambda1);
        valueAnimatorOfFloat.setDuration(300L);
        return valueAnimatorOfFloat;
    }

    public Animator getMinimizedFadeoutAnimation() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat((Object) null, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(66L);
        objectAnimatorOfFloat.addListener(new AnonymousClass1());
        return objectAnimatorOfFloat;
    }

    public View getPreview() {
        return this.mClipboardPreview;
    }

    @Override // com.android.systemui.screenshot.DraggableConstraintLayout, android.view.View
    public final void onFinishInflate() {
        this.mActionContainer = (LinearLayout) requireViewById(R.id.actions);
        this.mClipboardPreview = requireViewById(R.id.clipboard_preview);
        this.mPreviewBorder = requireViewById(R.id.preview_border);
        this.mImagePreview = (ImageView) requireViewById(R.id.image_preview);
        this.mTextPreview = (TextView) requireViewById(R.id.text_preview);
        this.mHiddenPreview = (TextView) requireViewById(R.id.hidden_preview);
        this.mShareChip = requireViewById(R.id.share_chip);
        this.mRemoteCopyChip = requireViewById(R.id.remote_copy_chip);
        this.mShareChip.setAlpha(1.0f);
        this.mRemoteCopyChip.setAlpha(1.0f);
        ClipboardOverlayUtils.getClipboardOverlayControllerEx().initOverlayActionChips(((ViewGroup) this).mContext, this.mShareChip, this.mRemoteCopyChip);
        ViewTreeObserver viewTreeObserver = this.mTextPreview.getViewTreeObserver();
        ClipboardOverlayView$$ExternalSyntheticLambda2 clipboardOverlayView$$ExternalSyntheticLambda2 = new ClipboardOverlayView$$ExternalSyntheticLambda2();
        clipboardOverlayView$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        viewTreeObserver.addOnPreDrawListener(clipboardOverlayView$$ExternalSyntheticLambda2);
        super.onFinishInflate();
    }

    @Override // com.android.systemui.screenshot.DraggableConstraintLayout
    public void setCallbacks(DraggableConstraintLayout.SwipeDismissCallbacks swipeDismissCallbacks) {
        super.setCallbacks(swipeDismissCallbacks);
        setClipboardCallbacks((ClipboardOverlayCallbacks) swipeDismissCallbacks);
    }

    public void setClipboardOverlayWindow(ClipboardOverlayWindow clipboardOverlayWindow) {
        this.mClipboardOverlayWindow = clipboardOverlayWindow;
    }

    public void setEditAccessibilityAction(boolean z) {
        View view = this.mClipboardPreview;
        if (z) {
            ViewCompat.replaceAccessibilityAction(view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK, ((ViewGroup) this).mContext.getString(R.string.clipboard_edit), null);
        } else {
            ViewCompat.replaceAccessibilityAction(view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK, null, null);
        }
    }

    public void setIndicationText(CharSequence charSequence) {
    }

    public final void setInsets(WindowInsets windowInsets, int i) {
        Rect rect;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        DisplayCutout displayCutout = windowInsets.getDisplayCutout();
        Insets insets = windowInsets.getInsets(WindowInsets.Type.navigationBars());
        Insets insets2 = windowInsets.getInsets(WindowInsets.Type.ime());
        if (displayCutout == null) {
            rect = new Rect(0, 0, 0, Math.max(insets2.bottom, insets.bottom));
        } else {
            Insets waterfallInsets = displayCutout.getWaterfallInsets();
            rect = i == 1 ? new Rect(waterfallInsets.left, Math.max(displayCutout.getSafeInsetTop(), waterfallInsets.top), waterfallInsets.right, Math.max(insets2.bottom, Math.max(displayCutout.getSafeInsetBottom(), Math.max(insets.bottom, waterfallInsets.bottom)))) : new Rect(waterfallInsets.left, waterfallInsets.top, waterfallInsets.right, Math.max(insets2.bottom, Math.max(insets.bottom, waterfallInsets.bottom)));
        }
        LogUtil.i(LogUtil.TAG_COMMON, "ClipboardView", "setInsets requestLayout");
        layoutParams.setMargins(rect.left, rect.top, rect.right, rect.bottom);
        setLayoutParams(layoutParams);
        requestLayout();
    }

    public void setMinimized(boolean z) {
        View view = this.mClipboardPreview;
        if (z) {
            view.setVisibility(8);
            this.mPreviewBorder.setVisibility(8);
            this.mActionContainer.setVisibility(8);
        } else {
            view.setVisibility(0);
            this.mPreviewBorder.setVisibility(0);
            this.mActionContainer.setVisibility(0);
        }
    }

    public void setRemoteCopyVisibility(boolean z) {
        View view = this.mRemoteCopyChip;
        if (z) {
            view.setVisibility(0);
        } else {
            view.setVisibility(8);
        }
    }

    public final void showDefaultTextPreview() {
        showTextPreview(((ViewGroup) this).mContext.getString(R.string.clipboard_overlay_text_copied), false);
    }

    public final void showImagePreview(Bitmap bitmap) {
        if (bitmap == null) {
            this.mHiddenPreview.setText(((ViewGroup) this).mContext.getString(R.string.clipboard_text_hidden));
            showSinglePreview(this.mHiddenPreview);
        } else {
            this.mImagePreview.setImageBitmap(bitmap);
            showSinglePreview(this.mImagePreview);
        }
    }

    public final void showSinglePreview(View view) {
        this.mTextPreview.setVisibility(8);
        this.mImagePreview.setVisibility(8);
        this.mHiddenPreview.setVisibility(8);
        view.setVisibility(0);
        this.mShowingView = view;
    }

    public final void showTextPreview(CharSequence charSequence, boolean z) {
        TextView textView = z ? this.mHiddenPreview : this.mTextPreview;
        showSinglePreview(textView);
        String str = (String) charSequence;
        textView.setText(str.subSequence(0, Math.min(500, str.length())));
        updateTextSize(textView, str);
        ClipboardOverlayView$$ExternalSyntheticLambda12 clipboardOverlayView$$ExternalSyntheticLambda12 = new ClipboardOverlayView$$ExternalSyntheticLambda12();
        clipboardOverlayView$$ExternalSyntheticLambda12.f$0 = str;
        clipboardOverlayView$$ExternalSyntheticLambda12.f$1 = textView;
        VarHandle.storeStoreFence();
        textView.addOnLayoutChangeListener(clipboardOverlayView$$ExternalSyntheticLambda12);
    }

    public ClipboardOverlayView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ClipboardOverlayView(Context context) {
        this(context, null);
    }
}
