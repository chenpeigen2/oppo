package com.android.systemui.screencapture.record.largescreen.data.repository;

import _COROUTINE.CoroutineDebuggingKt$$ExternalSyntheticOutline0;
import android.os.Environment;
import com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureRegion;
import com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureType;
import com.android.systemui.shared.settings.data.repository.SecureSettingsRepository;
import com.android.systemui.user.data.repository.UserRepository;
import java.io.File;
import java.time.Instant;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LargeScreenCaptureParametersRepository {
    private static final String CUSTOM_SAVE_LOCATION_IS_ACTIVE_KEY_NAME = "custom_save_location_is_active";
    private static final String CUSTOM_SAVE_LOCATION_URI_KEY_NAME = "custom_save_location_uri";
    private static final String REGION_APP_WINDOW = "app_window";
    private static final String REGION_FULLSCREEN = "fullscreen";
    private static final String REGION_PARTIAL = "partial";
    private static final String SELECTED_SCREEN_CAPTURE_REGION_BOX_NAME = "selected_screen_capture_region_box";
    private static final String SELECTED_SCREEN_CAPTURE_REGION_BOX_TIME_NAME = "selected_screen_capture_region_box_time";
    private static final String SELECTED_SCREEN_CAPTURE_REGION_NAME = "selected_screen_capture_region";
    private static final String SELECTED_SCREEN_CAPTURE_TYPE_NAME = "selected_screen_capture_type";
    private static final String SELECTED_SCREEN_CAPTURE_TYPE_REGION_TIME_NAME = "selected_screen_capture_type_region_time";
    private static final String TYPE_RECORDING = "recording";
    private static final String TYPE_SCREENSHOT = "screenshot";
    private final Flow customSaveLocationUriString;
    private final Flow isCustomSaveLocationActive;
    private final SecureSettingsRepository secureSettingsRepository;
    public static final Companion Companion = new Companion();
    private static final String DEFAULT_SCREENSHOTS_FOLDER = CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(Environment.DIRECTORY_PICTURES, File.separator, Environment.DIRECTORY_SCREENSHOTS);
    private static final ScreenCaptureType DEFAULT_SCREEN_CAPTURE_TYPE = ScreenCaptureType.SCREENSHOT;
    private static final ScreenCaptureRegion DEFAULT_SCREEN_CAPTURE_REGION = ScreenCaptureRegion.PARTIAL;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.record.largescreen.data.repository.LargeScreenCaptureParametersRepository$getSelectedCaptureRegion$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LargeScreenCaptureParametersRepository.this.getSelectedCaptureRegion(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.record.largescreen.data.repository.LargeScreenCaptureParametersRepository$getSelectedCaptureRegionBox$1, reason: invalid class name and case insensitive filesystem */
    final class C15441 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C15441(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LargeScreenCaptureParametersRepository.this.getSelectedCaptureRegionBox(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.record.largescreen.data.repository.LargeScreenCaptureParametersRepository$getSelectedCaptureType$1, reason: invalid class name and case insensitive filesystem */
    final class C15451 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C15451(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LargeScreenCaptureParametersRepository.this.getSelectedCaptureType(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.record.largescreen.data.repository.LargeScreenCaptureParametersRepository$isSavedTimeExpired$1, reason: invalid class name and case insensitive filesystem */
    final class C15461 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C15461(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            LargeScreenCaptureParametersRepository largeScreenCaptureParametersRepository = LargeScreenCaptureParametersRepository.this;
            Companion companion = LargeScreenCaptureParametersRepository.Companion;
            return largeScreenCaptureParametersRepository.isSavedTimeExpired(null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.record.largescreen.data.repository.LargeScreenCaptureParametersRepository$updateCustomSaveLocationUriString$1, reason: invalid class name and case insensitive filesystem */
    final class C15471 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C15471(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LargeScreenCaptureParametersRepository.this.updateCustomSaveLocationUriString(null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.record.largescreen.data.repository.LargeScreenCaptureParametersRepository$updateSelectedCaptureRegionBoxString$1, reason: invalid class name and case insensitive filesystem */
    final class C15481 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C15481(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LargeScreenCaptureParametersRepository.this.updateSelectedCaptureRegionBoxString(null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.record.largescreen.data.repository.LargeScreenCaptureParametersRepository$updateSelectedCaptureRegionString$1, reason: invalid class name and case insensitive filesystem */
    final class C15491 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C15491(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LargeScreenCaptureParametersRepository.this.updateSelectedCaptureRegionString(null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.record.largescreen.data.repository.LargeScreenCaptureParametersRepository$updateSelectedCaptureTypeString$1, reason: invalid class name and case insensitive filesystem */
    final class C15501 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C15501(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LargeScreenCaptureParametersRepository.this.updateSelectedCaptureTypeString(null, this);
        }
    }

    public LargeScreenCaptureParametersRepository(SecureSettingsRepository secureSettingsRepository, UserRepository userRepository) {
        this.secureSettingsRepository = secureSettingsRepository;
        this.customSaveLocationUriString = FlowKt.distinctUntilChanged(FlowKt.transformLatest(userRepository.selectedUserInfo(), new LargeScreenCaptureParametersRepository$special$$inlined$flatMapLatest$1(this, null)));
        this.isCustomSaveLocationActive = FlowKt.distinctUntilChanged(FlowKt.transformLatest(userRepository.selectedUserInfo(), new LargeScreenCaptureParametersRepository$special$$inlined$flatMapLatest$2(this, null)));
    }

    public static /* synthetic */ void getCustomSaveLocationUriString$annotations() {
    }

    public final Flow getCustomSaveLocationUriString() {
        return this.customSaveLocationUriString;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x005a, code lost:
    
        if (r6 == r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getSelectedCaptureRegion(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.android.systemui.screencapture.record.largescreen.data.repository.LargeScreenCaptureParametersRepository.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.screencapture.record.largescreen.data.repository.LargeScreenCaptureParametersRepository$getSelectedCaptureRegion$1 r0 = (com.android.systemui.screencapture.record.largescreen.data.repository.LargeScreenCaptureParametersRepository.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.screencapture.record.largescreen.data.repository.LargeScreenCaptureParametersRepository$getSelectedCaptureRegion$1 r0 = new com.android.systemui.screencapture.record.largescreen.data.repository.LargeScreenCaptureParametersRepository$getSelectedCaptureRegion$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L37
            if (r2 == r4) goto L33
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r6)
            goto L5d
        L2c:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            r5 = 0
            return r5
        L33:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L45
        L37:
            kotlin.ResultKt.throwOnFailure(r6)
            r0.label = r4
            java.lang.String r6 = "selected_screen_capture_type_region_time"
            java.lang.Object r6 = r5.isSavedTimeExpired(r6, r0)
            if (r6 != r1) goto L45
            goto L5c
        L45:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto L50
            com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureRegion r5 = com.android.systemui.screencapture.record.largescreen.data.repository.LargeScreenCaptureParametersRepository.DEFAULT_SCREEN_CAPTURE_REGION
            return r5
        L50:
            com.android.systemui.shared.settings.data.repository.SecureSettingsRepository r5 = r5.secureSettingsRepository
            r0.label = r3
            java.lang.String r6 = "selected_screen_capture_region"
            java.lang.Object r6 = r5.getString(r6, r0)
            if (r6 != r1) goto L5d
        L5c:
            return r1
        L5d:
            java.lang.String r6 = (java.lang.String) r6
            if (r6 == 0) goto L99
            int r5 = r6.hashCode()
            r0 = -792934015(0xffffffffd0bcc981, float:-2.5338579E10)
            if (r5 == r0) goto L8d
            r0 = 110066619(0x68f7bbb, float:5.3972427E-35)
            if (r5 == r0) goto L81
            r0 = 1388570574(0x52c3e7ce, float:4.2070383E11)
            if (r5 == r0) goto L75
            goto L99
        L75:
            java.lang.String r5 = "app_window"
            boolean r5 = r6.equals(r5)
            if (r5 != 0) goto L7e
            goto L99
        L7e:
            com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureRegion r5 = com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureRegion.APP_WINDOW
            return r5
        L81:
            java.lang.String r5 = "fullscreen"
            boolean r5 = r6.equals(r5)
            if (r5 != 0) goto L8a
            goto L99
        L8a:
            com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureRegion r5 = com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureRegion.FULLSCREEN
            return r5
        L8d:
            java.lang.String r5 = "partial"
            boolean r5 = r6.equals(r5)
            if (r5 != 0) goto L96
            goto L99
        L96:
            com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureRegion r5 = com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureRegion.PARTIAL
            return r5
        L99:
            com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureRegion r5 = com.android.systemui.screencapture.record.largescreen.data.repository.LargeScreenCaptureParametersRepository.DEFAULT_SCREEN_CAPTURE_REGION
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.record.largescreen.data.repository.LargeScreenCaptureParametersRepository.getSelectedCaptureRegion(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0058, code lost:
    
        if (r7 == r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getSelectedCaptureRegionBox(kotlin.coroutines.Continuation r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.android.systemui.screencapture.record.largescreen.data.repository.LargeScreenCaptureParametersRepository.C15441
            if (r0 == 0) goto L13
            r0 = r7
            com.android.systemui.screencapture.record.largescreen.data.repository.LargeScreenCaptureParametersRepository$getSelectedCaptureRegionBox$1 r0 = (com.android.systemui.screencapture.record.largescreen.data.repository.LargeScreenCaptureParametersRepository.C15441) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.screencapture.record.largescreen.data.repository.LargeScreenCaptureParametersRepository$getSelectedCaptureRegionBox$1 r0 = new com.android.systemui.screencapture.record.largescreen.data.repository.LargeScreenCaptureParametersRepository$getSelectedCaptureRegionBox$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L37
            if (r2 == r5) goto L33
            if (r2 != r4) goto L2d
            kotlin.ResultKt.throwOnFailure(r7)
            goto L5b
        L2d:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            return r3
        L33:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L45
        L37:
            kotlin.ResultKt.throwOnFailure(r7)
            r0.label = r5
            java.lang.String r7 = "selected_screen_capture_region_box_time"
            java.lang.Object r7 = r6.isSavedTimeExpired(r7, r0)
            if (r7 != r1) goto L45
            goto L5a
        L45:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L4e
            return r3
        L4e:
            com.android.systemui.shared.settings.data.repository.SecureSettingsRepository r6 = r6.secureSettingsRepository
            r0.label = r4
            java.lang.String r7 = "selected_screen_capture_region_box"
            java.lang.Object r7 = r6.getString(r7, r0)
            if (r7 != r1) goto L5b
        L5a:
            return r1
        L5b:
            java.lang.String r7 = (java.lang.String) r7
            android.graphics.Rect r6 = android.graphics.Rect.unflattenFromString(r7)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.record.largescreen.data.repository.LargeScreenCaptureParametersRepository.getSelectedCaptureRegionBox(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x005a, code lost:
    
        if (r6 == r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getSelectedCaptureType(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.android.systemui.screencapture.record.largescreen.data.repository.LargeScreenCaptureParametersRepository.C15451
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.screencapture.record.largescreen.data.repository.LargeScreenCaptureParametersRepository$getSelectedCaptureType$1 r0 = (com.android.systemui.screencapture.record.largescreen.data.repository.LargeScreenCaptureParametersRepository.C15451) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.screencapture.record.largescreen.data.repository.LargeScreenCaptureParametersRepository$getSelectedCaptureType$1 r0 = new com.android.systemui.screencapture.record.largescreen.data.repository.LargeScreenCaptureParametersRepository$getSelectedCaptureType$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L37
            if (r2 == r4) goto L33
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r6)
            goto L5d
        L2c:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            r5 = 0
            return r5
        L33:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L45
        L37:
            kotlin.ResultKt.throwOnFailure(r6)
            r0.label = r4
            java.lang.String r6 = "selected_screen_capture_type_region_time"
            java.lang.Object r6 = r5.isSavedTimeExpired(r6, r0)
            if (r6 != r1) goto L45
            goto L5c
        L45:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto L50
            com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureType r5 = com.android.systemui.screencapture.record.largescreen.data.repository.LargeScreenCaptureParametersRepository.DEFAULT_SCREEN_CAPTURE_TYPE
            return r5
        L50:
            com.android.systemui.shared.settings.data.repository.SecureSettingsRepository r5 = r5.secureSettingsRepository
            r0.label = r3
            java.lang.String r6 = "selected_screen_capture_type"
            java.lang.Object r6 = r5.getString(r6, r0)
            if (r6 != r1) goto L5d
        L5c:
            return r1
        L5d:
            java.lang.String r6 = (java.lang.String) r6
            java.lang.String r5 = "screenshot"
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r5)
            if (r5 == 0) goto L6a
            com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureType r5 = com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureType.SCREENSHOT
            return r5
        L6a:
            java.lang.String r5 = "recording"
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r5)
            if (r5 == 0) goto L75
            com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureType r5 = com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureType.RECORDING
            return r5
        L75:
            com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureType r5 = com.android.systemui.screencapture.record.largescreen.data.repository.LargeScreenCaptureParametersRepository.DEFAULT_SCREEN_CAPTURE_TYPE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.record.largescreen.data.repository.LargeScreenCaptureParametersRepository.getSelectedCaptureType(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Flow isCustomSaveLocationActive() {
        return this.isCustomSaveLocationActive;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object isSavedTimeExpired(java.lang.String r5, kotlin.coroutines.jvm.internal.ContinuationImpl r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.android.systemui.screencapture.record.largescreen.data.repository.LargeScreenCaptureParametersRepository.C15461
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.screencapture.record.largescreen.data.repository.LargeScreenCaptureParametersRepository$isSavedTimeExpired$1 r0 = (com.android.systemui.screencapture.record.largescreen.data.repository.LargeScreenCaptureParametersRepository.C15461) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.screencapture.record.largescreen.data.repository.LargeScreenCaptureParametersRepository$isSavedTimeExpired$1 r0 = new com.android.systemui.screencapture.record.largescreen.data.repository.LargeScreenCaptureParametersRepository$isSavedTimeExpired$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2d
            java.lang.Object r4 = r0.L$0
            java.lang.String r4 = (java.lang.String) r4
            kotlin.ResultKt.throwOnFailure(r6)
            goto L48
        L2d:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            r4 = 0
            return r4
        L34:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.systemui.shared.settings.data.repository.SecureSettingsRepository r4 = r4.secureSettingsRepository
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r0.L$0 = r6
            r0.label = r3
            java.lang.Object r6 = r4.getString(r5, r0)
            if (r6 != r1) goto L48
            return r1
        L48:
            java.lang.String r6 = (java.lang.String) r6
            if (r6 != 0) goto L51
            java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r4
        L51:
            java.time.Instant r4 = java.time.Instant.parse(r6)     // Catch: java.time.format.DateTimeParseException -> L69
            java.time.Instant r5 = java.time.Instant.now()     // Catch: java.time.format.DateTimeParseException -> L69
            java.time.Duration r4 = java.time.Duration.between(r4, r5)     // Catch: java.time.format.DateTimeParseException -> L69
            long r4 = r4.toMinutes()     // Catch: java.time.format.DateTimeParseException -> L69
            r0 = 10
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r4 <= 0) goto L68
            goto L69
        L68:
            r3 = 0
        L69:
            java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.record.largescreen.data.repository.LargeScreenCaptureParametersRepository.isSavedTimeExpired(java.lang.String, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final Object saveSelectedCaptureRegionBoxTime(Instant instant, Continuation continuation) {
        Object string = this.secureSettingsRepository.setString(SELECTED_SCREEN_CAPTURE_REGION_BOX_TIME_NAME, instant.toString(), continuation);
        return string == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? string : Unit.INSTANCE;
    }

    public final Object saveSelectedCaptureTypeRegionTime(Instant instant, Continuation continuation) {
        Object string = this.secureSettingsRepository.setString(SELECTED_SCREEN_CAPTURE_TYPE_REGION_TIME_NAME, instant.toString(), continuation);
        return string == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? string : Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x009c, code lost:
    
        if (updateIsCustomSaveLocationActive(false, r0) == r1) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00e9, code lost:
    
        if (r8.setString(com.android.systemui.screencapture.record.largescreen.data.repository.LargeScreenCaptureParametersRepository.CUSTOM_SAVE_LOCATION_URI_KEY_NAME, r9, r0) != r1) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object updateCustomSaveLocationUriString(android.net.Uri r9, kotlin.coroutines.Continuation r10) {
        /*
            Method dump skipped, instructions count: 239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.record.largescreen.data.repository.LargeScreenCaptureParametersRepository.updateCustomSaveLocationUriString(android.net.Uri, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object updateIsCustomSaveLocationActive(boolean z, Continuation continuation) {
        Object obj = this.secureSettingsRepository.setBoolean(CUSTOM_SAVE_LOCATION_IS_ACTIVE_KEY_NAME, z, continuation);
        return obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? obj : Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x006b, code lost:
    
        if (saveSelectedCaptureRegionBoxTime(r8, r0) == r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object updateSelectedCaptureRegionBoxString(android.graphics.Rect r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.android.systemui.screencapture.record.largescreen.data.repository.LargeScreenCaptureParametersRepository.C15481
            if (r0 == 0) goto L13
            r0 = r8
            com.android.systemui.screencapture.record.largescreen.data.repository.LargeScreenCaptureParametersRepository$updateSelectedCaptureRegionBoxString$1 r0 = (com.android.systemui.screencapture.record.largescreen.data.repository.LargeScreenCaptureParametersRepository.C15481) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.screencapture.record.largescreen.data.repository.LargeScreenCaptureParametersRepository$updateSelectedCaptureRegionBoxString$1 r0 = new com.android.systemui.screencapture.record.largescreen.data.repository.LargeScreenCaptureParametersRepository$updateSelectedCaptureRegionBoxString$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3f
            if (r2 == r5) goto L37
            if (r2 != r4) goto L31
            java.lang.Object r6 = r0.L$0
            android.graphics.Rect r6 = (android.graphics.Rect) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto L6e
        L31:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            return r3
        L37:
            java.lang.Object r7 = r0.L$0
            android.graphics.Rect r7 = (android.graphics.Rect) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5b
        L3f:
            kotlin.ResultKt.throwOnFailure(r8)
            com.android.systemui.shared.settings.data.repository.SecureSettingsRepository r8 = r6.secureSettingsRepository
            if (r7 == 0) goto L4a
            java.lang.String r3 = r7.flattenToString()
        L4a:
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r2
            r0.label = r5
            java.lang.String r2 = "selected_screen_capture_region_box"
            java.lang.Object r8 = r8.setString(r2, r3, r0)
            if (r8 != r1) goto L5b
            goto L6d
        L5b:
            java.time.Instant r8 = java.time.Instant.now()
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r7
            r0.label = r4
            java.lang.Object r6 = r6.saveSelectedCaptureRegionBoxTime(r8, r0)
            if (r6 != r1) goto L6e
        L6d:
            return r1
        L6e:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.record.largescreen.data.repository.LargeScreenCaptureParametersRepository.updateSelectedCaptureRegionBoxString(android.graphics.Rect, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0091, code lost:
    
        if (saveSelectedCaptureTypeRegionTime(r2, r0) == r1) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object updateSelectedCaptureRegionString(com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureRegion r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.android.systemui.screencapture.record.largescreen.data.repository.LargeScreenCaptureParametersRepository.C15491
            if (r0 == 0) goto L13
            r0 = r8
            com.android.systemui.screencapture.record.largescreen.data.repository.LargeScreenCaptureParametersRepository$updateSelectedCaptureRegionString$1 r0 = (com.android.systemui.screencapture.record.largescreen.data.repository.LargeScreenCaptureParametersRepository.C15491) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.screencapture.record.largescreen.data.repository.LargeScreenCaptureParametersRepository$updateSelectedCaptureRegionString$1 r0 = new com.android.systemui.screencapture.record.largescreen.data.repository.LargeScreenCaptureParametersRepository$updateSelectedCaptureRegionString$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L49
            if (r2 == r5) goto L3b
            if (r2 != r4) goto L35
            java.lang.Object r6 = r0.L$1
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r6 = r0.L$0
            com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureRegion r6 = (com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureRegion) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto L94
        L35:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            return r3
        L3b:
            java.lang.Object r7 = r0.L$1
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r2 = r0.L$0
            com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureRegion r2 = (com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureRegion) r2
            kotlin.ResultKt.throwOnFailure(r8)
            r8 = r7
            r7 = r2
            goto L7b
        L49:
            kotlin.ResultKt.throwOnFailure(r8)
            int r8 = r7.ordinal()
            if (r8 == 0) goto L60
            if (r8 == r5) goto L5d
            if (r8 != r4) goto L59
            java.lang.String r8 = "app_window"
            goto L62
        L59:
            kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m()
            return r3
        L5d:
            java.lang.String r8 = "partial"
            goto L62
        L60:
            java.lang.String r8 = "fullscreen"
        L62:
            com.android.systemui.shared.settings.data.repository.SecureSettingsRepository r2 = r6.secureSettingsRepository
            java.lang.Object r3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r3
            java.lang.Object r3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$1 = r3
            r0.label = r5
            java.lang.String r3 = "selected_screen_capture_region"
            java.lang.Object r2 = r2.setString(r3, r8, r0)
            if (r2 != r1) goto L7b
            goto L93
        L7b:
            java.time.Instant r2 = java.time.Instant.now()
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r7
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$1 = r7
            r0.label = r4
            java.lang.Object r6 = r6.saveSelectedCaptureTypeRegionTime(r2, r0)
            if (r6 != r1) goto L94
        L93:
            return r1
        L94:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.record.largescreen.data.repository.LargeScreenCaptureParametersRepository.updateSelectedCaptureRegionString(com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureRegion, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x008c, code lost:
    
        if (saveSelectedCaptureTypeRegionTime(r2, r0) == r1) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object updateSelectedCaptureTypeString(com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureType r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.android.systemui.screencapture.record.largescreen.data.repository.LargeScreenCaptureParametersRepository.C15501
            if (r0 == 0) goto L13
            r0 = r8
            com.android.systemui.screencapture.record.largescreen.data.repository.LargeScreenCaptureParametersRepository$updateSelectedCaptureTypeString$1 r0 = (com.android.systemui.screencapture.record.largescreen.data.repository.LargeScreenCaptureParametersRepository.C15501) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.screencapture.record.largescreen.data.repository.LargeScreenCaptureParametersRepository$updateSelectedCaptureTypeString$1 r0 = new com.android.systemui.screencapture.record.largescreen.data.repository.LargeScreenCaptureParametersRepository$updateSelectedCaptureTypeString$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L49
            if (r2 == r5) goto L3b
            if (r2 != r4) goto L35
            java.lang.Object r6 = r0.L$1
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r6 = r0.L$0
            com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureType r6 = (com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureType) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto L8f
        L35:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            return r3
        L3b:
            java.lang.Object r7 = r0.L$1
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r2 = r0.L$0
            com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureType r2 = (com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureType) r2
            kotlin.ResultKt.throwOnFailure(r8)
            r8 = r7
            r7 = r2
            goto L76
        L49:
            kotlin.ResultKt.throwOnFailure(r8)
            int r8 = r7.ordinal()
            if (r8 == 0) goto L5b
            if (r8 != r5) goto L57
            java.lang.String r8 = "recording"
            goto L5d
        L57:
            kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m()
            return r3
        L5b:
            java.lang.String r8 = "screenshot"
        L5d:
            com.android.systemui.shared.settings.data.repository.SecureSettingsRepository r2 = r6.secureSettingsRepository
            java.lang.Object r3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r3
            java.lang.Object r3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$1 = r3
            r0.label = r5
            java.lang.String r3 = "selected_screen_capture_type"
            java.lang.Object r2 = r2.setString(r3, r8, r0)
            if (r2 != r1) goto L76
            goto L8e
        L76:
            java.time.Instant r2 = java.time.Instant.now()
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r7
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$1 = r7
            r0.label = r4
            java.lang.Object r6 = r6.saveSelectedCaptureTypeRegionTime(r2, r0)
            if (r6 != r1) goto L8f
        L8e:
            return r1
        L8f:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.record.largescreen.data.repository.LargeScreenCaptureParametersRepository.updateSelectedCaptureTypeString(com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureType, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
