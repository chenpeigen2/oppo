package com.coui.appcompat.searchview;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.text.Editable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.animation.PathInterpolator;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.android.systemui.R;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.google.android.material.internal.TextWatcherAdapter;
import com.oplus.systemui.plugins.qs.customize.view.animation.drag.animator.MultiAnimViewDelegate;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUIHintAnimationLayout extends FrameLayout {
    public boolean mAnimationIsWorking;
    public AnimatorSet mAnimatorSetIn;
    public AnimatorSet mAnimatorSetOut;
    public AnonymousClass1 mChangeHintRunnable;
    public final int mCouiSearchBarAnimationTranslateExtra;
    public int mCurrentHintIndex;
    public TextView mCurrentHintTextView;
    public int mCurrentPlayTime;
    public ObjectAnimator mFadeIn;
    public ObjectAnimator mFadeOut;
    public List mHintStrings;
    public ColorStateList mHintTextColor;
    public TextView mHintTextViewFirst;
    public TextView mHintTextViewThen;
    public ObjectAnimator mMoveIn;
    public ObjectAnimator mMoveOut;
    public boolean mNeedRePlay;
    public boolean mNeedStopAnimation;
    public int mRepeatCount;
    public EditText mSearchEditText;
    public String mTempQueryHint;
    public static final TimeInterpolator TRANSLATEINTERPOLATOR = new PathInterpolator(0.3f, 0.0f, 0.2f, 1.0f);
    public static final COUIEaseInterpolator EASEINTERPOLATOR = new COUIEaseInterpolator();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.searchview.COUIHintAnimationLayout$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ COUIHintAnimationLayout this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    if (!this.this$0.mHintStrings.isEmpty()) {
                        COUIHintAnimationLayout cOUIHintAnimationLayout = this.this$0;
                        cOUIHintAnimationLayout.mCurrentHintIndex = (cOUIHintAnimationLayout.mCurrentHintIndex + 1) % ((ArrayList) cOUIHintAnimationLayout.mHintStrings).size();
                        COUIHintAnimationLayout cOUIHintAnimationLayout2 = this.this$0;
                        if (cOUIHintAnimationLayout2.mAnimationIsWorking) {
                            COUIHintAnimationLayout.access$200(cOUIHintAnimationLayout2, (String) ((ArrayList) cOUIHintAnimationLayout2.mHintStrings).get(cOUIHintAnimationLayout2.mCurrentHintIndex));
                        }
                        this.this$0.postDelayed(this, 3000L);
                        break;
                    }
                    break;
                default:
                    this.this$0.mAnimatorSetIn.start();
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface COUIHintAnimationChangeListener {
    }

    public COUIHintAnimationLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mCurrentHintIndex = 0;
        this.mAnimationIsWorking = false;
        this.mNeedRePlay = false;
        this.mNeedStopAnimation = false;
        this.mRepeatCount = -1;
        this.mCurrentPlayTime = 0;
        this.mCouiSearchBarAnimationTranslateExtra = context.getResources().getDimensionPixelSize(R.dimen.coui_search_bar_animation_translate_extra);
    }

    public static void access$200(COUIHintAnimationLayout cOUIHintAnimationLayout, String str) {
        if (cOUIHintAnimationLayout.mCurrentHintTextView == null) {
            return;
        }
        int i = 1;
        int i2 = cOUIHintAnimationLayout.mCurrentPlayTime + 1;
        cOUIHintAnimationLayout.mCurrentPlayTime = i2;
        int i3 = cOUIHintAnimationLayout.mRepeatCount;
        if (i3 != -1 && i2 > i3) {
            cOUIHintAnimationLayout.pauseHintsAnimation();
            return;
        }
        cOUIHintAnimationLayout.mTempQueryHint = str;
        int measuredHeight = ((cOUIHintAnimationLayout.getMeasuredHeight() - cOUIHintAnimationLayout.mCurrentHintTextView.getLineHeight()) / 2) + cOUIHintAnimationLayout.mCouiSearchBarAnimationTranslateExtra;
        if (cOUIHintAnimationLayout.mAnimatorSetOut == null || cOUIHintAnimationLayout.mAnimatorSetIn == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(cOUIHintAnimationLayout.mCurrentHintTextView, MultiAnimViewDelegate.PROPERTY_TRANSLATION_Y, 0.0f, -measuredHeight);
            cOUIHintAnimationLayout.mMoveOut = objectAnimatorOfFloat;
            TimeInterpolator timeInterpolator = TRANSLATEINTERPOLATOR;
            objectAnimatorOfFloat.setInterpolator(timeInterpolator);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(cOUIHintAnimationLayout.mCurrentHintTextView, "alpha", 1.0f, 0.0f);
            cOUIHintAnimationLayout.mFadeOut = objectAnimatorOfFloat2;
            COUIEaseInterpolator cOUIEaseInterpolator = EASEINTERPOLATOR;
            objectAnimatorOfFloat2.setInterpolator(cOUIEaseInterpolator);
            AnimatorSet animatorSet = new AnimatorSet();
            cOUIHintAnimationLayout.mAnimatorSetOut = animatorSet;
            animatorSet.playTogether(cOUIHintAnimationLayout.mMoveOut, cOUIHintAnimationLayout.mFadeOut);
            cOUIHintAnimationLayout.mAnimatorSetOut.setDuration(250L);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(cOUIHintAnimationLayout.getNextHintTextView(), MultiAnimViewDelegate.PROPERTY_TRANSLATION_Y, measuredHeight, 0.0f);
            cOUIHintAnimationLayout.mMoveIn = objectAnimatorOfFloat3;
            objectAnimatorOfFloat3.setInterpolator(timeInterpolator);
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(cOUIHintAnimationLayout.getNextHintTextView(), "alpha", 0.0f, 1.0f);
            cOUIHintAnimationLayout.mFadeIn = objectAnimatorOfFloat4;
            objectAnimatorOfFloat4.setInterpolator(cOUIEaseInterpolator);
            AnimatorSet animatorSet2 = new AnimatorSet();
            cOUIHintAnimationLayout.mAnimatorSetIn = animatorSet2;
            animatorSet2.playTogether(cOUIHintAnimationLayout.mMoveIn, cOUIHintAnimationLayout.mFadeIn);
            cOUIHintAnimationLayout.mAnimatorSetIn.setDuration(250L);
            cOUIHintAnimationLayout.mAnimatorSetIn.addListener(new AnimatorListenerAdapter() { // from class: com.coui.appcompat.searchview.COUIHintAnimationLayout.3
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    COUIHintAnimationLayout cOUIHintAnimationLayout2 = COUIHintAnimationLayout.this;
                    cOUIHintAnimationLayout2.mCurrentHintTextView = cOUIHintAnimationLayout2.getNextHintTextView();
                    COUIHintAnimationLayout cOUIHintAnimationLayout3 = COUIHintAnimationLayout.this;
                    if (cOUIHintAnimationLayout3.mNeedStopAnimation) {
                        cOUIHintAnimationLayout3.pauseHintsAnimation();
                        COUIHintAnimationLayout.this.mNeedStopAnimation = false;
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    super.onAnimationStart(animator);
                    COUIHintAnimationLayout.this.getNextHintTextView().setText(COUIHintAnimationLayout.this.mTempQueryHint);
                    COUIHintAnimationLayout.this.getNextHintTextView().setVisibility(0);
                }
            });
        } else {
            cOUIHintAnimationLayout.mMoveOut.setTarget(cOUIHintAnimationLayout.mCurrentHintTextView);
            cOUIHintAnimationLayout.mFadeOut.setTarget(cOUIHintAnimationLayout.mCurrentHintTextView);
            cOUIHintAnimationLayout.mMoveIn.setTarget(cOUIHintAnimationLayout.getNextHintTextView());
            cOUIHintAnimationLayout.mFadeIn.setTarget(cOUIHintAnimationLayout.getNextHintTextView());
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(i);
        anonymousClass1.this$0 = cOUIHintAnimationLayout;
        VarHandle.storeStoreFence();
        cOUIHintAnimationLayout.postDelayed(anonymousClass1, 150L);
        cOUIHintAnimationLayout.mAnimatorSetOut.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public TextView getNextHintTextView() {
        TextView textView = this.mCurrentHintTextView;
        TextView textView2 = this.mHintTextViewFirst;
        return textView == textView2 ? this.mHintTextViewThen : textView2;
    }

    public TextView getCurrentHintTextView() {
        return this.mCurrentHintTextView;
    }

    public List<String> getHintStrings() {
        return this.mHintStrings;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        setHintsAnimation(this.mHintStrings);
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        pauseHintsAnimation();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (i == 0) {
            if (this.mNeedRePlay) {
                setHintsAnimation(this.mHintStrings);
                this.mNeedRePlay = false;
                return;
            }
            return;
        }
        if (this.mAnimationIsWorking) {
            pauseHintsAnimation();
            this.mNeedRePlay = true;
        }
    }

    public final void pauseHintsAnimation() {
        List list;
        AnimatorSet animatorSet;
        removeCallbacks(this.mChangeHintRunnable);
        if (!this.mAnimationIsWorking || (list = this.mHintStrings) == null || ((ArrayList) list).size() == 0) {
            Log.e("COUIHintAnimationLayout", "pauseHintsAnimation return");
            return;
        }
        AnimatorSet animatorSet2 = this.mAnimatorSetIn;
        if ((animatorSet2 != null && animatorSet2.isRunning()) || ((animatorSet = this.mAnimatorSetOut) != null && animatorSet.isRunning())) {
            this.mNeedStopAnimation = true;
            return;
        }
        this.mHintTextViewFirst.setTranslationY(0.0f);
        this.mHintTextViewFirst.setAlpha(1.0f);
        this.mHintTextViewThen.setTranslationY(0.0f);
        this.mHintTextViewThen.setAlpha(1.0f);
        this.mAnimationIsWorking = false;
        if (TextUtils.isEmpty(this.mTempQueryHint)) {
            this.mHintTextViewFirst.setVisibility(8);
            this.mHintTextViewThen.setVisibility(8);
        } else {
            this.mCurrentHintTextView.setText(this.mTempQueryHint);
            this.mCurrentHintTextView.setVisibility(0);
            getNextHintTextView().setVisibility(8);
        }
    }

    public void setCOUIHintAnimationChangeListener(COUIHintAnimationChangeListener cOUIHintAnimationChangeListener) {
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        TextView textView = this.mHintTextViewFirst;
        if (textView != null) {
            textView.setEnabled(z);
        }
        TextView textView2 = this.mHintTextViewThen;
        if (textView2 == null) {
            return;
        }
        textView2.setEnabled(z);
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return;
        }
        this.mHintTextColor = colorStateList;
        TextView textView = this.mHintTextViewFirst;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
        TextView textView2 = this.mHintTextViewThen;
        if (textView2 != null) {
            textView2.setTextColor(colorStateList);
        }
    }

    public void setHintsAnimation(List<String> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        int i = 0;
        if (this.mSearchEditText == null) {
            if (!(getChildAt(0) instanceof EditText)) {
                Log.e("COUIHintAnimationLayout", "Before calling this method, you must ensure that there is an edittext object in the container:1, you can call setSearchEditText or add an edittext yourself, refer to COUISearchBar2, you can put an edittext object in xml ( Refer to coui_search_view_animated_support_layout)to use the related functions of this animation container");
                return;
            }
            this.mSearchEditText = (EditText) getChildAt(0);
        }
        if (!TextUtils.isEmpty(this.mSearchEditText.getText().toString())) {
            Log.e("COUIHintAnimationLayout", "Setting hints animation content is invalid when the searchEdittext has a value");
            return;
        }
        if (this.mHintTextViewFirst == null && this.mHintTextViewThen == null) {
            this.mHintTextViewFirst = new TextView(new ContextThemeWrapper(getContext(), R.style.Widget_COUI_EditText_SearchViewStyle_HintText), null);
            this.mHintTextViewThen = new TextView(new ContextThemeWrapper(getContext(), R.style.Widget_COUI_EditText_SearchViewStyle_HintText), null);
            this.mHintTextViewFirst.setImportantForAccessibility(2);
            this.mHintTextViewThen.setImportantForAccessibility(2);
            this.mHintTextViewFirst.setTextAppearance(R.style.couiTextAppearanceBodyL);
            this.mHintTextViewThen.setTextAppearance(R.style.couiTextAppearanceBodyL);
            ColorStateList colorStateList = this.mHintTextColor;
            if (colorStateList != null) {
                this.mHintTextViewFirst.setTextColor(colorStateList);
                this.mHintTextViewThen.setTextColor(this.mHintTextColor);
            }
            TextView textView = this.mHintTextViewFirst;
            boolean zIsEnabled = isEnabled();
            if (textView != null) {
                textView.setEnabled(zIsEnabled);
            }
            TextView textView2 = this.mHintTextViewThen;
            boolean zIsEnabled2 = isEnabled();
            if (textView2 != null) {
                textView2.setEnabled(zIsEnabled2);
            }
            this.mHintTextViewFirst.setId(R.id.coui_hint_text_view_first);
            this.mHintTextViewThen.setId(R.id.coui_hint_text_view_then);
            addView(this.mHintTextViewFirst);
            addView(this.mHintTextViewThen);
            EditText editText = this.mSearchEditText;
            if (editText != null) {
                setTextSize((int) editText.getTextSize());
            }
        }
        if (this.mChangeHintRunnable == null) {
            this.mHintStrings = new ArrayList();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(i);
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            this.mChangeHintRunnable = anonymousClass1;
            this.mSearchEditText.addTextChangedListener(new TextWatcherAdapter() { // from class: com.coui.appcompat.searchview.COUIHintAnimationLayout.2
                @Override // com.google.android.material.internal.TextWatcherAdapter, android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    boolean zIsEmpty = TextUtils.isEmpty(COUIHintAnimationLayout.this.mSearchEditText.getText().toString());
                    COUIHintAnimationLayout cOUIHintAnimationLayout = COUIHintAnimationLayout.this;
                    if (zIsEmpty) {
                        if (TextUtils.isEmpty(cOUIHintAnimationLayout.mTempQueryHint)) {
                            return;
                        }
                        COUIHintAnimationLayout cOUIHintAnimationLayout2 = COUIHintAnimationLayout.this;
                        AnimatorSet animatorSet = cOUIHintAnimationLayout2.mAnimatorSetIn;
                        if (animatorSet == null || !animatorSet.isRunning()) {
                            AnimatorSet animatorSet2 = cOUIHintAnimationLayout2.mAnimatorSetOut;
                            if (animatorSet2 == null || !animatorSet2.isRunning()) {
                                COUIHintAnimationLayout cOUIHintAnimationLayout3 = COUIHintAnimationLayout.this;
                                cOUIHintAnimationLayout3.mCurrentHintTextView.setText(cOUIHintAnimationLayout3.mTempQueryHint);
                                COUIHintAnimationLayout.this.mCurrentHintTextView.setVisibility(0);
                                COUIHintAnimationLayout.this.getNextHintTextView().setVisibility(8);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    cOUIHintAnimationLayout.removeCallbacks(cOUIHintAnimationLayout.mChangeHintRunnable);
                    COUIHintAnimationLayout.this.mHintTextViewFirst.setVisibility(8);
                    COUIHintAnimationLayout.this.mHintTextViewThen.setVisibility(8);
                    COUIHintAnimationLayout cOUIHintAnimationLayout4 = COUIHintAnimationLayout.this;
                    AnimatorSet animatorSet3 = cOUIHintAnimationLayout4.mAnimatorSetIn;
                    if (animatorSet3 != null && animatorSet3.isRunning()) {
                        cOUIHintAnimationLayout4.mAnimatorSetIn.cancel();
                    }
                    AnimatorSet animatorSet4 = cOUIHintAnimationLayout4.mAnimatorSetOut;
                    if (animatorSet4 != null && animatorSet4.isRunning()) {
                        cOUIHintAnimationLayout4.mAnimatorSetOut.cancel();
                    }
                    COUIHintAnimationLayout cOUIHintAnimationLayout5 = COUIHintAnimationLayout.this;
                    cOUIHintAnimationLayout5.mHintTextViewFirst.setTranslationY(0.0f);
                    cOUIHintAnimationLayout5.mHintTextViewFirst.setAlpha(1.0f);
                    cOUIHintAnimationLayout5.mHintTextViewThen.setTranslationY(0.0f);
                    cOUIHintAnimationLayout5.mHintTextViewThen.setAlpha(1.0f);
                    COUIHintAnimationLayout.this.mAnimationIsWorking = false;
                }
            });
        }
        if (!this.mHintStrings.equals(list)) {
            this.mHintStrings.clear();
            this.mHintStrings.addAll(list);
            this.mCurrentHintIndex = 0;
            this.mTempQueryHint = null;
            this.mCurrentPlayTime = 0;
        }
        if (this.mCurrentHintTextView == null) {
            this.mCurrentHintTextView = this.mHintTextViewFirst;
        }
        if (TextUtils.isEmpty(this.mTempQueryHint)) {
            this.mTempQueryHint = (String) ((ArrayList) this.mHintStrings).get(this.mCurrentHintIndex);
        }
        this.mCurrentHintTextView.setText(this.mTempQueryHint);
        this.mCurrentHintTextView.setVisibility(0);
        removeCallbacks(this.mChangeHintRunnable);
        this.mSearchEditText.setHint("");
        postDelayed(this.mChangeHintRunnable, 3000L);
        this.mAnimationIsWorking = true;
    }

    public void setRepeatCount(int i) {
        if (i <= 0) {
            Log.e("COUIHintAnimationLayout", "RepeatCount must be greater than zero");
        } else {
            this.mRepeatCount = i;
        }
    }

    public void setSearchEditText(EditText editText) {
        this.mSearchEditText = editText;
        if (getChildCount() == 0) {
            addView(this.mSearchEditText, new FrameLayout.LayoutParams(-1, -1));
        } else {
            Log.e("COUIHintAnimationLayout", "setSearchEditText() can only be executed once");
        }
    }

    public void setTextSize(int i) {
        TextView textView = this.mHintTextViewFirst;
        if (textView == null || this.mHintTextViewThen == null) {
            return;
        }
        float f = i;
        textView.setTextSize(0, f);
        this.mHintTextViewThen.setTextSize(0, f);
    }

    public COUIHintAnimationLayout(Context context) {
        this(context, null);
    }
}
