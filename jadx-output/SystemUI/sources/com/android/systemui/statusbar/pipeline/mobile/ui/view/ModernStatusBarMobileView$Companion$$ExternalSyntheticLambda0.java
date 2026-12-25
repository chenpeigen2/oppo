package com.android.systemui.statusbar.pipeline.mobile.ui.view;

import com.android.systemui.kairos.KairosNetwork;
import com.android.systemui.statusbar.pipeline.mobile.ui.MobileViewLogger;
import com.android.systemui.statusbar.pipeline.mobile.ui.binder.MobileIconBinderKairos;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.LocationBasedMobileViewModelKairos;
import com.android.systemui.statusbar.pipeline.shared.ui.binder.ModernStatusBarViewBinding;
import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ModernStatusBarMobileView$Companion$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ int f$0;
    public /* synthetic */ ModernStatusBarMobileView f$1;
    public /* synthetic */ MobileViewLogger f$2;
    public /* synthetic */ CoroutineScope f$3;
    public /* synthetic */ KairosNetwork f$4;
    public /* synthetic */ Ref$ObjectRef f$5;
    public /* synthetic */ LocationBasedMobileViewModelKairos f$6;

    /* JADX WARN: Type inference failed for: r9v4, types: [T, kotlinx.coroutines.Job] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.f$0;
        ModernStatusBarMobileView modernStatusBarMobileView = this.f$1;
        MobileViewLogger mobileViewLogger = this.f$2;
        CoroutineScope coroutineScope = this.f$3;
        KairosNetwork kairosNetwork = this.f$4;
        Ref$ObjectRef ref$ObjectRef = this.f$5;
        LocationBasedMobileViewModelKairos locationBasedMobileViewModelKairos = this.f$6;
        MobileIconBinderKairos mobileIconBinderKairos = MobileIconBinderKairos.INSTANCE;
        ModernStatusBarMobileView$Companion$$ExternalSyntheticLambda2 modernStatusBarMobileView$Companion$$ExternalSyntheticLambda2 = new ModernStatusBarMobileView$Companion$$ExternalSyntheticLambda2();
        modernStatusBarMobileView$Companion$$ExternalSyntheticLambda2.f$0 = locationBasedMobileViewModelKairos;
        VarHandle.storeStoreFence();
        Pair<ModernStatusBarViewBinding, Job> pairBind = mobileIconBinderKairos.bind(i, modernStatusBarMobileView, modernStatusBarMobileView$Companion$$ExternalSyntheticLambda2, 2, mobileViewLogger, coroutineScope, kairosNetwork);
        ModernStatusBarViewBinding modernStatusBarViewBinding = (ModernStatusBarViewBinding) pairBind.component1();
        ref$ObjectRef.element = (Job) pairBind.component2();
        return modernStatusBarViewBinding;
    }
}
