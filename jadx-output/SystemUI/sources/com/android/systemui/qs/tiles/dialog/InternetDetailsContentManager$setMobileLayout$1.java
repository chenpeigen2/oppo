package com.android.systemui.qs.tiles.dialog;

import android.view.View;
import android.widget.CompoundButton;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class InternetDetailsContentManager$setMobileLayout$1 implements View.OnClickListener {
    public /* synthetic */ InternetDetailsContentManager$setWifiLayout$5 $mobileToggleClickListener;
    public /* synthetic */ InternetDetailsContentManager this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        CompoundButton compoundButton = this.this$0.mobileDataToggle;
        if (compoundButton == null) {
            compoundButton = null;
        }
        compoundButton.toggle();
        InternetDetailsContentManager$setWifiLayout$5 internetDetailsContentManager$setWifiLayout$5 = this.$mobileToggleClickListener;
        CompoundButton compoundButton2 = this.this$0.mobileDataToggle;
        internetDetailsContentManager$setWifiLayout$5.onClick(compoundButton2 != null ? compoundButton2 : null);
    }
}
