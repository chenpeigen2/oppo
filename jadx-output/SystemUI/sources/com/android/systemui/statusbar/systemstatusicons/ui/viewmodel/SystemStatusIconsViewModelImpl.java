package com.android.systemui.statusbar.systemstatusicons.ui.viewmodel;

import android.content.Context;
import com.android.systemui.flags.RefactorFlagUtils;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.statusbar.systemstatusicons.airplane.ui.viewmodel.AirplaneModeIconViewModel;
import com.android.systemui.statusbar.systemstatusicons.alarm.ui.viewmodel.NextAlarmIconViewModel;
import com.android.systemui.statusbar.systemstatusicons.bluetooth.ui.viewmodel.BluetoothIconViewModel;
import com.android.systemui.statusbar.systemstatusicons.connecteddisplay.ui.viewmodel.ConnectedDisplayIconViewModel;
import com.android.systemui.statusbar.systemstatusicons.datasaver.ui.viewmodel.DataSaverIconViewModel;
import com.android.systemui.statusbar.systemstatusicons.devicesatellite.ui.viewmodel.DeviceBasedSatelliteIconViewModel;
import com.android.systemui.statusbar.systemstatusicons.domain.interactor.ExternalSystemStatusIconInteractor;
import com.android.systemui.statusbar.systemstatusicons.domain.interactor.OrderedIconSlotNamesInteractor;
import com.android.systemui.statusbar.systemstatusicons.domain.interactor.SystemStatusIconBlocklistInteractor;
import com.android.systemui.statusbar.systemstatusicons.ethernet.ui.viewmodel.EthernetIconViewModel;
import com.android.systemui.statusbar.systemstatusicons.heaset.ui.viewmodel.HeadsetIconViewModel;
import com.android.systemui.statusbar.systemstatusicons.hotspot.ui.viewmodel.HotspotIconViewModel;
import com.android.systemui.statusbar.systemstatusicons.mobile.ui.viewmodel.MobileSystemStatusIconsViewModel;
import com.android.systemui.statusbar.systemstatusicons.profile.ui.viewmodel.ManagedProfileIconViewModel;
import com.android.systemui.statusbar.systemstatusicons.ringer.ui.viewmodel.MuteIconViewModel;
import com.android.systemui.statusbar.systemstatusicons.ringer.ui.viewmodel.VibrateIconViewModel;
import com.android.systemui.statusbar.systemstatusicons.tty.ui.viewmodel.TtyIconViewModel;
import com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconsViewModel;
import com.android.systemui.statusbar.systemstatusicons.vpn.ui.viewmodel.VpnIconViewModel;
import com.android.systemui.statusbar.systemstatusicons.wifi.ui.viewmodel.WifiIconViewModel;
import com.android.systemui.statusbar.systemstatusicons.zenmode.ui.viewmodel.ZenModeIconViewModel;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class SystemStatusIconsViewModelImpl extends HydratedActivatable implements SystemStatusIconsViewModel {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    private final Lazy airplaneModeIcon$delegate;
    private final Lazy bluetoothIcon$delegate;
    private final Lazy connectedDisplayIcon$delegate;
    private final Lazy dataSaverIcon$delegate;
    private final Lazy deviceSatelliteIcon$delegate;
    private final Lazy ethernetIcon$delegate;
    private final Flow externalIconViewModels;
    private final Lazy headsetIcon$delegate;
    private final Lazy hotspotIcon$delegate;
    private final ReadOnlyProperty iconViewModels$delegate;
    private final Flow internalIconViewModels;
    private final Lazy managedProfileIcon$delegate;
    private final Lazy mobileIcons$delegate;
    private final Lazy muteIcon$delegate;
    private final Lazy nextAlarmIcon$delegate;
    private final SystemStatusIconBlocklistInteractor systemStatusIconBlocklistInteractor;
    private final Lazy ttyIcon$delegate;
    private final Lazy unOrderedIconViewModels$delegate;
    private final Lazy vibrateIcon$delegate;
    private final Lazy viewModelMap$delegate;
    private final Lazy vpnIcon$delegate;
    private final Lazy wifiIcon$delegate;
    private final Lazy zenModeIcon$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface Factory extends SystemStatusIconsViewModel.Factory {
        @Override // com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconsViewModel.Factory
        /* synthetic */ SystemStatusIconsViewModel create(Context context, SystemStatusIconBlocklistInteractor systemStatusIconBlocklistInteractor);

        @Override // com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconsViewModel.Factory
        SystemStatusIconsViewModelImpl create(Context context, SystemStatusIconBlocklistInteractor systemStatusIconBlocklistInteractor);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconsViewModelImpl$onActivated$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconsViewModelImpl$onActivated$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ SystemStatusIconsViewModelImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(SystemStatusIconsViewModelImpl systemStatusIconsViewModelImpl, Continuation continuation) {
                super(2, continuation);
                this.this$0 = systemStatusIconsViewModelImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    AirplaneModeIconViewModel airplaneModeIcon = this.this$0.getAirplaneModeIcon();
                    this.label = 1;
                    if (airplaneModeIcon.activate(this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconsViewModelImpl$onActivated$2$10, reason: invalid class name */
        final class AnonymousClass10 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ SystemStatusIconsViewModelImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass10(SystemStatusIconsViewModelImpl systemStatusIconsViewModelImpl, Continuation continuation) {
                super(2, continuation);
                this.this$0 = systemStatusIconsViewModelImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass10(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass10) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    MobileSystemStatusIconsViewModel mobileIcons = this.this$0.getMobileIcons();
                    this.label = 1;
                    if (mobileIcons.activate(this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconsViewModelImpl$onActivated$2$11, reason: invalid class name */
        final class AnonymousClass11 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ SystemStatusIconsViewModelImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass11(SystemStatusIconsViewModelImpl systemStatusIconsViewModelImpl, Continuation continuation) {
                super(2, continuation);
                this.this$0 = systemStatusIconsViewModelImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass11(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass11) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    MuteIconViewModel muteIcon = this.this$0.getMuteIcon();
                    this.label = 1;
                    if (muteIcon.activate(this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconsViewModelImpl$onActivated$2$12, reason: invalid class name */
        final class AnonymousClass12 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ SystemStatusIconsViewModelImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass12(SystemStatusIconsViewModelImpl systemStatusIconsViewModelImpl, Continuation continuation) {
                super(2, continuation);
                this.this$0 = systemStatusIconsViewModelImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass12(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass12) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    NextAlarmIconViewModel nextAlarmIcon = this.this$0.getNextAlarmIcon();
                    this.label = 1;
                    if (nextAlarmIcon.activate(this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconsViewModelImpl$onActivated$2$13, reason: invalid class name */
        final class AnonymousClass13 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ SystemStatusIconsViewModelImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass13(SystemStatusIconsViewModelImpl systemStatusIconsViewModelImpl, Continuation continuation) {
                super(2, continuation);
                this.this$0 = systemStatusIconsViewModelImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass13(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass13) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    TtyIconViewModel ttyIcon = this.this$0.getTtyIcon();
                    this.label = 1;
                    if (ttyIcon.activate(this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconsViewModelImpl$onActivated$2$14, reason: invalid class name */
        final class AnonymousClass14 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ SystemStatusIconsViewModelImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass14(SystemStatusIconsViewModelImpl systemStatusIconsViewModelImpl, Continuation continuation) {
                super(2, continuation);
                this.this$0 = systemStatusIconsViewModelImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass14(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass14) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    VibrateIconViewModel vibrateIcon = this.this$0.getVibrateIcon();
                    this.label = 1;
                    if (vibrateIcon.activate(this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconsViewModelImpl$onActivated$2$15, reason: invalid class name */
        final class AnonymousClass15 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ SystemStatusIconsViewModelImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass15(SystemStatusIconsViewModelImpl systemStatusIconsViewModelImpl, Continuation continuation) {
                super(2, continuation);
                this.this$0 = systemStatusIconsViewModelImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass15(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass15) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    VpnIconViewModel vpnIcon = this.this$0.getVpnIcon();
                    this.label = 1;
                    if (vpnIcon.activate(this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconsViewModelImpl$onActivated$2$16, reason: invalid class name */
        final class AnonymousClass16 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ SystemStatusIconsViewModelImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass16(SystemStatusIconsViewModelImpl systemStatusIconsViewModelImpl, Continuation continuation) {
                super(2, continuation);
                this.this$0 = systemStatusIconsViewModelImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass16(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass16) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    WifiIconViewModel wifiIcon = this.this$0.getWifiIcon();
                    this.label = 1;
                    if (wifiIcon.activate(this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconsViewModelImpl$onActivated$2$17, reason: invalid class name */
        final class AnonymousClass17 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ SystemStatusIconsViewModelImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass17(SystemStatusIconsViewModelImpl systemStatusIconsViewModelImpl, Continuation continuation) {
                super(2, continuation);
                this.this$0 = systemStatusIconsViewModelImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass17(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass17) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ZenModeIconViewModel zenModeIcon = this.this$0.getZenModeIcon();
                    this.label = 1;
                    if (zenModeIcon.activate(this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconsViewModelImpl$onActivated$2$2, reason: invalid class name and collision with other inner class name */
        final class C05772 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ SystemStatusIconsViewModelImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C05772(SystemStatusIconsViewModelImpl systemStatusIconsViewModelImpl, Continuation continuation) {
                super(2, continuation);
                this.this$0 = systemStatusIconsViewModelImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C05772(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C05772) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    BluetoothIconViewModel bluetoothIcon = this.this$0.getBluetoothIcon();
                    this.label = 1;
                    if (bluetoothIcon.activate(this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconsViewModelImpl$onActivated$2$3, reason: invalid class name */
        final class AnonymousClass3 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ SystemStatusIconsViewModelImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(SystemStatusIconsViewModelImpl systemStatusIconsViewModelImpl, Continuation continuation) {
                super(2, continuation);
                this.this$0 = systemStatusIconsViewModelImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass3(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ConnectedDisplayIconViewModel connectedDisplayIcon = this.this$0.getConnectedDisplayIcon();
                    this.label = 1;
                    if (connectedDisplayIcon.activate(this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconsViewModelImpl$onActivated$2$4, reason: invalid class name */
        final class AnonymousClass4 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ SystemStatusIconsViewModelImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(SystemStatusIconsViewModelImpl systemStatusIconsViewModelImpl, Continuation continuation) {
                super(2, continuation);
                this.this$0 = systemStatusIconsViewModelImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass4(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    DataSaverIconViewModel dataSaverIcon = this.this$0.getDataSaverIcon();
                    this.label = 1;
                    if (dataSaverIcon.activate(this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconsViewModelImpl$onActivated$2$5, reason: invalid class name */
        final class AnonymousClass5 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ SystemStatusIconsViewModelImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass5(SystemStatusIconsViewModelImpl systemStatusIconsViewModelImpl, Continuation continuation) {
                super(2, continuation);
                this.this$0 = systemStatusIconsViewModelImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass5(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass5) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    DeviceBasedSatelliteIconViewModel deviceSatelliteIcon = this.this$0.getDeviceSatelliteIcon();
                    this.label = 1;
                    if (deviceSatelliteIcon.activate(this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconsViewModelImpl$onActivated$2$6, reason: invalid class name */
        final class AnonymousClass6 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ SystemStatusIconsViewModelImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass6(SystemStatusIconsViewModelImpl systemStatusIconsViewModelImpl, Continuation continuation) {
                super(2, continuation);
                this.this$0 = systemStatusIconsViewModelImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass6(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass6) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    EthernetIconViewModel ethernetIcon = this.this$0.getEthernetIcon();
                    this.label = 1;
                    if (ethernetIcon.activate(this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconsViewModelImpl$onActivated$2$7, reason: invalid class name */
        final class AnonymousClass7 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ SystemStatusIconsViewModelImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass7(SystemStatusIconsViewModelImpl systemStatusIconsViewModelImpl, Continuation continuation) {
                super(2, continuation);
                this.this$0 = systemStatusIconsViewModelImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass7(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass7) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    HeadsetIconViewModel headsetIcon = this.this$0.getHeadsetIcon();
                    this.label = 1;
                    if (headsetIcon.activate(this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconsViewModelImpl$onActivated$2$8, reason: invalid class name */
        final class AnonymousClass8 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ SystemStatusIconsViewModelImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass8(SystemStatusIconsViewModelImpl systemStatusIconsViewModelImpl, Continuation continuation) {
                super(2, continuation);
                this.this$0 = systemStatusIconsViewModelImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass8(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass8) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    HotspotIconViewModel hotspotIcon = this.this$0.getHotspotIcon();
                    this.label = 1;
                    if (hotspotIcon.activate(this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconsViewModelImpl$onActivated$2$9, reason: invalid class name */
        final class AnonymousClass9 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ SystemStatusIconsViewModelImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass9(SystemStatusIconsViewModelImpl systemStatusIconsViewModelImpl, Continuation continuation) {
                super(2, continuation);
                this.this$0 = systemStatusIconsViewModelImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass9(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass9) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ManagedProfileIconViewModel managedProfileIcon = this.this$0.getManagedProfileIcon();
                    this.label = 1;
                    if (managedProfileIcon.activate(this) == coroutine_suspended) {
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

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = SystemStatusIconsViewModelImpl.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(SystemStatusIconsViewModelImpl.this, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new C05772(SystemStatusIconsViewModelImpl.this, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass3(SystemStatusIconsViewModelImpl.this, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass4(SystemStatusIconsViewModelImpl.this, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass5(SystemStatusIconsViewModelImpl.this, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass6(SystemStatusIconsViewModelImpl.this, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass7(SystemStatusIconsViewModelImpl.this, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass8(SystemStatusIconsViewModelImpl.this, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass9(SystemStatusIconsViewModelImpl.this, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass10(SystemStatusIconsViewModelImpl.this, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass11(SystemStatusIconsViewModelImpl.this, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass12(SystemStatusIconsViewModelImpl.this, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass13(SystemStatusIconsViewModelImpl.this, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass14(SystemStatusIconsViewModelImpl.this, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass15(SystemStatusIconsViewModelImpl.this, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass16(SystemStatusIconsViewModelImpl.this, null), 3);
            return BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass17(SystemStatusIconsViewModelImpl.this, null), 3);
        }
    }

    public static Map $r8$lambda$NGuBjQWPeMl4VGb3LQfr7mrcQMY(SystemStatusIconsViewModelImpl systemStatusIconsViewModelImpl) {
        List<SystemStatusIconViewModel> unOrderedIconViewModels = systemStatusIconsViewModelImpl.getUnOrderedIconViewModels();
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(unOrderedIconViewModels, 10));
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
        for (Object obj : unOrderedIconViewModels) {
            linkedHashMap.put(((SystemStatusIconViewModel) obj).getSlotName(), obj);
        }
        return linkedHashMap;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SystemStatusIconsViewModelImpl.class, "iconViewModels", "getIconViewModels()Ljava/util/List;", 0);
        Reflection.factory.getClass();
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public SystemStatusIconsViewModelImpl(Context context, SystemStatusIconBlocklistInteractor systemStatusIconBlocklistInteractor, OrderedIconSlotNamesInteractor orderedIconSlotNamesInteractor, ExternalSystemStatusIconInteractor externalSystemStatusIconInteractor, AirplaneModeIconViewModel.Factory factory, BluetoothIconViewModel.Factory factory2, ConnectedDisplayIconViewModel.Factory factory3, DataSaverIconViewModel.Factory factory4, DeviceBasedSatelliteIconViewModel.Factory factory5, EthernetIconViewModel.Factory factory6, HeadsetIconViewModel.Factory factory7, HotspotIconViewModel.Factory factory8, ManagedProfileIconViewModel.Factory factory9, MobileSystemStatusIconsViewModel.Factory factory10, MuteIconViewModel.Factory factory11, NextAlarmIconViewModel.Factory factory12, TtyIconViewModel.Factory factory13, VibrateIconViewModel.Factory factory14, VpnIconViewModel.Factory factory15, WifiIconViewModel.Factory factory16, ZenModeIconViewModel.Factory factory17) {
        int i = 3;
        super(i, null, false);
        this.systemStatusIconBlocklistInteractor = systemStatusIconBlocklistInteractor;
        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects com.android.systemui.status_bar_system_status_icons_in_compose to be enabled.");
        SystemStatusIconsViewModelImpl$$ExternalSyntheticLambda0 systemStatusIconsViewModelImpl$$ExternalSyntheticLambda0 = new SystemStatusIconsViewModelImpl$$ExternalSyntheticLambda0(0 == true ? 1 : 0);
        systemStatusIconsViewModelImpl$$ExternalSyntheticLambda0.f$0 = factory;
        systemStatusIconsViewModelImpl$$ExternalSyntheticLambda0.f$1 = context;
        VarHandle.storeStoreFence();
        this.airplaneModeIcon$delegate = LazyKt__LazyJVMKt.lazy(systemStatusIconsViewModelImpl$$ExternalSyntheticLambda0);
        int i2 = 1;
        SystemStatusIconsViewModelImpl$$ExternalSyntheticLambda0 systemStatusIconsViewModelImpl$$ExternalSyntheticLambda02 = new SystemStatusIconsViewModelImpl$$ExternalSyntheticLambda0(i2);
        systemStatusIconsViewModelImpl$$ExternalSyntheticLambda02.f$0 = factory2;
        systemStatusIconsViewModelImpl$$ExternalSyntheticLambda02.f$1 = context;
        VarHandle.storeStoreFence();
        this.bluetoothIcon$delegate = LazyKt__LazyJVMKt.lazy(systemStatusIconsViewModelImpl$$ExternalSyntheticLambda02);
        SystemStatusIconsViewModelImpl$$ExternalSyntheticLambda0 systemStatusIconsViewModelImpl$$ExternalSyntheticLambda03 = new SystemStatusIconsViewModelImpl$$ExternalSyntheticLambda0(2);
        systemStatusIconsViewModelImpl$$ExternalSyntheticLambda03.f$0 = factory3;
        systemStatusIconsViewModelImpl$$ExternalSyntheticLambda03.f$1 = context;
        VarHandle.storeStoreFence();
        this.connectedDisplayIcon$delegate = LazyKt__LazyJVMKt.lazy(systemStatusIconsViewModelImpl$$ExternalSyntheticLambda03);
        SystemStatusIconsViewModelImpl$$ExternalSyntheticLambda0 systemStatusIconsViewModelImpl$$ExternalSyntheticLambda04 = new SystemStatusIconsViewModelImpl$$ExternalSyntheticLambda0(i);
        systemStatusIconsViewModelImpl$$ExternalSyntheticLambda04.f$0 = factory4;
        systemStatusIconsViewModelImpl$$ExternalSyntheticLambda04.f$1 = context;
        VarHandle.storeStoreFence();
        this.dataSaverIcon$delegate = LazyKt__LazyJVMKt.lazy(systemStatusIconsViewModelImpl$$ExternalSyntheticLambda04);
        SystemStatusIconsViewModelImpl$$ExternalSyntheticLambda0 systemStatusIconsViewModelImpl$$ExternalSyntheticLambda05 = new SystemStatusIconsViewModelImpl$$ExternalSyntheticLambda0(4);
        systemStatusIconsViewModelImpl$$ExternalSyntheticLambda05.f$0 = factory5;
        systemStatusIconsViewModelImpl$$ExternalSyntheticLambda05.f$1 = context;
        VarHandle.storeStoreFence();
        this.deviceSatelliteIcon$delegate = LazyKt__LazyJVMKt.lazy(systemStatusIconsViewModelImpl$$ExternalSyntheticLambda05);
        SystemStatusIconsViewModelImpl$$ExternalSyntheticLambda0 systemStatusIconsViewModelImpl$$ExternalSyntheticLambda06 = new SystemStatusIconsViewModelImpl$$ExternalSyntheticLambda0(5);
        systemStatusIconsViewModelImpl$$ExternalSyntheticLambda06.f$0 = factory6;
        systemStatusIconsViewModelImpl$$ExternalSyntheticLambda06.f$1 = context;
        VarHandle.storeStoreFence();
        this.ethernetIcon$delegate = LazyKt__LazyJVMKt.lazy(systemStatusIconsViewModelImpl$$ExternalSyntheticLambda06);
        SystemStatusIconsViewModelImpl$$ExternalSyntheticLambda0 systemStatusIconsViewModelImpl$$ExternalSyntheticLambda07 = new SystemStatusIconsViewModelImpl$$ExternalSyntheticLambda0(6);
        systemStatusIconsViewModelImpl$$ExternalSyntheticLambda07.f$0 = factory7;
        systemStatusIconsViewModelImpl$$ExternalSyntheticLambda07.f$1 = context;
        VarHandle.storeStoreFence();
        this.headsetIcon$delegate = LazyKt__LazyJVMKt.lazy(systemStatusIconsViewModelImpl$$ExternalSyntheticLambda07);
        SystemStatusIconsViewModelImpl$$ExternalSyntheticLambda0 systemStatusIconsViewModelImpl$$ExternalSyntheticLambda08 = new SystemStatusIconsViewModelImpl$$ExternalSyntheticLambda0(7);
        systemStatusIconsViewModelImpl$$ExternalSyntheticLambda08.f$0 = factory8;
        systemStatusIconsViewModelImpl$$ExternalSyntheticLambda08.f$1 = context;
        VarHandle.storeStoreFence();
        this.hotspotIcon$delegate = LazyKt__LazyJVMKt.lazy(systemStatusIconsViewModelImpl$$ExternalSyntheticLambda08);
        SystemStatusIconsViewModelImpl$$ExternalSyntheticLambda0 systemStatusIconsViewModelImpl$$ExternalSyntheticLambda09 = new SystemStatusIconsViewModelImpl$$ExternalSyntheticLambda0(8);
        systemStatusIconsViewModelImpl$$ExternalSyntheticLambda09.f$0 = factory9;
        systemStatusIconsViewModelImpl$$ExternalSyntheticLambda09.f$1 = context;
        VarHandle.storeStoreFence();
        this.managedProfileIcon$delegate = LazyKt__LazyJVMKt.lazy(systemStatusIconsViewModelImpl$$ExternalSyntheticLambda09);
        SystemStatusIconsViewModelImpl$$ExternalSyntheticLambda0 systemStatusIconsViewModelImpl$$ExternalSyntheticLambda010 = new SystemStatusIconsViewModelImpl$$ExternalSyntheticLambda0(9);
        systemStatusIconsViewModelImpl$$ExternalSyntheticLambda010.f$0 = factory10;
        systemStatusIconsViewModelImpl$$ExternalSyntheticLambda010.f$1 = context;
        VarHandle.storeStoreFence();
        this.mobileIcons$delegate = LazyKt__LazyJVMKt.lazy(systemStatusIconsViewModelImpl$$ExternalSyntheticLambda010);
        SystemStatusIconsViewModelImpl$$ExternalSyntheticLambda0 systemStatusIconsViewModelImpl$$ExternalSyntheticLambda011 = new SystemStatusIconsViewModelImpl$$ExternalSyntheticLambda0(10);
        systemStatusIconsViewModelImpl$$ExternalSyntheticLambda011.f$0 = factory11;
        systemStatusIconsViewModelImpl$$ExternalSyntheticLambda011.f$1 = context;
        VarHandle.storeStoreFence();
        this.muteIcon$delegate = LazyKt__LazyJVMKt.lazy(systemStatusIconsViewModelImpl$$ExternalSyntheticLambda011);
        SystemStatusIconsViewModelImpl$$ExternalSyntheticLambda0 systemStatusIconsViewModelImpl$$ExternalSyntheticLambda012 = new SystemStatusIconsViewModelImpl$$ExternalSyntheticLambda0(11);
        systemStatusIconsViewModelImpl$$ExternalSyntheticLambda012.f$0 = factory12;
        systemStatusIconsViewModelImpl$$ExternalSyntheticLambda012.f$1 = context;
        VarHandle.storeStoreFence();
        this.nextAlarmIcon$delegate = LazyKt__LazyJVMKt.lazy(systemStatusIconsViewModelImpl$$ExternalSyntheticLambda012);
        SystemStatusIconsViewModelImpl$$ExternalSyntheticLambda0 systemStatusIconsViewModelImpl$$ExternalSyntheticLambda013 = new SystemStatusIconsViewModelImpl$$ExternalSyntheticLambda0(12);
        systemStatusIconsViewModelImpl$$ExternalSyntheticLambda013.f$0 = factory13;
        systemStatusIconsViewModelImpl$$ExternalSyntheticLambda013.f$1 = context;
        VarHandle.storeStoreFence();
        this.ttyIcon$delegate = LazyKt__LazyJVMKt.lazy(systemStatusIconsViewModelImpl$$ExternalSyntheticLambda013);
        SystemStatusIconsViewModelImpl$$ExternalSyntheticLambda0 systemStatusIconsViewModelImpl$$ExternalSyntheticLambda014 = new SystemStatusIconsViewModelImpl$$ExternalSyntheticLambda0(13);
        systemStatusIconsViewModelImpl$$ExternalSyntheticLambda014.f$0 = factory14;
        systemStatusIconsViewModelImpl$$ExternalSyntheticLambda014.f$1 = context;
        VarHandle.storeStoreFence();
        this.vibrateIcon$delegate = LazyKt__LazyJVMKt.lazy(systemStatusIconsViewModelImpl$$ExternalSyntheticLambda014);
        SystemStatusIconsViewModelImpl$$ExternalSyntheticLambda0 systemStatusIconsViewModelImpl$$ExternalSyntheticLambda015 = new SystemStatusIconsViewModelImpl$$ExternalSyntheticLambda0(14);
        systemStatusIconsViewModelImpl$$ExternalSyntheticLambda015.f$0 = factory15;
        systemStatusIconsViewModelImpl$$ExternalSyntheticLambda015.f$1 = context;
        VarHandle.storeStoreFence();
        this.vpnIcon$delegate = LazyKt__LazyJVMKt.lazy(systemStatusIconsViewModelImpl$$ExternalSyntheticLambda015);
        SystemStatusIconsViewModelImpl$$ExternalSyntheticLambda0 systemStatusIconsViewModelImpl$$ExternalSyntheticLambda016 = new SystemStatusIconsViewModelImpl$$ExternalSyntheticLambda0(15);
        systemStatusIconsViewModelImpl$$ExternalSyntheticLambda016.f$0 = factory16;
        systemStatusIconsViewModelImpl$$ExternalSyntheticLambda016.f$1 = context;
        VarHandle.storeStoreFence();
        this.wifiIcon$delegate = LazyKt__LazyJVMKt.lazy(systemStatusIconsViewModelImpl$$ExternalSyntheticLambda016);
        SystemStatusIconsViewModelImpl$$ExternalSyntheticLambda0 systemStatusIconsViewModelImpl$$ExternalSyntheticLambda017 = new SystemStatusIconsViewModelImpl$$ExternalSyntheticLambda0(16);
        systemStatusIconsViewModelImpl$$ExternalSyntheticLambda017.f$0 = factory17;
        systemStatusIconsViewModelImpl$$ExternalSyntheticLambda017.f$1 = context;
        VarHandle.storeStoreFence();
        this.zenModeIcon$delegate = LazyKt__LazyJVMKt.lazy(systemStatusIconsViewModelImpl$$ExternalSyntheticLambda017);
        Flow icons = externalSystemStatusIconInteractor.getIcons();
        SystemStatusIconsViewModelImpl$special$$inlined$map$1 systemStatusIconsViewModelImpl$special$$inlined$map$1 = new SystemStatusIconsViewModelImpl$special$$inlined$map$1();
        systemStatusIconsViewModelImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = icons;
        VarHandle.storeStoreFence();
        this.externalIconViewModels = systemStatusIconsViewModelImpl$special$$inlined$map$1;
        SystemStatusIconsViewModelImpl$$ExternalSyntheticLambda8 systemStatusIconsViewModelImpl$$ExternalSyntheticLambda8 = new SystemStatusIconsViewModelImpl$$ExternalSyntheticLambda8(0 == true ? 1 : 0);
        systemStatusIconsViewModelImpl$$ExternalSyntheticLambda8.f$0 = this;
        VarHandle.storeStoreFence();
        this.unOrderedIconViewModels$delegate = LazyKt__LazyJVMKt.lazy(systemStatusIconsViewModelImpl$$ExternalSyntheticLambda8);
        SystemStatusIconsViewModelImpl$$ExternalSyntheticLambda8 systemStatusIconsViewModelImpl$$ExternalSyntheticLambda82 = new SystemStatusIconsViewModelImpl$$ExternalSyntheticLambda8(i2);
        systemStatusIconsViewModelImpl$$ExternalSyntheticLambda82.f$0 = this;
        VarHandle.storeStoreFence();
        this.viewModelMap$delegate = LazyKt__LazyJVMKt.lazy(systemStatusIconsViewModelImpl$$ExternalSyntheticLambda82);
        Flow flowCombine = FlowKt.combine(orderedIconSlotNamesInteractor.getOrderedIconSlotNames(), systemStatusIconBlocklistInteractor.getBlockedIconSlots(), new SystemStatusIconsViewModelImpl$internalIconViewModels$1(this, null));
        this.internalIconViewModels = flowCombine;
        this.iconViewModels$delegate = hydratedStateOf(FlowKt.combine(systemStatusIconsViewModelImpl$special$$inlined$map$1, flowCombine, new SystemStatusIconsViewModelImpl$iconViewModels$2(3, null)), (Flow) CollectionsKt__CollectionsKt.emptyList()).provideDelegate(this, $$delegatedProperties[0]);
    }

    public static final List access$sortViewModelsBySlotNames(SystemStatusIconsViewModelImpl systemStatusIconsViewModelImpl, Set set) {
        systemStatusIconsViewModelImpl.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            SystemStatusIconViewModel systemStatusIconViewModel = systemStatusIconsViewModelImpl.getViewModelMap().get((String) it.next());
            if (systemStatusIconViewModel != null) {
                arrayList.add(systemStatusIconViewModel);
            }
        }
        List<SystemStatusIconViewModel> unOrderedIconViewModels = systemStatusIconsViewModelImpl.getUnOrderedIconViewModels();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : unOrderedIconViewModels) {
            if (!set.contains(((SystemStatusIconViewModel) obj).getSlotName())) {
                arrayList2.add(obj);
            }
        }
        return CollectionsKt___CollectionsKt.plus((Collection) arrayList2, (Iterable) arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AirplaneModeIconViewModel getAirplaneModeIcon() {
        return (AirplaneModeIconViewModel) this.airplaneModeIcon$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BluetoothIconViewModel getBluetoothIcon() {
        return (BluetoothIconViewModel) this.bluetoothIcon$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ConnectedDisplayIconViewModel getConnectedDisplayIcon() {
        return (ConnectedDisplayIconViewModel) this.connectedDisplayIcon$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DataSaverIconViewModel getDataSaverIcon() {
        return (DataSaverIconViewModel) this.dataSaverIcon$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DeviceBasedSatelliteIconViewModel getDeviceSatelliteIcon() {
        return (DeviceBasedSatelliteIconViewModel) this.deviceSatelliteIcon$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final EthernetIconViewModel getEthernetIcon() {
        return (EthernetIconViewModel) this.ethernetIcon$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HeadsetIconViewModel getHeadsetIcon() {
        return (HeadsetIconViewModel) this.headsetIcon$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HotspotIconViewModel getHotspotIcon() {
        return (HotspotIconViewModel) this.hotspotIcon$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ManagedProfileIconViewModel getManagedProfileIcon() {
        return (ManagedProfileIconViewModel) this.managedProfileIcon$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MobileSystemStatusIconsViewModel getMobileIcons() {
        return (MobileSystemStatusIconsViewModel) this.mobileIcons$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MuteIconViewModel getMuteIcon() {
        return (MuteIconViewModel) this.muteIcon$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NextAlarmIconViewModel getNextAlarmIcon() {
        return (NextAlarmIconViewModel) this.nextAlarmIcon$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TtyIconViewModel getTtyIcon() {
        return (TtyIconViewModel) this.ttyIcon$delegate.getValue();
    }

    private final List<SystemStatusIconViewModel> getUnOrderedIconViewModels() {
        return (List) this.unOrderedIconViewModels$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final VibrateIconViewModel getVibrateIcon() {
        return (VibrateIconViewModel) this.vibrateIcon$delegate.getValue();
    }

    private final Map<String, SystemStatusIconViewModel> getViewModelMap() {
        return (Map) this.viewModelMap$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final VpnIconViewModel getVpnIcon() {
        return (VpnIconViewModel) this.vpnIcon$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WifiIconViewModel getWifiIcon() {
        return (WifiIconViewModel) this.wifiIcon$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ZenModeIconViewModel getZenModeIcon() {
        return (ZenModeIconViewModel) this.zenModeIcon$delegate.getValue();
    }

    @Override // com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconsViewModel
    public List<SystemStatusIconViewModel> getIconViewModels() {
        return (List) this.iconViewModels$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final SystemStatusIconBlocklistInteractor getSystemStatusIconBlocklistInteractor() {
        return this.systemStatusIconBlocklistInteractor;
    }

    @Override // com.android.systemui.lifecycle.HydratedActivatable
    public Object onActivated(Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass2(null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }
}
