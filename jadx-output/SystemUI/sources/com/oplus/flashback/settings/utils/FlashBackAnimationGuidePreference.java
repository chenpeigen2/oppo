package com.oplus.flashback.settings.utils;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import androidx.preference.PreferenceViewHolder;
import androidx.viewpager2.widget.ViewPager2;
import com.android.systemui.R;
import com.android.systemui.biometrics.udfps.NormalizedTouchData$$ExternalSyntheticOutline0;
import com.coui.appcompat.cardlist.COUICardListSelectedItemLayout;
import com.coui.appcompat.indicator.COUIPageIndicator;
import com.coui.appcompat.preference.COUIPreference;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.flashback.utils.LogUtils;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class FlashBackAnimationGuidePreference extends COUIPreference {
    public final Context mContext;
    public final Handler mHandler;
    public PreferenceViewHolder mHolder;
    public COUIPageIndicator mIndicator;
    public FlashBackGuideAdapter mPageAdapter;
    public ViewPager2 mViewPager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.flashback.settings.utils.FlashBackAnimationGuidePreference$1, reason: invalid class name */
    public final class AnonymousClass1 extends ViewPager2.OnPageChangeCallback {
        public /* synthetic */ FlashBackAnimationGuidePreference this$0;

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public final void onPageScrollStateChanged(int i) {
            LogUtils.d("FlashBackAnimationGuidePreference", "onPageScrollStateChanged(): state = " + i);
            this.this$0.mIndicator.getClass();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public final void onPageScrolled(int i, float f, int i2) {
            StringBuilder sbM = NormalizedTouchData$$ExternalSyntheticOutline0.m(f, i, "onPageScrolled(): position = ", ", positionOffset = ", ", positionOffsetPixels = ");
            sbM.append(i2);
            LogUtils.d("FlashBackAnimationGuidePreference", sbM.toString());
            FlashBackAnimationGuidePreference flashBackAnimationGuidePreference = this.this$0;
            flashBackAnimationGuidePreference.mIndicator.setCurrentPosition(f, i);
            if (i == 0 && f == 0.0f && i2 == 0) {
                flashBackAnimationGuidePreference.mIndicator.setCurrentPosition(i);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public final void onPageSelected(int i) {
            LogUtils.d("FlashBackAnimationGuidePreference", "onPageSelected(): position = " + i);
            FlashBackAnimationGuidePreference flashBackAnimationGuidePreference = this.this$0;
            flashBackAnimationGuidePreference.mIndicator.mModel.mAccessCurrentIndex = i;
            int itemCount = flashBackAnimationGuidePreference.mPageAdapter.getItemCount();
            if (itemCount >= i) {
                for (int i2 = 0; i2 < itemCount; i2++) {
                    View item = flashBackAnimationGuidePreference.mPageAdapter.getItem(i2);
                    if (item != null) {
                        EffectiveAnimationView effectiveAnimationView = (EffectiveAnimationView) item.findViewById(R.id.GuidePicture);
                        if (i2 != i) {
                            effectiveAnimationView.pauseAnimation();
                        } else if (!effectiveAnimationView.effectiveDrawable.isAnimating()) {
                            effectiveAnimationView.playAnimation();
                        }
                    }
                }
            }
        }
    }

    public FlashBackAnimationGuidePreference(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mViewPager = null;
        this.mPageAdapter = null;
        this.mHandler = new Handler(Looper.getMainLooper());
        this.mContext = context;
        setLayoutResource(R.layout.flashback_animation_guide_preference);
    }

    public PreferenceViewHolder getHolder() {
        return this.mHolder;
    }

    @Override // com.coui.appcompat.preference.COUIPreference, androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        if (this.mPageAdapter == null) {
            this.mIndicator = (COUIPageIndicator) preferenceViewHolder.findViewById(R.id.guide_indicator);
            this.mViewPager = (ViewPager2) preferenceViewHolder.findViewById(R.id.guide_viewpager);
            this.mPageAdapter = new FlashBackGuideAdapter(this.mContext);
            ViewPager2 viewPager2 = this.mViewPager;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            viewPager2.registerOnPageChangeCallback(anonymousClass1);
            this.mViewPager.setAdapter(this.mPageAdapter);
            this.mViewPager.setOffscreenPageLimit(5);
            this.mIndicator.setDotsCount(this.mPageAdapter.getItemCount());
            COUIPageIndicator cOUIPageIndicator = this.mIndicator;
            FlashBackAnimationGuidePreference$$ExternalSyntheticLambda1 flashBackAnimationGuidePreference$$ExternalSyntheticLambda1 = new FlashBackAnimationGuidePreference$$ExternalSyntheticLambda1();
            flashBackAnimationGuidePreference$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            cOUIPageIndicator.setOnDotClickListener(flashBackAnimationGuidePreference$$ExternalSyntheticLambda1);
        }
        this.mHolder = preferenceViewHolder;
        Handler handler = this.mHandler;
        FlashBackAnimationGuidePreference$$ExternalSyntheticLambda0 flashBackAnimationGuidePreference$$ExternalSyntheticLambda0 = new FlashBackAnimationGuidePreference$$ExternalSyntheticLambda0();
        flashBackAnimationGuidePreference$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        handler.postDelayed(flashBackAnimationGuidePreference$$ExternalSyntheticLambda0, 100L);
        View view = preferenceViewHolder.itemView;
        LogUtils.d("FlashBackAnimationGuidePreference", "onBindViewHolder: itemView = " + view);
        if (view instanceof COUICardListSelectedItemLayout) {
            view.setPadding(0, 0, 0, 0);
        }
    }

    public FlashBackAnimationGuidePreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public FlashBackAnimationGuidePreference(Context context) {
        this(context, null);
    }
}
