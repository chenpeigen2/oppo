package com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.viewmodel;

import android.content.Context;
import com.android.systemui.R;
import com.oplus.systemui.statusbar.phone.dynamic.pipeline.data.securepayment.SecurePaymentRepository;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SecurePaymentDynamicViewModel implements DynamicIconViewModel {
    public static final Companion Companion = new Companion();
    private static final String TAG = "SecurePaymentDynamicViewModel";
    private final StateFlow iconModel;
    private final String slot;
    private final Map<Integer, String> texts;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public SecurePaymentDynamicViewModel(Context context, CoroutineScope coroutineScope, SecurePaymentRepository securePaymentRepository) {
        this.slot = context.getResources().getString(R.string.status_bar_secure_pay);
        this.texts = MapsKt__MapsKt.mapOf(new Pair(1000, context.getResources().getString(R.string.oplus_secure_payment_start_checking)), new Pair(1001, context.getResources().getString(R.string.oplus_secure_payment_checked_unsafe)), new Pair(1002, context.getResources().getString(R.string.oplus_secure_payment_checked_safe)), new Pair(1003, context.getResources().getString(R.string.stat_secure_payment_warning_text)), new Pair(1004, ""));
        StateFlow paymentCheckState = securePaymentRepository.getPaymentCheckState();
        SecurePaymentDynamicViewModel$special$$inlined$map$1 securePaymentDynamicViewModel$special$$inlined$map$1 = new SecurePaymentDynamicViewModel$special$$inlined$map$1();
        securePaymentDynamicViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = paymentCheckState;
        securePaymentDynamicViewModel$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.iconModel = FlowKt.stateIn(FlowKt.distinctUntilChanged(securePaymentDynamicViewModel$special$$inlined$map$1), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), null);
    }

    @Override // com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.viewmodel.DynamicIconViewModel
    public StateFlow getIconModel() {
        return this.iconModel;
    }
}
