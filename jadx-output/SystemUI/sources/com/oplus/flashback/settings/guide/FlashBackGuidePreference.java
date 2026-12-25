package com.oplus.flashback.settings.guide;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import androidx.preference.Preference;
import androidx.preference.PreferenceViewHolder;
import androidx.viewpager2.widget.ViewPager2;
import com.android.systemui.R;
import com.coui.appcompat.indicator.COUIPageIndicator;
import com.oplus.flashback.settings.utils.GuideSettingsHelper;
import com.oplus.flashback.utils.LogUtils;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class FlashBackGuidePreference extends Preference {
    public COUIPageIndicator mCOUIPageIndicator;
    public Context mContext;
    public int mIndex;
    public ViewPager2 mViewPager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.flashback.settings.guide.FlashBackGuidePreference$1, reason: invalid class name */
    public final class AnonymousClass1 extends ViewPager2.OnPageChangeCallback {
        public /* synthetic */ FlashBackGuidePreference this$0;
        public /* synthetic */ SettingPagerAdapter val$adapter;
        public /* synthetic */ GuideAnimAutoPlayHandler val$autoPlayHandler;

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public final void onPageScrollStateChanged(int i) {
            this.this$0.mCOUIPageIndicator.getClass();
            if (i == 1) {
                this.val$autoPlayHandler.setAutoMode(false);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public final void onPageScrolled(int i, float f, int i2) {
            this.this$0.mCOUIPageIndicator.setCurrentPosition(f, i);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public final void onPageSelected(int i) {
            this.this$0.mCOUIPageIndicator.mModel.mAccessCurrentIndex = i;
            SettingPagerAdapter settingPagerAdapter = this.val$adapter;
            settingPagerAdapter.mCurrentPage = i;
            if (settingPagerAdapter.mEnablePlayAnim) {
                for (int i2 = 0; i2 < settingPagerAdapter.getItemCount(); i2++) {
                    BaseGuideContentView baseGuideContentView = (BaseGuideContentView) settingPagerAdapter.mViews.get(i2);
                    if (baseGuideContentView != null) {
                        if (i == baseGuideContentView.getPosition()) {
                            baseGuideContentView.play();
                        } else {
                            baseGuideContentView.stop();
                        }
                    }
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.flashback.settings.guide.FlashBackGuidePreference$2, reason: invalid class name */
    public final class AnonymousClass2 implements View.OnClickListener {
        public /* synthetic */ FlashBackGuidePreference this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Context context = this.this$0.mContext;
            if (context != null) {
                ((Activity) context).finish();
            }
        }
    }

    public FlashBackGuidePreference(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mIndex = 0;
    }

    @Override // androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        Context context = preferenceViewHolder.itemView.getContext();
        this.mContext = context;
        this.mIndex = GuideSettingsHelper.getInstance(context.getApplicationContext()).getIndex();
        this.mViewPager = (ViewPager2) preferenceViewHolder.itemView.findViewById(R.id.view_pager);
        this.mCOUIPageIndicator = (COUIPageIndicator) preferenceViewHolder.itemView.findViewById(R.id.cpi);
        Button button = (Button) preferenceViewHolder.itemView.findViewById(R.id.button01);
        if (button != null) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.this$0 = this;
            VarHandle.storeStoreFence();
            button.setOnClickListener(anonymousClass2);
        }
        SettingPagerAdapter settingPagerAdapter = new SettingPagerAdapter(preferenceViewHolder.itemView.getContext());
        ViewPager2 viewPager2 = this.mViewPager;
        int i = this.mIndex;
        GuideAnimAutoPlayHandler guideAnimAutoPlayHandler = new GuideAnimAutoPlayHandler();
        guideAnimAutoPlayHandler.mCurrent = i;
        guideAnimAutoPlayHandler.mAutoMode = true;
        guideAnimAutoPlayHandler.mViewPager = viewPager2;
        VarHandle.storeStoreFence();
        guideAnimAutoPlayHandler.setAutoMode(true);
        settingPagerAdapter.setAutoPlayListener(guideAnimAutoPlayHandler);
        this.mViewPager.setAdapter(settingPagerAdapter);
        ViewPager2 viewPager22 = this.mViewPager;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.val$adapter = settingPagerAdapter;
        anonymousClass1.val$autoPlayHandler = guideAnimAutoPlayHandler;
        VarHandle.storeStoreFence();
        viewPager22.registerOnPageChangeCallback(anonymousClass1);
        this.mCOUIPageIndicator.setDotsCount(settingPagerAdapter.getItemCount());
        LogUtils.d("FlashBackGuidePreference", "setCurrentItem = " + this.mIndex);
        ViewPager2 viewPager23 = this.mViewPager;
        FlashBackGuidePreference$$ExternalSyntheticLambda0 flashBackGuidePreference$$ExternalSyntheticLambda0 = new FlashBackGuidePreference$$ExternalSyntheticLambda0();
        flashBackGuidePreference$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        viewPager23.post(flashBackGuidePreference$$ExternalSyntheticLambda0);
        COUIPageIndicator cOUIPageIndicator = this.mCOUIPageIndicator;
        FlashBackGuidePreference$$ExternalSyntheticLambda1 flashBackGuidePreference$$ExternalSyntheticLambda1 = new FlashBackGuidePreference$$ExternalSyntheticLambda1();
        flashBackGuidePreference$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        cOUIPageIndicator.setOnDotClickListener(flashBackGuidePreference$$ExternalSyntheticLambda1);
        super.onBindViewHolder(preferenceViewHolder);
    }

    public FlashBackGuidePreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mIndex = 0;
    }

    public FlashBackGuidePreference(Context context) {
        super(context);
        this.mIndex = 0;
    }
}
