package com.android.systemui.ambient.statusbar.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.android.systemui.R;
import com.android.systemui.shared.shadow.DoubleShadowIconDrawable;
import com.android.systemui.shared.shadow.DoubleShadowTextHelper;
import com.android.systemui.statusbar.AlphaOptimizedImageView;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class AmbientStatusBarView extends ConstraintLayout {
    public static final /* synthetic */ int $r8$clinit = 0;
    public DoubleShadowTextHelper.ShadowInfo mAmbientShadowInfo;
    public final Context mContext;
    public int mDrawableInsetSize;
    public int mDrawableSize;
    public ViewGroup mExtraSystemStatusViewGroup;
    public DoubleShadowTextHelper.ShadowInfo mKeyShadowInfo;
    public final Map mStatusIcons;
    public ViewGroup mSystemStatusViewGroup;

    public AmbientStatusBarView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mStatusIcons = new HashMap();
    }

    public final void addDoubleShadow(View view) {
        if (view instanceof AlphaOptimizedImageView) {
            AlphaOptimizedImageView alphaOptimizedImageView = (AlphaOptimizedImageView) view;
            alphaOptimizedImageView.setImageDrawable(new DoubleShadowIconDrawable(this.mKeyShadowInfo, this.mAmbientShadowInfo, alphaOptimizedImageView.getDrawable(), this.mDrawableSize, this.mDrawableInsetSize));
        }
    }

    public final View fetchStatusIconForResId(int i) {
        View viewFindViewById = findViewById(i);
        Objects.requireNonNull(viewFindViewById);
        return viewFindViewById;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.mKeyShadowInfo = new DoubleShadowTextHelper.ShadowInfo(this.mContext.getResources().getDimension(R.dimen.dream_overlay_icon_shadow_radius), this.mContext.getResources().getDimension(R.dimen.dream_overlay_status_bar_key_text_shadow_dx), this.mContext.getResources().getDimension(R.dimen.dream_overlay_status_bar_key_text_shadow_dy), 0.9f);
        this.mAmbientShadowInfo = new DoubleShadowTextHelper.ShadowInfo(this.mContext.getResources().getDimension(R.dimen.dream_overlay_icon_ambient_shadow_radius), this.mContext.getResources().getDimension(R.dimen.dream_overlay_status_bar_ambient_text_shadow_dx), this.mContext.getResources().getDimension(R.dimen.dream_overlay_status_bar_ambient_text_shadow_dy), 0.7f);
        this.mDrawableSize = this.mContext.getResources().getDimensionPixelSize(R.dimen.dream_overlay_status_bar_icon_size);
        this.mDrawableInsetSize = this.mContext.getResources().getDimensionPixelSize(R.dimen.dream_overlay_icon_inset_dimen);
        Map map = this.mStatusIcons;
        View viewFetchStatusIconForResId = fetchStatusIconForResId(R.id.dream_overlay_wifi_status);
        addDoubleShadow(viewFetchStatusIconForResId);
        map.put(1, viewFetchStatusIconForResId);
        Map map2 = this.mStatusIcons;
        View viewFetchStatusIconForResId2 = fetchStatusIconForResId(R.id.dream_overlay_alarm_set);
        addDoubleShadow(viewFetchStatusIconForResId2);
        map2.put(2, viewFetchStatusIconForResId2);
        Map map3 = this.mStatusIcons;
        View viewFetchStatusIconForResId3 = fetchStatusIconForResId(R.id.dream_overlay_camera_off);
        addDoubleShadow(viewFetchStatusIconForResId3);
        map3.put(3, viewFetchStatusIconForResId3);
        Map map4 = this.mStatusIcons;
        View viewFetchStatusIconForResId4 = fetchStatusIconForResId(R.id.dream_overlay_mic_off);
        addDoubleShadow(viewFetchStatusIconForResId4);
        map4.put(4, viewFetchStatusIconForResId4);
        Map map5 = this.mStatusIcons;
        View viewFetchStatusIconForResId5 = fetchStatusIconForResId(R.id.dream_overlay_notification_indicator);
        addDoubleShadow(viewFetchStatusIconForResId5);
        map5.put(0, viewFetchStatusIconForResId5);
        Map map6 = this.mStatusIcons;
        View viewFetchStatusIconForResId6 = fetchStatusIconForResId(R.id.dream_overlay_priority_mode);
        addDoubleShadow(viewFetchStatusIconForResId6);
        map6.put(5, viewFetchStatusIconForResId6);
        Map map7 = this.mStatusIcons;
        View viewFetchStatusIconForResId7 = fetchStatusIconForResId(R.id.dream_overlay_assistant_attention_indicator);
        addDoubleShadow(viewFetchStatusIconForResId7);
        map7.put(6, viewFetchStatusIconForResId7);
        Map map8 = this.mStatusIcons;
        View viewFetchStatusIconForResId8 = fetchStatusIconForResId(R.id.dream_overlay_location_active);
        addDoubleShadow(viewFetchStatusIconForResId8);
        map8.put(7, viewFetchStatusIconForResId8);
        Map map9 = this.mStatusIcons;
        View viewFetchStatusIconForResId9 = fetchStatusIconForResId(R.id.dream_overlay_mic_privacy);
        addDoubleShadow(viewFetchStatusIconForResId9);
        map9.put(8, viewFetchStatusIconForResId9);
        Map map10 = this.mStatusIcons;
        View viewFetchStatusIconForResId10 = fetchStatusIconForResId(R.id.dream_overlay_camera_privacy);
        addDoubleShadow(viewFetchStatusIconForResId10);
        map10.put(9, viewFetchStatusIconForResId10);
        this.mSystemStatusViewGroup = (ViewGroup) findViewById(R.id.dream_overlay_system_status);
        this.mExtraSystemStatusViewGroup = (ViewGroup) findViewById(R.id.dream_overlay_extra_items);
    }

    public void setExtraStatusBarItemViews(List<View> list) {
        this.mExtraSystemStatusViewGroup.removeAllViews();
        AmbientStatusBarView$$ExternalSyntheticLambda0 ambientStatusBarView$$ExternalSyntheticLambda0 = new AmbientStatusBarView$$ExternalSyntheticLambda0();
        ambientStatusBarView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        list.forEach(ambientStatusBarView$$ExternalSyntheticLambda0);
    }

    public AmbientStatusBarView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AmbientStatusBarView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
        this.mContext = context;
    }

    public AmbientStatusBarView(Context context) {
        this(context, null);
    }
}
