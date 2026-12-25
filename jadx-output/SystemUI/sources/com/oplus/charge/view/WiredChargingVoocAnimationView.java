package com.oplus.charge.view;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.android.systemui.R;
import com.oplus.charge.view.OplusAnimationDrawable;
import com.oplusos.systemui.common.feature.FlavorOneFeatureOption;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class WiredChargingVoocAnimationView extends ChargingBaseAnimationView {
    public WiredChargingVoocAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.TAG = "WiredChargingVoocAnimationView";
    }

    @Override // com.oplus.charge.view.ChargingBaseAnimationView
    public OplusAnimationDrawable.Options getFadeinAnimationOptions() {
        return null;
    }

    @Override // com.oplus.charge.view.ChargingBaseAnimationView
    public OplusAnimationDrawable.Options getFadeoutAnimationOptions() throws Resources.NotFoundException {
        String string;
        int integer;
        int integer2;
        FlavorOneFeatureOption.INSTANCE.getClass();
        boolean zIsFlavorOneDevice = FlavorOneFeatureOption.isFlavorOneDevice();
        Context context = ((ImageView) this).mContext;
        if (zIsFlavorOneDevice) {
            string = context.getResources().getString(R.string.kgd_wired_charging_vooc_siphon_fadeout_flavor_one);
            integer = ((ImageView) this).mContext.getResources().getInteger(R.integer.kgd_wired_charging_vooc_siphon_fadeout_anim_frames_flavor_one);
            integer2 = ((ImageView) this).mContext.getResources().getInteger(R.integer.kgd_wired_charging_vooc_siphon_fadeout_anim_rate_flavor_one);
        } else {
            string = context.getResources().getString(R.string.kgd_wired_charging_vooc_siphon_fadeout_anim_name);
            integer = ((ImageView) this).mContext.getResources().getInteger(R.integer.kgd_wired_charging_vooc_siphon_fadeout_anim_frames);
            integer2 = ((ImageView) this).mContext.getResources().getInteger(R.integer.kgd_wired_charging_vooc_siphon_fadeout_anim_rate);
        }
        return new OplusAnimationDrawable.Options(integer, integer2, string, true);
    }

    @Override // com.oplus.charge.view.ChargingBaseAnimationView
    public OplusAnimationDrawable.Options getLoopAnimationOptions() throws Resources.NotFoundException {
        String string;
        int integer;
        int integer2;
        FlavorOneFeatureOption.INSTANCE.getClass();
        boolean zIsFlavorOneDevice = FlavorOneFeatureOption.isFlavorOneDevice();
        Context context = ((ImageView) this).mContext;
        if (zIsFlavorOneDevice) {
            string = context.getResources().getString(R.string.kgd_wired_charging_vooc_siphon_loop_flavor_one);
            integer = ((ImageView) this).mContext.getResources().getInteger(R.integer.kgd_wired_charging_vooc_siphon_loop_anim_frames_flavor_one);
            integer2 = ((ImageView) this).mContext.getResources().getInteger(R.integer.kgd_wired_charging_vooc_siphon_loop_anim_rate_flavor_one);
        } else {
            string = context.getResources().getString(R.string.kgd_wired_charging_vooc_siphon_loop_anim_name);
            integer = ((ImageView) this).mContext.getResources().getInteger(R.integer.kgd_wired_charging_vooc_siphon_loop_anim_frames);
            integer2 = ((ImageView) this).mContext.getResources().getInteger(R.integer.kgd_wired_charging_vooc_siphon_loop_anim_rate);
        }
        return new OplusAnimationDrawable.Options(integer, integer2, string, false);
    }

    public WiredChargingVoocAnimationView(Context context) {
        this(context, null);
    }
}
