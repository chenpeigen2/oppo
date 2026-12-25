package com.oplus.systemui.dagger;

import com.android.systemui.R;
import com.android.systemui.statusbar.phone.PhoneStatusBarView;
import com.android.systemui.statusbar.phone.PhoneStatusBarViewController;
import com.android.systemui.statusbar.phone.PhoneStatusBarViewEx;
import com.android.systemui.statusbar.phone.fragment.dagger.OplusHomeStatusBarExInitializer;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.function.Supplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusHomeStatusBarExInitializerImpl extends OplusHomeStatusBarExInitializer {
    private final PhoneStatusBarView phoneStatusBarView;
    private final PhoneStatusBarViewController phoneStatusBarViewController;
    private final Lazy phoneStatusBarViewEx;
    private final Lazy phoneStatusBarViewTouchHandlerExLazy;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.dagger.OplusHomeStatusBarExInitializerImpl$init$1, reason: invalid class name */
    public final class AnonymousClass1 implements Supplier {
        public /* synthetic */ OplusHomeStatusBarExInitializerImpl this$0;

        @Override // java.util.function.Supplier
        public final PhoneStatusBarViewEx get() {
            PhoneStatusBarViewEx phoneStatusBarViewEx = (PhoneStatusBarViewEx) this.this$0.phoneStatusBarViewEx.get();
            phoneStatusBarViewEx.setPhoneStatusBarView(this.this$0.phoneStatusBarView);
            phoneStatusBarViewEx.setContents(this.this$0.phoneStatusBarView.findViewById(R.id.status_bar_contents));
            return phoneStatusBarViewEx;
        }
    }

    public OplusHomeStatusBarExInitializerImpl(PhoneStatusBarView phoneStatusBarView, Lazy lazy, PhoneStatusBarViewController phoneStatusBarViewController, Lazy lazy2) {
        this.phoneStatusBarView = phoneStatusBarView;
        this.phoneStatusBarViewEx = lazy;
        this.phoneStatusBarViewController = phoneStatusBarViewController;
        this.phoneStatusBarViewTouchHandlerExLazy = lazy2;
    }

    @Override // com.android.systemui.statusbar.phone.fragment.dagger.OplusHomeStatusBarExInitializer
    public final void init() {
        PhoneStatusBarView phoneStatusBarView = this.phoneStatusBarView;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        phoneStatusBarView.setPhoneStatusBarViewExFactory(anonymousClass1);
        this.phoneStatusBarViewController.setTouchHandlerExLazy(this.phoneStatusBarViewTouchHandlerExLazy);
    }
}
