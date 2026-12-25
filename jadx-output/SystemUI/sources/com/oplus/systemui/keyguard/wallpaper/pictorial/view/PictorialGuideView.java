package com.oplus.systemui.keyguard.wallpaper.pictorial.view;

import android.app.ActivityOptions;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialGuideEntity;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator;
import com.oplus.systemui.keyguard.wallpaper.pictorial.app.PictorialAppData;
import com.oplusos.keyguard.utils.KgdLogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class PictorialGuideView extends FrameLayout {
    public TextView mContentView;
    public PictorialGuideEntity mEntity;

    public static void $r8$lambda$0CpYNGLzxvXEfVFZ0TAxw7AnsYc(PictorialGuideView pictorialGuideView) {
        PictorialMediator pictorialMediator = (PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class);
        PictorialAppData pictorialAppData = pictorialMediator.getPictorialAppData();
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.addFlags(268470272);
        intent.setAction(pictorialAppData.getPictorialSlideAction());
        intent.setClassName(pictorialAppData.getPictorialAppPackage(), pictorialAppData.getPictorialSlideClassName());
        intent.putExtra("enterReferer", 2);
        try {
            ((FrameLayout) pictorialGuideView).mContext.startActivity(intent, ActivityOptions.makeCustomAnimation(((FrameLayout) pictorialGuideView).mContext, 0, 0).toBundle());
            pictorialMediator.getPictorialBuriedHelper().uploadState("nudge_swipe");
        } catch (ActivityNotFoundException e) {
            KgdLogUtil.w("PictorialGuideView", "pictorialGuideView. Fail to start pictorial slide class!" + e.getMessage());
        }
    }

    public PictorialGuideView(Context context) {
        super(context);
        initViews();
    }

    public final void applyChange(PictorialGuideEntity pictorialGuideEntity) {
        PictorialGuideEntity pictorialGuideEntity2 = this.mEntity;
        if (pictorialGuideEntity == pictorialGuideEntity2) {
            return;
        }
        if (pictorialGuideEntity == null || pictorialGuideEntity2 == null || !TextUtils.equals(pictorialGuideEntity.mContent, pictorialGuideEntity2.mContent) || pictorialGuideEntity.mTextSize != pictorialGuideEntity2.mTextSize) {
            if (pictorialGuideEntity == null) {
                setVisibility(8);
                return;
            }
            this.mEntity = pictorialGuideEntity;
            if (!pictorialGuideEntity.shouldShow()) {
                setVisibility(8);
                return;
            }
            String content = pictorialGuideEntity.getContent();
            setVisibility(0);
            this.mContentView.setTextSize(0, pictorialGuideEntity.getTextSize());
            this.mContentView.setText(content);
        }
    }

    public final void initViews() {
        TextView textView = new TextView(getContext());
        this.mContentView = textView;
        textView.setGravity(17);
        this.mContentView.setTextSize(getContext().getResources().getDimension(R.dimen.kgd_pictorial_message_view_height_for_screen_print));
        this.mContentView.setTextColor(getContext().getResources().getColor(R.color.kgd_pictorial_white, null));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        TextView textView2 = this.mContentView;
        PictorialGuideView$$ExternalSyntheticLambda0 pictorialGuideView$$ExternalSyntheticLambda0 = new PictorialGuideView$$ExternalSyntheticLambda0();
        pictorialGuideView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        textView2.setOnClickListener(pictorialGuideView$$ExternalSyntheticLambda0);
        addView(this.mContentView, layoutParams);
    }

    public PictorialGuideView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        initViews();
    }

    public PictorialGuideView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initViews();
    }
}
