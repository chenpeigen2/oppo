package com.android.systemui.topwindoweffects.data.repository;

import android.app.role.RoleManager;
import android.content.Context;
import android.content.SharedPreferences;
import com.android.systemui.biometrics.BiometricMessageDeferral$$ExternalSyntheticOutline0;
import com.android.systemui.broadcast.ActionReceiver$$ExternalSyntheticOutline1;
import com.android.systemui.topwindoweffects.data.repository.InvocationEffectPreferences;
import com.android.systemui.user.data.model.SelectedUserModel;
import com.android.systemui.user.data.repository.UserRepository;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class InvocationEffectPreferencesImpl implements InvocationEffectPreferences {
    public static final Companion Companion = new Companion();
    public static final String INVOCATION_EFFECT_ANIMATION_IN_DURATION_PADDING_MS = "invocation_effect_animation_in_duration_padding_ms";
    public static final String INVOCATION_EFFECT_ANIMATION_OUT_DURATION_MS = "invocation_effect_animation_out_duration_ms";
    public static final String IS_INVOCATION_EFFECT_ENABLED_BY_ASSISTANT = "is_invocation_effect_enabled";
    public static final String PERSISTED_FOR_ASSISTANT_PREFERENCE = "persisted_for_assistant";
    public static final String PERSISTED_FOR_USER_PREFERENCE = "persisted_for_user";
    private static final String SHARED_PREFERENCES_FILE_NAME = "assistant_invocation_effect_preferences";
    private static final String TAG = "InvocationEffectPreferences";
    private String activeAssistant;
    public int activeUser;
    private final Flow activeUserOrAssistantChanged;
    private final CoroutineScope bgScope;
    private final CoroutineContext coroutineContext;
    private final StateFlow isInvocationEffectEnabledByAssistant;
    private final Lazy sharedPreferences$delegate;
    private final UserRepository userRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public static /* synthetic */ void getPERSISTED_FOR_ASSISTANT_PREFERENCE$annotations() {
        }

        public static /* synthetic */ void getPERSISTED_FOR_USER_PREFERENCE$annotations() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.topwindoweffects.data.repository.InvocationEffectPreferencesImpl$isInvocationEffectEnabledByAssistant$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = InvocationEffectPreferencesImpl.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope = (ProducerScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            int i2 = 1;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                InvocationEffectPreferencesImpl invocationEffectPreferencesImpl = InvocationEffectPreferencesImpl.this;
                InvocationEffectPreferencesImpl$isInvocationEffectEnabledByAssistant$1$listener$1 invocationEffectPreferencesImpl$isInvocationEffectEnabledByAssistant$1$listener$1 = new InvocationEffectPreferencesImpl$isInvocationEffectEnabledByAssistant$1$listener$1();
                invocationEffectPreferencesImpl$isInvocationEffectEnabledByAssistant$1$listener$1.$$this$conflatedCallbackFlow = producerScope;
                invocationEffectPreferencesImpl$isInvocationEffectEnabledByAssistant$1$listener$1.this$0 = invocationEffectPreferencesImpl;
                VarHandle.storeStoreFence();
                invocationEffectPreferencesImpl.registerOnChangeListener(invocationEffectPreferencesImpl$isInvocationEffectEnabledByAssistant$1$listener$1);
                InvocationEffectPreferencesImpl invocationEffectPreferencesImpl2 = InvocationEffectPreferencesImpl.this;
                InvocationEffectPreferencesImpl$activeUserOrAssistantChanged$1$$ExternalSyntheticLambda0 invocationEffectPreferencesImpl$activeUserOrAssistantChanged$1$$ExternalSyntheticLambda0 = new InvocationEffectPreferencesImpl$activeUserOrAssistantChanged$1$$ExternalSyntheticLambda0(i2);
                invocationEffectPreferencesImpl$activeUserOrAssistantChanged$1$$ExternalSyntheticLambda0.f$0 = invocationEffectPreferencesImpl2;
                invocationEffectPreferencesImpl$activeUserOrAssistantChanged$1$$ExternalSyntheticLambda0.f$1 = invocationEffectPreferencesImpl$isInvocationEffectEnabledByAssistant$1$listener$1;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(invocationEffectPreferencesImpl$isInvocationEffectEnabledByAssistant$1$listener$1);
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, invocationEffectPreferencesImpl$activeUserOrAssistantChanged$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.topwindoweffects.data.repository.InvocationEffectPreferencesImpl$isInvocationEffectEnabledByAssistant$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return InvocationEffectPreferencesImpl.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((AnonymousClass2) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(InvocationEffectPreferencesImpl.this.m6883isInvocationEffectEnabledByAssistant());
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.topwindoweffects.data.repository.InvocationEffectPreferencesImpl$setInvocationEffectConfig$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final class C16901 extends SuspendLambda implements Function2 {
        final /* synthetic */ InvocationEffectPreferences.Config $config;
        final /* synthetic */ boolean $saveActiveUserAndAssistant;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16901(boolean z, InvocationEffectPreferences.Config config, Continuation continuation) {
            super(2, continuation);
            this.$saveActiveUserAndAssistant = z;
            this.$config = config;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return InvocationEffectPreferencesImpl.this.new C16901(this.$saveActiveUserAndAssistant, this.$config, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C16901) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            SharedPreferences sharedPreferences = InvocationEffectPreferencesImpl.this.getSharedPreferences();
            boolean z = this.$saveActiveUserAndAssistant;
            InvocationEffectPreferencesImpl invocationEffectPreferencesImpl = InvocationEffectPreferencesImpl.this;
            InvocationEffectPreferences.Config config = this.$config;
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            if (z) {
                editorEdit.putString(InvocationEffectPreferencesImpl.PERSISTED_FOR_ASSISTANT_PREFERENCE, invocationEffectPreferencesImpl.activeAssistant);
                editorEdit.putInt(InvocationEffectPreferencesImpl.PERSISTED_FOR_USER_PREFERENCE, invocationEffectPreferencesImpl.activeUser);
            }
            if (config.isEnabled != invocationEffectPreferencesImpl.isInvocationEffectEnabledInPreferences()) {
                editorEdit.putBoolean(InvocationEffectPreferencesImpl.IS_INVOCATION_EFFECT_ENABLED_BY_ASSISTANT, config.isEnabled);
            }
            if (config.getInwardsEffectDurationPadding() != invocationEffectPreferencesImpl.getInwardAnimationPaddingDurationMillis()) {
                long inwardsEffectDurationPadding = config.getInwardsEffectDurationPadding();
                editorEdit.putLong(InvocationEffectPreferencesImpl.INVOCATION_EFFECT_ANIMATION_IN_DURATION_PADDING_MS, (0 > inwardsEffectDurationPadding || inwardsEffectDurationPadding >= 1001) ? 450L : config.getInwardsEffectDurationPadding());
            }
            if (config.getOutwardsEffectDuration() != invocationEffectPreferencesImpl.getOutwardAnimationDurationMillis()) {
                long outwardsEffectDuration = config.getOutwardsEffectDuration();
                editorEdit.putLong(InvocationEffectPreferencesImpl.INVOCATION_EFFECT_ANIMATION_OUT_DURATION_MS, (100 > outwardsEffectDuration || outwardsEffectDuration >= 1001) ? 400L : config.getOutwardsEffectDuration());
            }
            editorEdit.apply();
            return Unit.INSTANCE;
        }
    }

    public InvocationEffectPreferencesImpl(Context context, CoroutineScope coroutineScope, UserRepository userRepository, RoleManager roleManager, Executor executor, CoroutineContext coroutineContext) {
        this.bgScope = coroutineScope;
        this.userRepository = userRepository;
        this.coroutineContext = coroutineContext;
        InvocationEffectPreferencesImpl$$ExternalSyntheticLambda0 invocationEffectPreferencesImpl$$ExternalSyntheticLambda0 = new InvocationEffectPreferencesImpl$$ExternalSyntheticLambda0();
        invocationEffectPreferencesImpl$$ExternalSyntheticLambda0.f$0 = context;
        VarHandle.storeStoreFence();
        this.sharedPreferences$delegate = LazyKt__LazyJVMKt.lazy(invocationEffectPreferencesImpl$$ExternalSyntheticLambda0);
        this.activeUser = ((SelectedUserModel) userRepository.getSelectedUser().getValue()).getUserInfo().getUserHandle().getIdentifier();
        String str = (String) CollectionsKt___CollectionsKt.firstOrNull(roleManager.getRoleHoldersAsUser("android.app.role.ASSISTANT", ((SelectedUserModel) userRepository.getSelectedUser().getValue()).getUserInfo().getUserHandle()));
        this.activeAssistant = str == null ? "" : str;
        Flow flowFlowCombine = FlowKt.flowCombine(FlowKt.flowOn(FlowConflatedKt.conflatedCallbackFlow(new InvocationEffectPreferencesImpl$activeUserOrAssistantChanged$1(roleManager, executor, this, null)), coroutineContext), userRepository.getSelectedUser(), new InvocationEffectPreferencesImpl$activeUserOrAssistantChanged$2(this, roleManager, null));
        InvocationEffectPreferencesImpl$special$$inlined$filter$1 invocationEffectPreferencesImpl$special$$inlined$filter$1 = new InvocationEffectPreferencesImpl$special$$inlined$filter$1();
        invocationEffectPreferencesImpl$special$$inlined$filter$1.$this_unsafeTransform$inlined = flowFlowCombine;
        VarHandle.storeStoreFence();
        this.activeUserOrAssistantChanged = invocationEffectPreferencesImpl$special$$inlined$filter$1;
        this.isInvocationEffectEnabledByAssistant = FlowKt.stateIn(LatestConflatedKt.mapLatestConflated(FlowKt.merge(FlowKt.flowOn(FlowConflatedKt.conflatedCallbackFlow(new AnonymousClass1(null)), coroutineContext), invocationEffectPreferencesImpl$special$$inlined$filter$1), new AnonymousClass2(null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), Boolean.valueOf(m6883isInvocationEffectEnabledByAssistant()));
    }

    private final String getSavedAssistant() {
        Object string = null;
        try {
            ClassReference orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
            if (orCreateKotlinClass.equals(Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                string = Integer.valueOf(getSharedPreferences().getInt(PERSISTED_FOR_ASSISTANT_PREFERENCE, ((Integer) "").intValue()));
            } else if (orCreateKotlinClass.equals(Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                string = Long.valueOf(getSharedPreferences().getLong(PERSISTED_FOR_ASSISTANT_PREFERENCE, ((Long) "").longValue()));
            } else if (orCreateKotlinClass.equals(Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                string = Boolean.valueOf(getSharedPreferences().getBoolean(PERSISTED_FOR_ASSISTANT_PREFERENCE, ((Boolean) "").booleanValue()));
            } else if (orCreateKotlinClass.equals(Reflection.getOrCreateKotlinClass(String.class))) {
                string = getSharedPreferences().getString(PERSISTED_FOR_ASSISTANT_PREFERENCE, "");
            }
        } catch (ClassCastException unused) {
        }
        return (String) (string != null ? string : "");
    }

    private final int getSavedUserId() {
        Object string = null;
        try {
            ClassReference orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Integer.class);
            if (orCreateKotlinClass.equals(Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                string = Integer.valueOf(getSharedPreferences().getInt(PERSISTED_FOR_USER_PREFERENCE, Integer.MIN_VALUE));
            } else if (orCreateKotlinClass.equals(Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                string = Long.valueOf(getSharedPreferences().getLong(PERSISTED_FOR_USER_PREFERENCE, ((Long) obj).longValue()));
            } else if (orCreateKotlinClass.equals(Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                string = Boolean.valueOf(getSharedPreferences().getBoolean(PERSISTED_FOR_USER_PREFERENCE, ((Boolean) obj).booleanValue()));
            } else if (orCreateKotlinClass.equals(Reflection.getOrCreateKotlinClass(String.class))) {
                string = getSharedPreferences().getString(PERSISTED_FOR_USER_PREFERENCE, (String) obj);
            }
        } catch (ClassCastException unused) {
        }
        return ((Integer) (string != null ? string : Integer.MIN_VALUE)).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SharedPreferences getSharedPreferences() {
        return (SharedPreferences) this.sharedPreferences$delegate.getValue();
    }

    @Override // com.android.systemui.topwindoweffects.data.repository.InvocationEffectPreferences
    public void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("InvocationEffectPreferences:");
        BiometricMessageDeferral$$ExternalSyntheticOutline0.m("  activeUser=", this.activeUser, printWriter);
        ActionReceiver$$ExternalSyntheticOutline1.m("  activeAssistant=", this.activeAssistant, printWriter);
        BiometricMessageDeferral$$ExternalSyntheticOutline0.m("  savedUser=", getSavedUserId(), printWriter);
        printWriter.println("  savedAssistant=" + getSavedAssistant());
        printWriter.println("  isCurrentUserAndAssistantPersisted=" + isCurrentUserAndAssistantPersisted());
        printWriter.println("  isInvocationEffectEnabledByAssistant=" + isInvocationEffectEnabledByAssistant().getValue());
        printWriter.println("  inwardAnimationPaddingDurationMillis=" + getInwardAnimationPaddingDurationMillis());
        printWriter.println("  outwardAnimationDurationMillis=" + getOutwardAnimationDurationMillis());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.android.systemui.topwindoweffects.data.repository.InvocationEffectPreferences
    public long getInwardAnimationPaddingDurationMillis() {
        Object string = null;
        try {
            ClassReference orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Long.class);
            if (orCreateKotlinClass.equals(Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                string = Integer.valueOf(getSharedPreferences().getInt(INVOCATION_EFFECT_ANIMATION_IN_DURATION_PADDING_MS, ((Integer) 450L).intValue()));
            } else if (orCreateKotlinClass.equals(Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                string = Long.valueOf(getSharedPreferences().getLong(INVOCATION_EFFECT_ANIMATION_IN_DURATION_PADDING_MS, 450L));
            } else if (orCreateKotlinClass.equals(Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                string = Boolean.valueOf(getSharedPreferences().getBoolean(INVOCATION_EFFECT_ANIMATION_IN_DURATION_PADDING_MS, ((Boolean) 450L).booleanValue()));
            } else if (orCreateKotlinClass.equals(Reflection.getOrCreateKotlinClass(String.class))) {
                string = getSharedPreferences().getString(INVOCATION_EFFECT_ANIMATION_IN_DURATION_PADDING_MS, (String) 450L);
            }
        } catch (ClassCastException unused) {
        }
        if (string == null) {
            string = 450L;
        }
        Long l = 450L;
        if (isCurrentUserAndAssistantPersisted()) {
            l = (Long) string;
        }
        return l.longValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.android.systemui.topwindoweffects.data.repository.InvocationEffectPreferences
    public long getOutwardAnimationDurationMillis() {
        Object string = null;
        try {
            ClassReference orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Long.class);
            if (orCreateKotlinClass.equals(Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                string = Integer.valueOf(getSharedPreferences().getInt(INVOCATION_EFFECT_ANIMATION_OUT_DURATION_MS, ((Integer) 400L).intValue()));
            } else if (orCreateKotlinClass.equals(Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                string = Long.valueOf(getSharedPreferences().getLong(INVOCATION_EFFECT_ANIMATION_OUT_DURATION_MS, 400L));
            } else if (orCreateKotlinClass.equals(Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                string = Boolean.valueOf(getSharedPreferences().getBoolean(INVOCATION_EFFECT_ANIMATION_OUT_DURATION_MS, ((Boolean) 400L).booleanValue()));
            } else if (orCreateKotlinClass.equals(Reflection.getOrCreateKotlinClass(String.class))) {
                string = getSharedPreferences().getString(INVOCATION_EFFECT_ANIMATION_OUT_DURATION_MS, (String) 400L);
            }
        } catch (ClassCastException unused) {
        }
        if (string == null) {
            string = 400L;
        }
        Long l = 400L;
        if (isCurrentUserAndAssistantPersisted()) {
            l = (Long) string;
        }
        return l.longValue();
    }

    public final boolean isCurrentUserAndAssistantPersisted() {
        return this.activeUser == getSavedUserId() && Intrinsics.areEqual(this.activeAssistant, getSavedAssistant());
    }

    /* renamed from: isInvocationEffectEnabledByAssistant, reason: collision with other method in class */
    public final boolean m6883isInvocationEffectEnabledByAssistant() {
        return isInvocationEffectEnabledInPreferences() && this.activeAssistant.length() > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean isInvocationEffectEnabledInPreferences() {
        Boolean bool = Boolean.FALSE;
        Object string = null;
        try {
            ClassReference orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Boolean.class);
            if (orCreateKotlinClass.equals(Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                string = Integer.valueOf(getSharedPreferences().getInt(IS_INVOCATION_EFFECT_ENABLED_BY_ASSISTANT, ((Integer) bool).intValue()));
            } else if (orCreateKotlinClass.equals(Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                string = Long.valueOf(getSharedPreferences().getLong(IS_INVOCATION_EFFECT_ENABLED_BY_ASSISTANT, ((Long) bool).longValue()));
            } else if (orCreateKotlinClass.equals(Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                string = Boolean.valueOf(getSharedPreferences().getBoolean(IS_INVOCATION_EFFECT_ENABLED_BY_ASSISTANT, false));
            } else if (orCreateKotlinClass.equals(Reflection.getOrCreateKotlinClass(String.class))) {
                string = getSharedPreferences().getString(IS_INVOCATION_EFFECT_ENABLED_BY_ASSISTANT, (String) bool);
            }
        } catch (ClassCastException unused) {
        }
        if (string == null) {
            string = bool;
        }
        Boolean bool2 = bool;
        if (isCurrentUserAndAssistantPersisted()) {
            bool2 = (Boolean) string;
        }
        return bool2.booleanValue();
    }

    @Override // com.android.systemui.topwindoweffects.data.repository.InvocationEffectPreferences
    public void registerOnChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        getSharedPreferences().registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
    }

    @Override // com.android.systemui.topwindoweffects.data.repository.InvocationEffectPreferences
    public void setInvocationEffectConfig(InvocationEffectPreferences.Config config, boolean z) {
        BuildersKt.launch$default(this.bgScope, this.coroutineContext, null, new C16901(z, config, null), 2);
    }

    @Override // com.android.systemui.topwindoweffects.data.repository.InvocationEffectPreferences
    public void unregisterOnChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        getSharedPreferences().unregisterOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
    }

    @Override // com.android.systemui.topwindoweffects.data.repository.InvocationEffectPreferences
    public StateFlow isInvocationEffectEnabledByAssistant() {
        return this.isInvocationEffectEnabledByAssistant;
    }
}
