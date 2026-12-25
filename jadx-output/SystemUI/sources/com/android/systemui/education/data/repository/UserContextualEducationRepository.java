package com.android.systemui.education.data.repository;

import android.content.Context;
import android.hardware.input.InputManager;
import androidx.datastore.core.CorruptionException;
import androidx.datastore.core.handlers.ReplaceFileCorruptionHandler;
import androidx.datastore.preferences.core.MutablePreferences;
import androidx.datastore.preferences.core.PreferenceDataStoreFactory;
import androidx.datastore.preferences.core.Preferences;
import androidx.datastore.preferences.core.PreferencesFactory;
import androidx.datastore.preferences.core.PreferencesKeys;
import com.android.systemui.contextualeducation.GestureType;
import com.android.systemui.education.data.model.EduDeviceConnectionTime;
import com.android.systemui.education.data.model.GestureEduModel;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import java.time.Instant;
import javax.inject.Provider;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class UserContextualEducationRepository implements ContextualEducationRepository {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public static final Companion Companion;
    public static final String DATASTORE_DIR = "education/USER%s_ContextualEducation";
    public static final String KEYBOARD_FIRST_CONNECTION_TIME = "KEYBOARD_FIRST_CONNECTION_TIME";
    public static final String LAST_EDUCATION_TIME_SUFFIX = "_LAST_EDUCATION_TIME";
    public static final String LAST_SHORTCUT_TRIGGERED_TIME_SUFFIX = "_LAST_SHORTCUT_TRIGGERED_TIME";
    public static final String NUMBER_OF_EDU_SHOWN_SUFFIX = "_NUMBER_OF_EDU_SHOWN";
    public static final String SIGNAL_COUNT_SUFFIX = "_SIGNAL_COUNT";
    public static final String TAG = "UserContextualEducationRepository";
    public static final String TOUCHPAD_FIRST_CONNECTION_TIME = "TOUCHPAD_FIRST_CONNECTION_TIME";
    public static final String USAGE_SESSION_START_TIME_SUFFIX = "_USAGE_SESSION_START_TIME";
    private final Context applicationContext;
    private final CoroutineDispatcher backgroundDispatcher;
    private CoroutineScope dataStoreScope;
    private final Provider dataStoreScopeProvider;
    private final MutableStateFlow datastore;
    private final InputManager inputManager;
    private final Flow keyboardShortcutTriggered;
    private final Flow prefData;
    private final ReadWriteProperty userId$delegate = Delegates.INSTANCE.notNull();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.education.data.repository.UserContextualEducationRepository$updateEduDeviceConnectionTime$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UserContextualEducationRepository.this.updateEduDeviceConnectionTime(null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.education.data.repository.UserContextualEducationRepository$updateEduDeviceConnectionTime$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1 $transform;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Function1 function1, Continuation continuation) {
            super(2, continuation);
            this.$transform = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = UserContextualEducationRepository.this.new AnonymousClass2(this.$transform, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((MutablePreferences) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutablePreferences mutablePreferences = (MutablePreferences) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            EduDeviceConnectionTime eduDeviceConnectionTime = (EduDeviceConnectionTime) this.$transform.invoke(UserContextualEducationRepository.access$getEduDeviceConnectionTime(UserContextualEducationRepository.this, mutablePreferences));
            UserContextualEducationRepository.access$setInstant(UserContextualEducationRepository.this, mutablePreferences, eduDeviceConnectionTime.getKeyboardFirstConnectionTime(), UserContextualEducationRepository.this.getKeyboardFirstConnectionTimeKey());
            UserContextualEducationRepository.access$setInstant(UserContextualEducationRepository.this, mutablePreferences, eduDeviceConnectionTime.getTouchpadFirstConnectionTime(), UserContextualEducationRepository.this.getTouchpadFirstConnectionTimeKey());
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.education.data.repository.UserContextualEducationRepository$updateGestureEduModel$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C13231 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C13231(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UserContextualEducationRepository.this.updateGestureEduModel(null, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.education.data.repository.UserContextualEducationRepository$updateGestureEduModel$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C13242 extends SuspendLambda implements Function2 {
        final /* synthetic */ GestureType $gestureType;
        final /* synthetic */ Function1 $transform;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C13242(GestureType gestureType, Function1 function1, Continuation continuation) {
            super(2, continuation);
            this.$gestureType = gestureType;
            this.$transform = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C13242 c13242 = UserContextualEducationRepository.this.new C13242(this.$gestureType, this.$transform, continuation);
            c13242.L$0 = obj;
            return c13242;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C13242) create((MutablePreferences) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutablePreferences mutablePreferences = (MutablePreferences) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            GestureEduModel gestureEduModel = (GestureEduModel) this.$transform.invoke(UserContextualEducationRepository.access$getGestureEduModel(UserContextualEducationRepository.this, this.$gestureType, mutablePreferences));
            UserContextualEducationRepository userContextualEducationRepository = UserContextualEducationRepository.this;
            GestureType gestureType = this.$gestureType;
            userContextualEducationRepository.getClass();
            mutablePreferences.set(PreferencesKeys.intKey(gestureType.name() + UserContextualEducationRepository.SIGNAL_COUNT_SUFFIX), Boxing.boxInt(gestureEduModel.getSignalCount()));
            UserContextualEducationRepository userContextualEducationRepository2 = UserContextualEducationRepository.this;
            GestureType gestureType2 = this.$gestureType;
            userContextualEducationRepository2.getClass();
            mutablePreferences.set(PreferencesKeys.intKey(gestureType2.name() + UserContextualEducationRepository.NUMBER_OF_EDU_SHOWN_SUFFIX), Boxing.boxInt(gestureEduModel.getEducationShownCount()));
            UserContextualEducationRepository userContextualEducationRepository3 = UserContextualEducationRepository.this;
            Instant lastShortcutTriggeredTime = gestureEduModel.getLastShortcutTriggeredTime();
            UserContextualEducationRepository userContextualEducationRepository4 = UserContextualEducationRepository.this;
            GestureType gestureType3 = this.$gestureType;
            userContextualEducationRepository4.getClass();
            UserContextualEducationRepository.access$setInstant(userContextualEducationRepository3, mutablePreferences, lastShortcutTriggeredTime, PreferencesKeys.longKey(gestureType3.name() + UserContextualEducationRepository.LAST_SHORTCUT_TRIGGERED_TIME_SUFFIX));
            UserContextualEducationRepository userContextualEducationRepository5 = UserContextualEducationRepository.this;
            Instant usageSessionStartTime = gestureEduModel.getUsageSessionStartTime();
            UserContextualEducationRepository userContextualEducationRepository6 = UserContextualEducationRepository.this;
            GestureType gestureType4 = this.$gestureType;
            userContextualEducationRepository6.getClass();
            UserContextualEducationRepository.access$setInstant(userContextualEducationRepository5, mutablePreferences, usageSessionStartTime, PreferencesKeys.longKey(gestureType4.name() + UserContextualEducationRepository.USAGE_SESSION_START_TIME_SUFFIX));
            UserContextualEducationRepository userContextualEducationRepository7 = UserContextualEducationRepository.this;
            Instant lastEducationTime = gestureEduModel.getLastEducationTime();
            UserContextualEducationRepository userContextualEducationRepository8 = UserContextualEducationRepository.this;
            GestureType gestureType5 = this.$gestureType;
            userContextualEducationRepository8.getClass();
            UserContextualEducationRepository.access$setInstant(userContextualEducationRepository7, mutablePreferences, lastEducationTime, PreferencesKeys.longKey(gestureType5.name() + UserContextualEducationRepository.LAST_EDUCATION_TIME_SUFFIX));
            return Unit.INSTANCE;
        }
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(UserContextualEducationRepository.class, "userId", "getUserId()I", 0);
        Reflection.factory.getClass();
        $$delegatedProperties = new KProperty[]{mutablePropertyReference1Impl};
        Companion = new Companion();
    }

    public UserContextualEducationRepository(Context context, Provider provider, InputManager inputManager, CoroutineDispatcher coroutineDispatcher) {
        this.applicationContext = context;
        this.dataStoreScopeProvider = provider;
        this.inputManager = inputManager;
        this.backgroundDispatcher = coroutineDispatcher;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this.datastore = MutableStateFlow;
        this.prefData = FlowKt.transformLatest(FlowKt.filterNotNull(MutableStateFlow), new UserContextualEducationRepository$special$$inlined$flatMapLatest$1(3, null));
        this.keyboardShortcutTriggered = FlowKt.flowOn(FlowConflatedKt.conflatedCallbackFlow(new UserContextualEducationRepository$keyboardShortcutTriggered$1(this, null)), coroutineDispatcher);
    }

    public static final EduDeviceConnectionTime access$getEduDeviceConnectionTime(UserContextualEducationRepository userContextualEducationRepository, Preferences preferences) {
        Long l = (Long) preferences.get(userContextualEducationRepository.getKeyboardFirstConnectionTimeKey());
        Instant instantOfEpochSecond = l != null ? Instant.ofEpochSecond(l.longValue()) : null;
        Long l2 = (Long) preferences.get(userContextualEducationRepository.getTouchpadFirstConnectionTimeKey());
        return new EduDeviceConnectionTime(instantOfEpochSecond, l2 != null ? Instant.ofEpochSecond(l2.longValue()) : null);
    }

    public static final GestureEduModel access$getGestureEduModel(UserContextualEducationRepository userContextualEducationRepository, GestureType gestureType, Preferences preferences) {
        userContextualEducationRepository.getClass();
        Integer num = (Integer) preferences.get(PreferencesKeys.intKey(gestureType.name() + SIGNAL_COUNT_SUFFIX));
        int iIntValue = num != null ? num.intValue() : 0;
        Integer num2 = (Integer) preferences.get(PreferencesKeys.intKey(gestureType.name() + NUMBER_OF_EDU_SHOWN_SUFFIX));
        int iIntValue2 = num2 != null ? num2.intValue() : 0;
        Long l = (Long) preferences.get(PreferencesKeys.longKey(gestureType.name() + LAST_SHORTCUT_TRIGGERED_TIME_SUFFIX));
        Instant instantOfEpochSecond = l != null ? Instant.ofEpochSecond(l.longValue()) : null;
        Long l2 = (Long) preferences.get(PreferencesKeys.longKey(gestureType.name() + USAGE_SESSION_START_TIME_SUFFIX));
        Instant instantOfEpochSecond2 = l2 != null ? Instant.ofEpochSecond(l2.longValue()) : null;
        Long l3 = (Long) preferences.get(PreferencesKeys.longKey(gestureType.name() + LAST_EDUCATION_TIME_SUFFIX));
        return new GestureEduModel(gestureType, iIntValue, iIntValue2, instantOfEpochSecond, instantOfEpochSecond2, l3 != null ? Instant.ofEpochSecond(l3.longValue()) : null, userContextualEducationRepository.getUserId());
    }

    public static final void access$setInstant(UserContextualEducationRepository userContextualEducationRepository, MutablePreferences mutablePreferences, Instant instant, Preferences.Key key) {
        userContextualEducationRepository.getClass();
        if (instant != null) {
            mutablePreferences.set(key, Long.valueOf(instant.getEpochSecond()));
        } else {
            mutablePreferences.remove(key);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Preferences.Key getKeyboardFirstConnectionTimeKey() {
        return PreferencesKeys.longKey(KEYBOARD_FIRST_CONNECTION_TIME);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Preferences.Key getTouchpadFirstConnectionTimeKey() {
        return PreferencesKeys.longKey(TOUCHPAD_FIRST_CONNECTION_TIME);
    }

    private final int getUserId() {
        return ((Number) this.userId$delegate.getValue(this, $$delegatedProperties[0])).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Preferences setUser$lambda$1(CorruptionException corruptionException) {
        return PreferencesFactory.createEmpty();
    }

    private final void setUserId(int i) {
        this.userId$delegate.setValue(this, $$delegatedProperties[0], Integer.valueOf(i));
    }

    @Override // com.android.systemui.education.data.repository.ContextualEducationRepository
    public Flow getKeyboardShortcutTriggered() {
        return this.keyboardShortcutTriggered;
    }

    @Override // com.android.systemui.education.data.repository.ContextualEducationRepository
    public Flow readEduDeviceConnectionTime() {
        Flow flow = this.prefData;
        UserContextualEducationRepository$readEduDeviceConnectionTime$$inlined$map$1 userContextualEducationRepository$readEduDeviceConnectionTime$$inlined$map$1 = new UserContextualEducationRepository$readEduDeviceConnectionTime$$inlined$map$1();
        userContextualEducationRepository$readEduDeviceConnectionTime$$inlined$map$1.$this_unsafeTransform$inlined = flow;
        userContextualEducationRepository$readEduDeviceConnectionTime$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        return userContextualEducationRepository$readEduDeviceConnectionTime$$inlined$map$1;
    }

    @Override // com.android.systemui.education.data.repository.ContextualEducationRepository
    public Flow readGestureEduModelFlow(GestureType gestureType) {
        Flow flow = this.prefData;
        UserContextualEducationRepository$readGestureEduModelFlow$$inlined$map$1 userContextualEducationRepository$readGestureEduModelFlow$$inlined$map$1 = new UserContextualEducationRepository$readGestureEduModelFlow$$inlined$map$1();
        userContextualEducationRepository$readGestureEduModelFlow$$inlined$map$1.$this_unsafeTransform$inlined = flow;
        userContextualEducationRepository$readGestureEduModelFlow$$inlined$map$1.this$0 = this;
        userContextualEducationRepository$readGestureEduModelFlow$$inlined$map$1.$gestureType$inlined = gestureType;
        VarHandle.storeStoreFence();
        return userContextualEducationRepository$readGestureEduModelFlow$$inlined$map$1;
    }

    @Override // com.android.systemui.education.data.repository.ContextualEducationRepository
    public void setUser(int i) {
        CoroutineScope coroutineScope = this.dataStoreScope;
        if (coroutineScope != null) {
            CoroutineScopeKt.cancel(coroutineScope, null);
        }
        CoroutineScope coroutineScope2 = (CoroutineScope) this.dataStoreScopeProvider.get();
        setUserId(i);
        MutableStateFlow mutableStateFlow = this.datastore;
        PreferenceDataStoreFactory preferenceDataStoreFactory = PreferenceDataStoreFactory.INSTANCE;
        ReplaceFileCorruptionHandler replaceFileCorruptionHandler = new ReplaceFileCorruptionHandler(new UserContextualEducationRepository$$ExternalSyntheticLambda0());
        coroutineScope2.getClass();
        UserContextualEducationRepository$$ExternalSyntheticLambda1 userContextualEducationRepository$$ExternalSyntheticLambda1 = new UserContextualEducationRepository$$ExternalSyntheticLambda1();
        userContextualEducationRepository$$ExternalSyntheticLambda1.f$0 = this;
        userContextualEducationRepository$$ExternalSyntheticLambda1.f$1 = i;
        VarHandle.storeStoreFence();
        mutableStateFlow.setValue(PreferenceDataStoreFactory.create$default(preferenceDataStoreFactory, replaceFileCorruptionHandler, null, coroutineScope2, userContextualEducationRepository$$ExternalSyntheticLambda1, 2));
        this.dataStoreScope = coroutineScope2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0066, code lost:
    
        if (androidx.datastore.preferences.core.PreferencesKt.edit((androidx.datastore.core.DataStore) r8, r2, r0) == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.education.data.repository.ContextualEducationRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object updateEduDeviceConnectionTime(kotlin.jvm.functions.Function1 r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.android.systemui.education.data.repository.UserContextualEducationRepository.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r8
            com.android.systemui.education.data.repository.UserContextualEducationRepository$updateEduDeviceConnectionTime$1 r0 = (com.android.systemui.education.data.repository.UserContextualEducationRepository.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.education.data.repository.UserContextualEducationRepository$updateEduDeviceConnectionTime$1 r0 = new com.android.systemui.education.data.repository.UserContextualEducationRepository$updateEduDeviceConnectionTime$1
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
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto L69
        L31:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            return r3
        L37:
            java.lang.Object r7 = r0.L$0
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L53
        L3f:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.flow.MutableStateFlow r8 = r6.datastore
            kotlinx.coroutines.flow.Flow r8 = kotlinx.coroutines.flow.FlowKt.filterNotNull(r8)
            r0.L$0 = r7
            r0.label = r5
            java.lang.Object r8 = kotlinx.coroutines.flow.FlowKt.first(r8, r0)
            if (r8 != r1) goto L53
            goto L68
        L53:
            androidx.datastore.core.DataStore r8 = (androidx.datastore.core.DataStore) r8
            com.android.systemui.education.data.repository.UserContextualEducationRepository$updateEduDeviceConnectionTime$2 r2 = new com.android.systemui.education.data.repository.UserContextualEducationRepository$updateEduDeviceConnectionTime$2
            r2.<init>(r7, r3)
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r6
            r0.label = r4
            java.lang.Object r6 = androidx.datastore.preferences.core.PreferencesKt.edit(r8, r2, r0)
            if (r6 != r1) goto L69
        L68:
            return r1
        L69:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.education.data.repository.UserContextualEducationRepository.updateEduDeviceConnectionTime(kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0077, code lost:
    
        if (androidx.datastore.preferences.core.PreferencesKt.edit((androidx.datastore.core.DataStore) r9, r2, r0) == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.education.data.repository.ContextualEducationRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object updateGestureEduModel(com.android.systemui.contextualeducation.GestureType r7, kotlin.jvm.functions.Function1 r8, kotlin.coroutines.Continuation r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.android.systemui.education.data.repository.UserContextualEducationRepository.C13231
            if (r0 == 0) goto L13
            r0 = r9
            com.android.systemui.education.data.repository.UserContextualEducationRepository$updateGestureEduModel$1 r0 = (com.android.systemui.education.data.repository.UserContextualEducationRepository.C13231) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.education.data.repository.UserContextualEducationRepository$updateGestureEduModel$1 r0 = new com.android.systemui.education.data.repository.UserContextualEducationRepository$updateGestureEduModel$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L48
            if (r2 == r5) goto L3b
            if (r2 != r4) goto L35
            java.lang.Object r6 = r0.L$1
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            java.lang.Object r6 = r0.L$0
            com.android.systemui.contextualeducation.GestureType r6 = (com.android.systemui.contextualeducation.GestureType) r6
            kotlin.ResultKt.throwOnFailure(r9)
            goto L7a
        L35:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            return r3
        L3b:
            java.lang.Object r7 = r0.L$1
            r8 = r7
            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
            java.lang.Object r7 = r0.L$0
            com.android.systemui.contextualeducation.GestureType r7 = (com.android.systemui.contextualeducation.GestureType) r7
            kotlin.ResultKt.throwOnFailure(r9)
            goto L5e
        L48:
            kotlin.ResultKt.throwOnFailure(r9)
            kotlinx.coroutines.flow.MutableStateFlow r9 = r6.datastore
            kotlinx.coroutines.flow.Flow r9 = kotlinx.coroutines.flow.FlowKt.filterNotNull(r9)
            r0.L$0 = r7
            r0.L$1 = r8
            r0.label = r5
            java.lang.Object r9 = kotlinx.coroutines.flow.FlowKt.first(r9, r0)
            if (r9 != r1) goto L5e
            goto L79
        L5e:
            androidx.datastore.core.DataStore r9 = (androidx.datastore.core.DataStore) r9
            com.android.systemui.education.data.repository.UserContextualEducationRepository$updateGestureEduModel$2 r2 = new com.android.systemui.education.data.repository.UserContextualEducationRepository$updateGestureEduModel$2
            r2.<init>(r7, r8, r3)
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r6
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$1 = r6
            r0.label = r4
            java.lang.Object r6 = androidx.datastore.preferences.core.PreferencesKt.edit(r9, r2, r0)
            if (r6 != r1) goto L7a
        L79:
            return r1
        L7a:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.education.data.repository.UserContextualEducationRepository.updateGestureEduModel(com.android.systemui.contextualeducation.GestureType, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
