package com.oplus.flashback.settings.utils;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.preference.PreferenceViewHolder;
import com.android.systemui.R;
import com.coui.appcompat.preference.COUIPreference;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.flashback.FlashBackModule;
import com.oplus.flashback.manager.ConfigurationManager$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class FlashBackAnimationPreference extends COUIPreference {
    public EffectiveAnimationView mEffectiveAnimationView;
    public PreferenceViewHolder mHolder;
    public TextView mTextView;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.flashback.settings.utils.FlashBackAnimationPreference$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ FlashBackAnimationPreference this$0;

        @Override // java.lang.Runnable
        public final void run() {
            int lineCount = this.this$0.mTextView.getLineCount();
            TextView textView = this.this$0.mTextView;
            if (lineCount > 1) {
                textView.setGravity(3);
            } else {
                textView.setGravity(17);
            }
        }
    }

    public FlashBackAnimationPreference(Context context) {
        super(context);
    }

    public PreferenceViewHolder getHolder() {
        return this.mHolder;
    }

    @Override // com.coui.appcompat.preference.COUIPreference, androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        setLayoutResource(R.layout.flashback_setting_single_animation);
        this.mHolder = preferenceViewHolder;
        Context context = preferenceViewHolder.itemView.getContext();
        if (context != null) {
            z = (context.getResources().getConfiguration().uiMode & 32) != 0;
            ConfigurationManager$$ExternalSyntheticOutline0.m("onBindViewHolder: darkMode is ", "FlashBackAnimationPreference", z);
        }
        EffectiveAnimationView effectiveAnimationView = (EffectiveAnimationView) preferenceViewHolder.itemView.findViewById(R.id.animation_image);
        this.mEffectiveAnimationView = effectiveAnimationView;
        if (effectiveAnimationView != null) {
            effectiveAnimationView.setImageAssetsFolder("images/");
            EffectiveAnimationView effectiveAnimationView2 = this.mEffectiveAnimationView;
            GuideSettingsHelper guideSettingsHelper = GuideSettingsHelper.sInstance;
            effectiveAnimationView2.setAnimation(z ? FlashBackModule.isTablet ? R.raw.map_head_dark_tablet : R.raw.map_head_dark : FlashBackModule.isTablet ? R.raw.map_head_tablet : R.raw.map_head);
        }
        TextView textView = (TextView) preferenceViewHolder.itemView.findViewById(R.id.animation_summary);
        this.mTextView = textView;
        textView.setText(R.string.flashback_main_settings_details);
        TextView textView2 = this.mTextView;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        textView2.post(anonymousClass1);
    }

    public void setTextId(int i) {
    }

    public FlashBackAnimationPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public FlashBackAnimationPreference(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public FlashBackAnimationPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
