package com.android.systemui.inputmethod.data.repository;

import android.annotation.SuppressLint;
import android.os.UserHandle;
import android.provider.Settings;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import com.android.systemui.inputmethod.data.model.InputMethodModel;
import com.android.systemui.util.settings.SecureSettings;
import com.android.systemui.util.settings.SettingsProxyExt;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class InputMethodRepositoryImpl implements InputMethodRepository {
    private final CoroutineDispatcher backgroundDispatcher;
    private final InputMethodManager inputMethodManager;
    private final SecureSettings secureSettings;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.inputmethod.data.repository.InputMethodRepositoryImpl$enabledInputMethodSubtypes$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InputMethodRepositoryImpl.this.enabledInputMethodSubtypes(null, null, false, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.inputmethod.data.repository.InputMethodRepositoryImpl$enabledInputMethodSubtypes$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $allowsImplicitlyEnabledSubtypes;
        final /* synthetic */ InputMethodInfo $imeInfo;
        final /* synthetic */ UserHandle $user;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(InputMethodInfo inputMethodInfo, boolean z, UserHandle userHandle, Continuation continuation) {
            super(2, continuation);
            this.$imeInfo = inputMethodInfo;
            this.$allowsImplicitlyEnabledSubtypes = z;
            this.$user = userHandle;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return InputMethodRepositoryImpl.this.new AnonymousClass2(this.$imeInfo, this.$allowsImplicitlyEnabledSubtypes, this.$user, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return InputMethodRepositoryImpl.this.inputMethodManager.getEnabledInputMethodSubtypeListAsUser(this.$imeInfo.getId(), this.$allowsImplicitlyEnabledSubtypes, this.$user);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.inputmethod.data.repository.InputMethodRepositoryImpl$enabledInputMethods$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C13451 extends ContinuationImpl {
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C13451(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InputMethodRepositoryImpl.this.enabledInputMethods(null, false, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.inputmethod.data.repository.InputMethodRepositoryImpl$enabledInputMethods$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C13462 extends SuspendLambda implements Function2 {
        final /* synthetic */ UserHandle $user;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C13462(UserHandle userHandle, Continuation continuation) {
            super(2, continuation);
            this.$user = userHandle;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return InputMethodRepositoryImpl.this.new C13462(this.$user, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C13462) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return InputMethodRepositoryImpl.this.inputMethodManager.getEnabledInputMethodListAsUser(this.$user);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.inputmethod.data.repository.InputMethodRepositoryImpl$hideInputMethodPicker$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C13472 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $displayId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C13472(int i, Continuation continuation) {
            super(2, continuation);
            this.$displayId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return InputMethodRepositoryImpl.this.new C13472(this.$displayId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C13472) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            InputMethodRepositoryImpl.this.inputMethodManager.hideInputMethodPickerFromSystem(this.$displayId);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.inputmethod.data.repository.InputMethodRepositoryImpl$selectedInputMethodSubtype$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C13481 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C13481 c13481 = new C13481(2, continuation);
            c13481.L$0 = obj;
            return c13481;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C13481) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
    /* renamed from: com.android.systemui.inputmethod.data.repository.InputMethodRepositoryImpl$selectedInputMethodSubtype$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C13492 extends SuspendLambda implements Function2 {
        final /* synthetic */ UserHandle $user;
        int I$0;
        int I$1;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C13492(UserHandle userHandle, Continuation continuation) {
            super(2, continuation);
            this.$user = userHandle;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return InputMethodRepositoryImpl.this.new C13492(this.$user, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C13492) create((Unit) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Integer numBoxInt;
            int i;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            Object obj2 = null;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                try {
                    numBoxInt = Boxing.boxInt(InputMethodRepositoryImpl.this.secureSettings.getIntForUser("selected_input_method_subtype", this.$user.getIdentifier()));
                } catch (Settings.SettingNotFoundException unused) {
                    numBoxInt = null;
                }
                if (numBoxInt == null) {
                    return null;
                }
                InputMethodRepositoryImpl inputMethodRepositoryImpl = InputMethodRepositoryImpl.this;
                UserHandle userHandle = this.$user;
                int iIntValue = numBoxInt.intValue();
                this.L$0 = SpillingKt.nullOutSpilledVariable(numBoxInt);
                this.I$0 = iIntValue;
                this.I$1 = 0;
                this.label = 1;
                obj = inputMethodRepositoryImpl.selectedInputMethodSubtypes(userHandle, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i = iIntValue;
            } else {
                if (i2 != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i = this.I$0;
                ResultKt.throwOnFailure(obj);
            }
            Iterator it = ((Iterable) obj).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((InputMethodModel.Subtype) next).getSubtypeId() == i) {
                    obj2 = next;
                    break;
                }
            }
            return (InputMethodModel.Subtype) obj2;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.inputmethod.data.repository.InputMethodRepositoryImpl$showInputMethodPicker$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C13502 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $displayId;
        final /* synthetic */ int $entryPoint;
        final /* synthetic */ boolean $showAuxiliarySubtypes;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C13502(boolean z, int i, int i2, Continuation continuation) {
            super(2, continuation);
            this.$showAuxiliarySubtypes = z;
            this.$entryPoint = i;
            this.$displayId = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return InputMethodRepositoryImpl.this.new C13502(this.$showAuxiliarySubtypes, this.$entryPoint, this.$displayId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C13502) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            InputMethodRepositoryImpl.this.inputMethodManager.showInputMethodPickerFromSystem(this.$showAuxiliarySubtypes, this.$entryPoint, this.$displayId);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.inputmethod.data.repository.InputMethodRepositoryImpl$toggleInputMethodPicker$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C13512 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $displayId;
        final /* synthetic */ int $entryPoint;
        final /* synthetic */ boolean $showAuxiliarySubtypes;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C13512(boolean z, int i, int i2, Continuation continuation) {
            super(2, continuation);
            this.$showAuxiliarySubtypes = z;
            this.$entryPoint = i;
            this.$displayId = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return InputMethodRepositoryImpl.this.new C13512(this.$showAuxiliarySubtypes, this.$entryPoint, this.$displayId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C13512) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            InputMethodRepositoryImpl.this.inputMethodManager.toggleInputMethodPickerFromSystem(this.$showAuxiliarySubtypes, this.$entryPoint, this.$displayId);
            return Unit.INSTANCE;
        }
    }

    public InputMethodRepositoryImpl(CoroutineDispatcher coroutineDispatcher, InputMethodManager inputMethodManager, SecureSettings secureSettings) {
        this.backgroundDispatcher = coroutineDispatcher;
        this.inputMethodManager = inputMethodManager;
        this.secureSettings = secureSettings;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object enabledInputMethodSubtypes(android.os.UserHandle r12, android.view.inputmethod.InputMethodInfo r13, boolean r14, kotlin.coroutines.Continuation r15) {
        /*
            r11 = this;
            boolean r0 = r15 instanceof com.android.systemui.inputmethod.data.repository.InputMethodRepositoryImpl.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r15
            com.android.systemui.inputmethod.data.repository.InputMethodRepositoryImpl$enabledInputMethodSubtypes$1 r0 = (com.android.systemui.inputmethod.data.repository.InputMethodRepositoryImpl.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.inputmethod.data.repository.InputMethodRepositoryImpl$enabledInputMethodSubtypes$1 r0 = new com.android.systemui.inputmethod.data.repository.InputMethodRepositoryImpl$enabledInputMethodSubtypes$1
            r0.<init>(r15)
        L18:
            java.lang.Object r15 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L39
            if (r2 != r3) goto L33
            java.lang.Object r11 = r0.L$1
            r13 = r11
            android.view.inputmethod.InputMethodInfo r13 = (android.view.inputmethod.InputMethodInfo) r13
            java.lang.Object r11 = r0.L$0
            android.os.UserHandle r11 = (android.os.UserHandle) r11
            kotlin.ResultKt.throwOnFailure(r15)
            goto L5c
        L33:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r11)
            return r4
        L39:
            kotlin.ResultKt.throwOnFailure(r15)
            kotlinx.coroutines.CoroutineDispatcher r15 = r11.backgroundDispatcher
            com.android.systemui.inputmethod.data.repository.InputMethodRepositoryImpl$enabledInputMethodSubtypes$2 r5 = new com.android.systemui.inputmethod.data.repository.InputMethodRepositoryImpl$enabledInputMethodSubtypes$2
            r10 = 0
            r6 = r11
            r9 = r12
            r7 = r13
            r8 = r14
            r5.<init>(r7, r8, r9, r10)
            java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r0.L$0 = r11
            r0.L$1 = r7
            r0.Z$0 = r8
            r0.label = r3
            java.lang.Object r15 = kotlinx.coroutines.BuildersKt.withContext(r15, r5, r0)
            if (r15 != r1) goto L5b
            return r1
        L5b:
            r13 = r7
        L5c:
            java.lang.Iterable r15 = (java.lang.Iterable) r15
            java.util.ArrayList r11 = new java.util.ArrayList
            r12 = 10
            int r12 = kotlin.collections.CollectionsKt__IterablesKt.collectionSizeOrDefault(r15, r12)
            r11.<init>(r12)
            java.util.Iterator r12 = r15.iterator()
        L6d:
            boolean r14 = r12.hasNext()
            if (r14 == 0) goto Lbc
            java.lang.Object r14 = r12.next()
            android.view.inputmethod.InputMethodSubtype r14 = (android.view.inputmethod.InputMethodSubtype) r14
            int r15 = r14.getIconResId()
            java.lang.Integer r15 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r15)
            int r0 = r15.intValue()
            if (r0 == 0) goto L88
            goto L89
        L88:
            r15 = r4
        L89:
            if (r15 == 0) goto L99
            int r15 = r15.intValue()
            com.android.systemui.inputmethod.data.model.InputMethodModel$SubtypeIcon r0 = new com.android.systemui.inputmethod.data.model.InputMethodModel$SubtypeIcon
            java.lang.String r1 = r13.getPackageName()
            r0.<init>(r15, r1)
            goto L9a
        L99:
            r0 = r4
        L9a:
            int r15 = r14.getSubtypeId()
            boolean r1 = r14.isAuxiliary()
            java.lang.CharSequence r14 = r14.getSubtypeShortLabel()
            java.lang.String r14 = r14.toString()
            if (r14 == 0) goto Lb2
            int r2 = r14.length()
            if (r2 != 0) goto Lb3
        Lb2:
            r14 = r4
        Lb3:
            com.android.systemui.inputmethod.data.model.InputMethodModel$Subtype r2 = new com.android.systemui.inputmethod.data.model.InputMethodModel$Subtype
            r2.<init>(r15, r1, r0, r14)
            r11.add(r2)
            goto L6d
        Lbc:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.inputmethod.data.repository.InputMethodRepositoryImpl.enabledInputMethodSubtypes(android.os.UserHandle, android.view.inputmethod.InputMethodInfo, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.inputmethod.data.repository.InputMethodRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object enabledInputMethods(android.os.UserHandle r6, boolean r7, kotlin.coroutines.Continuation r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.android.systemui.inputmethod.data.repository.InputMethodRepositoryImpl.C13451
            if (r0 == 0) goto L13
            r0 = r8
            com.android.systemui.inputmethod.data.repository.InputMethodRepositoryImpl$enabledInputMethods$1 r0 = (com.android.systemui.inputmethod.data.repository.InputMethodRepositoryImpl.C13451) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.inputmethod.data.repository.InputMethodRepositoryImpl$enabledInputMethods$1 r0 = new com.android.systemui.inputmethod.data.repository.InputMethodRepositoryImpl$enabledInputMethods$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L36
            if (r2 != r4) goto L30
            boolean r7 = r0.Z$0
            java.lang.Object r6 = r0.L$0
            android.os.UserHandle r6 = (android.os.UserHandle) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto L4d
        L30:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L36:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.CoroutineDispatcher r8 = r5.backgroundDispatcher
            com.android.systemui.inputmethod.data.repository.InputMethodRepositoryImpl$enabledInputMethods$2 r2 = new com.android.systemui.inputmethod.data.repository.InputMethodRepositoryImpl$enabledInputMethods$2
            r2.<init>(r6, r3)
            r0.L$0 = r6
            r0.Z$0 = r7
            r0.label = r4
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r8, r2, r0)
            if (r8 != r1) goto L4d
            return r1
        L4d:
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            kotlinx.coroutines.flow.Flow r8 = kotlinx.coroutines.flow.FlowKt.asFlow(r8)
            com.android.systemui.inputmethod.data.repository.InputMethodRepositoryImpl$enabledInputMethods$$inlined$map$1 r0 = new com.android.systemui.inputmethod.data.repository.InputMethodRepositoryImpl$enabledInputMethods$$inlined$map$1
            r0.<init>()
            r0.$this_unsafeTransform$inlined = r8
            r0.$user$inlined = r6
            r0.$fetchSubtypes$inlined = r7
            r0.this$0 = r5
            java.lang.invoke.VarHandle.storeStoreFence()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.inputmethod.data.repository.InputMethodRepositoryImpl.enabledInputMethods(android.os.UserHandle, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.android.systemui.inputmethod.data.repository.InputMethodRepository
    @SuppressLint({"MissingPermission"})
    public Object hideInputMethodPicker(int i, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(this.backgroundDispatcher, new C13472(i, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    @Override // com.android.systemui.inputmethod.data.repository.InputMethodRepository
    public Flow selectedInputMethodSubtype(UserHandle userHandle) {
        return FlowKt.flowOn(FlowKt.mapLatest(FlowKt.onStart(SettingsProxyExt.INSTANCE.observerFlow(this.secureSettings, userHandle.getIdentifier(), "default_input_method", "selected_input_method_subtype"), new C13481(2, null)), new C13492(userHandle, null)), this.backgroundDispatcher);
    }

    @Override // com.android.systemui.inputmethod.data.repository.InputMethodRepository
    public Object selectedInputMethodSubtypes(UserHandle userHandle, Continuation continuation) {
        InputMethodInfo currentInputMethodInfoAsUser = this.inputMethodManager.getCurrentInputMethodInfoAsUser(userHandle);
        return currentInputMethodInfoAsUser == null ? CollectionsKt__CollectionsKt.emptyList() : enabledInputMethodSubtypes(userHandle, currentInputMethodInfoAsUser, false, continuation);
    }

    @Override // com.android.systemui.inputmethod.data.repository.InputMethodRepository
    @SuppressLint({"MissingPermission"})
    public Object showInputMethodPicker(boolean z, int i, int i2, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(this.backgroundDispatcher, new C13502(z, i, i2, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    @Override // com.android.systemui.inputmethod.data.repository.InputMethodRepository
    @SuppressLint({"MissingPermission"})
    public Object toggleInputMethodPicker(boolean z, int i, int i2, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(this.backgroundDispatcher, new C13512(z, i, i2, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }
}
