package com.oplus.systemui.keyguard.customize.provider;

import android.content.Context;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class CustomizeResourceProvider {
    public static final Companion Companion = new Companion();
    private static final String TAG = "CustomizeResourceProvider";
    private Context mContext;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public final Context getMContext() {
        return this.mContext;
    }

    public final int getPinMessageTelstra() {
        return R.string.kg_sim_pin_instructions_telstra;
    }

    public final String getPukLockedMessageSoftbankOrYmobile() {
        Context context = this.mContext;
        if (context != null) {
            return context.getString(R.string.kg_sim_puk_blocked_softbank);
        }
        return null;
    }

    public final String getPukLockedMessageVodafone() {
        Context context = this.mContext;
        if (context != null) {
            return context.getString(R.string.kg_password_wrong_puk_code_dead);
        }
        return null;
    }

    public final String getPukMessage() {
        Context context = this.mContext;
        if (context != null) {
            return context.getString(R.string.kgd_puk_operator_notice);
        }
        return null;
    }

    public final int getPukMessageTelstra() {
        return R.string.keyguard_password_enter_puk_code_telstra;
    }

    public final void init(Context context) {
        this.mContext = context;
    }

    public final void setMContext(Context context) {
        this.mContext = context;
    }
}
