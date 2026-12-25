package com.android.wm.shell.compatui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.annotation.NonNull;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.wm.shell.R;
import com.android.wm.shell.common.view.LaunchableLinearLayout;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class UserAspectRatioSettingsLayout extends LaunchableLinearLayout {
    private static final float ALPHA_FULL_OPAQUE = 1.0f;
    private static final float ALPHA_FULL_TRANSPARENT = 0.0f;
    private static final String ALPHA_PROPERTY_NAME = "alpha";
    private static final long FADE_ANIMATION_DURATION_MS = 167;
    private static final Interpolator LINEAR_INTERPOLATOR = new LinearInterpolator();
    private static final Interpolator PATH_INTERPOLATOR = new PathInterpolator(0.2f, 0.0f, 0.0f, 1.0f);
    private static final long SCALE_ANIMATION_DURATION_MS = 300;
    private static final float SCALE_END = 1.0f;
    private static final float SCALE_START = 0.8f;
    private static final String SCALE_X_PROPERTY_NAME = "scaleX";
    private static final String SCALE_Y_PROPERTY_NAME = "scaleY";
    private UserAspectRatioSettingsWindowManager mWindowManager;

    public UserAspectRatioSettingsLayout(Context context) {
        this(context, null);
    }

    private void hideItem(@NonNull final View view) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(167L);
        objectAnimatorOfFloat.setInterpolator(LINEAR_INTERPOLATOR);
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.compatui.UserAspectRatioSettingsLayout.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                view.setVisibility(8);
                UserAspectRatioSettingsLayout.this.mWindowManager.lambda$onDialogEnterAnimationEnded$0();
            }
        });
        objectAnimatorOfFloat.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onFinishInflate$0(View view) {
        this.mWindowManager.onUserAspectRatioSettingsButtonClicked();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onFinishInflate$1(View view) {
        this.mWindowManager.onUserAspectRatioSettingsButtonLongClicked();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onFinishInflate$2(View view) {
        setUserAspectRatioSettingsHintVisibility(false);
    }

    private void setViewVisibility(int i, boolean z) {
        View viewFindViewById = findViewById(i);
        if (viewFindViewById.getVisibility() == (z ? 0 : 8)) {
            return;
        }
        if (z) {
            showItem(viewFindViewById);
        } else {
            hideItem(viewFindViewById);
        }
    }

    private void showItem(@NonNull final View view) {
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(167L);
        objectAnimatorOfFloat.setInterpolator(LINEAR_INTERPOLATOR);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "scaleY", 0.8f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, "scaleX", 0.8f, 1.0f);
        objectAnimatorOfFloat3.setDuration(300L);
        Interpolator interpolator = PATH_INTERPOLATOR;
        objectAnimatorOfFloat3.setInterpolator(interpolator);
        objectAnimatorOfFloat2.setDuration(300L);
        objectAnimatorOfFloat2.setInterpolator(interpolator);
        animatorSet.addListener(new AnimatorListenerAdapter(this) { // from class: com.android.wm.shell.compatui.UserAspectRatioSettingsLayout.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                view.setVisibility(0);
            }
        });
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
        animatorSet.start();
    }

    public void inject(@NonNull UserAspectRatioSettingsWindowManager userAspectRatioSettingsWindowManager) {
        this.mWindowManager = userAspectRatioSettingsWindowManager;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        ImageButton imageButton = (ImageButton) findViewById(R.id.user_aspect_ratio_settings_button);
        UserAspectRatioSettingsLayout$$ExternalSyntheticLambda0 userAspectRatioSettingsLayout$$ExternalSyntheticLambda0 = new UserAspectRatioSettingsLayout$$ExternalSyntheticLambda0(0);
        userAspectRatioSettingsLayout$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        imageButton.setOnClickListener(userAspectRatioSettingsLayout$$ExternalSyntheticLambda0);
        UserAspectRatioSettingsLayout$$ExternalSyntheticLambda1 userAspectRatioSettingsLayout$$ExternalSyntheticLambda1 = new UserAspectRatioSettingsLayout$$ExternalSyntheticLambda1();
        userAspectRatioSettingsLayout$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        imageButton.setOnLongClickListener(userAspectRatioSettingsLayout$$ExternalSyntheticLambda1);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.user_aspect_ratio_settings_hint);
        ((TextView) linearLayout.findViewById(R.id.compat_mode_hint_text)).setText(R.string.user_aspect_ratio_settings_button_hint);
        UserAspectRatioSettingsLayout$$ExternalSyntheticLambda0 userAspectRatioSettingsLayout$$ExternalSyntheticLambda02 = new UserAspectRatioSettingsLayout$$ExternalSyntheticLambda0(1);
        userAspectRatioSettingsLayout$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        linearLayout.setOnClickListener(userAspectRatioSettingsLayout$$ExternalSyntheticLambda02);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.mWindowManager.relayout();
    }

    public void setUserAspectRatioButtonVisibility(boolean z) {
        setViewVisibility(R.id.user_aspect_ratio_settings_button, z);
        if (z) {
            return;
        }
        setUserAspectRatioSettingsHintVisibility(false);
    }

    public void setUserAspectRatioSettingsHintVisibility(boolean z) {
        setViewVisibility(R.id.user_aspect_ratio_settings_hint, z);
    }

    public UserAspectRatioSettingsLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public UserAspectRatioSettingsLayout(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public UserAspectRatioSettingsLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
