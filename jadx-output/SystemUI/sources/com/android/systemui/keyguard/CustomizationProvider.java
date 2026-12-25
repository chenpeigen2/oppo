package com.android.systemui.keyguard;

import _COROUTINE.CoroutineDebuggingKt$$ExternalSyntheticOutline0;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.UriMatcher;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.util.Log;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.SystemUIAppComponentFactoryBase;
import com.android.systemui.application.ContentProviderContextAvailableCallback;
import com.android.systemui.application.ContentProviderContextInitializer;
import com.android.systemui.biometrics.domain.interactor.FingerprintPropertyInteractor;
import com.android.systemui.keyguard.ui.preview.KeyguardRemotePreviewManager;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractor;
import com.android.systemui.shared.customization.data.SensorLocation;
import com.android.systemui.shared.customization.data.content.CustomizationProviderContract;
import com.oplus.systemui.qs.slider.detail.data.EarphoneController;
import com.oplusos.keyguard.utils.KgdLogUtil;
import dagger.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CustomizationProvider extends ContentProvider implements ContentProviderContextInitializer {
    public static final int $stable = 8;
    public static final Companion Companion = new Companion();
    private static final int MATCH_CODE_ALL_AFFORDANCES = 2;
    private static final int MATCH_CODE_ALL_FLAGS = 4;
    private static final int MATCH_CODE_ALL_RUNTIME_VALUES = 5;
    private static final int MATCH_CODE_ALL_SELECTIONS = 3;
    private static final int MATCH_CODE_ALL_SLOTS = 1;
    private static final String TAG = "KeyguardQuickAffordanceProvider";
    private ContentProviderContextAvailableCallback contextAvailableCallback;
    public Lazy fingerprintPropertyInteractor;
    private final Lazy interactor = CustomizationProvider$interactor$1.INSTANCE;
    public CoroutineDispatcher mainDispatcher;
    public Lazy previewManager;
    public Lazy shadeModeInteractor;
    private final UriMatcher uriMatcher;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.CustomizationProvider$delete$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ String[] $selectionArgs;
        final /* synthetic */ Uri $uri;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Uri uri, String[] strArr, Continuation continuation) {
            super(2, continuation);
            this.$uri = uri;
            this.$selectionArgs = strArr;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CustomizationProvider.this.new AnonymousClass1(this.$uri, this.$selectionArgs, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            CustomizationProvider customizationProvider = CustomizationProvider.this;
            Uri uri = this.$uri;
            String[] strArr = this.$selectionArgs;
            this.label = 1;
            Object objDeleteSelection = customizationProvider.deleteSelection(uri, strArr, this);
            return objDeleteSelection == coroutine_suspended ? coroutine_suspended : objDeleteSelection;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.CustomizationProvider$deleteSelection$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C13731 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C13731(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CustomizationProvider.this.deleteSelection(null, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.CustomizationProvider$insert$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C13741 extends SuspendLambda implements Function2 {
        final /* synthetic */ ContentValues $values;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C13741(ContentValues contentValues, Continuation continuation) {
            super(2, continuation);
            this.$values = contentValues;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CustomizationProvider.this.new C13741(this.$values, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C13741) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            CustomizationProvider customizationProvider = CustomizationProvider.this;
            ContentValues contentValues = this.$values;
            this.label = 1;
            Object objInsertSelection = customizationProvider.insertSelection(contentValues, this);
            return objInsertSelection == coroutine_suspended ? coroutine_suspended : objInsertSelection;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.CustomizationProvider$insertSelection$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C13751 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C13751(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CustomizationProvider.this.insertSelection(null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.CustomizationProvider$query$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C13761 extends SuspendLambda implements Function2 {
        final /* synthetic */ Uri $uri;
        int label;
        final /* synthetic */ CustomizationProvider this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C13761(Uri uri, CustomizationProvider customizationProvider, Continuation continuation) {
            super(2, continuation);
            this.$uri = uri;
            this.this$0 = customizationProvider;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C13761(this.$uri, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C13761) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:25:0x006b, code lost:
        
            if (r9 == r0) goto L41;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x0079, code lost:
        
            if (r9 == r0) goto L41;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x0087, code lost:
        
            if (r9 == r0) goto L41;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x0095, code lost:
        
            if (r9 == r0) goto L41;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r8.label
                r2 = 0
                r3 = 4
                r4 = 3
                r5 = 2
                r6 = 1
                if (r1 == 0) goto L2c
                if (r1 == r6) goto L28
                if (r1 == r5) goto L23
                if (r1 == r4) goto L1f
                if (r1 != r3) goto L19
                kotlin.ResultKt.throwOnFailure(r9)
                goto L6e
            L19:
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
                return r2
            L1f:
                kotlin.ResultKt.throwOnFailure(r9)
                goto L7c
            L23:
                kotlin.ResultKt.throwOnFailure(r9)
                goto L98
            L28:
                kotlin.ResultKt.throwOnFailure(r9)
                goto L8a
            L2c:
                kotlin.ResultKt.throwOnFailure(r9)
                android.net.Uri r9 = r8.$uri
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r7 = "query in: "
                r1.<init>(r7)
                r1.append(r9)
                java.lang.String r9 = r1.toString()
                java.lang.String r1 = "KeyguardQuickAffordanceProvider"
                com.oplusos.keyguard.utils.KgdLogUtil.i(r1, r9)
                com.android.systemui.keyguard.CustomizationProvider r9 = r8.this$0
                android.content.UriMatcher r9 = com.android.systemui.keyguard.CustomizationProvider.access$getUriMatcher$p(r9)
                android.net.Uri r1 = r8.$uri
                int r9 = r9.match(r1)
                if (r9 == r6) goto L8d
                if (r9 == r5) goto L7f
                if (r9 == r4) goto L71
                if (r9 == r3) goto L63
                r0 = 5
                if (r9 == r0) goto L5c
                return r2
            L5c:
                com.android.systemui.keyguard.CustomizationProvider r8 = r8.this$0
                android.database.Cursor r8 = com.android.systemui.keyguard.CustomizationProvider.access$queryRuntimeValues(r8)
                return r8
            L63:
                com.android.systemui.keyguard.CustomizationProvider r9 = r8.this$0
                r8.label = r3
                java.lang.Object r9 = com.android.systemui.keyguard.CustomizationProvider.access$queryFlags(r9, r8)
                if (r9 != r0) goto L6e
                goto L97
            L6e:
                android.database.Cursor r9 = (android.database.Cursor) r9
                return r9
            L71:
                com.android.systemui.keyguard.CustomizationProvider r9 = r8.this$0
                r8.label = r4
                java.lang.Object r9 = com.android.systemui.keyguard.CustomizationProvider.access$querySelections(r9, r8)
                if (r9 != r0) goto L7c
                goto L97
            L7c:
                android.database.Cursor r9 = (android.database.Cursor) r9
                return r9
            L7f:
                com.android.systemui.keyguard.CustomizationProvider r9 = r8.this$0
                r8.label = r6
                java.lang.Object r9 = com.android.systemui.keyguard.CustomizationProvider.access$queryAffordances(r9, r8)
                if (r9 != r0) goto L8a
                goto L97
            L8a:
                android.database.Cursor r9 = (android.database.Cursor) r9
                return r9
            L8d:
                com.android.systemui.keyguard.CustomizationProvider r9 = r8.this$0
                r8.label = r5
                java.lang.Object r9 = com.android.systemui.keyguard.CustomizationProvider.access$querySlots(r9, r8)
                if (r9 != r0) goto L98
            L97:
                return r0
            L98:
                android.database.Cursor r9 = (android.database.Cursor) r9
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.CustomizationProvider.C13761.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.CustomizationProvider$queryAffordances$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C13771 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C13771(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CustomizationProvider.this.queryAffordances(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.CustomizationProvider$queryFlags$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C13781 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C13781(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CustomizationProvider.this.queryFlags(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.CustomizationProvider$querySelections$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C13791 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C13791(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CustomizationProvider.this.querySelections(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.CustomizationProvider$querySlots$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C13801 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C13801(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CustomizationProvider.this.querySlots(this);
        }
    }

    public CustomizationProvider() {
        UriMatcher uriMatcher = new UriMatcher(-1);
        CustomizationProviderContract.LockScreenQuickAffordances lockScreenQuickAffordances = CustomizationProviderContract.LockScreenQuickAffordances.INSTANCE;
        uriMatcher.addURI(CustomizationProviderContract.AUTHORITY, lockScreenQuickAffordances.qualifiedTablePath(CustomizationProviderContract.LockScreenQuickAffordances.SlotTable.TABLE_NAME), 1);
        uriMatcher.addURI(CustomizationProviderContract.AUTHORITY, lockScreenQuickAffordances.qualifiedTablePath(CustomizationProviderContract.LockScreenQuickAffordances.AffordanceTable.TABLE_NAME), 2);
        uriMatcher.addURI(CustomizationProviderContract.AUTHORITY, lockScreenQuickAffordances.qualifiedTablePath(CustomizationProviderContract.LockScreenQuickAffordances.SelectionTable.TABLE_NAME), 3);
        uriMatcher.addURI(CustomizationProviderContract.AUTHORITY, CustomizationProviderContract.FlagsTable.TABLE_NAME, 4);
        uriMatcher.addURI(CustomizationProviderContract.AUTHORITY, CustomizationProviderContract.RuntimeValuesTable.TABLE_NAME, 5);
        this.uriMatcher = uriMatcher;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object deleteSelection(android.net.Uri r8, java.lang.String[] r9, kotlin.coroutines.Continuation r10) {
        /*
            Method dump skipped, instructions count: 237
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.CustomizationProvider.deleteSelection(android.net.Uri, java.lang.String[], kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ void getMainDispatcher$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object insertSelection(android.content.ContentValues r7, kotlin.coroutines.Continuation r8) {
        /*
            Method dump skipped, instructions count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.CustomizationProvider.insertSelection(android.content.ContentValues, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object queryAffordances(kotlin.coroutines.Continuation r14) {
        /*
            r13 = this;
            boolean r0 = r14 instanceof com.android.systemui.keyguard.CustomizationProvider.C13771
            if (r0 == 0) goto L13
            r0 = r14
            com.android.systemui.keyguard.CustomizationProvider$queryAffordances$1 r0 = (com.android.systemui.keyguard.CustomizationProvider.C13771) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.keyguard.CustomizationProvider$queryAffordances$1 r0 = new com.android.systemui.keyguard.CustomizationProvider$queryAffordances$1
            r0.<init>(r14)
        L18:
            java.lang.Object r14 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 != r4) goto L32
            java.lang.Object r13 = r0.L$1
            android.database.MatrixCursor r13 = (android.database.MatrixCursor) r13
            java.lang.Object r0 = r0.L$0
            android.database.MatrixCursor r0 = (android.database.MatrixCursor) r0
            kotlin.ResultKt.throwOnFailure(r14)
            goto L6f
        L32:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r13)
            return r3
        L38:
            kotlin.ResultKt.throwOnFailure(r14)
            android.database.MatrixCursor r14 = new android.database.MatrixCursor
            java.lang.String r11 = "enablement_action_intent"
            java.lang.String r12 = "configure_intent"
            java.lang.String r5 = "id"
            java.lang.String r6 = "name"
            java.lang.String r7 = "icon"
            java.lang.String r8 = "is_enabled"
            java.lang.String r9 = "enablement_explanation"
            java.lang.String r10 = "enablement_action_text"
            java.lang.String[] r2 = new java.lang.String[]{r5, r6, r7, r8, r9, r10, r11, r12}
            r14.<init>(r2)
            dagger.Lazy r13 = r13.interactor
            java.lang.Object r13 = r13.get()
            com.android.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractorEx r13 = (com.android.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractorEx) r13
            r0.L$0 = r14
            r0.L$1 = r14
            r2 = 0
            r0.I$0 = r2
            r0.label = r4
            java.lang.Object r13 = r13.getAffordancePickerRepresentations(r0)
            if (r13 != r1) goto L6c
            return r1
        L6c:
            r0 = r14
            r14 = r13
            r13 = r0
        L6f:
            java.lang.Iterable r14 = (java.lang.Iterable) r14
            java.util.Iterator r14 = r14.iterator()
        L75:
            boolean r1 = r14.hasNext()
            if (r1 == 0) goto Lc1
            java.lang.Object r1 = r14.next()
            com.android.systemui.keyguard.shared.model.KeyguardQuickAffordancePickerRepresentation r1 = (com.android.systemui.keyguard.shared.model.KeyguardQuickAffordancePickerRepresentation) r1
            java.lang.String r5 = r1.getId()
            java.lang.String r6 = r1.getName()
            int r2 = r1.getIconResourceId()
            java.lang.Integer r7 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r2)
            boolean r2 = r1.isEnabled
            java.lang.Integer r8 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r2)
            java.lang.String r9 = r1.getExplanation()
            java.lang.String r10 = r1.getActionText()
            android.content.Intent r2 = r1.getActionIntent()
            if (r2 == 0) goto Lab
            java.lang.String r2 = r2.toUri(r4)
            r11 = r2
            goto Lac
        Lab:
            r11 = r3
        Lac:
            android.content.Intent r1 = r1.getConfigureIntent()
            if (r1 == 0) goto Lb8
            java.lang.String r1 = r1.toUri(r4)
            r12 = r1
            goto Lb9
        Lb8:
            r12 = r3
        Lb9:
            java.lang.Object[] r1 = new java.lang.Object[]{r5, r6, r7, r8, r9, r10, r11, r12}
            r13.addRow(r1)
            goto L75
        Lc1:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.CustomizationProvider.queryAffordances(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object queryFlags(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.android.systemui.keyguard.CustomizationProvider.C13781
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.keyguard.CustomizationProvider$queryFlags$1 r0 = (com.android.systemui.keyguard.CustomizationProvider.C13781) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.keyguard.CustomizationProvider$queryFlags$1 r0 = new com.android.systemui.keyguard.CustomizationProvider$queryFlags$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L31
            java.lang.Object r5 = r0.L$1
            android.database.MatrixCursor r5 = (android.database.MatrixCursor) r5
            java.lang.Object r0 = r0.L$0
            android.database.MatrixCursor r0 = (android.database.MatrixCursor) r0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L64
        L31:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            r5 = 0
            return r5
        L38:
            kotlin.ResultKt.throwOnFailure(r6)
            android.database.MatrixCursor r6 = new android.database.MatrixCursor
            java.lang.String r2 = "name"
            java.lang.String r4 = "value"
            java.lang.String[] r2 = new java.lang.String[]{r2, r4}
            r6.<init>(r2)
            dagger.Lazy r5 = r5.interactor
            java.lang.Object r5 = r5.get()
            com.android.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractorEx r5 = (com.android.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractorEx) r5
            r0.L$0 = r6
            r0.L$1 = r6
            r2 = 0
            r0.I$0 = r2
            r0.label = r3
            java.lang.Object r5 = r5.getPickerFlags(r0)
            if (r5 != r1) goto L61
            return r1
        L61:
            r0 = r6
            r6 = r5
            r5 = r0
        L64:
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
        L6a:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L8a
            java.lang.Object r1 = r6.next()
            com.android.systemui.keyguard.shared.model.KeyguardPickerFlag r1 = (com.android.systemui.keyguard.shared.model.KeyguardPickerFlag) r1
            java.lang.String r2 = r1.getName()
            boolean r1 = r1.getValue()
            java.lang.Integer r1 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r2, r1}
            r5.addRow(r1)
            goto L6a
        L8a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.CustomizationProvider.queryFlags(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Cursor queryRuntimeValues() {
        SensorLocation sensorLocation = ((Boolean) ((FingerprintPropertyInteractor) getFingerprintPropertyInteractor().get()).isUdfps().getValue()).booleanValue() ? (SensorLocation) ((FingerprintPropertyInteractor) getFingerprintPropertyInteractor().get()).getSensorLocation().getValue() : null;
        MatrixCursor matrixCursor = new MatrixCursor(new String[]{EarphoneController.COLUMN_NAME, "value"});
        matrixCursor.addRow(new Object[]{CustomizationProviderContract.RuntimeValuesTable.KEY_IS_SHADE_LAYOUT_WIDE, Integer.valueOf(!((Boolean) ((ShadeModeInteractor) getShadeModeInteractor().get()).isFullWidthShade().getValue()).booleanValue() ? 1 : 0)});
        matrixCursor.addRow(new String[]{CustomizationProviderContract.RuntimeValuesTable.KEY_UDFPS_LOCATION, sensorLocation != null ? sensorLocation.encode() : null});
        return matrixCursor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object querySelections(kotlin.coroutines.Continuation r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.android.systemui.keyguard.CustomizationProvider.C13791
            if (r0 == 0) goto L13
            r0 = r7
            com.android.systemui.keyguard.CustomizationProvider$querySelections$1 r0 = (com.android.systemui.keyguard.CustomizationProvider.C13791) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.keyguard.CustomizationProvider$querySelections$1 r0 = new com.android.systemui.keyguard.CustomizationProvider$querySelections$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L31
            java.lang.Object r6 = r0.L$1
            android.database.MatrixCursor r6 = (android.database.MatrixCursor) r6
            java.lang.Object r0 = r0.L$0
            android.database.MatrixCursor r0 = (android.database.MatrixCursor) r0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L66
        L31:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            r6 = 0
            return r6
        L38:
            kotlin.ResultKt.throwOnFailure(r7)
            android.database.MatrixCursor r7 = new android.database.MatrixCursor
            java.lang.String r2 = "affordance_id"
            java.lang.String r4 = "affordance_name"
            java.lang.String r5 = "slot_id"
            java.lang.String[] r2 = new java.lang.String[]{r5, r2, r4}
            r7.<init>(r2)
            dagger.Lazy r6 = r6.interactor
            java.lang.Object r6 = r6.get()
            com.android.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractorEx r6 = (com.android.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractorEx) r6
            r0.L$0 = r7
            r0.L$1 = r7
            r2 = 0
            r0.I$0 = r2
            r0.label = r3
            java.lang.Object r6 = r6.getSelections(r0)
            if (r6 != r1) goto L63
            return r1
        L63:
            r0 = r7
            r7 = r6
            r6 = r0
        L66:
            java.util.Map r7 = (java.util.Map) r7
            java.util.Set r7 = r7.entrySet()
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.Iterator r7 = r7.iterator()
        L72:
            boolean r1 = r7.hasNext()
            if (r1 == 0) goto Lac
            java.lang.Object r1 = r7.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r1 = r1.getValue()
            java.util.List r1 = (java.util.List) r1
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        L90:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L72
            java.lang.Object r3 = r1.next()
            com.android.systemui.keyguard.shared.model.KeyguardQuickAffordancePickerRepresentation r3 = (com.android.systemui.keyguard.shared.model.KeyguardQuickAffordancePickerRepresentation) r3
            java.lang.String r4 = r3.getId()
            java.lang.String r3 = r3.getName()
            java.lang.String[] r3 = new java.lang.String[]{r2, r4, r3}
            r6.addRow(r3)
            goto L90
        Lac:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.CustomizationProvider.querySelections(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object querySlots(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.android.systemui.keyguard.CustomizationProvider.C13801
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.keyguard.CustomizationProvider$querySlots$1 r0 = (com.android.systemui.keyguard.CustomizationProvider.C13801) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.keyguard.CustomizationProvider$querySlots$1 r0 = new com.android.systemui.keyguard.CustomizationProvider$querySlots$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L31
            java.lang.Object r5 = r0.L$1
            android.database.MatrixCursor r5 = (android.database.MatrixCursor) r5
            java.lang.Object r0 = r0.L$0
            android.database.MatrixCursor r0 = (android.database.MatrixCursor) r0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L63
        L31:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            r5 = 0
            return r5
        L38:
            kotlin.ResultKt.throwOnFailure(r6)
            android.database.MatrixCursor r6 = new android.database.MatrixCursor
            java.lang.String r2 = "id"
            java.lang.String r4 = "capacity"
            java.lang.String[] r2 = new java.lang.String[]{r2, r4}
            r6.<init>(r2)
            dagger.Lazy r5 = r5.interactor
            java.lang.Object r5 = r5.get()
            com.android.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractorEx r5 = (com.android.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractorEx) r5
            r0.L$0 = r6
            r0.L$1 = r6
            r2 = 0
            r0.I$0 = r2
            r0.label = r3
            java.lang.Object r5 = r5.getSlotPickerRepresentations(r0)
            if (r5 != r1) goto L60
            return r1
        L60:
            r0 = r6
            r6 = r5
            r5 = r0
        L63:
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
        L69:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L89
            java.lang.Object r1 = r6.next()
            com.android.systemui.keyguard.shared.model.KeyguardSlotPickerRepresentation r1 = (com.android.systemui.keyguard.shared.model.KeyguardSlotPickerRepresentation) r1
            java.lang.String r2 = r1.getId()
            int r1 = r1.getMaxSelectedAffordances()
            java.lang.Integer r1 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r2, r1}
            r5.addRow(r1)
            goto L69
        L89:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.CustomizationProvider.querySlots(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // android.content.ContentProvider
    public void attachInfo(Context context, ProviderInfo providerInfo) {
        KgdLogUtil.i(TAG, "attachInfo context: " + context);
        ContentProviderContextAvailableCallback contentProviderContextAvailableCallback = this.contextAvailableCallback;
        if (contentProviderContextAvailableCallback != null) {
            if (context == null) {
                Path$$ExternalSyntheticBUOutline0.m$1("Required value was null.");
                return;
            }
            ((SystemUIAppComponentFactoryBase.C11771) contentProviderContextAvailableCallback).onContextAvailable(context);
        }
        super.attachInfo(context, providerInfo);
    }

    @Override // android.content.ContentProvider
    public Bundle call(String str, String str2, Bundle bundle) {
        if (requireContext().checkPermission("android.permission.BIND_WALLPAPER", Binder.getCallingPid(), Binder.getCallingUid()) == 0) {
            return ((KeyguardRemotePreviewManager) getPreviewManager().get()).preview(bundle);
        }
        return null;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        if (this.uriMatcher.match(uri) == 3) {
            return ((Number) CoroutineTracingKt.runBlockingTraced("KeyguardQuickAffordanceProvider#delete", getMainDispatcher(), new AnonymousClass1(uri, strArr, null))).intValue();
        }
        throw new UnsupportedOperationException();
    }

    public final Lazy getFingerprintPropertyInteractor() {
        Lazy lazy = this.fingerprintPropertyInteractor;
        if (lazy != null) {
            return lazy;
        }
        return null;
    }

    public final Lazy getInteractor() {
        return this.interactor;
    }

    public final CoroutineDispatcher getMainDispatcher() {
        CoroutineDispatcher coroutineDispatcher = this.mainDispatcher;
        if (coroutineDispatcher != null) {
            return coroutineDispatcher;
        }
        return null;
    }

    public final Lazy getPreviewManager() {
        Lazy lazy = this.previewManager;
        if (lazy != null) {
            return lazy;
        }
        return null;
    }

    public final Lazy getShadeModeInteractor() {
        Lazy lazy = this.shadeModeInteractor;
        if (lazy != null) {
            return lazy;
        }
        return null;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        int iMatch = this.uriMatcher.match(uri);
        String str = (iMatch == 1 || iMatch == 2 || iMatch == 3 || iMatch == 4 || iMatch == 5) ? "vnd.android.cursor.dir/vnd." : null;
        int iMatch2 = this.uriMatcher.match(uri);
        String strQualifiedTablePath = iMatch2 != 1 ? iMatch2 != 2 ? iMatch2 != 3 ? iMatch2 != 4 ? iMatch2 != 5 ? null : CustomizationProviderContract.RuntimeValuesTable.TABLE_NAME : CustomizationProviderContract.FlagsTable.TABLE_NAME : CustomizationProviderContract.LockScreenQuickAffordances.INSTANCE.qualifiedTablePath(CustomizationProviderContract.LockScreenQuickAffordances.SelectionTable.TABLE_NAME) : CustomizationProviderContract.LockScreenQuickAffordances.INSTANCE.qualifiedTablePath(CustomizationProviderContract.LockScreenQuickAffordances.AffordanceTable.TABLE_NAME) : CustomizationProviderContract.LockScreenQuickAffordances.INSTANCE.qualifiedTablePath(CustomizationProviderContract.LockScreenQuickAffordances.SlotTable.TABLE_NAME);
        if (str == null || strQualifiedTablePath == null) {
            return null;
        }
        return CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(str, "com.android.systemui.customization.", strQualifiedTablePath);
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        if (this.uriMatcher.match(uri) == 3) {
            return (Uri) CoroutineTracingKt.runBlockingTraced("KeyguardQuickAffordanceProvider#insert", getMainDispatcher(), new C13741(contentValues, null));
        }
        throw new UnsupportedOperationException();
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return (Cursor) CoroutineTracingKt.runBlockingTraced("KeyguardQuickAffordanceProvider#query", getMainDispatcher(), new C13761(uri, this, null));
    }

    @Override // com.android.systemui.application.ContentProviderContextInitializer
    public void setContextAvailableCallback(ContentProviderContextAvailableCallback contentProviderContextAvailableCallback) {
        KgdLogUtil.i(TAG, "setContextAvailableCallback callback: " + contentProviderContextAvailableCallback);
        this.contextAvailableCallback = contentProviderContextAvailableCallback;
    }

    public final void setFingerprintPropertyInteractor(Lazy lazy) {
        this.fingerprintPropertyInteractor = lazy;
    }

    public final void setMainDispatcher(CoroutineDispatcher coroutineDispatcher) {
        this.mainDispatcher = coroutineDispatcher;
    }

    public final void setPreviewManager(Lazy lazy) {
        this.previewManager = lazy;
    }

    public final void setShadeModeInteractor(Lazy lazy) {
        this.shadeModeInteractor = lazy;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        Log.e(TAG, "Update is not supported!");
        return 0;
    }
}
