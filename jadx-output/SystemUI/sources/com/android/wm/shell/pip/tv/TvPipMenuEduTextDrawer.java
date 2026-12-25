package com.android.wm.shell.pip.tv;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.text.Annotation;
import android.text.SpannableString;
import android.text.SpannedString;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.wm.shell.R;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
class TvPipMenuEduTextDrawer extends FrameLayout {
    private static final float MARQUEE_DP_PER_SECOND = 30.0f;
    private static final int MARQUEE_RESTART_DELAY = 1200;
    private static final String TAG = "TvPipMenuEduTextDrawer";
    private final Runnable mCloseDrawerRunnable;
    private final TextView mEduTextView;
    private final Listener mListener;
    private final Handler mMainHandler;
    private final float mMarqueeAnimSpeed;
    private final Runnable mStartScrollEduTextRunnable;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    interface Listener {
        void onCloseEduTextAnimationEnd();

        void onCloseEduTextAnimationStart();

        void onCloseEduTextAnimationUpdate();
    }

    public TvPipMenuEduTextDrawer(Context context, Handler handler, Listener listener) throws Resources.NotFoundException {
        super(context, null, 0, 0);
        TvPipMenuEduTextDrawer$$ExternalSyntheticLambda0 tvPipMenuEduTextDrawer$$ExternalSyntheticLambda0 = new TvPipMenuEduTextDrawer$$ExternalSyntheticLambda0(0);
        tvPipMenuEduTextDrawer$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mCloseDrawerRunnable = tvPipMenuEduTextDrawer$$ExternalSyntheticLambda0;
        TvPipMenuEduTextDrawer$$ExternalSyntheticLambda0 tvPipMenuEduTextDrawer$$ExternalSyntheticLambda02 = new TvPipMenuEduTextDrawer$$ExternalSyntheticLambda0(1);
        tvPipMenuEduTextDrawer$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.mStartScrollEduTextRunnable = tvPipMenuEduTextDrawer$$ExternalSyntheticLambda02;
        this.mListener = listener;
        this.mMainHandler = handler;
        this.mMarqueeAnimSpeed = (context.getResources().getDisplayMetrics().density * MARQUEE_DP_PER_SECOND) / 1000.0f;
        this.mEduTextView = new TextView(((FrameLayout) this).mContext);
        setupDrawer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void closeDrawer() throws Resources.NotFoundException {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[2]) {
            ProtoLogImpl_938057023.i(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 6498572071900296404L, 0L, TAG);
        }
        int integer = ((FrameLayout) this).mContext.getResources().getInteger(R.integer.pip_edu_text_view_exit_animation_duration);
        int integer2 = ((FrameLayout) this).mContext.getResources().getInteger(R.integer.pip_edu_text_window_exit_animation_duration);
        this.mEduTextView.animate().alpha(0.0f).setInterpolator(TvPipInterpolators.EXIT).setDuration(integer).start();
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(getHeight(), 0);
        valueAnimatorOfInt.setDuration(integer2);
        valueAnimatorOfInt.setInterpolator(TvPipInterpolators.BROWSE);
        TvPipMenuEduTextDrawer$$ExternalSyntheticLambda3 tvPipMenuEduTextDrawer$$ExternalSyntheticLambda3 = new TvPipMenuEduTextDrawer$$ExternalSyntheticLambda3();
        tvPipMenuEduTextDrawer$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfInt.addUpdateListener(tvPipMenuEduTextDrawer$$ExternalSyntheticLambda3);
        valueAnimatorOfInt.addListener(new Animator.AnimatorListener() { // from class: com.android.wm.shell.pip.tv.TvPipMenuEduTextDrawer.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                TvPipMenuEduTextDrawer.this.onCloseEduTextAnimationEnd();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                TvPipMenuEduTextDrawer.this.onCloseEduTextAnimationEnd();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
        valueAnimatorOfInt.start();
        this.mListener.onCloseEduTextAnimationStart();
    }

    private CharSequence createEduTextString() {
        SpannedString spannedString = (SpannedString) getResources().getText(R.string.pip_edu_text);
        SpannableString spannableString = new SpannableString(spannedString);
        Optional optionalFindFirst = Arrays.stream((Annotation[]) spannedString.getSpans(0, spannedString.length(), Annotation.class)).findFirst();
        TvPipMenuEduTextDrawer$$ExternalSyntheticLambda2 tvPipMenuEduTextDrawer$$ExternalSyntheticLambda2 = new TvPipMenuEduTextDrawer$$ExternalSyntheticLambda2();
        tvPipMenuEduTextDrawer$$ExternalSyntheticLambda2.f$0 = this;
        tvPipMenuEduTextDrawer$$ExternalSyntheticLambda2.f$1 = spannableString;
        tvPipMenuEduTextDrawer$$ExternalSyntheticLambda2.f$2 = spannedString;
        VarHandle.storeStoreFence();
        optionalFindFirst.ifPresent(tvPipMenuEduTextDrawer$$ExternalSyntheticLambda2);
        return spannableString;
    }

    private int getEduTextShowDuration() throws Resources.NotFoundException {
        int integer;
        if (isEduTextMarqueed()) {
            integer = this.mEduTextView.getMarqueeRepeatLimit() * ((int) ((getMarqueeAnimEduTextLineWidth() / this.mMarqueeAnimSpeed) + 1200.0f));
        } else {
            integer = ((FrameLayout) this).mContext.getResources().getInteger(R.integer.pip_edu_text_non_scroll_show_duration);
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 8372848972339035391L, 4L, TAG, Long.valueOf(integer));
        }
        return integer;
    }

    private int getEduTextWidth() {
        return (int) this.mEduTextView.getLayout().getLineWidth(0);
    }

    private float getMarqueeAnimEduTextLineWidth() {
        return getEduTextWidth() + (this.mEduTextView.getWidth() / 3.0f);
    }

    private boolean isEduTextMarqueed() {
        return this.mEduTextView.getLayout() != null && (this.mEduTextView.getWidth() - this.mEduTextView.getCompoundPaddingLeft()) - this.mEduTextView.getCompoundPaddingRight() < getEduTextWidth();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$closeDrawer$0(ValueAnimator valueAnimator) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        setLayoutParams(layoutParams);
        this.mListener.onCloseEduTextAnimationUpdate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createEduTextString$1(SpannableString spannableString, SpannedString spannedString, Annotation annotation) throws Resources.NotFoundException {
        Drawable drawable = getResources().getDrawable(R.drawable.home_icon, ((FrameLayout) this).mContext.getTheme());
        if (drawable != null) {
            drawable.mutate();
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            spannableString.setSpan(new CenteredImageSpan(drawable), spannedString.getSpanStart(annotation), spannedString.getSpanEnd(annotation), 33);
        }
    }

    private void scheduleLifecycleEvents() throws Resources.NotFoundException {
        int integer = ((FrameLayout) this).mContext.getResources().getInteger(R.integer.pip_edu_text_start_scroll_delay);
        if (isEduTextMarqueed()) {
            this.mMainHandler.postDelayed(this.mStartScrollEduTextRunnable, integer);
        }
        this.mMainHandler.postDelayed(this.mCloseDrawerRunnable, integer + getEduTextShowDuration());
        this.mEduTextView.getViewTreeObserver().addOnWindowAttachListener(new ViewTreeObserver.OnWindowAttachListener() { // from class: com.android.wm.shell.pip.tv.TvPipMenuEduTextDrawer.1
            @Override // android.view.ViewTreeObserver.OnWindowAttachListener
            public void onWindowAttached() {
            }

            @Override // android.view.ViewTreeObserver.OnWindowAttachListener
            public void onWindowDetached() {
                TvPipMenuEduTextDrawer.this.mEduTextView.getViewTreeObserver().removeOnWindowAttachListener(this);
                TvPipMenuEduTextDrawer.this.mMainHandler.removeCallbacks(TvPipMenuEduTextDrawer.this.mStartScrollEduTextRunnable);
                TvPipMenuEduTextDrawer.this.mMainHandler.removeCallbacks(TvPipMenuEduTextDrawer.this.mCloseDrawerRunnable);
            }
        });
    }

    private void setupDrawer() throws Resources.NotFoundException {
        int dimensionPixelSize = ((FrameLayout) this).mContext.getResources().getDimensionPixelSize(R.dimen.pip_menu_edu_text_view_height);
        int integer = ((FrameLayout) this).mContext.getResources().getInteger(R.integer.pip_edu_text_scroll_times);
        this.mEduTextView.setLayoutParams(new FrameLayout.LayoutParams(-1, dimensionPixelSize, 81));
        this.mEduTextView.setGravity(17);
        this.mEduTextView.setClickable(false);
        this.mEduTextView.setText(createEduTextString());
        this.mEduTextView.setSingleLine();
        this.mEduTextView.setTextAppearance(R.style.TvPipEduText);
        this.mEduTextView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        this.mEduTextView.setMarqueeRepeatLimit(integer);
        this.mEduTextView.setHorizontallyScrolling(true);
        this.mEduTextView.setHorizontalFadingEdgeEnabled(true);
        this.mEduTextView.setSelected(false);
        addView(this.mEduTextView);
        setLayoutParams(new FrameLayout.LayoutParams(-1, dimensionPixelSize, 17));
        setClipChildren(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startScrollEduText() {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -5459879465928805022L, 4L, TAG, Long.valueOf(this.mEduTextView.getMarqueeRepeatLimit()));
        }
        this.mEduTextView.setSelected(true);
    }

    public void closeIfNeeded() {
        if (this.mMainHandler.hasCallbacks(this.mCloseDrawerRunnable)) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 1486363701421882803L, 0L, TAG);
            }
            this.mMainHandler.removeCallbacks(this.mCloseDrawerRunnable);
            this.mCloseDrawerRunnable.run();
        }
    }

    public int getEduTextDrawerHeight() {
        if (getVisibility() == 8) {
            return 0;
        }
        return getHeight();
    }

    public void init() throws Resources.NotFoundException {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[2]) {
            ProtoLogImpl_938057023.i(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -6158119601705108796L, 0L, TAG);
        }
        scheduleLifecycleEvents();
    }

    public void onCloseEduTextAnimationEnd() {
        this.mListener.onCloseEduTextAnimationEnd();
    }
}
