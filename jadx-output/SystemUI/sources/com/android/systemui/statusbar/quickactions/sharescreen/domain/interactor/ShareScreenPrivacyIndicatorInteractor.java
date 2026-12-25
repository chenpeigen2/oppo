package com.android.systemui.statusbar.quickactions.sharescreen.domain.interactor;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import com.android.systemui.CoreStartable;
import com.android.systemui.R;
import com.android.systemui.common.ui.data.repository.ConfigurationRepository;
import com.android.systemui.mediaprojection.data.repository.MediaProjectionRepository;
import com.android.systemui.screenrecord.data.repository.ScreenRecordRepository;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ShareScreenPrivacyIndicatorInteractor implements CoreStartable {
    private final AccessibilityManager accessibilityManager;
    private final Context context;
    private final StateFlow isChipVisible;
    private final StateFlow isScreenSharing;
    private SharingInfo lastSharingInfo;
    private final MediaProjectionRepository mediaProjectionRepository;
    private final PackageManager packageManager;
    private final Resources resources;
    private final CoroutineScope scope;
    private final ScreenRecordRepository screenRecordRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class SharingInfo {
        private final String label;
        private final SharingType type;

        public SharingInfo(SharingType sharingType, String str) {
            this.type = sharingType;
            this.label = str;
        }

        public final SharingType component1() {
            return this.type;
        }

        public final String component2() {
            return this.label;
        }

        public final SharingInfo copy(SharingType sharingType, String str) {
            return new SharingInfo(sharingType, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SharingInfo)) {
                return false;
            }
            SharingInfo sharingInfo = (SharingInfo) obj;
            return this.type == sharingInfo.type && Intrinsics.areEqual(this.label, sharingInfo.label);
        }

        public final String getLabel() {
            return this.label;
        }

        public final SharingType getType() {
            return this.type;
        }

        public final int hashCode() {
            return this.label.hashCode() + (this.type.hashCode() * 31);
        }

        public String toString() {
            return "SharingInfo(type=" + this.type + ", label=" + this.label + ")";
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class SharingType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SharingType[] $VALUES;
        public static final SharingType APP;
        public static final SharingType DISPLAY;
        public static final SharingType TAB;

        static {
            SharingType sharingType = new SharingType("APP", 0);
            APP = sharingType;
            SharingType sharingType2 = new SharingType("TAB", 1);
            TAB = sharingType2;
            SharingType sharingType3 = new SharingType("DISPLAY", 2);
            DISPLAY = sharingType3;
            SharingType[] sharingTypeArr = {sharingType, sharingType2, sharingType3};
            $VALUES = sharingTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(sharingTypeArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static SharingType valueOf(String str) {
            return (SharingType) Enum.valueOf(SharingType.class, str);
        }

        public static SharingType[] values() {
            return (SharingType[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.quickactions.sharescreen.domain.interactor.ShareScreenPrivacyIndicatorInteractor$isChipVisible$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(2, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Unit unit = Unit.INSTANCE;
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.label = 1;
                if (flowCollector.emit(unit, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.quickactions.sharescreen.domain.interactor.ShareScreenPrivacyIndicatorInteractor$isChipVisible$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function3 {
        /* synthetic */ boolean Z$0;
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj2).booleanValue();
            AnonymousClass2 anonymousClass2 = ShareScreenPrivacyIndicatorInteractor.this.new AnonymousClass2((Continuation) obj3);
            anonymousClass2.Z$0 = zBooleanValue;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(ShareScreenPrivacyIndicatorInteractor.this.resources.getBoolean(R.bool.config_largeScreenPrivacyIndicator) && z);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.quickactions.sharescreen.domain.interactor.ShareScreenPrivacyIndicatorInteractor$start$1, reason: invalid class name and case insensitive filesystem */
    final class C16831 extends SuspendLambda implements Function2 {
        Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.quickactions.sharescreen.domain.interactor.ShareScreenPrivacyIndicatorInteractor$start$1$1, reason: invalid class name and collision with other inner class name */
        public final class C05751 implements FlowCollector {
            public /* synthetic */ Ref$BooleanRef $wasSharing;
            public /* synthetic */ ShareScreenPrivacyIndicatorInteractor this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                Ref$BooleanRef ref$BooleanRef = this.$wasSharing;
                if (ref$BooleanRef.element && !zBooleanValue) {
                    ShareScreenPrivacyIndicatorInteractor.access$announceStoppedSharing(this.this$0);
                }
                ref$BooleanRef.element = zBooleanValue;
                return Unit.INSTANCE;
            }
        }

        public C16831(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ShareScreenPrivacyIndicatorInteractor.this.new C16831(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C16831) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
                StateFlow stateFlow = ShareScreenPrivacyIndicatorInteractor.this.isScreenSharing;
                ShareScreenPrivacyIndicatorInteractor shareScreenPrivacyIndicatorInteractor = ShareScreenPrivacyIndicatorInteractor.this;
                C05751 c05751 = new C05751();
                c05751.$wasSharing = ref$BooleanRef;
                c05751.this$0 = shareScreenPrivacyIndicatorInteractor;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(ref$BooleanRef);
                this.label = 1;
                if (stateFlow.collect(c05751, this) == coroutine_suspended) {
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

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.quickactions.sharescreen.domain.interactor.ShareScreenPrivacyIndicatorInteractor$stopShare$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final class C16841 extends SuspendLambda implements Function2 {
        int label;

        public C16841(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ShareScreenPrivacyIndicatorInteractor.this.new C16841(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C16841) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MediaProjectionRepository mediaProjectionRepository = ShareScreenPrivacyIndicatorInteractor.this.mediaProjectionRepository;
                this.label = 1;
                if (mediaProjectionRepository.stopProjecting(4, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public ShareScreenPrivacyIndicatorInteractor(Resources resources, ConfigurationRepository configurationRepository, CoroutineScope coroutineScope, MediaProjectionRepository mediaProjectionRepository, ScreenRecordRepository screenRecordRepository, PackageManager packageManager, AccessibilityManager accessibilityManager, Context context) {
        this.resources = resources;
        this.scope = coroutineScope;
        this.mediaProjectionRepository = mediaProjectionRepository;
        this.screenRecordRepository = screenRecordRepository;
        this.packageManager = packageManager;
        this.accessibilityManager = accessibilityManager;
        this.context = context;
        Flow flowCombine = FlowKt.combine(mediaProjectionRepository.getMediaProjectionState(), screenRecordRepository.getScreenRecordState(), new ShareScreenPrivacyIndicatorInteractor$isScreenSharing$1(this, null));
        SharingStarted.Companion companion = SharingStarted.Companion;
        SharingStarted sharingStartedWhileSubscribed$default = SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3);
        Boolean bool = Boolean.FALSE;
        StateFlow stateFlowStateIn = FlowKt.stateIn(flowCombine, coroutineScope, sharingStartedWhileSubscribed$default, bool);
        this.isScreenSharing = stateFlowStateIn;
        this.isChipVisible = FlowKt.stateIn(FlowKt.combine(FlowKt.onStart(configurationRepository.getOnAnyConfigurationChange(), new AnonymousClass1(2, null)), stateFlowStateIn, new AnonymousClass2(null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
    }

    public static final void access$announceStoppedSharing(ShareScreenPrivacyIndicatorInteractor shareScreenPrivacyIndicatorInteractor) {
        int i;
        SharingInfo sharingInfo = shareScreenPrivacyIndicatorInteractor.lastSharingInfo;
        if (sharingInfo == null) {
            return;
        }
        if (shareScreenPrivacyIndicatorInteractor.accessibilityManager.isEnabled()) {
            int iOrdinal = sharingInfo.getType().ordinal();
            if (iOrdinal == 0) {
                i = R.string.screen_share_a11y_stopped_sharing_app;
            } else if (iOrdinal == 1) {
                i = R.string.screen_share_a11y_stopped_sharing_tab;
            } else {
                if (iOrdinal != 2) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return;
                }
                i = R.string.screen_share_a11y_stopped_sharing_display;
            }
            AccessibilityManager accessibilityManager = shareScreenPrivacyIndicatorInteractor.accessibilityManager;
            AccessibilityEvent accessibilityEvent = new AccessibilityEvent(64);
            accessibilityEvent.setPackageName(shareScreenPrivacyIndicatorInteractor.context.getPackageName());
            accessibilityEvent.setClassName("android.widget.Toast");
            accessibilityEvent.getText().add(shareScreenPrivacyIndicatorInteractor.resources.getString(i, sharingInfo.getLabel()));
            accessibilityManager.sendAccessibilityEvent(accessibilityEvent);
        }
        shareScreenPrivacyIndicatorInteractor.lastSharingInfo = null;
    }

    public final void assignSharingInfo(SharingType sharingType, String str) {
        this.lastSharingInfo = new SharingInfo(sharingType, str);
    }

    public final StateFlow isChipVisible() {
        return this.isChipVisible;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        BuildersKt.launch$default(this.scope, null, null, new C16831(null), 3);
    }

    public final void stopShare() {
        BuildersKt.launch$default(this.scope, null, null, new C16841(null), 3);
    }
}
