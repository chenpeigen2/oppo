package com.android.systemui.classifier;

import android.content.Context;
import android.os.Build;
import android.widget.Toast;
import com.android.systemui.CoreStartable;
import com.android.systemui.plugins.FalsingManager;
import dagger.Lazy;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class FalsingIndicationMessageStartable implements CoreStartable {
    private final Context context;
    private final Lazy falsingManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.classifier.FalsingIndicationMessageStartable$start$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 implements FalsingManager.FalsingBeliefListener {
        public /* synthetic */ FalsingIndicationMessageStartable this$0;

        @Override // com.android.systemui.plugins.FalsingManager.FalsingBeliefListener
        public final void onFalse() {
            Toast.makeText(this.this$0.context, "False touch rejected", 0).show();
        }
    }

    public FalsingIndicationMessageStartable(Context context, Lazy lazy) {
        this.context = context;
        this.falsingManager = lazy;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        if (Build.IS_USERDEBUG || Build.IS_ENG) {
            FalsingManager falsingManager = (FalsingManager) this.falsingManager.get();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            falsingManager.addFalsingBeliefListener(anonymousClass1);
        }
    }
}
