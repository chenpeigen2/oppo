package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.activity;

import android.view.View;
import androidx.viewpager2.widget.ViewPager2;
import com.android.systemui.R;
import com.android.systemui.biometrics.udfps.NormalizedTouchData$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger$$ExternalSyntheticOutline0;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.activity.FpQLSettingsActivity;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.adapter.FpQuickLaunchGuideAdapter;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FpQLSettingsActivity$initGuideAnim$1 extends ViewPager2.OnPageChangeCallback {
    public /* synthetic */ FpQLSettingsActivity this$0;

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageScrollStateChanged(int i) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            KeyguardService$$ExternalSyntheticOutline0.m(i, "onPageScrollStateChanged(): state = ", "FpQLSettingsActivity-->", "SystemUi--Keyguard");
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageScrolled(int i, float f, int i2) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            MobileInputLogger$$ExternalSyntheticOutline0.m(i2, "FpQLSettingsActivity-->", "SystemUi--Keyguard", NormalizedTouchData$$ExternalSyntheticOutline0.m(f, i, "onPageScrolled(): position = ", ", positionOffset = ", ", positionOffsetPixels = "));
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageSelected(int i) {
        ViewPager2 viewPager2;
        FpQLSettingsActivity fpQLSettingsActivity = this.this$0;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            KeyguardService$$ExternalSyntheticOutline0.m(i, "onPageSelected(): position = ", "FpQLSettingsActivity-->", "SystemUi--Keyguard");
        }
        FpQuickLaunchGuideAdapter fpQuickLaunchGuideAdapter = fpQLSettingsActivity.mPageAdapter;
        int itemCount = fpQuickLaunchGuideAdapter != null ? fpQuickLaunchGuideAdapter.getItemCount() : 0;
        if (itemCount >= i) {
            for (int i2 = 0; i2 < itemCount; i2++) {
                FpQuickLaunchGuideAdapter fpQuickLaunchGuideAdapter2 = fpQLSettingsActivity.mPageAdapter;
                View item = fpQuickLaunchGuideAdapter2 != null ? fpQuickLaunchGuideAdapter2.getItem(i2) : null;
                if (item != null) {
                    EffectiveAnimationView effectiveAnimationView = (EffectiveAnimationView) item.findViewById(R.id.GuidePicture);
                    if (i2 == i) {
                        if (effectiveAnimationView != null) {
                            effectiveAnimationView.playAnimation();
                        }
                    } else if (effectiveAnimationView != null) {
                        effectiveAnimationView.pauseAnimation();
                    }
                    if (!fpQLSettingsActivity.mGuidePagerHeightInitialized) {
                        item.measure(View.MeasureSpec.makeMeasureSpec(item.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
                        int i3 = fpQLSettingsActivity.mGuidePagerHighestHeight;
                        int measuredHeight = item.getMeasuredHeight();
                        if (i3 < measuredHeight) {
                            i3 = measuredHeight;
                        }
                        fpQLSettingsActivity.mGuidePagerHighestHeight = i3;
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                            KeyguardService$$ExternalSyntheticOutline0.m(item.getMeasuredHeight(), "mViewPager item measuredHeight:", "FpQLSettingsActivity-->", "SystemUi--Keyguard");
                        }
                    }
                }
            }
            if (fpQLSettingsActivity.mGuidePagerHeightInitialized || fpQLSettingsActivity.mGuidePagerHighestHeight == 0 || (viewPager2 = fpQLSettingsActivity.mViewPager) == null) {
                return;
            }
            FpQLSettingsActivity.AnonymousClass1 anonymousClass1 = new FpQLSettingsActivity.AnonymousClass1(1);
            anonymousClass1.this$0 = fpQLSettingsActivity;
            VarHandle.storeStoreFence();
            viewPager2.post(anonymousClass1);
        }
    }
}
