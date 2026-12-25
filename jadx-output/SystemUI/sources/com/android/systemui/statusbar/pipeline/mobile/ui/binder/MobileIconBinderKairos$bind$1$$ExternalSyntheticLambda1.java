package com.android.systemui.statusbar.pipeline.mobile.ui.binder;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Space;
import com.android.settingslib.graph.SignalDrawable;
import com.android.systemui.R;
import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.BuildScopeKt;
import com.android.systemui.kairos.State;
import com.android.systemui.kairos.util.NameTag;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.statusbar.StatusBarIconView;
import com.android.systemui.statusbar.pipeline.mobile.ui.MobileViewLogger;
import com.android.systemui.statusbar.pipeline.mobile.ui.binder.MobileIconBinderKairos;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.LocationBasedMobileViewModelKairos;
import com.android.systemui.util.lifecycle.kairos.RepeatWhenAttachedKairosKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MobileIconBinderKairos$bind$1$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ ViewGroup f$0;
    public /* synthetic */ SignalDrawable f$1;
    public /* synthetic */ Function1 f$2;
    public /* synthetic */ MobileViewLogger f$3;
    public /* synthetic */ MobileIconBinderKairos.ModernStatusBarViewBindingKairosImpl f$4;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ViewGroup viewGroup = this.f$0;
        SignalDrawable signalDrawable = this.f$1;
        Function1 function1 = this.f$2;
        MobileViewLogger mobileViewLogger = this.f$3;
        MobileIconBinderKairos.ModernStatusBarViewBindingKairosImpl modernStatusBarViewBindingKairosImpl = this.f$4;
        BuildScope buildScope = (BuildScope) obj;
        MobileIconBinderKairos mobileIconBinderKairos = MobileIconBinderKairos.INSTANCE;
        LocationBasedMobileViewModelKairos locationBasedMobileViewModelKairos = (LocationBasedMobileViewModelKairos) buildScope.applySpec(function1);
        mobileIconBinderKairos.getClass();
        State stateIsVisible = locationBasedMobileViewModelKairos.isVisible();
        NameTag nameTag = TaggingKt.nameTag("MobileIconBinderKairos.bindingShouldIconBeVisible");
        MobileIconBinderKairos$$ExternalSyntheticLambda0 mobileIconBinderKairos$$ExternalSyntheticLambda0 = new MobileIconBinderKairos$$ExternalSyntheticLambda0(0);
        mobileIconBinderKairos$$ExternalSyntheticLambda0.f$0 = modernStatusBarViewBindingKairosImpl;
        VarHandle.storeStoreFence();
        buildScope.observe(stateIsVisible, EmptyCoroutineContext.INSTANCE, nameTag, mobileIconBinderKairos$$ExternalSyntheticLambda0);
        ViewGroup viewGroup2 = (ViewGroup) viewGroup.requireViewById(R.id.mobile_group);
        View viewRequireViewById = viewGroup.requireViewById(R.id.inout_container);
        ImageView imageView = (ImageView) viewGroup.requireViewById(R.id.mobile_in);
        ImageView imageView2 = (ImageView) viewGroup.requireViewById(R.id.mobile_out);
        ImageView imageView3 = (ImageView) viewGroup.requireViewById(R.id.mobile_type);
        FrameLayout frameLayout = (FrameLayout) viewGroup.requireViewById(R.id.mobile_type_container);
        ImageView imageView4 = (ImageView) viewGroup.requireViewById(R.id.mobile_signal);
        ImageView imageView5 = (ImageView) viewGroup.requireViewById(R.id.mobile_roaming);
        Space space = (Space) viewGroup.requireViewById(R.id.mobile_roaming_space);
        StatusBarIconView statusBarIconView = (StatusBarIconView) viewGroup.requireViewById(R.id.status_bar_dot);
        boolean zBooleanValue = ((Boolean) buildScope.sample(locationBasedMobileViewModelKairos.isVisible())).booleanValue();
        NameTag nameTag2 = TaggingKt.nameTag("MobileIconBinderKairos.viewIsVisibleInitEffect");
        MobileIconBinderKairos$$ExternalSyntheticLambda1 mobileIconBinderKairos$$ExternalSyntheticLambda1 = new MobileIconBinderKairos$$ExternalSyntheticLambda1();
        mobileIconBinderKairos$$ExternalSyntheticLambda1.f$0 = viewGroup;
        mobileIconBinderKairos$$ExternalSyntheticLambda1.f$1 = zBooleanValue;
        mobileIconBinderKairos$$ExternalSyntheticLambda1.f$2 = imageView4;
        VarHandle.storeStoreFence();
        BuildScopeKt.effect$default(buildScope, nameTag2, mobileIconBinderKairos$$ExternalSyntheticLambda1, 1);
        NameTag nameTag3 = TaggingKt.nameTag(new MobileIconBinderKairos$$ExternalSyntheticLambda2(0));
        MobileIconBinderKairos$$ExternalSyntheticLambda3 mobileIconBinderKairos$$ExternalSyntheticLambda3 = new MobileIconBinderKairos$$ExternalSyntheticLambda3();
        mobileIconBinderKairos$$ExternalSyntheticLambda3.f$0 = locationBasedMobileViewModelKairos;
        mobileIconBinderKairos$$ExternalSyntheticLambda3.f$1 = viewGroup;
        VarHandle.storeStoreFence();
        RepeatWhenAttachedKairosKt.repeatWhenAttachedToWindow(buildScope, viewGroup, nameTag3, mobileIconBinderKairos$$ExternalSyntheticLambda3);
        NameTag nameTag4 = TaggingKt.nameTag(new MobileIconBinderKairos$$ExternalSyntheticLambda2(12));
        MobileIconBinderKairos$$ExternalSyntheticLambda5 mobileIconBinderKairos$$ExternalSyntheticLambda5 = new MobileIconBinderKairos$$ExternalSyntheticLambda5();
        mobileIconBinderKairos$$ExternalSyntheticLambda5.f$0 = mobileViewLogger;
        mobileIconBinderKairos$$ExternalSyntheticLambda5.f$1 = viewGroup;
        mobileIconBinderKairos$$ExternalSyntheticLambda5.f$2 = locationBasedMobileViewModelKairos;
        mobileIconBinderKairos$$ExternalSyntheticLambda5.f$3 = modernStatusBarViewBindingKairosImpl;
        mobileIconBinderKairos$$ExternalSyntheticLambda5.f$4 = viewGroup2;
        mobileIconBinderKairos$$ExternalSyntheticLambda5.f$5 = statusBarIconView;
        mobileIconBinderKairos$$ExternalSyntheticLambda5.f$6 = imageView4;
        mobileIconBinderKairos$$ExternalSyntheticLambda5.f$7 = signalDrawable;
        mobileIconBinderKairos$$ExternalSyntheticLambda5.f$8 = frameLayout;
        mobileIconBinderKairos$$ExternalSyntheticLambda5.f$9 = imageView3;
        mobileIconBinderKairos$$ExternalSyntheticLambda5.f$10 = imageView5;
        mobileIconBinderKairos$$ExternalSyntheticLambda5.f$11 = imageView;
        mobileIconBinderKairos$$ExternalSyntheticLambda5.f$12 = imageView2;
        mobileIconBinderKairos$$ExternalSyntheticLambda5.f$13 = space;
        mobileIconBinderKairos$$ExternalSyntheticLambda5.f$14 = viewRequireViewById;
        VarHandle.storeStoreFence();
        RepeatWhenAttachedKairosKt.repeatWhenWindowIsVisible(buildScope, viewGroup, nameTag4, mobileIconBinderKairos$$ExternalSyntheticLambda5);
        return Unit.INSTANCE;
    }
}
