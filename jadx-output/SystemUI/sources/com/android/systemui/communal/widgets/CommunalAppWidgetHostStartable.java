package com.android.systemui.communal.widgets;

import android.content.pm.UserInfo;
import android.os.UserHandle;
import com.android.systemui.CoreStartable;
import com.android.systemui.communal.domain.interactor.CommunalInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSettingsInteractor;
import com.android.systemui.communal.shared.model.CommunalWidgetContentModel;
import com.android.systemui.communal.shared.model.GlanceableHubMultiUserHelper;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.settings.UserTracker;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CommunalAppWidgetHostStartable implements CoreStartable {
    private final Lazy appWidgetHost$delegate;
    private final dagger.Lazy appWidgetHostLazy;
    private final CoroutineScope bgScope;
    private final Lazy communalInteractor$delegate;
    private final dagger.Lazy communalInteractorLazy;
    private final Lazy communalSettingsInteractor$delegate;
    private final dagger.Lazy communalSettingsInteractorLazy;
    private final Lazy communalWidgetHost$delegate;
    private final dagger.Lazy communalWidgetHostLazy;
    private final GlanceableHubMultiUserHelper glanceableHubMultiUserHelper;
    private final Lazy glanceableHubWidgetManager$delegate;
    private final dagger.Lazy glanceableHubWidgetManagerLazy;
    private final Lazy keyguardInteractor$delegate;
    private final dagger.Lazy keyguardInteractorLazy;
    private final CoroutineDispatcher uiDispatcher;
    private final Lazy userTracker$delegate;
    private final dagger.Lazy userTrackerLazy;

    public static UserTracker $r8$lambda$AsYsd7DPfMdh87S72bCfmLZejhA(CommunalAppWidgetHostStartable communalAppWidgetHostStartable) {
        return (UserTracker) communalAppWidgetHostStartable.userTrackerLazy.get();
    }

    /* renamed from: $r8$lambda$AyQ-1ZA19pNIiOfO7s1UvgLTcBw, reason: not valid java name */
    public static CommunalAppWidgetHost m5676$r8$lambda$AyQ1ZA19pNIiOfO7s1UvgLTcBw(CommunalAppWidgetHostStartable communalAppWidgetHostStartable) {
        return (CommunalAppWidgetHost) communalAppWidgetHostStartable.appWidgetHostLazy.get();
    }

    /* renamed from: $r8$lambda$QuzB7xdjtp-6-khMhXfwhzIY9r0, reason: not valid java name */
    public static GlanceableHubWidgetManager m5677$r8$lambda$QuzB7xdjtp6khMhXfwhzIY9r0(CommunalAppWidgetHostStartable communalAppWidgetHostStartable) {
        return (GlanceableHubWidgetManager) communalAppWidgetHostStartable.glanceableHubWidgetManagerLazy.get();
    }

    public static CommunalWidgetHost $r8$lambda$apAAcVBuhYovMKYqYLjZ380HtNE(CommunalAppWidgetHostStartable communalAppWidgetHostStartable) {
        return (CommunalWidgetHost) communalAppWidgetHostStartable.communalWidgetHostLazy.get();
    }

    public static CommunalSettingsInteractor $r8$lambda$lMOkIvEXAMneWy_akq2f2dBGPKY(CommunalAppWidgetHostStartable communalAppWidgetHostStartable) {
        return (CommunalSettingsInteractor) communalAppWidgetHostStartable.communalSettingsInteractorLazy.get();
    }

    public static KeyguardInteractor $r8$lambda$mF9NCjf3TyuB2DJ_Fj3bTlYkIDc(CommunalAppWidgetHostStartable communalAppWidgetHostStartable) {
        return (KeyguardInteractor) communalAppWidgetHostStartable.keyguardInteractorLazy.get();
    }

    public static CommunalInteractor $r8$lambda$xJGVCSsvleVrl5a8PoHc6E3hwcA(CommunalAppWidgetHostStartable communalAppWidgetHostStartable) {
        return (CommunalInteractor) communalAppWidgetHostStartable.communalInteractorLazy.get();
    }

    public CommunalAppWidgetHostStartable(dagger.Lazy lazy, dagger.Lazy lazy2, dagger.Lazy lazy3, dagger.Lazy lazy4, dagger.Lazy lazy5, dagger.Lazy lazy6, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, dagger.Lazy lazy7, GlanceableHubMultiUserHelper glanceableHubMultiUserHelper) {
        this.appWidgetHostLazy = lazy;
        this.communalWidgetHostLazy = lazy2;
        this.communalInteractorLazy = lazy3;
        this.communalSettingsInteractorLazy = lazy4;
        this.keyguardInteractorLazy = lazy5;
        this.userTrackerLazy = lazy6;
        this.bgScope = coroutineScope;
        this.uiDispatcher = coroutineDispatcher;
        this.glanceableHubWidgetManagerLazy = lazy7;
        this.glanceableHubMultiUserHelper = glanceableHubMultiUserHelper;
        CommunalAppWidgetHostStartable$$ExternalSyntheticLambda0 communalAppWidgetHostStartable$$ExternalSyntheticLambda0 = new CommunalAppWidgetHostStartable$$ExternalSyntheticLambda0(0);
        communalAppWidgetHostStartable$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.appWidgetHost$delegate = LazyKt__LazyJVMKt.lazy(communalAppWidgetHostStartable$$ExternalSyntheticLambda0);
        CommunalAppWidgetHostStartable$$ExternalSyntheticLambda0 communalAppWidgetHostStartable$$ExternalSyntheticLambda02 = new CommunalAppWidgetHostStartable$$ExternalSyntheticLambda0(1);
        communalAppWidgetHostStartable$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.communalWidgetHost$delegate = LazyKt__LazyJVMKt.lazy(communalAppWidgetHostStartable$$ExternalSyntheticLambda02);
        CommunalAppWidgetHostStartable$$ExternalSyntheticLambda0 communalAppWidgetHostStartable$$ExternalSyntheticLambda03 = new CommunalAppWidgetHostStartable$$ExternalSyntheticLambda0(2);
        communalAppWidgetHostStartable$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        this.communalInteractor$delegate = LazyKt__LazyJVMKt.lazy(communalAppWidgetHostStartable$$ExternalSyntheticLambda03);
        CommunalAppWidgetHostStartable$$ExternalSyntheticLambda0 communalAppWidgetHostStartable$$ExternalSyntheticLambda04 = new CommunalAppWidgetHostStartable$$ExternalSyntheticLambda0(3);
        communalAppWidgetHostStartable$$ExternalSyntheticLambda04.f$0 = this;
        VarHandle.storeStoreFence();
        this.communalSettingsInteractor$delegate = LazyKt__LazyJVMKt.lazy(communalAppWidgetHostStartable$$ExternalSyntheticLambda04);
        CommunalAppWidgetHostStartable$$ExternalSyntheticLambda0 communalAppWidgetHostStartable$$ExternalSyntheticLambda05 = new CommunalAppWidgetHostStartable$$ExternalSyntheticLambda0(4);
        communalAppWidgetHostStartable$$ExternalSyntheticLambda05.f$0 = this;
        VarHandle.storeStoreFence();
        this.keyguardInteractor$delegate = LazyKt__LazyJVMKt.lazy(communalAppWidgetHostStartable$$ExternalSyntheticLambda05);
        CommunalAppWidgetHostStartable$$ExternalSyntheticLambda0 communalAppWidgetHostStartable$$ExternalSyntheticLambda06 = new CommunalAppWidgetHostStartable$$ExternalSyntheticLambda0(5);
        communalAppWidgetHostStartable$$ExternalSyntheticLambda06.f$0 = this;
        VarHandle.storeStoreFence();
        this.userTracker$delegate = LazyKt__LazyJVMKt.lazy(communalAppWidgetHostStartable$$ExternalSyntheticLambda06);
        CommunalAppWidgetHostStartable$$ExternalSyntheticLambda0 communalAppWidgetHostStartable$$ExternalSyntheticLambda07 = new CommunalAppWidgetHostStartable$$ExternalSyntheticLambda0(6);
        communalAppWidgetHostStartable$$ExternalSyntheticLambda07.f$0 = this;
        VarHandle.storeStoreFence();
        this.glanceableHubWidgetManager$delegate = LazyKt__LazyJVMKt.lazy(communalAppWidgetHostStartable$$ExternalSyntheticLambda07);
    }

    public static final void access$removeNotLockscreenWidgets(CommunalAppWidgetHostStartable communalAppWidgetHostStartable, List list) {
        communalAppWidgetHostStartable.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            CommunalWidgetContentModel communalWidgetContentModel = (CommunalWidgetContentModel) obj;
            if ((communalWidgetContentModel instanceof CommunalWidgetContentModel.Available) && (((CommunalWidgetContentModel.Available) communalWidgetContentModel).getProviderInfo().widgetCategory & 8) != 0) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            communalAppWidgetHostStartable.getCommunalInteractor().deleteWidget(((CommunalWidgetContentModel) obj2).getAppWidgetId());
        }
    }

    public static final Object access$updateAppWidgetHostActive(CommunalAppWidgetHostStartable communalAppWidgetHostStartable, Continuation continuation, boolean z) {
        Object objWithContext = BuildersKt.withContext(communalAppWidgetHostStartable.uiDispatcher, new CommunalAppWidgetHostStartable$updateAppWidgetHostActive$2(communalAppWidgetHostStartable, null, z), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public static final void access$validateWidgetsAndDeleteOrphaned(CommunalAppWidgetHostStartable communalAppWidgetHostStartable, List list) {
        Integer numValueOf;
        List<UserInfo> userProfiles = communalAppWidgetHostStartable.getUserTracker().getUserProfiles();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(userProfiles, 10));
        Iterator<T> it = userProfiles.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((UserInfo) it.next()).id));
        }
        Set set = CollectionsKt___CollectionsKt.toSet(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            CommunalWidgetContentModel communalWidgetContentModel = (CommunalWidgetContentModel) obj;
            if (communalWidgetContentModel instanceof CommunalWidgetContentModel.Available) {
                UserHandle profile = ((CommunalWidgetContentModel.Available) communalWidgetContentModel).getProviderInfo().getProfile();
                numValueOf = profile != null ? Integer.valueOf(profile.getIdentifier()) : null;
            } else {
                if (!(communalWidgetContentModel instanceof CommunalWidgetContentModel.Pending)) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return;
                }
                numValueOf = Integer.valueOf(((CommunalWidgetContentModel.Pending) communalWidgetContentModel).getUser().getIdentifier());
            }
            if (!CollectionsKt___CollectionsKt.contains(set, numValueOf)) {
                arrayList2.add(obj);
            }
        }
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList2.get(i);
            i++;
            communalAppWidgetHostStartable.getCommunalInteractor().deleteWidget(((CommunalWidgetContentModel) obj2).getAppWidgetId());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CommunalAppWidgetHost getAppWidgetHost() {
        return (CommunalAppWidgetHost) this.appWidgetHost$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CommunalInteractor getCommunalInteractor() {
        return (CommunalInteractor) this.communalInteractor$delegate.getValue();
    }

    private final CommunalSettingsInteractor getCommunalSettingsInteractor() {
        return (CommunalSettingsInteractor) this.communalSettingsInteractor$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CommunalWidgetHost getCommunalWidgetHost() {
        return (CommunalWidgetHost) this.communalWidgetHost$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final GlanceableHubWidgetManager getGlanceableHubWidgetManager() {
        return (GlanceableHubWidgetManager) this.glanceableHubWidgetManager$delegate.getValue();
    }

    private final KeyguardInteractor getKeyguardInteractor() {
        return (KeyguardInteractor) this.keyguardInteractor$delegate.getValue();
    }

    private final UserTracker getUserTracker() {
        return (UserTracker) this.userTracker$delegate.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0074  */
    @Override // com.android.systemui.CoreStartable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void start() {
        /*
            r4 = this;
            com.android.systemui.communal.shared.model.GlanceableHubMultiUserHelper r0 = r4.glanceableHubMultiUserHelper
            boolean r0 = r0.getGlanceableHubHsumFlagEnabled()
            if (r0 != 0) goto L13
            com.android.systemui.communal.shared.model.GlanceableHubMultiUserHelper r0 = r4.glanceableHubMultiUserHelper
            com.android.systemui.communal.shared.model.GlanceableHubMultiUserHelperImpl r0 = (com.android.systemui.communal.shared.model.GlanceableHubMultiUserHelperImpl) r0
            boolean r0 = r0.isSystemUser()
            if (r0 != 0) goto L13
            return
        L13:
            com.android.systemui.communal.shared.model.GlanceableHubMultiUserHelper r0 = r4.glanceableHubMultiUserHelper
            boolean r0 = r0.getGlanceableHubHsumFlagEnabled()
            r1 = 2
            r2 = 0
            if (r0 == 0) goto L5f
            com.android.systemui.communal.shared.model.GlanceableHubMultiUserHelper r0 = r4.glanceableHubMultiUserHelper
            com.android.systemui.communal.shared.model.GlanceableHubMultiUserHelperImpl r0 = (com.android.systemui.communal.shared.model.GlanceableHubMultiUserHelperImpl) r0
            boolean r0 = r0.isInHeadlessSystemUser()
            if (r0 == 0) goto L5f
            com.android.systemui.communal.domain.interactor.CommunalSettingsInteractor r0 = r4.getCommunalSettingsInteractor()
            kotlinx.coroutines.flow.StateFlow r0 = r0.isCommunalEnabled()
            com.android.systemui.keyguard.domain.interactor.KeyguardInteractor r3 = r4.getKeyguardInteractor()
            kotlinx.coroutines.flow.Flow r3 = r3.isEncryptedOrLockdown()
            kotlinx.coroutines.flow.Flow r3 = com.android.systemui.util.kotlin.BooleanFlowOperators.not(r3)
            kotlinx.coroutines.flow.Flow[] r0 = new kotlinx.coroutines.flow.Flow[]{r0, r3}
            kotlinx.coroutines.flow.Flow r0 = com.android.systemui.util.kotlin.BooleanFlowOperators.allOf(r0)
            kotlinx.coroutines.flow.Flow r0 = kotlinx.coroutines.flow.FlowKt.distinctUntilChanged(r0)
            com.android.systemui.communal.widgets.CommunalAppWidgetHostStartable$onStartInHeadlessSystemUser$1 r3 = new com.android.systemui.communal.widgets.CommunalAppWidgetHostStartable$onStartInHeadlessSystemUser$1
            r3.<init>(r1, r2)
            kotlinx.coroutines.flow.Flow r0 = kotlinx.coroutines.flow.FlowKt.dropWhile(r0, r3)
            com.android.systemui.communal.widgets.CommunalAppWidgetHostStartable$onStartInHeadlessSystemUser$2 r1 = new com.android.systemui.communal.widgets.CommunalAppWidgetHostStartable$onStartInHeadlessSystemUser$2
            r1.<init>(r4, r2)
            kotlinx.coroutines.flow.Flow r0 = kotlinx.coroutines.flow.FlowKt.onEach(r0, r1)
            kotlinx.coroutines.CoroutineScope r4 = r4.bgScope
            kotlinx.coroutines.flow.FlowKt.launchIn(r0, r4)
            return
        L5f:
            com.android.systemui.communal.shared.model.GlanceableHubMultiUserHelper r0 = r4.glanceableHubMultiUserHelper
            boolean r0 = r0.getGlanceableHubHsumFlagEnabled()
            if (r0 == 0) goto L74
            com.android.systemui.communal.shared.model.GlanceableHubMultiUserHelper r0 = r4.glanceableHubMultiUserHelper
            com.android.systemui.communal.shared.model.GlanceableHubMultiUserHelperImpl r0 = (com.android.systemui.communal.shared.model.GlanceableHubMultiUserHelperImpl) r0
            r0.getClass()
            boolean r0 = android.os.UserManager.isHeadlessSystemUserMode()
            if (r0 != 0) goto Lba
        L74:
            com.android.systemui.communal.domain.interactor.CommunalInteractor r0 = r4.getCommunalInteractor()
            kotlinx.coroutines.flow.Flow r0 = r0.isCommunalVisible()
            com.android.systemui.communal.domain.interactor.CommunalInteractor r3 = r4.getCommunalInteractor()
            kotlinx.coroutines.flow.StateFlow r3 = r3.getEditModeOpen()
            kotlinx.coroutines.flow.Flow[] r0 = new kotlinx.coroutines.flow.Flow[]{r0, r3}
            kotlinx.coroutines.flow.Flow r0 = com.android.systemui.util.kotlin.BooleanFlowOperators.anyOf(r0)
            com.android.systemui.communal.widgets.CommunalAppWidgetHostStartable$onStartInForegroundUser$1 r3 = new com.android.systemui.communal.widgets.CommunalAppWidgetHostStartable$onStartInForegroundUser$1
            r3.<init>(r1, r2)
            kotlinx.coroutines.flow.Flow r0 = kotlinx.coroutines.flow.FlowKt.dropWhile(r0, r3)
            com.android.systemui.communal.widgets.CommunalAppWidgetHostStartable$onStartInForegroundUser$2 r1 = new com.android.systemui.communal.widgets.CommunalAppWidgetHostStartable$onStartInForegroundUser$2
            r1.<init>(r4, r2)
            kotlinx.coroutines.flow.Flow r0 = kotlinx.coroutines.flow.FlowKt.onEach(r0, r1)
            com.android.systemui.communal.domain.interactor.CommunalInteractor r1 = r4.getCommunalInteractor()
            kotlinx.coroutines.flow.Flow r1 = r1.getCommunalWidgets()
            com.android.systemui.communal.widgets.CommunalAppWidgetHostStartable$onStartInForegroundUser$5 r3 = com.android.systemui.communal.widgets.CommunalAppWidgetHostStartable$onStartInForegroundUser$5.INSTANCE
            kotlinx.coroutines.flow.Flow r0 = com.android.systemui.util.kotlin.FlowKt.sample(r0, r1, r3)
            com.android.systemui.communal.widgets.CommunalAppWidgetHostStartable$onStartInForegroundUser$6 r1 = new com.android.systemui.communal.widgets.CommunalAppWidgetHostStartable$onStartInForegroundUser$6
            r1.<init>(r4, r2)
            kotlinx.coroutines.flow.Flow r0 = kotlinx.coroutines.flow.FlowKt.onEach(r0, r1)
            kotlinx.coroutines.CoroutineScope r1 = r4.bgScope
            kotlinx.coroutines.flow.FlowKt.launchIn(r0, r1)
        Lba:
            com.android.systemui.communal.widgets.CommunalAppWidgetHost r0 = r4.getAppWidgetHost()
            kotlinx.coroutines.flow.SharedFlow r0 = r0.getAppWidgetIdToRemove()
            com.android.systemui.communal.widgets.CommunalAppWidgetHostStartable$onStartInForegroundUser$7 r1 = new com.android.systemui.communal.widgets.CommunalAppWidgetHostStartable$onStartInForegroundUser$7
            r1.<init>(r4, r2)
            kotlinx.coroutines.flow.Flow r0 = kotlinx.coroutines.flow.FlowKt.onEach(r0, r1)
            kotlinx.coroutines.CoroutineScope r4 = r4.bgScope
            kotlinx.coroutines.flow.FlowKt.launchIn(r0, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.widgets.CommunalAppWidgetHostStartable.start():void");
    }
}
