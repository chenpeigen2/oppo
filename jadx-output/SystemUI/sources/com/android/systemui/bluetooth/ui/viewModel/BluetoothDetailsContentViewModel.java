package com.android.systemui.bluetooth.ui.viewModel;

import android.content.SharedPreferences;
import android.view.View;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.settingslib.volume.domain.interactor.AudioModeInteractor;
import com.android.systemui.R;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.Expandable;
import com.android.systemui.bluetooth.qsdialog.AudioSharingInteractor;
import com.android.systemui.bluetooth.qsdialog.BluetoothAutoOnInteractor;
import com.android.systemui.bluetooth.qsdialog.BluetoothDetailsContentManager;
import com.android.systemui.bluetooth.qsdialog.BluetoothDeviceMetadataInteractor;
import com.android.systemui.bluetooth.qsdialog.BluetoothStateInteractor;
import com.android.systemui.bluetooth.qsdialog.BluetoothTileDialogDelegate;
import com.android.systemui.bluetooth.qsdialog.BluetoothTileDialogLogger;
import com.android.systemui.bluetooth.qsdialog.DeviceItemActionInteractor;
import com.android.systemui.bluetooth.qsdialog.DeviceItemInteractor;
import com.android.systemui.bluetooth.ui.viewModel.AudioSharingButtonViewModel;
import com.android.systemui.flags.RefactorFlagUtils;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BluetoothDetailsContentViewModel {
    public static final Companion Companion = new Companion();
    private static final String INTERACTION_JANK_TAG = "bluetooth_tile_dialog";
    private final AudioModeInteractor audioModeInteractor;
    private final AudioSharingButtonViewModel.Factory audioSharingButtonViewModelFactory;
    private final AudioSharingInteractor audioSharingInteractor;
    private final CoroutineDispatcher backgroundDispatcher;
    private final BluetoothAutoOnInteractor bluetoothAutoOnInteractor;
    private final BluetoothDetailsContentManager.Factory bluetoothDetailsContentManagerFactory;
    private final BluetoothDeviceMetadataInteractor bluetoothDeviceMetadataInteractor;
    private final BluetoothTileDialogDelegate.Factory bluetoothDialogDelegateFactory;
    private final BluetoothStateInteractor bluetoothStateInteractor;
    public BluetoothDetailsContentManager contentManager;
    private final CoroutineScope coroutineScope;
    private final DeviceItemActionInteractor deviceItemActionInteractor;
    private final DeviceItemInteractor deviceItemInteractor;
    private final DialogTransitionAnimator dialogTransitionAnimator;
    private Job job;
    private final BluetoothTileDialogLogger logger;
    private final CoroutineDispatcher mainDispatcher;
    private final SharedPreferences sharedPreferences;
    private final MutableState title$delegate = SnapshotStateKt.mutableStateOf("", SnapshotStateKt.structuralEqualityPolicy());
    private final MutableState subTitle$delegate = SnapshotStateKt.mutableStateOf("", SnapshotStateKt.structuralEqualityPolicy());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AudioSharingButton {
        public final boolean isActive;
        private final String label;
        public final int visibility;

        public AudioSharingButton(int i, String str, boolean z) {
            this.visibility = i;
            this.label = str;
            this.isActive = z;
        }

        public final String component2() {
            return this.label;
        }

        public final AudioSharingButton copy(int i, String str, boolean z) {
            return new AudioSharingButton(i, str, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AudioSharingButton)) {
                return false;
            }
            AudioSharingButton audioSharingButton = (AudioSharingButton) obj;
            return this.visibility == audioSharingButton.visibility && Intrinsics.areEqual(this.label, audioSharingButton.label) && this.isActive == audioSharingButton.isActive;
        }

        public final String getLabel() {
            return this.label;
        }

        public final int getVisibility() {
            return this.visibility;
        }

        public final int hashCode() {
            int iHashCode = Integer.hashCode(this.visibility) * 31;
            String str = this.label;
            return Boolean.hashCode(this.isActive) + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
        }

        public String toString() {
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", KeyguardLogger$$ExternalSyntheticOutline0.m(this.visibility, "AudioSharingButton(visibility=", ", label=", this.label, ", isActive="), this.isActive);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class BluetoothAutoOn {
        public final int infoResId;
        public final boolean isEnabled;

        public BluetoothAutoOn(boolean z, int i) {
            this.isEnabled = z;
            this.infoResId = i;
        }

        public final BluetoothAutoOn copy(boolean z, int i) {
            return new BluetoothAutoOn(z, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof BluetoothAutoOn)) {
                return false;
            }
            BluetoothAutoOn bluetoothAutoOn = (BluetoothAutoOn) obj;
            return this.isEnabled == bluetoothAutoOn.isEnabled && this.infoResId == bluetoothAutoOn.infoResId;
        }

        public final int getInfoResId() {
            return this.infoResId;
        }

        public final int hashCode() {
            return Integer.hashCode(this.infoResId) + (Boolean.hashCode(this.isEnabled) * 31);
        }

        public String toString() {
            return "BluetoothAutoOn(isEnabled=" + this.isEnabled + ", infoResId=" + this.infoResId + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class BluetoothState {
        public final boolean isEnabled;
        private final UiProperties uiProperties;

        public BluetoothState(boolean z, UiProperties uiProperties) {
            this.isEnabled = z;
            this.uiProperties = uiProperties;
        }

        public final UiProperties component2() {
            return this.uiProperties;
        }

        public final BluetoothState copy(boolean z, UiProperties uiProperties) {
            return new BluetoothState(z, uiProperties);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof BluetoothState)) {
                return false;
            }
            BluetoothState bluetoothState = (BluetoothState) obj;
            return this.isEnabled == bluetoothState.isEnabled && Intrinsics.areEqual(this.uiProperties, bluetoothState.uiProperties);
        }

        public final UiProperties getUiProperties() {
            return this.uiProperties;
        }

        public final int hashCode() {
            return this.uiProperties.hashCode() + (Boolean.hashCode(this.isEnabled) * 31);
        }

        public String toString() {
            return "BluetoothState(isEnabled=" + this.isEnabled + ", uiProperties=" + this.uiProperties + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DetailsUIState {
        private final MutableStateFlow audioSharingButton;
        private final MutableStateFlow bluetoothAutoOn;
        private final MutableStateFlow bluetoothState;
        private final MutableStateFlow deviceItem;
        private final MutableStateFlow shouldAnimateProgressBar;

        public DetailsUIState(MutableStateFlow mutableStateFlow, MutableStateFlow mutableStateFlow2, MutableStateFlow mutableStateFlow3, MutableStateFlow mutableStateFlow4, MutableStateFlow mutableStateFlow5) {
            this.deviceItem = mutableStateFlow;
            this.shouldAnimateProgressBar = mutableStateFlow2;
            this.audioSharingButton = mutableStateFlow3;
            this.bluetoothState = mutableStateFlow4;
            this.bluetoothAutoOn = mutableStateFlow5;
        }

        public final MutableStateFlow component1() {
            return this.deviceItem;
        }

        public final MutableStateFlow component2() {
            return this.shouldAnimateProgressBar;
        }

        public final MutableStateFlow component3() {
            return this.audioSharingButton;
        }

        public final MutableStateFlow component4() {
            return this.bluetoothState;
        }

        public final MutableStateFlow component5() {
            return this.bluetoothAutoOn;
        }

        public final DetailsUIState copy(MutableStateFlow mutableStateFlow, MutableStateFlow mutableStateFlow2, MutableStateFlow mutableStateFlow3, MutableStateFlow mutableStateFlow4, MutableStateFlow mutableStateFlow5) {
            return new DetailsUIState(mutableStateFlow, mutableStateFlow2, mutableStateFlow3, mutableStateFlow4, mutableStateFlow5);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DetailsUIState)) {
                return false;
            }
            DetailsUIState detailsUIState = (DetailsUIState) obj;
            return Intrinsics.areEqual(this.deviceItem, detailsUIState.deviceItem) && Intrinsics.areEqual(this.shouldAnimateProgressBar, detailsUIState.shouldAnimateProgressBar) && Intrinsics.areEqual(this.audioSharingButton, detailsUIState.audioSharingButton) && Intrinsics.areEqual(this.bluetoothState, detailsUIState.bluetoothState) && Intrinsics.areEqual(this.bluetoothAutoOn, detailsUIState.bluetoothAutoOn);
        }

        public final MutableStateFlow getAudioSharingButton() {
            return this.audioSharingButton;
        }

        public final MutableStateFlow getBluetoothAutoOn() {
            return this.bluetoothAutoOn;
        }

        public final MutableStateFlow getBluetoothState() {
            return this.bluetoothState;
        }

        public final MutableStateFlow getDeviceItem() {
            return this.deviceItem;
        }

        public final MutableStateFlow getShouldAnimateProgressBar() {
            return this.shouldAnimateProgressBar;
        }

        public final int hashCode() {
            return this.bluetoothAutoOn.hashCode() + ((this.bluetoothState.hashCode() + ((this.audioSharingButton.hashCode() + ((this.shouldAnimateProgressBar.hashCode() + (this.deviceItem.hashCode() * 31)) * 31)) * 31)) * 31);
        }

        public String toString() {
            return "DetailsUIState(deviceItem=" + this.deviceItem + ", shouldAnimateProgressBar=" + this.shouldAnimateProgressBar + ", audioSharingButton=" + this.audioSharingButton + ", bluetoothState=" + this.bluetoothState + ", bluetoothAutoOn=" + this.bluetoothAutoOn + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DeviceItem {
        private final List<com.android.systemui.bluetooth.qsdialog.DeviceItem> deviceItem;
        public final boolean showPairNewDevice;
        public final boolean showSeeAll;

        public DeviceItem(List<com.android.systemui.bluetooth.qsdialog.DeviceItem> list, boolean z, boolean z2) {
            this.deviceItem = list;
            this.showSeeAll = z;
            this.showPairNewDevice = z2;
        }

        public final List<com.android.systemui.bluetooth.qsdialog.DeviceItem> component1() {
            return this.deviceItem;
        }

        public final DeviceItem copy(List<com.android.systemui.bluetooth.qsdialog.DeviceItem> list, boolean z, boolean z2) {
            return new DeviceItem(list, z, z2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DeviceItem)) {
                return false;
            }
            DeviceItem deviceItem = (DeviceItem) obj;
            return Intrinsics.areEqual(this.deviceItem, deviceItem.deviceItem) && this.showSeeAll == deviceItem.showSeeAll && this.showPairNewDevice == deviceItem.showPairNewDevice;
        }

        public final List<com.android.systemui.bluetooth.qsdialog.DeviceItem> getDeviceItem() {
            return this.deviceItem;
        }

        public final boolean getShowPairNewDevice() {
            return this.showPairNewDevice;
        }

        public final boolean getShowSeeAll() {
            return this.showSeeAll;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.showPairNewDevice) + ChangeSize$$ExternalSyntheticOutline0.m(this.deviceItem.hashCode() * 31, 31, this.showSeeAll);
        }

        public String toString() {
            List<com.android.systemui.bluetooth.qsdialog.DeviceItem> list = this.deviceItem;
            StringBuilder sb = new StringBuilder("DeviceItem(deviceItem=");
            sb.append(list);
            sb.append(", showSeeAll=");
            sb.append(this.showSeeAll);
            sb.append(", showPairNewDevice=");
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sb, this.showPairNewDevice);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class UiProperties {
        public static final Companion Companion = new Companion();
        public final int autoOnToggleVisibility;
        public final int scrollViewMinHeightResId;
        public final int subTitleResId;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
            public final UiProperties build$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(boolean z, boolean z2) {
                BluetoothDetailsContentViewModel.Companion.getClass();
                return new UiProperties(z ? R.string.quick_settings_bluetooth_tile_subtitle : R.string.bt_is_off, (!z2 || z) ? 8 : 0, z2 ? R.dimen.bluetooth_dialog_scroll_view_min_height_with_auto_on : R.dimen.bluetooth_dialog_scroll_view_min_height);
            }
        }

        public UiProperties(int i, int i2, int i3) {
            this.subTitleResId = i;
            this.autoOnToggleVisibility = i2;
            this.scrollViewMinHeightResId = i3;
        }

        public final UiProperties copy(int i, int i2, int i3) {
            return new UiProperties(i, i2, i3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof UiProperties)) {
                return false;
            }
            UiProperties uiProperties = (UiProperties) obj;
            return this.subTitleResId == uiProperties.subTitleResId && this.autoOnToggleVisibility == uiProperties.autoOnToggleVisibility && this.scrollViewMinHeightResId == uiProperties.scrollViewMinHeightResId;
        }

        public final int getAutoOnToggleVisibility() {
            return this.autoOnToggleVisibility;
        }

        public final int getScrollViewMinHeightResId() {
            return this.scrollViewMinHeightResId;
        }

        public final int getSubTitleResId() {
            return this.subTitleResId;
        }

        public final int hashCode() {
            return Integer.hashCode(this.scrollViewMinHeightResId) + MonoSpline$$ExternalSyntheticOutline0.m(this.autoOnToggleVisibility, Integer.hashCode(this.subTitleResId) * 31, 31);
        }

        public String toString() {
            return SurfaceContainer$$ExternalSyntheticOutline0.m(this.scrollViewMinHeightResId, ")", FloatList$$ExternalSyntheticOutline0.m("UiProperties(subTitleResId=", this.subTitleResId, this.autoOnToggleVisibility, ", autoOnToggleVisibility=", ", scrollViewMinHeightResId="));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$getUiProperties$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BluetoothDetailsContentViewModel.this.getUiProperties(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$showDialog$1, reason: invalid class name and case insensitive filesystem */
    final class C12441 extends SuspendLambda implements Function2 {
        final /* synthetic */ Expandable $expandable;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12441(Expandable expandable, Continuation continuation) {
            super(2, continuation);
            this.$expandable = expandable;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C12441 c12441 = BluetoothDetailsContentViewModel.this.new C12441(this.$expandable, continuation);
            c12441.L$0 = obj;
            return c12441;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C12441) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:28:0x0102, code lost:
        
            if (r12 == r1) goto L29;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                Method dump skipped, instructions count: 264
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel.C12441.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public BluetoothDetailsContentViewModel(DeviceItemInteractor deviceItemInteractor, DeviceItemActionInteractor deviceItemActionInteractor, BluetoothStateInteractor bluetoothStateInteractor, BluetoothAutoOnInteractor bluetoothAutoOnInteractor, AudioSharingInteractor audioSharingInteractor, AudioModeInteractor audioModeInteractor, AudioSharingButtonViewModel.Factory factory, BluetoothDeviceMetadataInteractor bluetoothDeviceMetadataInteractor, DialogTransitionAnimator dialogTransitionAnimator, BluetoothTileDialogLogger bluetoothTileDialogLogger, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, CoroutineDispatcher coroutineDispatcher2, SharedPreferences sharedPreferences, BluetoothTileDialogDelegate.Factory factory2, BluetoothDetailsContentManager.Factory factory3) {
        this.deviceItemInteractor = deviceItemInteractor;
        this.deviceItemActionInteractor = deviceItemActionInteractor;
        this.bluetoothStateInteractor = bluetoothStateInteractor;
        this.bluetoothAutoOnInteractor = bluetoothAutoOnInteractor;
        this.audioSharingInteractor = audioSharingInteractor;
        this.audioModeInteractor = audioModeInteractor;
        this.audioSharingButtonViewModelFactory = factory;
        this.bluetoothDeviceMetadataInteractor = bluetoothDeviceMetadataInteractor;
        this.dialogTransitionAnimator = dialogTransitionAnimator;
        this.logger = bluetoothTileDialogLogger;
        this.coroutineScope = coroutineScope;
        this.mainDispatcher = coroutineDispatcher;
        this.backgroundDispatcher = coroutineDispatcher2;
        this.sharedPreferences = sharedPreferences;
        this.bluetoothDialogDelegateFactory = factory2;
        this.bluetoothDetailsContentManagerFactory = factory3;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$createBluetoothTileDialog(com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            r7.getClass()
            boolean r0 = r8 instanceof com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$createBluetoothTileDialog$1
            if (r0 == 0) goto L16
            r0 = r8
            com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$createBluetoothTileDialog$1 r0 = (com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$createBluetoothTileDialog$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$createBluetoothTileDialog$1 r0 = new com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$createBluetoothTileDialog$1
            r0.<init>(r7, r8)
        L1b:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L46
            if (r2 == r5) goto L3e
            if (r2 != r4) goto L38
            java.lang.Object r1 = r0.L$1
            com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$UiProperties r1 = (com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel.UiProperties) r1
            java.lang.Object r0 = r0.L$0
            com.android.systemui.bluetooth.qsdialog.BluetoothTileDialogDelegate$Factory r0 = (com.android.systemui.bluetooth.qsdialog.BluetoothTileDialogDelegate.Factory) r0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L72
        L38:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            return r3
        L3e:
            java.lang.Object r2 = r0.L$0
            com.android.systemui.bluetooth.qsdialog.BluetoothTileDialogDelegate$Factory r2 = (com.android.systemui.bluetooth.qsdialog.BluetoothTileDialogDelegate.Factory) r2
            kotlin.ResultKt.throwOnFailure(r8)
            goto L59
        L46:
            kotlin.ResultKt.throwOnFailure(r8)
            com.android.systemui.bluetooth.qsdialog.BluetoothTileDialogDelegate$Factory r8 = r7.bluetoothDialogDelegateFactory
            r0.L$0 = r8
            r0.label = r5
            java.lang.Object r2 = r7.getUiProperties(r0)
            if (r2 != r1) goto L56
            goto L6e
        L56:
            r6 = r2
            r2 = r8
            r8 = r6
        L59:
            com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$UiProperties r8 = (com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel.UiProperties) r8
            r0.L$0 = r2
            r0.L$1 = r8
            r0.label = r4
            kotlinx.coroutines.CoroutineDispatcher r4 = r7.backgroundDispatcher
            com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$getCachedContentHeight$2 r5 = new com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$getCachedContentHeight$2
            r5.<init>(r7, r3)
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r4, r5, r0)
            if (r0 != r1) goto L6f
        L6e:
            return r1
        L6f:
            r1 = r8
            r8 = r0
            r0 = r2
        L72:
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$createBluetoothTileDialog$2 r2 = new com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$createBluetoothTileDialog$2
            r2.<init>()
            r2.this$0 = r7
            java.lang.invoke.VarHandle.storeStoreFence()
            com.android.systemui.bluetooth.qsdialog.BluetoothTileDialogDelegate r7 = r0.create(r1, r8, r2)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel.access$createBluetoothTileDialog(com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setSubTitle(String str) {
        this.subTitle$delegate.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setTitle(String str) {
        this.title$delegate.setValue(str);
    }

    public final void bindDetailsView(View view, BluetoothDetailsContentManager.Listener listener) {
        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects com.android.systemui.qs_tile_detailed_view to be enabled.");
    }

    public final void cancelJob() {
        Job job = this.job;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        this.job = null;
    }

    public final BluetoothDetailsContentManager getContentManager() {
        BluetoothDetailsContentManager bluetoothDetailsContentManager = this.contentManager;
        if (bluetoothDetailsContentManager != null) {
            return bluetoothDetailsContentManager;
        }
        return null;
    }

    public final String getSubTitle() {
        return (String) this.subTitle$delegate.getValue();
    }

    public final String getTitle() {
        return (String) this.title$delegate.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getUiProperties(kotlin.coroutines.jvm.internal.ContinuationImpl r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r7
            com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$getUiProperties$1 r0 = (com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$getUiProperties$1 r0 = new com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$getUiProperties$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L41
            if (r2 == r4) goto L39
            if (r2 != r3) goto L32
            boolean r6 = r0.Z$0
            java.lang.Object r0 = r0.L$0
            com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$UiProperties$Companion r0 = (com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel.UiProperties.Companion) r0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L6d
        L32:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            r6 = 0
            return r6
        L39:
            java.lang.Object r2 = r0.L$0
            com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$UiProperties$Companion r2 = (com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel.UiProperties.Companion) r2
            kotlin.ResultKt.throwOnFailure(r7)
            goto L56
        L41:
            kotlin.ResultKt.throwOnFailure(r7)
            com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$UiProperties$Companion r7 = com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel.UiProperties.Companion
            com.android.systemui.bluetooth.qsdialog.BluetoothStateInteractor r2 = r6.bluetoothStateInteractor
            r0.L$0 = r7
            r0.label = r4
            java.lang.Object r2 = r2.isBluetoothEnabled(r0)
            if (r2 != r1) goto L53
            goto L68
        L53:
            r5 = r2
            r2 = r7
            r7 = r5
        L56:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            r0.L$0 = r2
            r0.Z$0 = r7
            r0.label = r3
            java.lang.Object r6 = r6.isAutoOnToggleFeatureAvailable(r0)
            if (r6 != r1) goto L69
        L68:
            return r1
        L69:
            r0 = r7
            r7 = r6
            r6 = r0
            r0 = r2
        L6d:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$UiProperties r6 = r0.build$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(r6, r7)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel.getUiProperties(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final Object isAutoOnToggleFeatureAvailable(Continuation continuation) {
        return this.bluetoothAutoOnInteractor.isAutoOnSupported(continuation);
    }

    public final void setContentManager(BluetoothDetailsContentManager bluetoothDetailsContentManager) {
        this.contentManager = bluetoothDetailsContentManager;
    }

    public final void showDialog(Expandable expandable) {
        cancelJob();
        this.job = CoroutineTracingKt.launchTraced$default(this.coroutineScope, null, this.mainDispatcher, null, new C12441(expandable, null), 5);
    }
}
