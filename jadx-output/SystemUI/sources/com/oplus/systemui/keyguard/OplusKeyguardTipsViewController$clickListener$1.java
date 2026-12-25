package com.oplus.systemui.keyguard;

import android.text.TextUtils;
import android.view.View;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialTipsUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusKeyguardTipsViewController$clickListener$1 implements View.OnClickListener {
    public /* synthetic */ OplusKeyguardTipsViewController this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (this.this$0.oplusKeyguardTipsView.getType() == 4 && this.this$0.oplusKeyguardTipsView.getVisibility() == 0 && !TextUtils.isEmpty(this.this$0.oplusKeyguardTipsView.getText()) && this.this$0.pictorialMediator.isPictorialTipsFeatherSupport() && this.this$0.pictorialMediator.isSupportPictorialTips()) {
            this.this$0.hideTips("captionClick");
            PictorialTipsUtil.clickDetail(this.this$0.context, this.this$0.pictorialMediator, this.this$0.wallpaperInfo);
        }
    }
}
