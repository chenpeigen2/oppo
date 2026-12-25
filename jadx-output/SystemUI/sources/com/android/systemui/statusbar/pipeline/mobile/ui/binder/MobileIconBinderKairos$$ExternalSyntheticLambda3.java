package com.android.systemui.statusbar.pipeline.mobile.ui.binder;

import android.view.ViewGroup;
import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.State;
import com.android.systemui.kairos.util.NameTag;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.LocationBasedMobileViewModelKairos;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MobileIconBinderKairos$$ExternalSyntheticLambda3 implements Function1 {
    public /* synthetic */ LocationBasedMobileViewModelKairos f$0;
    public /* synthetic */ ViewGroup f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LocationBasedMobileViewModelKairos locationBasedMobileViewModelKairos = this.f$0;
        ViewGroup viewGroup = this.f$1;
        State stateIsVisible = locationBasedMobileViewModelKairos.isVisible();
        NameTag nameTag = TaggingKt.nameTag(new MobileIconBinderKairos$$ExternalSyntheticLambda2(11));
        MobileIconBinderKairos$$ExternalSyntheticLambda12 mobileIconBinderKairos$$ExternalSyntheticLambda12 = new MobileIconBinderKairos$$ExternalSyntheticLambda12(1);
        mobileIconBinderKairos$$ExternalSyntheticLambda12.f$0 = locationBasedMobileViewModelKairos;
        mobileIconBinderKairos$$ExternalSyntheticLambda12.f$1 = viewGroup;
        VarHandle.storeStoreFence();
        ((BuildScope) obj).observe(stateIsVisible, EmptyCoroutineContext.INSTANCE, nameTag, mobileIconBinderKairos$$ExternalSyntheticLambda12);
        return Unit.INSTANCE;
    }
}
