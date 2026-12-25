package com.android.systemui.statusbar.pipeline.mobile.ui;

import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.KairosActivatable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.BuildScopeKt;
import com.android.systemui.kairos.CombineKt;
import com.android.systemui.kairos.KairosCoroutineScope;
import com.android.systemui.kairos.State;
import com.android.systemui.kairos.util.NameTag;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.shade.carrier.ShadeCarrierGroupController;
import com.android.systemui.statusbar.phone.ui.StatusBarIconController;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconsViewModelKairos;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Set;
import javax.inject.Provider;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineDispatcher;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MobileUiAdapterKairos implements KairosActivatable, Dumpable {
    private final StatusBarIconController iconController;
    public boolean isCollecting;
    private List<Integer> lastValue;
    private final MobileViewLogger logger;
    private final CoroutineDispatcher mainDispatcher;
    private final MobileIconsViewModelKairos mobileIconsViewModel;
    private ShadeCarrierGroupController shadeCarrierGroupController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Module {
        public static final Module INSTANCE = new Module();

        public final Set<KairosActivatable> kairosActivatable(Provider provider) {
            return SetsKt__SetsKt.emptySet();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.MobileUiAdapterKairos$activate$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return MobileUiAdapterKairos.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((KairosCoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MobileUiAdapterKairos mobileUiAdapterKairos = MobileUiAdapterKairos.this;
                mobileUiAdapterKairos.isCollecting = true;
                MobileUiAdapterKairos$activate$1$$ExternalSyntheticLambda0 mobileUiAdapterKairos$activate$1$$ExternalSyntheticLambda0 = new MobileUiAdapterKairos$activate$1$$ExternalSyntheticLambda0();
                mobileUiAdapterKairos$activate$1$$ExternalSyntheticLambda0.f$0 = mobileUiAdapterKairos;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (BuildScopeKt.awaitClose(mobileUiAdapterKairos$activate$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            Regex$$ExternalSyntheticBUOutline0.m$1();
            return null;
        }
    }

    /* renamed from: $r8$lambda$2xeWKvG4-jLdzpcbpvlIpeGg1tQ, reason: not valid java name */
    public static Unit m6821$r8$lambda$2xeWKvG4jLdzpcbpvlIpeGg1tQ(MobileUiAdapterKairos mobileUiAdapterKairos, Pair pair) {
        List<Integer> list = (List) pair.component1();
        boolean zBooleanValue = ((Boolean) pair.component2()).booleanValue();
        mobileUiAdapterKairos.logger.logUiAdapterSubIdsSentToIconController(list, zBooleanValue);
        mobileUiAdapterKairos.lastValue = list;
        StatusBarIconController statusBarIconController = mobileUiAdapterKairos.iconController;
        if (zBooleanValue) {
            statusBarIconController.setNewMobileIconSubIds(CollectionsKt__CollectionsKt.emptyList());
        } else {
            statusBarIconController.setNewMobileIconSubIds(list);
        }
        ShadeCarrierGroupController shadeCarrierGroupController = mobileUiAdapterKairos.shadeCarrierGroupController;
        if (shadeCarrierGroupController != null) {
            shadeCarrierGroupController.updateModernMobileIcons(list);
        }
        return Unit.INSTANCE;
    }

    public MobileUiAdapterKairos(StatusBarIconController statusBarIconController, MobileIconsViewModelKairos mobileIconsViewModelKairos, MobileViewLogger mobileViewLogger, DumpManager dumpManager, CoroutineDispatcher coroutineDispatcher) {
        this.iconController = statusBarIconController;
        this.mobileIconsViewModel = mobileIconsViewModelKairos;
        this.logger = mobileViewLogger;
        this.mainDispatcher = coroutineDispatcher;
        dumpManager.registerNormalDumpable(this);
    }

    @Override // com.android.systemui.KairosActivatable
    public void activate(BuildScope buildScope) {
        BuildScopeKt.launchEffect(buildScope, EmptyCoroutineContext.INSTANCE, TaggingKt.nameTag("MobileUiAdapterKairos.isCollecting"), new AnonymousClass1(null));
        State stateCombine = CombineKt.combine(this.mobileIconsViewModel.getSubscriptionIds(), this.mobileIconsViewModel.isStackable(), new MobileUiAdapterKairos$$ExternalSyntheticLambda0());
        CoroutineContext coroutineContext = this.mainDispatcher;
        NameTag nameTag = TaggingKt.nameTag("MobileUiAdapterKairos.notifyIconController");
        MobileUiAdapterKairos$$ExternalSyntheticLambda1 mobileUiAdapterKairos$$ExternalSyntheticLambda1 = new MobileUiAdapterKairos$$ExternalSyntheticLambda1();
        mobileUiAdapterKairos$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        buildScope.observe(stateCombine, coroutineContext, nameTag, mobileUiAdapterKairos$$ExternalSyntheticLambda1);
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "isCollecting=", this.isCollecting);
        printWriter.println("Last values sent to icon controller: " + this.lastValue);
    }

    public final MobileIconsViewModelKairos getMobileIconsViewModel() {
        return this.mobileIconsViewModel;
    }

    public final void setShadeCarrierGroupController(ShadeCarrierGroupController shadeCarrierGroupController) {
        this.shadeCarrierGroupController = shadeCarrierGroupController;
    }
}
