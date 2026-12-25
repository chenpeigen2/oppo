package com.oplus.systemui.qs.scenario.domain.viewmodel;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.privacy.PrivacyType;
import com.android.systemui.qs.pipeline.data.repository.SuperPowerSaveRepository;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.oplus.systemui.privacy.dialog.PrivacyGroupElement;
import com.oplus.systemui.privacy.dialog.QSPrivacyDialogElement;
import com.oplus.systemui.qs.base.res.BaseQSResPool;
import com.oplus.systemui.qs.base.res.drawable.FluidGlassTileDrawable;
import com.oplus.systemui.qs.base.res.drawable.GradientTileDrawable;
import com.oplus.systemui.qs.base.res.drawable.MixColorTileDrawable;
import com.oplus.systemui.qs.base.scenario.PrivacyScenarioCapsuleViewModel;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplus.systemui.qs.base.util.SeparateQSStatisicUtil;
import com.oplus.systemui.qs.policy.OplusQSSecurityViewInteractor;
import com.oplus.systemui.qs.res.data.repository.QSConfigurationRepository;
import com.oplus.systemui.qs.res.data.repository.QSPersonalityRepository;
import com.oplus.systemui.qs.res.data.repository.QSThemeConfigRepository;
import com.oplus.systemui.qs.res.domain.util.ResourcesUtil;
import com.oplus.systemui.qs.scenario.domain.interactor.PrivacyViewInteractor;
import com.oplus.systemui.qs.scenario.domain.interactor.ScenarioViewInteractor;
import com.oplus.systemui.scenario.host.api.data.model.ScenarioInfo;
import com.oplus.systemui.scenario.host.api.data.repository.ScenarioAssistantRepository;
import com.oplusos.systemui.common.util.GradientStrokeLineAdapter;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.QSBlurConfigProvider;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PrivacyScenarioCapsuleViewModelImpl implements PrivacyScenarioCapsuleViewModel {
    private static final String TAG = "ScenarioCapsuleViewModelImpl";
    private final MutableStateFlow _privacyAppName;
    private final MutableStateFlow _privacyPermGroup;
    private final MutableStateFlow _scenarioName;
    private final MutableStateFlow _scenarioPermGroup;
    private final MutableStateFlow _showSpacer;
    private final StateFlow capsuleState;
    private final QSConfigurationRepository configurationRepository;
    private final Context context;
    public boolean enteredFromPrivacy;
    public boolean exitingToPrivacy;
    private final MutableStateFlow isListening;
    private final StateFlow isTextMarqueeEnable;
    private final Lazy normalDrawable$delegate;
    private final QSPersonalityRepository personalityRepository;
    private String previousCapsuleState;
    private final StateFlow privacyAppName;
    private final StateFlow privacyElementList;
    private final PrivacyViewInteractor privacyInteractor;
    private final StateFlow privacyPermGroup;
    private final StateFlow qsExpansionState;
    private final StateFlow scenarioCapsuleDrawable;
    private final Flow scenarioIconRes;
    private final Flow scenarioLightAction;
    private final ScenarioLightRecord scenarioLightRecord;
    private final StateFlow scenarioName;
    private final StateFlow scenarioPermGroup;
    private final StateFlow scenarioPreviewInfo;
    private final ScenarioAssistantRepository scenarioRepository;
    private final CoroutineScope scope;
    private final OplusQSSecurityViewInteractor securityViewInteractor;
    private final ShadeInteractor shadeInteractor;
    private final StateFlow showCapsule;
    private final StateFlow showPrivacy;
    private final StateFlow showScenario;
    private final StateFlow showSecurity;
    private final StateFlow showSpacer;
    private final SuperPowerSaveRepository superPowerRepository;
    private final Flow textColorRes;
    private final Flow themeChangeFlow;
    private final QSThemeConfigRepository themeConfigRepository;
    private final UserTracker userTracker;
    private final dagger.Lazy viewInteractor;
    public static final Companion Companion = new Companion();
    private static final List<PrivacyType> validPrivacyTypes = CollectionsKt__CollectionsKt.listOf((Object[]) new PrivacyType[]{PrivacyType.TYPE_CAMERA, PrivacyType.TYPE_MICROPHONE, PrivacyType.TYPE_LOCATION});

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class ScenarioLightRecord {
        private ScenarioInfo lastPlayedScenarioInfo;
        public long lastPlayedTimeMs;

        public final boolean isSameScenario(ScenarioInfo scenarioInfo) {
            String scenarioType = scenarioInfo.getScenarioType();
            ScenarioInfo scenarioInfo2 = this.lastPlayedScenarioInfo;
            return Intrinsics.areEqual(scenarioType, scenarioInfo2 != null ? scenarioInfo2.getScenarioType() : null);
        }

        public final void markPlayed(ScenarioInfo scenarioInfo) {
            this.lastPlayedScenarioInfo = scenarioInfo;
            this.lastPlayedTimeMs = System.currentTimeMillis();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.scenario.domain.viewmodel.PrivacyScenarioCapsuleViewModelImpl$getBlurBackground$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function4 {
        /* synthetic */ float F$0;
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        int label;

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            float fFloatValue = ((Number) obj3).floatValue();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(4, (Continuation) obj4);
            anonymousClass1.Z$0 = zBooleanValue;
            anonymousClass1.Z$1 = zBooleanValue2;
            anonymousClass1.F$0 = fFloatValue;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            float f = this.F$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            return new MixColorTileDrawable.TileTypeConfig(QSBlurConfigProvider.getSepInactiveBlurConfig(z2, z, f), null, 0, 0, null, GradientStrokeLineAdapter.getSepScenarioCapsuleBlurLightConfig(z2, z), 30);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.scenario.domain.viewmodel.PrivacyScenarioCapsuleViewModelImpl$getGlobalThemeBackground$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    final class C22311 extends SuspendLambda implements Function2 {
        int label;

        public C22311(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return PrivacyScenarioCapsuleViewModelImpl.this.new C22311(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C22311) create((Unit) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            int color = PrivacyScenarioCapsuleViewModelImpl.this.context.getColor(R.color.status_bar_qs_tile_bg_color_inactive);
            return new GradientTileDrawable.TileTypeConfig(color, color, 0, 0, 0, 60, 0);
        }
    }

    public static GradientTileDrawable.TileTypeConfig $r8$lambda$N6JXZsyrb14d5Bq6pc7eT9ed8g8(PrivacyScenarioCapsuleViewModelImpl privacyScenarioCapsuleViewModelImpl) {
        return new GradientTileDrawable.TileTypeConfig(ResourcesUtil.getQuickEntranceNormalBgColor(privacyScenarioCapsuleViewModelImpl.context), 0, 0, 0, 0, 62, 0);
    }

    public PrivacyScenarioCapsuleViewModelImpl(CoroutineScope coroutineScope, Context context, dagger.Lazy lazy, PrivacyViewInteractor privacyViewInteractor, ScenarioAssistantRepository scenarioAssistantRepository, ShadeInteractor shadeInteractor, QSThemeConfigRepository qSThemeConfigRepository, QSConfigurationRepository qSConfigurationRepository, OplusQSSecurityViewInteractor oplusQSSecurityViewInteractor, UserTracker userTracker, SuperPowerSaveRepository superPowerSaveRepository, QSPersonalityRepository qSPersonalityRepository) {
        this.scope = coroutineScope;
        this.context = context;
        this.viewInteractor = lazy;
        this.privacyInteractor = privacyViewInteractor;
        this.scenarioRepository = scenarioAssistantRepository;
        this.shadeInteractor = shadeInteractor;
        this.themeConfigRepository = qSThemeConfigRepository;
        this.configurationRepository = qSConfigurationRepository;
        this.securityViewInteractor = oplusQSSecurityViewInteractor;
        this.userTracker = userTracker;
        this.superPowerRepository = superPowerSaveRepository;
        this.personalityRepository = qSPersonalityRepository;
        Flow flowMapLatest = FlowKt.mapLatest(shadeInteractor.getSeparateQsExpansion(), new PrivacyScenarioCapsuleViewModelImpl$qsExpansionState$1(2, null));
        SharingStarted.Companion companion = SharingStarted.Companion;
        StateFlow stateFlowStateIn = FlowKt.stateIn(flowMapLatest, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), 0);
        this.qsExpansionState = stateFlowStateIn;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.TRUE);
        this.isListening = MutableStateFlow;
        Flow flowOnEach = FlowKt.onEach(FlowKt.transformLatest(MutableStateFlow, new PrivacyScenarioCapsuleViewModelImpl$special$$inlined$flatMapLatest$1(this, null)), new PrivacyScenarioCapsuleViewModelImpl$showSecurity$2(this, null));
        SharingStarted sharingStartedWhileSubscribed$default = SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3);
        Boolean bool = Boolean.FALSE;
        this.showSecurity = FlowKt.stateIn(flowOnEach, coroutineScope, sharingStartedWhileSubscribed$default, bool);
        StateFlow stateFlowStateIn2 = FlowKt.stateIn(FlowKt.onEach(FlowKt.transformLatest(MutableStateFlow, new PrivacyScenarioCapsuleViewModelImpl$special$$inlined$flatMapLatest$2(this, null)), new PrivacyScenarioCapsuleViewModelImpl$privacyElementList$2(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), CollectionsKt__CollectionsKt.emptyList());
        this.privacyElementList = stateFlowStateIn2;
        StateFlow stateFlowStateIn3 = FlowKt.stateIn(FlowKt.onEach(FlowKt.transformLatest(MutableStateFlow, new PrivacyScenarioCapsuleViewModelImpl$special$$inlined$flatMapLatest$3(this, null)), new PrivacyScenarioCapsuleViewModelImpl$scenarioPreviewInfo$2(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), null);
        this.scenarioPreviewInfo = stateFlowStateIn3;
        MutableStateFlow MutableStateFlow2 = StateFlowKt.MutableStateFlow(CollectionsKt__CollectionsKt.emptyList());
        this._scenarioPermGroup = MutableStateFlow2;
        this.scenarioPermGroup = FlowKt.asStateFlow(MutableStateFlow2);
        MutableStateFlow MutableStateFlow3 = StateFlowKt.MutableStateFlow(CollectionsKt__CollectionsKt.emptyList());
        this._privacyPermGroup = MutableStateFlow3;
        this.privacyPermGroup = FlowKt.asStateFlow(MutableStateFlow3);
        StateFlow stateFlowStateIn4 = FlowKt.stateIn(FlowKt.mapLatest(stateFlowStateIn2, new PrivacyScenarioCapsuleViewModelImpl$showPrivacy$1(2, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
        this.showPrivacy = stateFlowStateIn4;
        StateFlow stateFlowStateIn5 = FlowKt.stateIn(FlowKt.mapLatest(stateFlowStateIn3, new PrivacyScenarioCapsuleViewModelImpl$showScenario$1(2, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
        this.showScenario = stateFlowStateIn5;
        this.capsuleState = FlowKt.stateIn(FlowKt.combine(stateFlowStateIn4, stateFlowStateIn5, getShowSecurity(), new PrivacyScenarioCapsuleViewModelImpl$capsuleState$1(4, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), null);
        this.showCapsule = FlowKt.stateIn(FlowKt.mapLatest(getCapsuleState(), new PrivacyScenarioCapsuleViewModelImpl$showCapsule$1(2, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
        MutableStateFlow MutableStateFlow4 = StateFlowKt.MutableStateFlow(bool);
        this._showSpacer = MutableStateFlow4;
        this.showSpacer = FlowKt.asStateFlow(MutableStateFlow4);
        MutableStateFlow MutableStateFlow5 = StateFlowKt.MutableStateFlow(null);
        this._privacyAppName = MutableStateFlow5;
        this.privacyAppName = FlowKt.asStateFlow(MutableStateFlow5);
        PrivacyScenarioCapsuleViewModelImpl$special$$inlined$map$1 privacyScenarioCapsuleViewModelImpl$special$$inlined$map$1 = new PrivacyScenarioCapsuleViewModelImpl$special$$inlined$map$1(1);
        privacyScenarioCapsuleViewModelImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = stateFlowStateIn3;
        VarHandle.storeStoreFence();
        this.scenarioIconRes = privacyScenarioCapsuleViewModelImpl$special$$inlined$map$1;
        MutableStateFlow MutableStateFlow6 = StateFlowKt.MutableStateFlow(null);
        this._scenarioName = MutableStateFlow6;
        this.scenarioName = FlowKt.asStateFlow(MutableStateFlow6);
        this.textColorRes = FlowKt.mapLatest(BaseQSResPool.INSTANCE.isGlobalThemeApplied(), new PrivacyScenarioCapsuleViewModelImpl$textColorRes$1(2, null));
        this.isTextMarqueeEnable = FlowKt.asStateFlow(MutableStateFlow);
        SharedFlow themeChangeEvent = qSThemeConfigRepository.getThemeChangeEvent();
        PrivacyScenarioCapsuleViewModelImpl$special$$inlined$map$1 privacyScenarioCapsuleViewModelImpl$special$$inlined$map$12 = new PrivacyScenarioCapsuleViewModelImpl$special$$inlined$map$1(0);
        privacyScenarioCapsuleViewModelImpl$special$$inlined$map$12.$this_unsafeTransform$inlined = themeChangeEvent;
        VarHandle.storeStoreFence();
        this.themeChangeFlow = FlowKt.onStart(privacyScenarioCapsuleViewModelImpl$special$$inlined$map$12, new PrivacyScenarioCapsuleViewModelImpl$themeChangeFlow$2(2, null));
        PrivacyScenarioCapsuleViewModelImpl$$ExternalSyntheticLambda0 privacyScenarioCapsuleViewModelImpl$$ExternalSyntheticLambda0 = new PrivacyScenarioCapsuleViewModelImpl$$ExternalSyntheticLambda0();
        privacyScenarioCapsuleViewModelImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.normalDrawable$delegate = LazyKt__LazyJVMKt.lazy(privacyScenarioCapsuleViewModelImpl$$ExternalSyntheticLambda0);
        this.scenarioCapsuleDrawable = FlowKt.stateIn(FlowKt.mapLatest(FlowKt.distinctUntilChanged(FlowKt.transformLatest(FlowKt.combine(qSThemeConfigRepository.isGlobalThemeApplied(), qSThemeConfigRepository.isLowGaussianLevel(), superPowerSaveRepository.getSuperPowerSaveMode(), qSPersonalityRepository.getSepSupportFluidGlass(), new PrivacyScenarioCapsuleViewModelImpl$scenarioCapsuleDrawable$1(this, null)), new PrivacyScenarioCapsuleViewModelImpl$special$$inlined$flatMapLatest$4(3, null))), new PrivacyScenarioCapsuleViewModelImpl$scenarioCapsuleDrawable$3(2, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), getNormalDrawable().getDefaultTypeBuilder());
        this.scenarioLightAction = FlowKt.combine(getShowCapsule(), getCapsuleState(), stateFlowStateIn3, stateFlowStateIn, new PrivacyScenarioCapsuleViewModelImpl$scenarioLightAction$1(this, null));
        this.scenarioLightRecord = new ScenarioLightRecord();
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String access$buildScenarioLightAction(com.oplus.systemui.qs.scenario.domain.viewmodel.PrivacyScenarioCapsuleViewModelImpl r21, boolean r22, java.lang.String r23, com.oplus.systemui.scenario.host.api.data.model.ScenarioInfo r24, int r25) {
        /*
            Method dump skipped, instructions count: 325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.scenario.domain.viewmodel.PrivacyScenarioCapsuleViewModelImpl.access$buildScenarioLightAction(com.oplus.systemui.qs.scenario.domain.viewmodel.PrivacyScenarioCapsuleViewModelImpl, boolean, java.lang.String, com.oplus.systemui.scenario.host.api.data.model.ScenarioInfo, int):java.lang.String");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Flow getBlurBackground() {
        return FlowKt.combine(this.personalityRepository.getSepSupportStrokeCorner(), this.configurationRepository.isNightMode(), BaseQSResPool.INSTANCE.getMirrorScaleValue(), new AnonymousClass1(4, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Flow getGlobalThemeBackground() {
        return FlowKt.mapLatest(this.themeChangeFlow, new C22311(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Flow getLightOsFluidGlassBackground() {
        return FlowKt.flowOf(new FluidGlassTileDrawable.TileTypeConfig(new GradientTileDrawable.TileTypeConfig(QsColorUtil.LIGHT_OS_QS_TILE_BG_INACTIVE_FLUID_GLASS_COLOR, 0, 0, 0, 0, 62, 0), FluidGlassTileDrawable.Companion.getQS_TILE_STROKE_PARAMS()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final GradientTileDrawable.TileTypeConfig getNormalDrawable() {
        return (GradientTileDrawable.TileTypeConfig) this.normalDrawable$delegate.getValue();
    }

    public static void updatePrivacyAppName$default(PrivacyScenarioCapsuleViewModelImpl privacyScenarioCapsuleViewModelImpl, List list, boolean z, int i) {
        Object next;
        if ((i & 1) != 0) {
            list = (List) privacyScenarioCapsuleViewModelImpl.privacyElementList.getValue();
        }
        if ((i & 2) != 0) {
            z = ((Boolean) privacyScenarioCapsuleViewModelImpl.getShowSecurity().getValue()).booleanValue();
        }
        privacyScenarioCapsuleViewModelImpl.getClass();
        String string = null;
        String string2 = null;
        PrivacyType privacyType = null;
        loop0: for (QSPrivacyDialogElement qSPrivacyDialogElement : list) {
            for (PrivacyGroupElement privacyGroupElement : qSPrivacyDialogElement.getPermGroupNames()) {
                Iterator<T> it = validPrivacyTypes.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((PrivacyType) next).getPermGroupName(), privacyGroupElement.getPermGroupName())) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                PrivacyType privacyType2 = (PrivacyType) next;
                if (privacyType2 != null) {
                    if (privacyType == null || privacyType2.compareTo(privacyType) < 0) {
                        string2 = qSPrivacyDialogElement.getApplicationName().toString();
                        privacyType = privacyType2;
                    }
                    if (privacyType == PrivacyType.TYPE_CAMERA) {
                        break loop0;
                    }
                }
            }
        }
        MutableStateFlow mutableStateFlow = privacyScenarioCapsuleViewModelImpl._privacyAppName;
        if (string2 != null) {
            string = string2;
        } else if (z) {
            string = privacyScenarioCapsuleViewModelImpl.context.getString(R.string.oplus_qs_security_reminder);
        }
        mutableStateFlow.setValue(string);
    }

    public static void updatePrivacyPermGroup$default(PrivacyScenarioCapsuleViewModelImpl privacyScenarioCapsuleViewModelImpl, List list, boolean z, int i) {
        if ((i & 1) != 0) {
            list = (List) privacyScenarioCapsuleViewModelImpl._scenarioPermGroup.getValue();
        }
        if ((i & 2) != 0) {
            z = ((Boolean) privacyScenarioCapsuleViewModelImpl.getShowSecurity().getValue()).booleanValue();
        }
        if (!z) {
            privacyScenarioCapsuleViewModelImpl.getClass();
            if (list.isEmpty()) {
                return;
            }
        }
        privacyScenarioCapsuleViewModelImpl._privacyPermGroup.setValue(list);
    }

    public static void updateShowSpacer$default(PrivacyScenarioCapsuleViewModelImpl privacyScenarioCapsuleViewModelImpl, List list, boolean z, int i) {
        if ((i & 1) != 0) {
            list = (List) privacyScenarioCapsuleViewModelImpl._scenarioPermGroup.getValue();
        }
        if ((i & 2) != 0) {
            z = ((Boolean) privacyScenarioCapsuleViewModelImpl.getShowSecurity().getValue()).booleanValue();
        }
        privacyScenarioCapsuleViewModelImpl._showSpacer.setValue(Boolean.valueOf(z || !list.isEmpty()));
    }

    @Override // com.oplus.systemui.qs.base.scenario.PrivacyScenarioCapsuleViewModel
    public StateFlow getCapsuleState() {
        return this.capsuleState;
    }

    @Override // com.oplus.systemui.qs.base.scenario.PrivacyScenarioCapsuleViewModel
    public StateFlow getPrivacyAppName() {
        return this.privacyAppName;
    }

    @Override // com.oplus.systemui.qs.base.scenario.PrivacyScenarioCapsuleViewModel
    public StateFlow getPrivacyPermGroup() {
        return this.privacyPermGroup;
    }

    @Override // com.oplus.systemui.qs.base.scenario.PrivacyScenarioCapsuleViewModel
    public StateFlow getScenarioCapsuleDrawable() {
        return this.scenarioCapsuleDrawable;
    }

    @Override // com.oplus.systemui.qs.base.scenario.PrivacyScenarioCapsuleViewModel
    public Flow getScenarioIconRes() {
        return this.scenarioIconRes;
    }

    @Override // com.oplus.systemui.qs.base.scenario.PrivacyScenarioCapsuleViewModel
    public Flow getScenarioLightAction() {
        return this.scenarioLightAction;
    }

    @Override // com.oplus.systemui.qs.base.scenario.PrivacyScenarioCapsuleViewModel
    public StateFlow getScenarioName() {
        return this.scenarioName;
    }

    @Override // com.oplus.systemui.qs.base.scenario.PrivacyScenarioCapsuleViewModel
    public StateFlow getScenarioPermGroup() {
        return this.scenarioPermGroup;
    }

    @Override // com.oplus.systemui.qs.base.scenario.PrivacyScenarioCapsuleViewModel
    public StateFlow getShowCapsule() {
        return this.showCapsule;
    }

    @Override // com.oplus.systemui.qs.base.scenario.PrivacyScenarioCapsuleViewModel
    public StateFlow getShowSecurity() {
        return this.showSecurity;
    }

    @Override // com.oplus.systemui.qs.base.scenario.PrivacyScenarioCapsuleViewModel
    public StateFlow getShowSpacer() {
        return this.showSpacer;
    }

    @Override // com.oplus.systemui.qs.base.scenario.PrivacyScenarioCapsuleViewModel
    public Flow getTextColorRes() {
        return this.textColorRes;
    }

    public final boolean isAnimationEnable() {
        return ((Boolean) this.isListening.getValue()).booleanValue() && ((Number) this.qsExpansionState.getValue()).intValue() != 0;
    }

    @Override // com.oplus.systemui.qs.base.scenario.PrivacyScenarioCapsuleViewModel
    public StateFlow isTextMarqueeEnable() {
        return this.isTextMarqueeEnable;
    }

    @Override // com.oplus.systemui.qs.base.scenario.PrivacyScenarioCapsuleViewModel
    public boolean onCapsuleClick(View view) {
        LogUtil.i$default(LogUtil.TAG_QS, TAG, ChildHelper$$ExternalSyntheticOutline0.m(view, "onCapsuleClick: view="), null, 8);
        SeparateQSStatisicUtil.updateScenarioEntryMode(SeparateQSStatisicUtil.SCENARIO_ENTRY_MODE_CLICK);
        ((ScenarioViewInteractor) this.viewInteractor.get()).showDialog(true, view);
        return true;
    }

    @Override // com.oplus.systemui.qs.base.scenario.PrivacyScenarioCapsuleViewModel
    public void setListening(boolean z) {
        LogUtil.i$default(LogUtil.TAG_QS, TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("setListening: listening=", z), null, 8);
        this.isListening.setValue(Boolean.valueOf(z));
    }

    public final boolean shouldHideSpotLight() {
        return !((Boolean) getShowCapsule().getValue()).booleanValue() || (((Number) this.qsExpansionState.getValue()).intValue() == 0);
    }
}
