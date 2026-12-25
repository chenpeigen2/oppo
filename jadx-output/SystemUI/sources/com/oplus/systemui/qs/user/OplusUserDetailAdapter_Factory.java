package com.oplus.systemui.qs.user;

import android.content.Context;
import com.oplus.systemui.separate.OplusSeparateNotificationAndQSState;
import dagger.internal.Factory;
import javax.inject.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class OplusUserDetailAdapter_Factory implements Factory {
    public static OplusUserDetailAdapter newInstance(Context context, Provider provider, OplusSeparateNotificationAndQSState oplusSeparateNotificationAndQSState) {
        return new OplusUserDetailAdapter(context, provider, oplusSeparateNotificationAndQSState);
    }
}
