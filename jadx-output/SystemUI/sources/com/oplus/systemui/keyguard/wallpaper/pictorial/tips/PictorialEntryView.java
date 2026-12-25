package com.oplus.systemui.keyguard.wallpaper.pictorial.tips;

import android.content.Context;
import android.widget.ImageView;
import com.android.systemui.R;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMessageViewInfo;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class PictorialEntryView extends PictorialTipsView {
    public static final /* synthetic */ int $r8$clinit = 0;

    public PictorialEntryView(Context context) {
        super(context);
        KgdLogUtil.i("TipsView-PictorialEntryView", "init");
        PictorialEntryView$$ExternalSyntheticLambda0 pictorialEntryView$$ExternalSyntheticLambda0 = new PictorialEntryView$$ExternalSyntheticLambda0();
        pictorialEntryView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        setOnClickListener(pictorialEntryView$$ExternalSyntheticLambda0);
        setContentDescription(((ImageView) this).mContext.getResources().getString(R.string.kgd_pictorial_application));
        setClickable(true);
    }

    public final void updateTipsState() {
        if (LogUtil.getNormalDebug()) {
            PictorialEntryView$$ExternalSyntheticLambda1 pictorialEntryView$$ExternalSyntheticLambda1 = new PictorialEntryView$$ExternalSyntheticLambda1();
            pictorialEntryView$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            KgdLogUtil.d("TipsView-PictorialEntryView", "tips_need_show", pictorialEntryView$$ExternalSyntheticLambda1);
        }
        PictorialMessageViewInfo pictorialMessageViewInfo = this.mViewInfo;
        if (pictorialMessageViewInfo == null || !pictorialMessageViewInfo.mEntryShow || !this.mAllowState || !this.mCreate) {
            if (this.mShow) {
                setVisibility(8);
                this.mShow = false;
                return;
            }
            return;
        }
        if (this.mShow) {
            return;
        }
        setVisibility(0);
        setAlpha(1.0f);
        invalidate();
        this.mShow = true;
    }
}
