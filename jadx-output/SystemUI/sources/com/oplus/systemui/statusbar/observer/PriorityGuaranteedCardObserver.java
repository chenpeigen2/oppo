package com.oplus.systemui.statusbar.observer;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.provider.Settings;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.observer.AbstractObserver;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.function.Function;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class PriorityGuaranteedCardObserver extends AbstractObserver {
    public static final Companion Companion = new Companion();
    private static final Lazy INSTANCE$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new PriorityGuaranteedCardObserver$$ExternalSyntheticLambda0());
    public static final String KEY_PRIORITY_GURANTEED_CARD = "priority_guranteed_card";
    private static final String TAG = "PriorityGuaranteedCardObserver";
    public int mPrioritySlotId;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        private final PriorityGuaranteedCardObserver getINSTANCE() {
            return (PriorityGuaranteedCardObserver) PriorityGuaranteedCardObserver.INSTANCE$delegate.getValue();
        }

        public final PriorityGuaranteedCardObserver getInstance() {
            return getINSTANCE();
        }
    }

    public static final PriorityGuaranteedCardObserver getInstance() {
        return Companion.getInstance();
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public String getKey() {
        return KEY_PRIORITY_GURANTEED_CARD;
    }

    public final int getPrioritySlotId() {
        return this.mPrioritySlotId;
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public Function<String, Uri> getUri() {
        return AbstractObserver.Companion.toGlobalUri();
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public final void onChange(boolean z) {
        refreshSlotId();
        super.onChange(z);
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public void onRegister(Context context) {
        super.onRegister(context);
        refreshSlotId();
    }

    public final void refreshSlotId() {
        ContentResolver contentResolver;
        Context context = getContext();
        if (context == null || (contentResolver = context.getContentResolver()) == null) {
            return;
        }
        this.mPrioritySlotId = Settings.Global.getInt(contentResolver, KEY_PRIORITY_GURANTEED_CARD, -1);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            KeyguardService$$ExternalSyntheticOutline0.m(this.mPrioritySlotId, "refreshSlotId priority_guranteed_card slot=", "PriorityGuaranteedCardObserver-->", "SystemUi--Statusbar");
        }
    }
}
