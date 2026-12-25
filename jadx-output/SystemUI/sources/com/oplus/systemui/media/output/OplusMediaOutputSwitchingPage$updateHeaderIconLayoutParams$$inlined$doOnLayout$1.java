package com.oplus.systemui.media.output;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.core.view.ViewKt$$ExternalSyntheticBUOutline0;
import com.android.systemui.R;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusMediaOutputSwitchingPage$updateHeaderIconLayoutParams$$inlined$doOnLayout$1 implements View.OnLayoutChangeListener {
    public /* synthetic */ View $dialogView$inlined;
    public /* synthetic */ OplusMediaOutputSwitchingPage this$0;

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) throws Resources.NotFoundException {
        view.removeOnLayoutChangeListener(this);
        AppCompatImageView appCompatImageView = this.this$0.headerIcon;
        int height = appCompatImageView != null ? appCompatImageView.getHeight() : 0;
        TextView textView = this.this$0.headerTitle;
        int bottom = textView != null ? textView.getBottom() : 0;
        int height2 = this.$dialogView$inlined.getHeight();
        int dimensionPixelSize = this.this$0.getContext().getResources().getDimensionPixelSize(R.dimen.quick_qs_media_output_header_title_parent_margin_bottom);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            MobileInputLogger$$ExternalSyntheticOutline0.m(bottom, "OplusMediaOutputSwitchingPage-->", "SystemUi--QuickSettings", FloatList$$ExternalSyntheticOutline0.m("dialogViewHeight:", height2, height, " iconHeight:", " titleBottom:"));
        }
        if (height == 0 || bottom == 0 || height2 == 0) {
            this.this$0.updateHeaderIconLayoutParams(this.$dialogView$inlined);
            return;
        }
        int i9 = (height2 - bottom) - dimensionPixelSize;
        if (i9 < 0) {
            AppCompatImageView appCompatImageView2 = this.this$0.headerIcon;
            if (appCompatImageView2 != null) {
                ViewGroup.LayoutParams layoutParams = appCompatImageView2.getLayoutParams();
                if (layoutParams == null) {
                    ViewKt$$ExternalSyntheticBUOutline0.m("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    return;
                }
                int i10 = height + i9;
                layoutParams.width = i10;
                layoutParams.height = i10;
                appCompatImageView2.setLayoutParams(layoutParams);
            }
            AppCompatImageView appCompatImageView3 = this.this$0.headerIcon;
            if (appCompatImageView3 != null) {
                appCompatImageView3.invalidateOutline();
            }
        }
    }
}
