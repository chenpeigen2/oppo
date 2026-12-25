package com.oplus.systemui.keyguard;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.android.internal.widget.LockPatternUtils;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.oplusutils.OsBinderCacheUtils;
import com.android.systemui.plugins.ActivityStarter;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.aod.zenmode.ZenAodUtils;
import com.oplus.systemui.qs.observer.SuperPowerSaveSettingsObserver;
import com.oplusos.keyguard.statistic.KeyguardStatistic;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.FeatureOption;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusKeyguardStudySpace {
    public static final Companion Companion = new Companion();
    private static final String STUDY_SPACE_PACKAGE = "com.oplus.studycenter";
    private static final String TAG = "OplusKeyguardStudySpace";
    private static OplusKeyguardStudySpace instance;
    public boolean isClickStudySpace;
    public int mCurUsedLeftViewVisibility;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final OplusKeyguardStudySpace getInstance() {
            OplusKeyguardStudySpace oplusKeyguardStudySpace;
            OplusKeyguardStudySpace oplusKeyguardStudySpace2 = OplusKeyguardStudySpace.instance;
            if (oplusKeyguardStudySpace2 != null) {
                return oplusKeyguardStudySpace2;
            }
            synchronized (OplusKeyguardStudySpace.class) {
                oplusKeyguardStudySpace = OplusKeyguardStudySpace.instance;
                if (oplusKeyguardStudySpace == null) {
                    oplusKeyguardStudySpace = new OplusKeyguardStudySpace();
                    oplusKeyguardStudySpace.mCurUsedLeftViewVisibility = 8;
                    OplusKeyguardStudySpace.instance = oplusKeyguardStudySpace;
                }
            }
            return oplusKeyguardStudySpace;
        }
    }

    public final boolean checkStudySpaceEnable(Context context) {
        return context.getPackageManager().getLaunchIntentForPackage(STUDY_SPACE_PACKAGE) != null;
    }

    public final int getMCurUsedLeftViewVisibility() {
        return this.mCurUsedLeftViewVisibility;
    }

    public final void launchStudySpaceApp(Context context) {
        KeyguardStatistic.sendEventData(context, "click_study_space_button", null);
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(STUDY_SPACE_PACKAGE);
        KgdLogUtil.i(TAG, "kgd study space click");
        if (launchIntentForPackage != null) {
            this.isClickStudySpace = true;
            ((ActivityStarter) Dependency.sDependency.getDependencyInner(ActivityStarter.class)).startActivity(launchIntentForPackage, true);
        }
    }

    public final void setClickStudySpace(boolean z) {
        this.isClickStudySpace = z;
    }

    public final void setMCurUsedLeftViewVisibility(int i) {
        this.mCurUsedLeftViewVisibility = i;
    }

    public final void upadteStudySpaceVisible(Context context, View view, ImageView imageView, int i, LockPatternUtils lockPatternUtils) {
        if (view == null || imageView == null) {
            return;
        }
        FeatureOption.INSTANCE.getClass();
        if (!FeatureOption.isTablet() || FeatureOption.isExpRegion()) {
            return;
        }
        if (KeyguardUtils.Companion.isSystemFbeMode(context) || SuperPowerSaveSettingsObserver.Companion.getInstance().isSuperPowerSaveState || ZenAodUtils.isInZenMode(context) || !checkStudySpaceEnable(context)) {
            view.setVisibility(8);
            return;
        }
        boolean z = OsBinderCacheUtils.getStudySpaceUserId() != -1;
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("current user:", KeyguardUpdateMonitor.getCurrentUser(), " has pwd:", " hasStudyUser:", lockPatternUtils.isSecure(KeyguardUpdateMonitor.getCurrentUser()));
        sbM.append(z);
        KgdLogUtil.i(TAG, sbM.toString());
        if (KeyguardUpdateMonitor.getCurrentUser() != 0 || !lockPatternUtils.isSecure(KeyguardUpdateMonitor.getCurrentUser()) || !z) {
            view.setVisibility(8);
            return;
        }
        imageView.setImageDrawable(context.getDrawable(((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusLockScreenWallpaperController().isWallpaperBrightColor() ? R.drawable.study_space_night : R.drawable.study_space_light));
        view.setVisibility(0);
        view.setFocusable(true);
        view.setClickable(true);
        if (this.mCurUsedLeftViewVisibility != i) {
            this.mCurUsedLeftViewVisibility = i;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            marginLayoutParams.setMarginStart(i == 0 ? context.getResources().getDimensionPixelSize(R.dimen.keyguard_affordance_width) : 0);
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.keyguard_affordance_height);
            marginLayoutParams.height = dimensionPixelSize;
            view.setLayoutParams(marginLayoutParams);
            int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.keyguard_affordance_far_screen_edge_padding);
            int dimensionPixelSize3 = context.getResources().getDimensionPixelSize(R.dimen.keyguard_affordance_near_screen_edge_padding);
            int i2 = (dimensionPixelSize - dimensionPixelSize3) - dimensionPixelSize2;
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            if (layoutParams instanceof LinearLayout.LayoutParams) {
                StringBuilder sbM2 = FloatList$$ExternalSyntheticOutline0.m("update studySpaceImg layout, leftViewHeight=", dimensionPixelSize, i2, " , studySpaceImgHeight=", ", leftViewPaddingTop=");
                sbM2.append(dimensionPixelSize2);
                sbM2.append(", leftViewPaddingBottom=");
                sbM2.append(dimensionPixelSize3);
                KgdLogUtil.i(TAG, sbM2.toString());
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                layoutParams2.height = i2;
                layoutParams2.topMargin = dimensionPixelSize2;
                layoutParams2.bottomMargin = dimensionPixelSize3;
                imageView.setLayoutParams(layoutParams);
            }
        }
    }
}
