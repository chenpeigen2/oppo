package com.oplus.systemui.shutdown;

import android.text.method.ScrollingMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.airbnb.lottie.LottieAnimationView;
import com.android.systemui.R;
import com.android.systemui.plugins.ActivityStarter;
import com.oplus.systemui.shutdown.AssistManagerImpl;
import com.oplus.systemui.shutdown.OpAssistNavigationDialog;
import com.oplusos.systemui.common.feature.FeatureOption;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OpAssistNavigationDialog$$ExternalSyntheticLambda0 implements ActivityStarter.OnDismissAction {
    public /* synthetic */ OpAssistNavigationDialog f$0;
    public /* synthetic */ AssistManagerImpl.AnonymousClass3 f$1;

    @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
    public final boolean onDismiss() {
        OpAssistNavigationDialog opAssistNavigationDialog = this.f$0;
        AssistManagerImpl.AnonymousClass3 anonymousClass3 = this.f$1;
        if (!opAssistNavigationDialog.mIsShowing) {
            if (opAssistNavigationDialog.mCurrentPage == 2) {
                opAssistNavigationDialog.mCurrentPage = 0;
            }
            opAssistNavigationDialog.layoutInflater = (LayoutInflater) opAssistNavigationDialog.mContext.getSystemService("layout_inflater");
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1, 0, 0, 2008, 16777504, -3);
            opAssistNavigationDialog.mWindowLayoutParams = layoutParams;
            layoutParams.type = 2008;
            layoutParams.format = -3;
            FeatureOption.INSTANCE.getClass();
            if (!FeatureOption.isTablet()) {
                opAssistNavigationDialog.mWindowLayoutParams.screenOrientation = 1;
            }
            opAssistNavigationDialog.mWindowLayoutParams.setTitle("OpAssistNavigationDialog");
            opAssistNavigationDialog.mWindowLayoutParams.layoutInDisplayCutoutMode = 3;
            if (OpAssistNavigationDialog.isSystemAppGeminiExperience(opAssistNavigationDialog.mContext) || opAssistNavigationDialog.isNeedToShowYandexAssistant()) {
                boolean zIsTablet = FeatureOption.isTablet();
                LayoutInflater layoutInflater = opAssistNavigationDialog.layoutInflater;
                if (zIsTablet) {
                    opAssistNavigationDialog.mMainView = layoutInflater.inflate(R.layout.op_assist_navigation_dialog_tablet, (ViewGroup) null);
                } else {
                    opAssistNavigationDialog.mMainView = layoutInflater.inflate(R.layout.op_assist_navigation_dialog_exp, (ViewGroup) null);
                }
            } else {
                opAssistNavigationDialog.mMainView = opAssistNavigationDialog.layoutInflater.inflate(R.layout.op_assist_navigation_dialog, (ViewGroup) null);
            }
            View view = opAssistNavigationDialog.mMainView;
            if (view != null) {
                view.setSystemUiVisibility(5122);
                View view2 = opAssistNavigationDialog.mMainView;
                OpAssistNavigationDialog.AnonymousClass1 anonymousClass1 = new OpAssistNavigationDialog.AnonymousClass1();
                anonymousClass1.this$0 = opAssistNavigationDialog;
                VarHandle.storeStoreFence();
                view2.setOnSystemUiVisibilityChangeListener(anonymousClass1);
                opAssistNavigationDialog.mImageView = (ImageView) opAssistNavigationDialog.mMainView.findViewById(R.id.googleAssistant);
                opAssistNavigationDialog.mTopContent = (TextView) opAssistNavigationDialog.mMainView.findViewById(R.id.topContent);
                opAssistNavigationDialog.mLeftButton = (Button) opAssistNavigationDialog.mMainView.findViewById(R.id.left_button);
                opAssistNavigationDialog.mRightButton = (Button) opAssistNavigationDialog.mMainView.findViewById(R.id.right_button);
                if (OpAssistNavigationDialog.isSystemAppGeminiExperience(opAssistNavigationDialog.mContext) || opAssistNavigationDialog.isNeedToShowYandexAssistant()) {
                    opAssistNavigationDialog.mTopTitle = (TextView) opAssistNavigationDialog.mMainView.findViewById(R.id.topTitle);
                    opAssistNavigationDialog.mBottomContent = (TextView) opAssistNavigationDialog.mMainView.findViewById(R.id.bottomContent);
                    opAssistNavigationDialog.mCardBottom = (CardView) opAssistNavigationDialog.mMainView.findViewById(R.id.cardBottom);
                    opAssistNavigationDialog.mScrollView = (ScrollView) opAssistNavigationDialog.mMainView.findViewById(R.id.scroll_view);
                    opAssistNavigationDialog.mTopContent.setMovementMethod(ScrollingMovementMethod.getInstance());
                    opAssistNavigationDialog.mBottomContent.setMovementMethod(ScrollingMovementMethod.getInstance());
                } else {
                    opAssistNavigationDialog.mMainView.findViewById(R.id.animation_view_container).getLayoutParams().height = opAssistNavigationDialog.mContext.getResources().getDimensionPixelOffset(R.dimen.op_assist_navigation_anim_height);
                }
                opAssistNavigationDialog.mAnimationViewPow = (LottieAnimationView) opAssistNavigationDialog.mMainView.findViewById(R.id.animation_view_pow);
                opAssistNavigationDialog.mAnimationViewAssist = (LottieAnimationView) opAssistNavigationDialog.mMainView.findViewById(R.id.animation_view_assist);
                opAssistNavigationDialog.mAnimationViewPow.setRepeatCount(-1);
                opAssistNavigationDialog.mAnimationViewAssist.setRepeatCount(-1);
                boolean z = OpAssistNavigationDialog.isSystemAppGeminiExperience(opAssistNavigationDialog.mContext) || opAssistNavigationDialog.isNeedToShowYandexAssistant();
                boolean zIsTablet2 = FeatureOption.isTablet();
                boolean zIsOplusVolumeKeyInRight = FeatureOption.isOplusVolumeKeyInRight();
                if (!z) {
                    LottieAnimationView lottieAnimationView = opAssistNavigationDialog.mAnimationViewPow;
                    if (zIsTablet2) {
                        if (zIsOplusVolumeKeyInRight) {
                            lottieAnimationView.setAnimation(R.raw.pow_nav_vol_right_tablet);
                        } else {
                            lottieAnimationView.setAnimation(R.raw.pow_nav_vol_tablet);
                        }
                        opAssistNavigationDialog.mAnimationViewAssist.setAnimation(R.raw.assist_nav_tablet);
                    } else {
                        if (zIsOplusVolumeKeyInRight) {
                            lottieAnimationView.setAnimation(R.raw.pow_nav_vol_right);
                        } else {
                            lottieAnimationView.setAnimation(R.raw.pow_nav_vol);
                        }
                        opAssistNavigationDialog.mAnimationViewAssist.setAnimation(R.raw.assist_nav);
                    }
                } else if (zIsTablet2) {
                    int dimension = (int) opAssistNavigationDialog.mContext.getResources().getDimension(R.dimen.op_control_content_item_radius);
                    LottieAnimationView lottieAnimationView2 = opAssistNavigationDialog.mAnimationViewPow;
                    OpAssistNavigationDialog$$ExternalSyntheticLambda2 opAssistNavigationDialog$$ExternalSyntheticLambda2 = new OpAssistNavigationDialog$$ExternalSyntheticLambda2();
                    opAssistNavigationDialog$$ExternalSyntheticLambda2.f$0 = opAssistNavigationDialog;
                    opAssistNavigationDialog$$ExternalSyntheticLambda2.f$1 = lottieAnimationView2;
                    opAssistNavigationDialog$$ExternalSyntheticLambda2.f$2 = dimension;
                    VarHandle.storeStoreFence();
                    lottieAnimationView2.post(opAssistNavigationDialog$$ExternalSyntheticLambda2);
                    opAssistNavigationDialog.mAnimationViewPow.setAnimation(R.raw.pow_nav_vol_exp_tablet);
                    opAssistNavigationDialog.mAnimationViewAssist.setAnimation(R.raw.assist_nav_exp_tablet);
                } else {
                    LottieAnimationView lottieAnimationView3 = opAssistNavigationDialog.mAnimationViewPow;
                    OpAssistNavigationDialog$$ExternalSyntheticLambda2 opAssistNavigationDialog$$ExternalSyntheticLambda22 = new OpAssistNavigationDialog$$ExternalSyntheticLambda2();
                    opAssistNavigationDialog$$ExternalSyntheticLambda22.f$0 = opAssistNavigationDialog;
                    opAssistNavigationDialog$$ExternalSyntheticLambda22.f$1 = lottieAnimationView3;
                    opAssistNavigationDialog$$ExternalSyntheticLambda22.f$2 = 0;
                    VarHandle.storeStoreFence();
                    lottieAnimationView3.post(opAssistNavigationDialog$$ExternalSyntheticLambda22);
                    LottieAnimationView lottieAnimationView4 = opAssistNavigationDialog.mAnimationViewPow;
                    if (zIsOplusVolumeKeyInRight) {
                        lottieAnimationView4.setAnimation(R.raw.pow_nav_vol_right_exp);
                        opAssistNavigationDialog.mAnimationViewAssist.setAnimation(R.raw.assist_nav_right_exp);
                    } else {
                        lottieAnimationView4.setAnimation(R.raw.pow_nav_vol_exp);
                        opAssistNavigationDialog.mAnimationViewAssist.setAnimation(R.raw.assist_nav_exp);
                    }
                    ScrollView scrollView = opAssistNavigationDialog.mScrollView;
                    OpAssistNavigationDialog$$ExternalSyntheticLambda1 opAssistNavigationDialog$$ExternalSyntheticLambda1 = new OpAssistNavigationDialog$$ExternalSyntheticLambda1();
                    opAssistNavigationDialog$$ExternalSyntheticLambda1.f$0 = opAssistNavigationDialog;
                    VarHandle.storeStoreFence();
                    scrollView.setOnTouchListener(opAssistNavigationDialog$$ExternalSyntheticLambda1);
                }
                Button button = opAssistNavigationDialog.mRightButton;
                OpAssistNavigationDialog.AnonymousClass2 anonymousClass2 = new OpAssistNavigationDialog.AnonymousClass2(0);
                anonymousClass2.this$0 = opAssistNavigationDialog;
                VarHandle.storeStoreFence();
                button.setOnClickListener(anonymousClass2);
                Button button2 = opAssistNavigationDialog.mLeftButton;
                OpAssistNavigationDialog.AnonymousClass2 anonymousClass22 = new OpAssistNavigationDialog.AnonymousClass2(1);
                anonymousClass22.this$0 = opAssistNavigationDialog;
                VarHandle.storeStoreFence();
                button2.setOnClickListener(anonymousClass22);
            }
            opAssistNavigationDialog.updateDialog(opAssistNavigationDialog.mCurrentPage);
            opAssistNavigationDialog.mWindowManager.addView(opAssistNavigationDialog.mMainView, opAssistNavigationDialog.mWindowLayoutParams);
            opAssistNavigationDialog.mIsShowing = true;
            anonymousClass3.run();
        }
        return false;
    }
}
