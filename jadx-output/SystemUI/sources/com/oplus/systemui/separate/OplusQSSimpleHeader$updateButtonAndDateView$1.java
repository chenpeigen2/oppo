package com.oplus.systemui.separate;

import android.content.res.Resources;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.android.systemui.R;
import com.oplus.systemui.qs.widget.OplusQSClock;
import com.oplus.systemui.qs.widget.OplusQSDateView;
import com.oplus.systemui.separate.OplusQSSimpleHeader;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusQSSimpleHeader$updateButtonAndDateView$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusQSSimpleHeader this$0;

    public /* synthetic */ OplusQSSimpleHeader$updateButtonAndDateView$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        switch (this.$r8$classId) {
            case 0:
                OplusQSSimpleHeader oplusQSSimpleHeader = this.this$0;
                OplusQSSimpleHeader$updateButtonAndDateView$1 oplusQSSimpleHeader$updateButtonAndDateView$1 = new OplusQSSimpleHeader$updateButtonAndDateView$1(1);
                oplusQSSimpleHeader$updateButtonAndDateView$1.this$0 = oplusQSSimpleHeader;
                VarHandle.storeStoreFence();
                oplusQSSimpleHeader.post(oplusQSSimpleHeader$updateButtonAndDateView$1);
                break;
            default:
                OplusQSSimpleHeader oplusQSSimpleHeader2 = this.this$0;
                OplusQSSimpleHeader.Companion companion = OplusQSSimpleHeader.Companion;
                int iFixedDimen = oplusQSSimpleHeader2.fixedDimen(R.dimen.simple_qs_header_button_width);
                int iFixedDimen2 = this.this$0.fixedDimen(R.dimen.simple_qs_header_button_padding);
                ImageView imageView = this.this$0.settingsButton;
                if (imageView != null) {
                    ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                    layoutParams.height = iFixedDimen;
                    layoutParams.width = iFixedDimen;
                    imageView.setLayoutParams(layoutParams);
                    imageView.setPadding(iFixedDimen2, iFixedDimen2, iFixedDimen2, iFixedDimen2);
                }
                int dimensionPixelSize = this.this$0.getResources().getDimensionPixelSize(R.dimen.qs_footer_date_margin_start);
                OplusQSDateView oplusQSDateView = this.this$0.dateView;
                if (oplusQSDateView != null) {
                    ViewGroup.LayoutParams layoutParams2 = oplusQSDateView.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                    if (marginLayoutParams != null) {
                        marginLayoutParams.setMarginStart(dimensionPixelSize);
                        oplusQSDateView.setLayoutParams(marginLayoutParams);
                    }
                }
                int iFixedDimen3 = this.this$0.fixedDimen(R.dimen.qs_footer_clock_margin_top);
                OplusQSClock oplusQSClock = this.this$0.clockView;
                if (oplusQSClock != null) {
                    ViewGroup.LayoutParams layoutParams3 = oplusQSClock.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
                    if (marginLayoutParams2 != null && marginLayoutParams2.topMargin != iFixedDimen3) {
                        marginLayoutParams2.topMargin = iFixedDimen3;
                        oplusQSClock.setLayoutParams(marginLayoutParams2);
                        break;
                    }
                }
                break;
        }
    }
}
