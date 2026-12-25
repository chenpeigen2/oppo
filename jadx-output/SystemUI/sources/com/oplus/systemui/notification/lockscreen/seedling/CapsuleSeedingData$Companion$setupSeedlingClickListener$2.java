package com.oplus.systemui.notification.lockscreen.seedling;

import android.view.View;
import android.widget.ImageView;
import com.android.systemui.R;
import com.oplus.systemui.aod.anim.OplusAODMaskAnimController$getMaskOutAnim$2$$ExternalSyntheticOutline0;
import com.oplus.systemui.notification.lockscreen.seedling.CapsuleSeedingData;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class CapsuleSeedingData$Companion$setupSeedlingClickListener$2 implements View.OnClickListener {
    public /* synthetic */ ImageView $btnTest;
    public /* synthetic */ String $key;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.$btnTest.setSelected(!r4.isSelected());
        CapsuleSeedingData.Companion companion = CapsuleSeedingData.Companion;
        ImageView imageView = this.$btnTest;
        companion.getClass();
        if (imageView.isSelected()) {
            imageView.setImageResource(R.drawable.affordance_sound_recorder_on_new_low);
        } else {
            imageView.setImageResource(R.drawable.affordance_sound_recorder_new);
        }
        String str = this.$key;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            OplusAODMaskAnimController$getMaskOutAnim$2$$ExternalSyntheticOutline0.m("SeedlingClicked-Operation:[", str, "]", "CapsuleSeedingData-->", "SystemUi--Notification");
        }
    }
}
