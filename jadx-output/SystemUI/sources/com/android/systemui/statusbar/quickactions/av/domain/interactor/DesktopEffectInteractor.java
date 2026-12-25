package com.android.systemui.statusbar.quickactions.av.domain.interactor;

import com.android.systemui.accessibility.domain.interactor.CaptioningInteractor;
import com.android.systemui.statusbar.quickactions.av.shared.model.BlurLevel;
import com.android.systemui.statusbar.quickactions.av.shared.model.DesktopEffectModel;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.util.settings.repository.SecureSettingsForUserRepository;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DesktopEffectInteractor {
    public static final Companion Companion = new Companion();
    public static final String DESKTOP_EFFECTS_BLUR_LEVEL_KEY = "desktop-effects-blur-level";
    public static final String DESKTOP_EFFECTS_CAMERA_FRAMING_KEY = "desktop-effects-camera-framing";
    public static final String DESKTOP_EFFECTS_FACE_RETOUCH_KEY = "desktop-effects-face-retouch";
    public static final String DESKTOP_EFFECTS_PORTRAIT_RELIGHT_KEY = "desktop-effects-portrait-relight";
    public static final String DESKTOP_EFFECTS_STUDIO_MIC_KEY = "desktop-effects-studio-mic";
    private final CoroutineScope backgroundScope;
    private final CoroutineDispatcher bgDispatcher;
    private final CaptioningInteractor captioningInteractor;
    private final StateFlow model;
    private final SecureSettingsForUserRepository secureSettingsForUserRepository;
    private final SelectedUserInteractor selectedUserInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static /* synthetic */ void getDESKTOP_EFFECTS_BLUR_LEVEL_KEY$annotations() {
        }

        public static /* synthetic */ void getDESKTOP_EFFECTS_CAMERA_FRAMING_KEY$annotations() {
        }

        public static /* synthetic */ void getDESKTOP_EFFECTS_FACE_RETOUCH_KEY$annotations() {
        }

        public static /* synthetic */ void getDESKTOP_EFFECTS_PORTRAIT_RELIGHT_KEY$annotations() {
        }

        public static /* synthetic */ void getDESKTOP_EFFECTS_STUDIO_MIC_KEY$annotations() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.quickactions.av.domain.interactor.DesktopEffectInteractor$setBlurLevel$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ BlurLevel $newValue;
        final /* synthetic */ Integer $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Integer num, BlurLevel blurLevel, Continuation continuation) {
            super(2, continuation);
            this.$userId = num;
            this.$newValue = blurLevel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return DesktopEffectInteractor.this.new AnonymousClass2(this.$userId, this.$newValue, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SecureSettingsForUserRepository secureSettingsForUserRepository = DesktopEffectInteractor.this.secureSettingsForUserRepository;
                int iAccess$asValidUserId = DesktopEffectInteractor.access$asValidUserId(DesktopEffectInteractor.this, this.$userId);
                int code = this.$newValue.getCode();
                this.label = 1;
                if (secureSettingsForUserRepository.setIntForUser(iAccess$asValidUserId, DesktopEffectInteractor.DESKTOP_EFFECTS_BLUR_LEVEL_KEY, code, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.statusbar.quickactions.av.domain.interactor.DesktopEffectInteractor$setCameraFraming$2, reason: invalid class name and case insensitive filesystem */
    final class C16772 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $newValue;
        final /* synthetic */ Integer $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16772(Integer num, boolean z, Continuation continuation) {
            super(2, continuation);
            this.$userId = num;
            this.$newValue = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return DesktopEffectInteractor.this.new C16772(this.$userId, this.$newValue, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C16772) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SecureSettingsForUserRepository secureSettingsForUserRepository = DesktopEffectInteractor.this.secureSettingsForUserRepository;
                int iAccess$asValidUserId = DesktopEffectInteractor.access$asValidUserId(DesktopEffectInteractor.this, this.$userId);
                boolean z = this.$newValue;
                this.label = 1;
                if (secureSettingsForUserRepository.setBoolForUser(iAccess$asValidUserId, DesktopEffectInteractor.DESKTOP_EFFECTS_CAMERA_FRAMING_KEY, z, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.statusbar.quickactions.av.domain.interactor.DesktopEffectInteractor$setFaceRetouch$2, reason: invalid class name and case insensitive filesystem */
    final class C16782 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $newValue;
        final /* synthetic */ Integer $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16782(Integer num, boolean z, Continuation continuation) {
            super(2, continuation);
            this.$userId = num;
            this.$newValue = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return DesktopEffectInteractor.this.new C16782(this.$userId, this.$newValue, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C16782) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SecureSettingsForUserRepository secureSettingsForUserRepository = DesktopEffectInteractor.this.secureSettingsForUserRepository;
                int iAccess$asValidUserId = DesktopEffectInteractor.access$asValidUserId(DesktopEffectInteractor.this, this.$userId);
                boolean z = this.$newValue;
                this.label = 1;
                if (secureSettingsForUserRepository.setBoolForUser(iAccess$asValidUserId, DesktopEffectInteractor.DESKTOP_EFFECTS_FACE_RETOUCH_KEY, z, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.statusbar.quickactions.av.domain.interactor.DesktopEffectInteractor$setLiveCaptions$2, reason: invalid class name and case insensitive filesystem */
    final class C16792 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $newValue;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16792(boolean z, Continuation continuation) {
            super(2, continuation);
            this.$newValue = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return DesktopEffectInteractor.this.new C16792(this.$newValue, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C16792) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CaptioningInteractor captioningInteractor = DesktopEffectInteractor.this.captioningInteractor;
                boolean z = this.$newValue;
                this.label = 1;
                if (captioningInteractor.setIsSystemAudioCaptioningEnabled(z, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.statusbar.quickactions.av.domain.interactor.DesktopEffectInteractor$setPortraitRelight$2, reason: invalid class name and case insensitive filesystem */
    final class C16802 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $newValue;
        final /* synthetic */ Integer $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16802(Integer num, boolean z, Continuation continuation) {
            super(2, continuation);
            this.$userId = num;
            this.$newValue = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return DesktopEffectInteractor.this.new C16802(this.$userId, this.$newValue, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C16802) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SecureSettingsForUserRepository secureSettingsForUserRepository = DesktopEffectInteractor.this.secureSettingsForUserRepository;
                int iAccess$asValidUserId = DesktopEffectInteractor.access$asValidUserId(DesktopEffectInteractor.this, this.$userId);
                boolean z = this.$newValue;
                this.label = 1;
                if (secureSettingsForUserRepository.setBoolForUser(iAccess$asValidUserId, DesktopEffectInteractor.DESKTOP_EFFECTS_PORTRAIT_RELIGHT_KEY, z, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.statusbar.quickactions.av.domain.interactor.DesktopEffectInteractor$setStudioMic$2, reason: invalid class name and case insensitive filesystem */
    final class C16812 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $newValue;
        final /* synthetic */ Integer $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16812(Integer num, boolean z, Continuation continuation) {
            super(2, continuation);
            this.$userId = num;
            this.$newValue = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return DesktopEffectInteractor.this.new C16812(this.$userId, this.$newValue, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C16812) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SecureSettingsForUserRepository secureSettingsForUserRepository = DesktopEffectInteractor.this.secureSettingsForUserRepository;
                int iAccess$asValidUserId = DesktopEffectInteractor.access$asValidUserId(DesktopEffectInteractor.this, this.$userId);
                boolean z = this.$newValue;
                this.label = 1;
                if (secureSettingsForUserRepository.setBoolForUser(iAccess$asValidUserId, DesktopEffectInteractor.DESKTOP_EFFECTS_STUDIO_MIC_KEY, z, this) == coroutine_suspended) {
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

    public DesktopEffectInteractor(CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, SelectedUserInteractor selectedUserInteractor, SecureSettingsForUserRepository secureSettingsForUserRepository, CaptioningInteractor captioningInteractor) {
        this.backgroundScope = coroutineScope;
        this.bgDispatcher = coroutineDispatcher;
        this.selectedUserInteractor = selectedUserInteractor;
        this.secureSettingsForUserRepository = secureSettingsForUserRepository;
        this.captioningInteractor = captioningInteractor;
        this.model = FlowKt.stateIn(FlowKt.transformLatest(selectedUserInteractor.getSelectedUser(), new DesktopEffectInteractor$special$$inlined$flatMapLatest$1(null, this)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), new DesktopEffectModel(false, false, false, null, false, false, 4095));
    }

    public static final int access$asValidUserId(DesktopEffectInteractor desktopEffectInteractor, Integer num) {
        if (num == null) {
            return desktopEffectInteractor.selectedUserInteractor.getSelectedUserId();
        }
        desktopEffectInteractor.getClass();
        return num.intValue();
    }

    public final Flow effectsForUser(int i) {
        Flow flowBoolSettingForUser = this.secureSettingsForUserRepository.boolSettingForUser(i, DESKTOP_EFFECTS_PORTRAIT_RELIGHT_KEY, false);
        Flow flowBoolSettingForUser2 = this.secureSettingsForUserRepository.boolSettingForUser(i, DESKTOP_EFFECTS_FACE_RETOUCH_KEY, false);
        Flow flowBoolSettingForUser3 = this.secureSettingsForUserRepository.boolSettingForUser(i, DESKTOP_EFFECTS_STUDIO_MIC_KEY, false);
        Flow flowIntSettingForUser = this.secureSettingsForUserRepository.intSettingForUser(i, DESKTOP_EFFECTS_BLUR_LEVEL_KEY, 0);
        DesktopEffectInteractor$effectsForUser$$inlined$combine$1 desktopEffectInteractor$effectsForUser$$inlined$combine$1 = new DesktopEffectInteractor$effectsForUser$$inlined$combine$1(1);
        desktopEffectInteractor$effectsForUser$$inlined$combine$1.$flows$inlined = flowIntSettingForUser;
        VarHandle.storeStoreFence();
        Flow[] flowArr = {flowBoolSettingForUser, flowBoolSettingForUser2, flowBoolSettingForUser3, desktopEffectInteractor$effectsForUser$$inlined$combine$1, FlowKt.onStart(this.captioningInteractor.isSystemAudioCaptioningEnabled(), new DesktopEffectInteractor$liveCaptionsFlowForUser$1(2, null)), this.secureSettingsForUserRepository.boolSettingForUser(i, DESKTOP_EFFECTS_CAMERA_FRAMING_KEY, false)};
        DesktopEffectInteractor$effectsForUser$$inlined$combine$1 desktopEffectInteractor$effectsForUser$$inlined$combine$12 = new DesktopEffectInteractor$effectsForUser$$inlined$combine$1(0);
        desktopEffectInteractor$effectsForUser$$inlined$combine$12.$flows$inlined = flowArr;
        VarHandle.storeStoreFence();
        return desktopEffectInteractor$effectsForUser$$inlined$combine$12;
    }

    public final StateFlow getModel() {
        return this.model;
    }

    public final Object setBlurLevel(BlurLevel blurLevel, Integer num, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(this.bgDispatcher, new AnonymousClass2(num, blurLevel, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public final Object setCameraFraming(boolean z, Integer num, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(this.bgDispatcher, new C16772(num, z, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public final Object setFaceRetouch(boolean z, Integer num, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(this.bgDispatcher, new C16782(num, z, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public final Object setLiveCaptions(boolean z, Integer num, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(this.bgDispatcher, new C16792(z, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public final Object setPortraitRelight(boolean z, Integer num, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(this.bgDispatcher, new C16802(num, z, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public final Object setStudioMic(boolean z, Integer num, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(this.bgDispatcher, new C16812(num, z, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }
}
