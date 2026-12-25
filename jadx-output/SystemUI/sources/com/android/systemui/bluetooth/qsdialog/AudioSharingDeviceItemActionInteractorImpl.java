package com.android.systemui.bluetooth.qsdialog;

import android.bluetooth.BluetoothDevice;
import android.content.Intent;
import android.os.Bundle;
import com.android.internal.logging.UiEventLogger;
import com.android.settingslib.bluetooth.A2dpProfile;
import com.android.settingslib.bluetooth.BluetoothUtils;
import com.android.settingslib.bluetooth.HeadsetProfile;
import com.android.settingslib.bluetooth.HearingAidProfile;
import com.android.settingslib.bluetooth.LeAudioProfile;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
import com.android.settingslib.bluetooth.LocalBluetoothProfile;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.bluetooth.qsdialog.AudioSharingDialogDelegate;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import java.util.Collection;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AudioSharingDeviceItemActionInteractorImpl implements DeviceItemActionInteractor {
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String EXTRA_SHOW_FRAGMENT_ARGUMENTS = ":settings:show_fragment_args";
    private final ActivityStarter activityStarter;
    private final AudioSharingInteractor audioSharingInteractor;
    private final CoroutineDispatcher backgroundDispatcher;
    private final AudioSharingDialogDelegate.Factory delegateFactory;
    private final DeviceItemActionInteractorImpl deviceItemActionInteractorImpl;
    private final DialogTransitionAnimator dialogTransitionAnimator;
    private final LocalBluetoothManager localBluetoothManager;
    private final BluetoothTileDialogLogger logger;
    private final CoroutineDispatcher mainDispatcher;
    private final UiEventLogger uiEventLogger;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final boolean isLeAudioSupported(DeviceItem deviceItem) {
            List<LocalBluetoothProfile> profiles = deviceItem.getCachedBluetoothDevice().getProfiles();
            if ((profiles instanceof Collection) && profiles.isEmpty()) {
                return false;
            }
            for (LocalBluetoothProfile localBluetoothProfile : profiles) {
                if ((localBluetoothProfile instanceof LeAudioProfile) && ((LeAudioProfile) localBluetoothProfile).isEnabled(deviceItem.getCachedBluetoothDevice().getDevice())) {
                    return true;
                }
            }
            return false;
        }

        public final boolean isMediaDevice(DeviceItem deviceItem) {
            List<LocalBluetoothProfile> uiAccessibleProfiles = deviceItem.getCachedBluetoothDevice().getUiAccessibleProfiles();
            if ((uiAccessibleProfiles instanceof Collection) && uiAccessibleProfiles.isEmpty()) {
                return false;
            }
            for (LocalBluetoothProfile localBluetoothProfile : uiAccessibleProfiles) {
                if ((localBluetoothProfile instanceof A2dpProfile) || (localBluetoothProfile instanceof HearingAidProfile) || (localBluetoothProfile instanceof LeAudioProfile) || (localBluetoothProfile instanceof HeadsetProfile)) {
                    return true;
                }
            }
            return false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bluetooth.qsdialog.AudioSharingDeviceItemActionInteractorImpl$onActionIconClick$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ DeviceItem $deviceItem;
        final /* synthetic */ Function1 $onIntent;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(DeviceItem deviceItem, Function1 function1, Continuation continuation) {
            super(2, continuation);
            this.$deviceItem = deviceItem;
            this.$onIntent = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AudioSharingDeviceItemActionInteractorImpl.this.new AnonymousClass2(this.$deviceItem, this.$onIntent, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0056, code lost:
        
            if (r8.onActionIconClick(r1, r2, r7) == r0) goto L36;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x007a, code lost:
        
            if (r8.onActionIconClick(r1, r3, r7) == r0) goto L36;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x009f, code lost:
        
            if (r8.startAudioSharing(r7) == r0) goto L36;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x00c6, code lost:
        
            if (r8.stopAudioSharing(r7) == r0) goto L36;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r7.label
                r2 = 5
                r3 = 4
                r4 = 3
                r5 = 2
                r6 = 1
                if (r1 == 0) goto L2b
                if (r1 == r6) goto L27
                if (r1 == r5) goto L23
                if (r1 == r4) goto L17
                if (r1 == r3) goto L17
                if (r1 != r2) goto L1c
            L17:
                kotlin.ResultKt.throwOnFailure(r8)
                goto Lc9
            L1c:
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
                r7 = 0
                return r7
            L23:
                kotlin.ResultKt.throwOnFailure(r8)
                goto L59
            L27:
                kotlin.ResultKt.throwOnFailure(r8)
                goto L3e
            L2b:
                kotlin.ResultKt.throwOnFailure(r8)
                com.android.systemui.bluetooth.qsdialog.AudioSharingDeviceItemActionInteractorImpl r8 = com.android.systemui.bluetooth.qsdialog.AudioSharingDeviceItemActionInteractorImpl.this
                com.android.systemui.bluetooth.qsdialog.AudioSharingInteractor r8 = com.android.systemui.bluetooth.qsdialog.AudioSharingDeviceItemActionInteractorImpl.access$getAudioSharingInteractor$p(r8)
                r7.label = r6
                java.lang.Object r8 = r8.audioSharingAvailable(r7)
                if (r8 != r0) goto L3e
                goto Lc8
            L3e:
                java.lang.Boolean r8 = (java.lang.Boolean) r8
                boolean r8 = r8.booleanValue()
                if (r8 != 0) goto L5c
                com.android.systemui.bluetooth.qsdialog.AudioSharingDeviceItemActionInteractorImpl r8 = com.android.systemui.bluetooth.qsdialog.AudioSharingDeviceItemActionInteractorImpl.this
                com.android.systemui.bluetooth.qsdialog.DeviceItemActionInteractorImpl r8 = com.android.systemui.bluetooth.qsdialog.AudioSharingDeviceItemActionInteractorImpl.access$getDeviceItemActionInteractorImpl$p(r8)
                com.android.systemui.bluetooth.qsdialog.DeviceItem r1 = r7.$deviceItem
                kotlin.jvm.functions.Function1 r2 = r7.$onIntent
                r7.label = r5
                java.lang.Object r7 = r8.onActionIconClick(r1, r2, r7)
                if (r7 != r0) goto L59
                goto Lc8
            L59:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            L5c:
                com.android.systemui.bluetooth.qsdialog.DeviceItem r8 = r7.$deviceItem
                com.android.systemui.bluetooth.qsdialog.DeviceItemType r8 = r8.getType()
                int r8 = r8.ordinal()
                if (r8 == r6) goto La2
                com.android.systemui.bluetooth.qsdialog.AudioSharingDeviceItemActionInteractorImpl r1 = com.android.systemui.bluetooth.qsdialog.AudioSharingDeviceItemActionInteractorImpl.this
                if (r8 == r5) goto L7d
                com.android.systemui.bluetooth.qsdialog.DeviceItemActionInteractorImpl r8 = com.android.systemui.bluetooth.qsdialog.AudioSharingDeviceItemActionInteractorImpl.access$getDeviceItemActionInteractorImpl$p(r1)
                com.android.systemui.bluetooth.qsdialog.DeviceItem r1 = r7.$deviceItem
                kotlin.jvm.functions.Function1 r3 = r7.$onIntent
                r7.label = r2
                java.lang.Object r7 = r8.onActionIconClick(r1, r3, r7)
                if (r7 != r0) goto Lc9
                goto Lc8
            L7d:
                com.android.internal.logging.UiEventLogger r8 = com.android.systemui.bluetooth.qsdialog.AudioSharingDeviceItemActionInteractorImpl.access$getUiEventLogger$p(r1)
                com.android.systemui.bluetooth.qsdialog.BluetoothTileDialogUiEvent r1 = com.android.systemui.bluetooth.qsdialog.BluetoothTileDialogUiEvent.PLUS_ACTION_BUTTON_CLICKED
                r8.log(r1)
                com.android.systemui.bluetooth.qsdialog.AudioSharingDeviceItemActionInteractorImpl r8 = com.android.systemui.bluetooth.qsdialog.AudioSharingDeviceItemActionInteractorImpl.this
                com.android.systemui.bluetooth.qsdialog.BluetoothTileDialogLogger r8 = com.android.systemui.bluetooth.qsdialog.AudioSharingDeviceItemActionInteractorImpl.access$getLogger$p(r8)
                com.android.systemui.bluetooth.qsdialog.AudioSharingButtonClick r1 = com.android.systemui.bluetooth.qsdialog.AudioSharingButtonClick.PLUS_BUTTON
                com.android.systemui.bluetooth.qsdialog.DeviceItem r2 = r7.$deviceItem
                r8.logAudioSharingButtonClick(r1, r2)
                com.android.systemui.bluetooth.qsdialog.AudioSharingDeviceItemActionInteractorImpl r8 = com.android.systemui.bluetooth.qsdialog.AudioSharingDeviceItemActionInteractorImpl.this
                com.android.systemui.bluetooth.qsdialog.AudioSharingInteractor r8 = com.android.systemui.bluetooth.qsdialog.AudioSharingDeviceItemActionInteractorImpl.access$getAudioSharingInteractor$p(r8)
                r7.label = r3
                java.lang.Object r7 = r8.startAudioSharing(r7)
                if (r7 != r0) goto Lc9
                goto Lc8
            La2:
                com.android.systemui.bluetooth.qsdialog.AudioSharingDeviceItemActionInteractorImpl r8 = com.android.systemui.bluetooth.qsdialog.AudioSharingDeviceItemActionInteractorImpl.this
                com.android.internal.logging.UiEventLogger r8 = com.android.systemui.bluetooth.qsdialog.AudioSharingDeviceItemActionInteractorImpl.access$getUiEventLogger$p(r8)
                com.android.systemui.bluetooth.qsdialog.BluetoothTileDialogUiEvent r1 = com.android.systemui.bluetooth.qsdialog.BluetoothTileDialogUiEvent.CHECK_MARK_ACTION_BUTTON_CLICKED
                r8.log(r1)
                com.android.systemui.bluetooth.qsdialog.AudioSharingDeviceItemActionInteractorImpl r8 = com.android.systemui.bluetooth.qsdialog.AudioSharingDeviceItemActionInteractorImpl.this
                com.android.systemui.bluetooth.qsdialog.BluetoothTileDialogLogger r8 = com.android.systemui.bluetooth.qsdialog.AudioSharingDeviceItemActionInteractorImpl.access$getLogger$p(r8)
                com.android.systemui.bluetooth.qsdialog.AudioSharingButtonClick r1 = com.android.systemui.bluetooth.qsdialog.AudioSharingButtonClick.CHECK_MARK
                com.android.systemui.bluetooth.qsdialog.DeviceItem r2 = r7.$deviceItem
                r8.logAudioSharingButtonClick(r1, r2)
                com.android.systemui.bluetooth.qsdialog.AudioSharingDeviceItemActionInteractorImpl r8 = com.android.systemui.bluetooth.qsdialog.AudioSharingDeviceItemActionInteractorImpl.this
                com.android.systemui.bluetooth.qsdialog.AudioSharingInteractor r8 = com.android.systemui.bluetooth.qsdialog.AudioSharingDeviceItemActionInteractorImpl.access$getAudioSharingInteractor$p(r8)
                r7.label = r4
                java.lang.Object r7 = r8.stopAudioSharing(r7)
                if (r7 != r0) goto Lc9
            Lc8:
                return r0
            Lc9:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bluetooth.qsdialog.AudioSharingDeviceItemActionInteractorImpl.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bluetooth.qsdialog.AudioSharingDeviceItemActionInteractorImpl$onClick$2, reason: invalid class name and case insensitive filesystem */
    final class C12292 extends SuspendLambda implements Function2 {
        final /* synthetic */ DeviceItem $deviceItem;
        final /* synthetic */ SystemUIDialog $dialog;
        boolean Z$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.bluetooth.qsdialog.AudioSharingDeviceItemActionInteractorImpl$onClick$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ DeviceItem $deviceItem;
            final /* synthetic */ SystemUIDialog $dialog;
            int label;
            final /* synthetic */ AudioSharingDeviceItemActionInteractorImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(AudioSharingDeviceItemActionInteractorImpl audioSharingDeviceItemActionInteractorImpl, DeviceItem deviceItem, SystemUIDialog systemUIDialog, Continuation continuation) {
                super(2, continuation);
                this.this$0 = audioSharingDeviceItemActionInteractorImpl;
                this.$deviceItem = deviceItem;
                this.$dialog = systemUIDialog;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, this.$deviceItem, this.$dialog, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                SystemUIDialog systemUIDialogCreateDialog = this.this$0.delegateFactory.create(this.$deviceItem.getCachedBluetoothDevice()).createDialog();
                SystemUIDialog systemUIDialog = this.$dialog;
                if (systemUIDialog != null) {
                    DialogTransitionAnimator dialogTransitionAnimator = this.this$0.dialogTransitionAnimator;
                    DialogTransitionAnimator.Companion companion = DialogTransitionAnimator.Companion;
                    dialogTransitionAnimator.showFromDialog(systemUIDialogCreateDialog, systemUIDialog, null, false);
                } else {
                    systemUIDialogCreateDialog.show();
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12292(DeviceItem deviceItem, SystemUIDialog systemUIDialog, Continuation continuation) {
            super(2, continuation);
            this.$deviceItem = deviceItem;
            this.$dialog = systemUIDialog;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AudioSharingDeviceItemActionInteractorImpl.this.new C12292(this.$deviceItem, this.$dialog, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C12292) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x0062, code lost:
        
            if (r9.onClick(r1, r2, r8) == r0) goto L50;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x00ce, code lost:
        
            if (kotlinx.coroutines.BuildersKt.withContext(r9, r3, r8) == r0) goto L50;
         */
        /* JADX WARN: Code restructure failed: missing block: B:49:0x014b, code lost:
        
            if (r9.onClick(r2, r4, r8) == r0) goto L50;
         */
        /* JADX WARN: Removed duplicated region for block: B:36:0x00b7  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x00d2  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                Method dump skipped, instructions count: 337
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bluetooth.qsdialog.AudioSharingDeviceItemActionInteractorImpl.C12292.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public AudioSharingDeviceItemActionInteractorImpl(ActivityStarter activityStarter, AudioSharingInteractor audioSharingInteractor, DialogTransitionAnimator dialogTransitionAnimator, LocalBluetoothManager localBluetoothManager, CoroutineDispatcher coroutineDispatcher, CoroutineDispatcher coroutineDispatcher2, BluetoothTileDialogLogger bluetoothTileDialogLogger, UiEventLogger uiEventLogger, AudioSharingDialogDelegate.Factory factory, DeviceItemActionInteractorImpl deviceItemActionInteractorImpl) {
        this.activityStarter = activityStarter;
        this.audioSharingInteractor = audioSharingInteractor;
        this.dialogTransitionAnimator = dialogTransitionAnimator;
        this.localBluetoothManager = localBluetoothManager;
        this.mainDispatcher = coroutineDispatcher;
        this.backgroundDispatcher = coroutineDispatcher2;
        this.logger = bluetoothTileDialogLogger;
        this.uiEventLogger = uiEventLogger;
        this.delegateFactory = factory;
        this.deviceItemActionInteractorImpl = deviceItemActionInteractorImpl;
    }

    public static final boolean access$inSharingAndDeviceNoSource(AudioSharingDeviceItemActionInteractorImpl audioSharingDeviceItemActionInteractorImpl, boolean z, DeviceItem deviceItem) {
        audioSharingDeviceItemActionInteractorImpl.getClass();
        return z && Companion.isMediaDevice(deviceItem) && !BluetoothUtils.hasConnectedBroadcastSource(deviceItem.getCachedBluetoothDevice(), audioSharingDeviceItemActionInteractorImpl.localBluetoothManager);
    }

    public static final void access$launchSettings(AudioSharingDeviceItemActionInteractorImpl audioSharingDeviceItemActionInteractorImpl, BluetoothDevice bluetoothDevice, SystemUIDialog systemUIDialog) {
        audioSharingDeviceItemActionInteractorImpl.getClass();
        Intent intent = new Intent("android.settings.BLUETOOTH_SETTINGS");
        Bundle bundle = new Bundle();
        bundle.putParcelable("BLUETOOTH_DEVICE", bluetoothDevice);
        intent.putExtra(":settings:show_fragment_args", bundle);
        intent.setFlags(32768);
        ActivityStarter activityStarter = audioSharingDeviceItemActionInteractorImpl.activityStarter;
        ActivityTransitionAnimator.Controller controllerCreateActivityTransitionController = null;
        if (systemUIDialog != null) {
            DialogTransitionAnimator dialogTransitionAnimator = audioSharingDeviceItemActionInteractorImpl.dialogTransitionAnimator;
            DialogTransitionAnimator.Companion companion = DialogTransitionAnimator.Companion;
            controllerCreateActivityTransitionController = dialogTransitionAnimator.createActivityTransitionController(systemUIDialog, (Integer) null);
        }
        activityStarter.postStartActivityDismissingKeyguard(intent, 0, controllerCreateActivityTransitionController);
    }

    @Override // com.android.systemui.bluetooth.qsdialog.DeviceItemActionInteractor
    public Object onActionIconClick(DeviceItem deviceItem, Function1 function1, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(this.backgroundDispatcher, new AnonymousClass2(deviceItem, function1, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    @Override // com.android.systemui.bluetooth.qsdialog.DeviceItemActionInteractor
    public Object onClick(DeviceItem deviceItem, SystemUIDialog systemUIDialog, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(this.backgroundDispatcher, new C12292(deviceItem, systemUIDialog, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }
}
