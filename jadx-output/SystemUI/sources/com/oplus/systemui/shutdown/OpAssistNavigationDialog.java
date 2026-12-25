package com.oplus.systemui.shutdown;

import android.app.role.RoleManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.UserInfo;
import android.graphics.drawable.Drawable;
import android.os.Process;
import android.os.UserManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.airbnb.lottie.LottieAnimationView;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.R;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.oplus.compatui.FantasyWindowDBConstants;
import com.oplus.systemui.keyguard.domain.quickaffordance.util.AppInfoUtil;
import com.oplus.systemui.keyguard.wallpaper.WallpaperServiceInteract;
import com.oplusos.systemui.common.feature.CustomizeFeatureOption;
import com.oplusos.systemui.util.OpUtils;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OpAssistNavigationDialog implements ConfigurationController.ConfigurationListener {
    public LayoutInflater layoutInflater;
    public ActivityStarter mActivityStarter;
    public LottieAnimationView mAnimationViewAssist;
    public LottieAnimationView mAnimationViewPow;
    public TextView mBottomContent;
    public CardView mCardBottom;
    public Context mContext;
    public int mCurrentPage;
    public ImageView mImageView;
    public boolean mIsShowing;
    public Button mLeftButton;
    public View mMainView;
    public Button mRightButton;
    public ScrollView mScrollView;
    public TextView mTopContent;
    public TextView mTopTitle;
    public WindowManager.LayoutParams mWindowLayoutParams;
    public WindowManager mWindowManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.shutdown.OpAssistNavigationDialog$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnSystemUiVisibilityChangeListener {
        public /* synthetic */ OpAssistNavigationDialog this$0;

        @Override // android.view.View.OnSystemUiVisibilityChangeListener
        public final void onSystemUiVisibilityChange(int i) {
            if (i == 0 || i == 2) {
                OpAssistNavigationDialog opAssistNavigationDialog = this.this$0;
                WindowManager.LayoutParams layoutParams = opAssistNavigationDialog.mWindowLayoutParams;
                if (layoutParams != null) {
                    opAssistNavigationDialog.mWindowManager.updateViewLayout(opAssistNavigationDialog.mMainView, layoutParams);
                }
                View view = this.this$0.mMainView;
                if (view != null) {
                    view.setSystemUiVisibility(5122);
                    this.this$0.mMainView.requestLayout();
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.shutdown.OpAssistNavigationDialog$2, reason: invalid class name */
    public final class AnonymousClass2 implements View.OnClickListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ OpAssistNavigationDialog this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            OpAssistNavigationDialog opAssistNavigationDialog;
            int i;
            switch (this.$r8$classId) {
                case 0:
                    OpAssistNavigationDialog opAssistNavigationDialog2 = this.this$0;
                    opAssistNavigationDialog2.mCurrentPage++;
                    if (!OpAssistNavigationDialog.isSystemAppGeminiExperience(opAssistNavigationDialog2.mContext) && !this.this$0.isNeedToShowYandexAssistant() && (i = (opAssistNavigationDialog = this.this$0).mCurrentPage) < 2) {
                        opAssistNavigationDialog.updateDialog(i);
                        break;
                    } else {
                        this.this$0.dismissDialog();
                        break;
                    }
                    break;
                default:
                    Intent intent = new Intent();
                    intent.setComponent(new ComponentName(FantasyWindowDBConstants.PACKAGE_NAME_SETTINGS, WallpaperServiceInteract.SETTINGS_RESET_ACTIVITY));
                    intent.putExtra(":settings:show_fragment", "com.oplus.settings.feature.convenient.PowerButtonSettingsFragment");
                    intent.addFlags(268435456);
                    this.this$0.mContext.startActivity(intent);
                    OpAssistNavigationDialog opAssistNavigationDialog3 = this.this$0;
                    opAssistNavigationDialog3.mCurrentPage = 2;
                    opAssistNavigationDialog3.dismissDialog();
                    break;
            }
        }
    }

    private String getCurrentAssistant() {
        RoleManager roleManager = (RoleManager) this.mContext.getSystemService("role");
        if (roleManager != null) {
            List roleHoldersAsUser = roleManager.getRoleHoldersAsUser("android.app.role.ASSISTANT", Process.myUserHandle());
            if (!roleHoldersAsUser.isEmpty()) {
                return (String) roleHoldersAsUser.getFirst();
            }
        }
        return null;
    }

    public static boolean isSystemAppGeminiExperience(Context context) {
        return AppInfoUtil.isSystemApp(context) && CustomizeFeatureOption.sIsGeminiExperience;
    }

    public final void dismissDialog() {
        WindowManager windowManager;
        View view = this.mMainView;
        if (view == null || (windowManager = this.mWindowManager) == null || !this.mIsShowing) {
            return;
        }
        this.mIsShowing = false;
        windowManager.removeViewImmediate(view);
        LottieAnimationView lottieAnimationView = this.mAnimationViewPow;
        if (lottieAnimationView != null) {
            if (lottieAnimationView.isAnimating()) {
                this.mAnimationViewPow.cancelAnimation();
            }
            this.mAnimationViewPow = null;
        }
        LottieAnimationView lottieAnimationView2 = this.mAnimationViewAssist;
        if (lottieAnimationView2 != null) {
            if (lottieAnimationView2.isAnimating()) {
                this.mAnimationViewAssist.cancelAnimation();
            }
            this.mAnimationViewAssist = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean isNeedToShowYandexAssistant() {
        /*
            r6 = this;
            com.oplusos.systemui.common.util.BrandUtils r0 = com.oplusos.systemui.common.util.BrandUtils.INSTANCE
            r0.getClass()
            boolean r0 = com.oplusos.systemui.common.util.BrandUtils.isRealme
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L1c
            com.oplusos.systemui.common.feature.FeatureOption r0 = com.oplusos.systemui.common.feature.FeatureOption.INSTANCE
            r0.getClass()
            boolean r0 = com.oplusos.systemui.common.feature.FeatureOption.isRuRegionMark()
            if (r0 == 0) goto L1c
            boolean r0 = com.oplusos.systemui.common.feature.CustomizeFeatureOption.sIsYandexExperience
            if (r0 == 0) goto L1c
            r0 = r2
            goto L1d
        L1c:
            r0 = r1
        L1d:
            boolean r3 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r3 == 0) goto L54
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "CustomizeFeatureOption.isYandexExperience(): "
            r3.<init>(r4)
            boolean r4 = com.oplusos.systemui.common.feature.CustomizeFeatureOption.sIsYandexExperience
            r3.append(r4)
            java.lang.String r4 = " FeatureOption.INSTANCE.isRuRegionMark() : "
            r3.append(r4)
            com.oplusos.systemui.common.feature.FeatureOption r4 = com.oplusos.systemui.common.feature.FeatureOption.INSTANCE
            r4.getClass()
            boolean r4 = com.oplusos.systemui.common.feature.FeatureOption.isRuRegionMark()
            r3.append(r4)
            java.lang.String r4 = " BrandUtils.INSTANCE.isRealme(): "
            r3.append(r4)
            boolean r4 = com.oplusos.systemui.common.util.BrandUtils.isRealme
            java.lang.String r5 = " isRealmeSystemAppYandexExperience: "
            java.lang.String r3 = com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0.m(r3, r4, r5, r0)
            java.lang.String r4 = "GlobalActions"
            java.lang.String r5 = "OpAssistNavDialog"
            com.oplusos.systemui.common.util.LogUtil.d(r4, r5, r3)
        L54:
            if (r0 != 0) goto L5a
            boolean r0 = com.oplusos.systemui.common.feature.CustomizeFeatureOption.sIsDefaultAssistantFeatureEnable
            if (r0 == 0) goto L6f
        L5a:
            java.lang.String r6 = r6.getCurrentAssistant()
            java.lang.String r0 = "com.yandex.searchapp"
            boolean r0 = r0.equals(r6)
            if (r0 != 0) goto L70
            java.lang.String r0 = "com.yandex.browser"
            boolean r6 = r0.equals(r6)
            if (r6 == 0) goto L6f
            goto L70
        L6f:
            return r1
        L70:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.shutdown.OpAssistNavigationDialog.isNeedToShowYandexAssistant():boolean");
    }

    public final void updateDialog(int i) {
        Drawable drawable;
        if (isNeedToShowYandexAssistant()) {
            this.mImageView.setVisibility(0);
            this.mTopTitle.setVisibility(0);
            this.mAnimationViewAssist.setVisibility(0);
            this.mAnimationViewPow.setVisibility(0);
            this.mAnimationViewPow.playAnimation();
            this.mAnimationViewAssist.playAnimation();
            ImageView imageView = this.mImageView;
            String currentAssistant = getCurrentAssistant();
            PackageManager packageManager = this.mContext.getPackageManager();
            if (packageManager != null) {
                try {
                    drawable = packageManager.getApplicationInfo(currentAssistant, 0).loadIcon(packageManager);
                } catch (PackageManager.NameNotFoundException unused) {
                    drawable = this.mContext.getDrawable(R.drawable.yandex);
                }
                imageView.setImageDrawable(drawable);
            }
            this.mTopTitle.setText(R.string.ydx_affordance_settings_assistant);
            this.mTopContent.setText(R.string.long_press_power_button_ydx_digital_assistant);
        } else if (CustomizeFeatureOption.sIsSupportGeminiGone && isSystemAppGeminiExperience(this.mContext)) {
            this.mImageView.setVisibility(8);
            this.mTopContent.setText(R.string.long_press_power_button_digital_assistant_new);
            this.mTopTitle.setVisibility(0);
            this.mAnimationViewAssist.setVisibility(0);
            this.mAnimationViewPow.setVisibility(0);
            this.mAnimationViewPow.playAnimation();
            this.mAnimationViewAssist.playAnimation();
        } else if (isSystemAppGeminiExperience(this.mContext)) {
            this.mImageView.setImageDrawable(this.mContext.getResources().getDrawable(R.drawable.gemini));
            this.mImageView.setVisibility(0);
            this.mTopContent.setText(R.string.long_press_power_button_digital_assistant_new);
            this.mTopTitle.setVisibility(0);
            this.mAnimationViewAssist.setVisibility(0);
            this.mAnimationViewPow.setVisibility(0);
            this.mAnimationViewPow.playAnimation();
            this.mAnimationViewAssist.playAnimation();
        } else if (i == 0) {
            this.mTopContent.setText(R.string.long_press_power_navigation_power_content_new);
            this.mLeftButton.setVisibility(8);
            this.mImageView.setVisibility(4);
            this.mRightButton.setText(R.string.oplus_threekey_navigation_next);
            this.mAnimationViewAssist.setVisibility(8);
            this.mAnimationViewPow.setVisibility(0);
            if (this.mAnimationViewAssist.isAnimating()) {
                this.mAnimationViewAssist.cancelAnimation();
            }
            this.mAnimationViewPow.playAnimation();
        } else if (i == 1) {
            this.mTopContent.setText(R.string.long_press_power_navigation_assist_content_new);
            this.mImageView.setVisibility(0);
            this.mRightButton.setText(R.string.nav_bar_guide_positive);
            this.mAnimationViewAssist.setVisibility(0);
            this.mAnimationViewPow.setVisibility(8);
            if (this.mAnimationViewPow.isAnimating()) {
                this.mAnimationViewPow.cancelAnimation();
            }
            this.mAnimationViewAssist.playAnimation();
        }
        Context context = this.mContext;
        List list = OpUtils.PACKAGE_LISTENERS;
        UserInfo userInfo = ((UserManager) context.getSystemService("user")).getUserInfo(KeyguardUpdateMonitor.getCurrentUser());
        boolean zIsPrimary = userInfo == null ? false : userInfo.isPrimary();
        Button button = this.mLeftButton;
        if (!zIsPrimary) {
            button.setVisibility(8);
        } else {
            button.setVisibility(0);
            this.mLeftButton.setSelected(true);
        }
    }
}
